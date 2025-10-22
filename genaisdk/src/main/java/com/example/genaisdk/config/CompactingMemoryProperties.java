package com.example.genaisdk.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@ConfigurationProperties(prefix = "compact.memory")
public record CompactingMemoryProperties(
        /**
         * Maximum number of messages to retain in memory
         */
        int maxMessages,

        /**
         * Threshold at which to trigger automatic compaction
         */
        int compactThreshold,

        /**
         * Number of oldest messages to compact/summarize when threshold is reached
         */
        int messagesToCompact
) {
}
