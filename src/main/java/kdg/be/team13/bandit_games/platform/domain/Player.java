package kdg.be.team13.bandit_games.platform.domain;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private final PlayerId id;
    private String name;
    private String surname;
    private String username;
    private List<GameId> favouriteGames = new ArrayList<>();
    private List<AchievementId> favouriteAchievements = new ArrayList<>();
    private List<PlayerId> friends = new ArrayList<>();
    // TODO add logic of friends invitations

    public Player(PlayerId id, String username, String surname, String name) {
        this.id = id;
        this.username = username;
        this.surname = surname;
        this.name = name;
    }

    public static Player create(String name, String surname, String username) {
        return new Player(PlayerId.newId(), name, surname, username);
    }

    public void addFriend(PlayerId friendId) {
        if (friendId.equals(this.id)){
            throw new IllegalArgumentException("Cannot add yourself as friend");
        }
        if (friends.contains(friendId)) {
            throw new IllegalArgumentException("Already friends");
        }
        friends.add(friendId);
    }

    public void removeFriend(PlayerId friendId) {
        friends.remove(friendId);
    }

    public boolean isFriendsWith(PlayerId friendId) {
        return friends.contains(friendId);
    }

    public void addFavouriteGame(GameId gameId) {
        if (!favouriteGames.contains(gameId)) {
            favouriteGames.add(gameId);
        }
    }

    public void removeFavouriteGame(GameId gameId) {
        favouriteGames.remove(gameId);
    }

    public PlayerId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getUsername() {
        return username;
    }

    public List<GameId> getFavouriteGames() {
        return favouriteGames;
    }

    public List<AchievementId> getFavouriteAchievements() {
        return favouriteAchievements;
    }

    public List<PlayerId> getFriends() {
        return friends;
    }
}

