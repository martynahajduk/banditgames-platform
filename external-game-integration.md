
# External Game Integration Guide

This document describes how an external game can be integrated with the **Bandit Games Platform**.
It explains the technical process, required configuration, and provides concrete examples.

---

## 1. Overview

The platform supports the integration of external games through two complementary mechanisms:

1. **REST-based game registration** (initial onboarding)
2. **Event-driven communication via RabbitMQ** (runtime integration)

A game is considered fully integrated once:
- It is registered in the platform catalog
- Its frontend URL is known to the platform
- Its achievements are registered
- It publishes runtime events (game created, move made, achievements, game ended)

---

## 2. Game Registration via REST API

### 2.1 Endpoint

External games can be registered using the following public endpoint:

```
POST /api/games
```

This endpoint is publicly accessible and does **not** require authentication.

### 2.2 Request Payload

The request body must conform to the following structure:

```json
{
  "registrationId": "string",
  "name": "string",
  "description": "string",
  "frontendUrl": "string",
  "pictureUrl": "string",
  "achievements": [
    {
      "code": "string",
      "description": "string"
    }
  ],
  "messageType": "GAME_REGISTERED",
  "timestamp": "2025-01-01T12:00:00"
}
```

### 2.3 Field Description

| Field | Description |
|------|------------|
| `registrationId` | Unique identifier used to correlate external and internal game representations |
| `name` | Display name of the game |
| `description` | Short description of the game |
| `frontendUrl` | URL where the game frontend is hosted |
| `pictureUrl` | URL of the game cover image |
| `achievements` | List of supported achievements |
| `messageType` | Type of the message (used for auditing/debugging) |
| `timestamp` | Time of registration (ISO-8601, LocalDateTime) |

### 2.4 Achievements Format

Each achievement must be described using:

```json
{
  "code": "CENTER_CONTROL",
  "description": "Claim the center of the board"
}
```

These achievements will be stored by the platform and later matched against incoming achievement events.

---

## 3. Event-Driven Integration via RabbitMQ

### 3.1 Exchange

All external games communicate with the platform through a shared RabbitMQ **Topic Exchange**:

```
gameExchange
```

### 3.2 Queues

Each game has its own dedicated queue in the platform:

| Game | Queue Name |
|----|-----------|
| Chess | `platform.chess.queue` |
| Tic Tac Toe | `platform.tictactoe.queue` |

### 3.3 Binding Strategy

Queues are bound to the `gameExchange` using routing keys specific to each game.

Example bindings:

```text
game.registered
game.created
game.ended
move.made
achievement.acquired
```

Game-specific routing keys are encouraged, for example:

```text
tictactoe.game.created
tictactoe.move.made
tictactoe.achievement.acquired
```

---

## 4. External Game Registration Event

### 4.1 Purpose

In addition to REST-based registration, external games may also publish a
**GameRegistered** event to RabbitMQ.

This allows:
- Fully asynchronous onboarding
- Loose coupling between game teams and platform team

### 4.2 Example: Chess Registration Message

```java
public record ChessExternalGameRegisteredMessage(
        String registrationId,
        String frontendUrl,
        String pictureUrl,
        List<AchievementDTO> availableAchievements,
        String messageType,
        LocalDateTime timestamp
) {}
```

### 4.3 Responsibilities of Game Developers

Game developers must:
- Define the external message schema
- Provide routing keys
- Bind their routing keys to `gameExchange`
- Document the message structure for platform developers

---

## 5. Platform ACL (Anti-Corruption Layer)

For each external game, the platform maintains a dedicated **ACL module**.

Responsibilities of the ACL:
- Consume external messages from RabbitMQ
- Translate them into platform domain events
- Shield the core domain from external schemas

Example:

```
ChessExternalGameRegisteredMessage
        ↓
ChessExternalEventTranslator
        ↓
GameRegisteredEvent (platform domain)
```

Each new game requires:
- A new ACL package
- A translator class
- Message DTOs matching the external schema

---

## 6. Summary

To integrate a new game into the platform:

1. Register the game via `POST /api/games`
2. Define external RabbitMQ message schemas
3. Bind routing keys to `gameExchange`
4. Implement an ACL translator in the platform
5. Publish runtime events (game created, moves, achievements, game ended)

This approach ensures:
- Loose coupling
- Scalability
- Clear domain boundaries
- Safe evolution of external game logic

---

## 7. Appendix

- Exchange: `gameExchange`
- Pattern: Topic-based routing
- Time format: `LocalDateTime` (ISO-8601, no timezone)
- Architecture: Hexagonal / DDD with ACL

