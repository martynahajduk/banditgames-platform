package kdg.be.team13.bandit_games.gameLogging.service;

import jakarta.transaction.Transactional;
import kdg.be.team13.bandit_games.gameLogging.domain.AIGameplayLogEntry;
import kdg.be.team13.bandit_games.gameLogging.repository.AIGameplayLogRepository;

import org.apache.avro.Schema;
import org.apache.avro.generic.GenericData;
import org.apache.avro.generic.GenericRecord;

import org.apache.parquet.avro.AvroParquetWriter;
import org.apache.parquet.hadoop.ParquetWriter;
import org.apache.parquet.hadoop.metadata.CompressionCodecName;
import org.apache.parquet.io.OutputFile;
import org.apache.parquet.io.PositionOutputStream;
import org.apache.parquet.io.SeekableInputStream;

import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.util.List;

@Service
@Transactional
public class LoggingServiceImpl implements LoggingService {

    private final AIGameplayLogRepository repository;

    public LoggingServiceImpl(final AIGameplayLogRepository repository) {
        this.repository = repository;
    }

    @Override
    public AIGameplayLogEntry save(AIGameplayLogEntry entry) {
        return repository.save(entry);
    }

    @Override
    public File exportLogsToParquet() throws IOException {

        List<AIGameplayLogEntry> logs = repository.findAll();

        // Create temporary parquet file
        File tempFile = Files.createTempFile("ai_gameplay_logs_", ".parquet").toFile();
        tempFile.deleteOnExit();

        // Build Avro schema
        Schema schema = createAvroSchema();

        // Use custom OutputFile implementation that bypasses Hadoop FileSystem
        OutputFile outputFile = new LocalOutputFile(tempFile);

        // Create Parquet writer
        try (ParquetWriter<GenericRecord> writer = AvroParquetWriter
                .<GenericRecord>builder(outputFile)
                .withSchema(schema)
                .withCompressionCodec(CompressionCodecName.SNAPPY)
                .build()) {

            for (AIGameplayLogEntry log : logs) {

                GenericRecord record = new GenericData.Record(schema);

                record.put("log_id", log.getLogId().toString());
                record.put("game_session_id", log.getGameSessionId().toString());
                record.put("player_id", log.getPlayerId().toString());
                record.put("played_by", log.getCurrentPlayer());
                record.put("board_state", log.getBoardStateJson());
                record.put("legal_moves", log.getLegalMovesJson());
                record.put("chosen_move", log.getChosenMoveJson());
                record.put("game_status", log.getGameStatus());
                record.put("logged_at", log.getTimestamp().toString());

                record.put("ai_difficulty", log.getAiDifficulty());
                record.put("mcts_iterations", log.getMctsIterations());
                record.put("exploration_constant", log.getExplorationConstant());
                record.put("visit_counts", log.getVisitCountsJson());
                record.put("action_scores", log.getActionScoresJson());
                record.put("policy_vector", log.getPolicyVectorJson());
                record.put("best_visit_count", log.getBestVisitCount());
                record.put("best_q_value", log.getBestQValue());
                record.put("move_confidence", log.getMoveConfidence());
                record.put("branching_factor", log.getBranchingFactor());
                record.put("explored_actions", log.getExploredActions());
                record.put("mcts_tree_size", log.getMctsTreeSize());
                record.put("rollout_count", log.getRolloutCount());
                record.put("rollout_depth_average", log.getRolloutDepthAverage());
                record.put("rollout_depth_max", log.getRolloutDepthMax());
                record.put("mcts_search_duration_ms", log.getMctsSearchDurationMs());
                record.put("ai_latency_ms", log.getAiLatencyMs());
                record.put("outcome", log.getOutcome());

                writer.write(record);
            }
        }

        return tempFile;
    }

    /**
     * Creates an Avro schema for Parquet writing
     */
    private Schema createAvroSchema() {

        String schemaJson = """
        {
          "type": "record",
          "name": "AIGameplayLog",
          "namespace": "kdg.be.team13.bandit_games",
          "fields": [
            {"name": "log_id", "type": "string"},
            {"name": "game_session_id", "type": "string"},
            {"name": "player_id", "type": "string"},
            {"name": "played_by", "type": "string"},
            {"name": "board_state", "type": ["null", "string"], "default": null},
            {"name": "legal_moves", "type": ["null", "string"], "default": null},
            {"name": "chosen_move", "type": ["null", "string"], "default": null},
            {"name": "game_status", "type": "string"},
            {"name": "logged_at", "type": "string"},
            {"name": "ai_difficulty", "type": ["null", "string"], "default": null},
            {"name": "mcts_iterations", "type": ["null", "int"], "default": null},
            {"name": "exploration_constant", "type": ["null", "double"], "default": null},
            {"name": "visit_counts", "type": ["null", "string"], "default": null},
            {"name": "action_scores", "type": ["null", "string"], "default": null},
            {"name": "policy_vector", "type": ["null", "string"], "default": null},
            {"name": "best_visit_count", "type": ["null", "int"], "default": null},
            {"name": "best_q_value", "type": ["null", "double"], "default": null},
            {"name": "move_confidence", "type": ["null", "double"], "default": null},
            {"name": "branching_factor", "type": ["null", "int"], "default": null},
            {"name": "explored_actions", "type": ["null", "int"], "default": null},
            {"name": "mcts_tree_size", "type": ["null", "int"], "default": null},
            {"name": "rollout_count", "type": ["null", "int"], "default": null},
            {"name": "rollout_depth_average", "type": ["null", "double"], "default": null},
            {"name": "rollout_depth_max", "type": ["null", "int"], "default": null},
            {"name": "mcts_search_duration_ms", "type": ["null", "long"], "default": null},
            {"name": "ai_latency_ms", "type": ["null", "long"], "default": null},
            {"name": "outcome", "type": ["null", "string"], "default": null}
          ]
        }
        """;

        return new Schema.Parser().parse(schemaJson);
    }

    /**
     * Custom OutputFile implementation that bypasses Hadoop FileSystem
     */
    private static class LocalOutputFile implements OutputFile {
        private final File file;

        public LocalOutputFile(File file) {
            this.file = file;
        }

        @Override
        public PositionOutputStream create(long blockSizeHint) throws IOException {
            return new LocalPositionOutputStream(new FileOutputStream(file));
        }

        @Override
        public PositionOutputStream createOrOverwrite(long blockSizeHint) throws IOException {
            return new LocalPositionOutputStream(new FileOutputStream(file, false));
        }

        @Override
        public boolean supportsBlockSize() {
            return false;
        }

        @Override
        public long defaultBlockSize() {
            return 0;
        }
    }

    /**
     * Custom PositionOutputStream for local file writing
     */
    private static class LocalPositionOutputStream extends PositionOutputStream {
        private final FileOutputStream fos;
        private long position = 0;

        public LocalPositionOutputStream(FileOutputStream fos) {
            this.fos = fos;
        }

        @Override
        public long getPos() throws IOException {
            return position;
        }

        @Override
        public void write(int b) throws IOException {
            fos.write(b);
            position++;
        }

        @Override
        public void write(byte[] b, int off, int len) throws IOException {
            fos.write(b, off, len);
            position += len;
        }

        @Override
        public void close() throws IOException {
            fos.close();
        }
    }
}