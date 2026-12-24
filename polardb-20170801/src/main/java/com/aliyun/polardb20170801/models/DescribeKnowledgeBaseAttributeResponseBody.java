// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeKnowledgeBaseAttributeResponseBody extends TeaModel {
    /**
     * <p>The list of administrator accounts.</p>
     */
    @NameInMap("Administrators")
    public java.util.List<String> administrators;

    /**
     * <p>The number of associated AI applications.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("BindingAppCount")
    public Integer bindingAppCount;

    /**
     * <p>The creation time. The time is displayed in ISO 8601 format in UTC (YYYY-MM-DDTHH:mm:ssZ).</p>
     * 
     * <strong>example:</strong>
     * <p>2020-08-14T05:58:42Z</p>
     */
    @NameInMap("CreationTime")
    public String creationTime;

    /**
     * <p>The description of the knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>testDesc</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The vector dimensions.</p>
     * 
     * <strong>example:</strong>
     * <p>1536</p>
     */
    @NameInMap("EmbeddingDimension")
    public Integer embeddingDimension;

    /**
     * <p>The name of the embedding model.</p>
     * 
     * <strong>example:</strong>
     * <p>text-embedding-v4</p>
     */
    @NameInMap("EmbeddingModel")
    public String embeddingModel;

    /**
     * <p>The index mode. Valid values: shared (shared index) and dedicated (dedicated index).</p>
     * 
     * <strong>example:</strong>
     * <p>dedicated</p>
     */
    @NameInMap("IndexMode")
    public String indexMode;

    /**
     * <p>Indicates whether the space chunking strategy is inherited.</p>
     */
    @NameInMap("InheritSpaceStrategy")
    public Boolean inheritSpaceStrategy;

    /**
     * <p>The unique identifier of the knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>pkb-xxxxx</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The type of the knowledge base. Valid values: PUBLIC and PERSONAL.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("KnowledgeBaseType")
    public String knowledgeBaseType;

    /**
     * <p>The ID of the knowledge space.</p>
     * 
     * <strong>example:</strong>
     * <p>pks-xxxxxx</p>
     */
    @NameInMap("KnowledgeSpaceId")
    public String knowledgeSpaceId;

    /**
     * <p>The name of the knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>testName</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>E56531A4-E552-40BA-9C58-137B80******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The name of the reranking model.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3-vl-rerank</p>
     */
    @NameInMap("RerankModel")
    public String rerankModel;

    /**
     * <p>The search mode. Valid values:</p>
     * <ul>
     * <li>balanced (default)</li>
     * <li>precise</li>
     * <li>semantic</li>
     * <li>knn</li>
     * <li>rrf</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>balanced</p>
     */
    @NameInMap("SearchMode")
    public String searchMode;

    /**
     * <p>The number of shards.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("ShardCount")
    public Integer shardCount;

    /**
     * <p>The default chunking strategy for the knowledge base. This parameter is empty when the space configuration is inherited.</p>
     */
    @NameInMap("ShardingStrategyConfig")
    public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig shardingStrategyConfig;

    /**
     * <p>Specifies whether source deletion synchronization is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SourceDeleteSyncEnabled")
    public Boolean sourceDeleteSyncEnabled;

    /**
     * <p>Indicates whether staging audit is enabled.</p>
     */
    @NameInMap("StagingEnabled")
    public Boolean stagingEnabled;

    /**
     * <p>The status.</p>
     * 
     * <strong>example:</strong>
     * <p>Activation</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The total number of documents.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalDocs")
    public Integer totalDocs;

    /**
     * <p>The total size in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>318881</p>
     */
    @NameInMap("TotalSizeBytes")
    public Long totalSizeBytes;

    public static DescribeKnowledgeBaseAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeKnowledgeBaseAttributeResponseBody self = new DescribeKnowledgeBaseAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeKnowledgeBaseAttributeResponseBody setAdministrators(java.util.List<String> administrators) {
        this.administrators = administrators;
        return this;
    }
    public java.util.List<String> getAdministrators() {
        return this.administrators;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setBindingAppCount(Integer bindingAppCount) {
        this.bindingAppCount = bindingAppCount;
        return this;
    }
    public Integer getBindingAppCount() {
        return this.bindingAppCount;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setCreationTime(String creationTime) {
        this.creationTime = creationTime;
        return this;
    }
    public String getCreationTime() {
        return this.creationTime;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setEmbeddingDimension(Integer embeddingDimension) {
        this.embeddingDimension = embeddingDimension;
        return this;
    }
    public Integer getEmbeddingDimension() {
        return this.embeddingDimension;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setEmbeddingModel(String embeddingModel) {
        this.embeddingModel = embeddingModel;
        return this;
    }
    public String getEmbeddingModel() {
        return this.embeddingModel;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setIndexMode(String indexMode) {
        this.indexMode = indexMode;
        return this;
    }
    public String getIndexMode() {
        return this.indexMode;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setInheritSpaceStrategy(Boolean inheritSpaceStrategy) {
        this.inheritSpaceStrategy = inheritSpaceStrategy;
        return this;
    }
    public Boolean getInheritSpaceStrategy() {
        return this.inheritSpaceStrategy;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setKnowledgeBaseType(String knowledgeBaseType) {
        this.knowledgeBaseType = knowledgeBaseType;
        return this;
    }
    public String getKnowledgeBaseType() {
        return this.knowledgeBaseType;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setKnowledgeSpaceId(String knowledgeSpaceId) {
        this.knowledgeSpaceId = knowledgeSpaceId;
        return this;
    }
    public String getKnowledgeSpaceId() {
        return this.knowledgeSpaceId;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setRerankModel(String rerankModel) {
        this.rerankModel = rerankModel;
        return this;
    }
    public String getRerankModel() {
        return this.rerankModel;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setSearchMode(String searchMode) {
        this.searchMode = searchMode;
        return this;
    }
    public String getSearchMode() {
        return this.searchMode;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setShardCount(Integer shardCount) {
        this.shardCount = shardCount;
        return this;
    }
    public Integer getShardCount() {
        return this.shardCount;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setShardingStrategyConfig(DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig shardingStrategyConfig) {
        this.shardingStrategyConfig = shardingStrategyConfig;
        return this;
    }
    public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig getShardingStrategyConfig() {
        return this.shardingStrategyConfig;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setSourceDeleteSyncEnabled(Boolean sourceDeleteSyncEnabled) {
        this.sourceDeleteSyncEnabled = sourceDeleteSyncEnabled;
        return this;
    }
    public Boolean getSourceDeleteSyncEnabled() {
        return this.sourceDeleteSyncEnabled;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setStagingEnabled(Boolean stagingEnabled) {
        this.stagingEnabled = stagingEnabled;
        return this;
    }
    public Boolean getStagingEnabled() {
        return this.stagingEnabled;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setTotalDocs(Integer totalDocs) {
        this.totalDocs = totalDocs;
        return this;
    }
    public Integer getTotalDocs() {
        return this.totalDocs;
    }

    public DescribeKnowledgeBaseAttributeResponseBody setTotalSizeBytes(Long totalSizeBytes) {
        this.totalSizeBytes = totalSizeBytes;
        return this;
    }
    public Long getTotalSizeBytes() {
        return this.totalSizeBytes;
    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters extends TeaModel {
        /**
         * <p>The maximum number of tokens in a single chunk.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("MaxTokens")
        public Integer maxTokens;

        /**
         * <p>Indicates whether to merge adjacent small chunks under the same heading.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("MergePeers")
        public Boolean mergePeers;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters setMergePeers(Boolean mergePeers) {
            this.mergePeers = mergePeers;
            return this;
        }
        public Boolean getMergePeers() {
            return this.mergePeers;
        }

    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy extends TeaModel {
        /**
         * <p>The parameters of the default chunking strategy.</p>
         */
        @NameInMap("Parameters")
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters parameters;

        /**
         * <p>The type of the default chunking strategy. Valid values: hybrid and hierarchical.</p>
         * 
         * <strong>example:</strong>
         * <p>hybrid</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy setParameters(DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategyParameters getParameters() {
            return this.parameters;
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch extends TeaModel {
        /**
         * <p>The content type. Currently, only table is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>table</p>
         */
        @NameInMap("ContentType")
        public String contentType;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters extends TeaModel {
        /**
         * <p>The Markdown table processing mode. Valid values: auto, on, and off.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("MarkdownTables")
        public String markdownTables;

        /**
         * <p>The maximum number of tokens in a single chunk for the matched content.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("MaxTokens")
        public Integer maxTokens;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters setMarkdownTables(String markdownTables) {
            this.markdownTables = markdownTables;
            return this;
        }
        public String getMarkdownTables() {
            return this.markdownTables;
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy extends TeaModel {
        /**
         * <p>The chunking strategy parameters used for the override rule.</p>
         */
        @NameInMap("Parameters")
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters parameters;

        /**
         * <p>The type of the chunking strategy used after a rule is matched.</p>
         * 
         * <strong>example:</strong>
         * <p>hierarchical</p>
         */
        @NameInMap("Type")
        public String type;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy setParameters(DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategyParameters getParameters() {
            return this.parameters;
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules extends TeaModel {
        /**
         * <p>The match conditions for the override rule.</p>
         */
        @NameInMap("Match")
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch match;

        /**
         * <p>The chunking strategy used when a match is successful.</p>
         */
        @NameInMap("Strategy")
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy strategy;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules setMatch(DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch match) {
            this.match = match;
            return this;
        }
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesMatch getMatch() {
            return this.match;
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules setStrategy(DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRulesStrategy getStrategy() {
            return this.strategy;
        }

    }

    public static class DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig extends TeaModel {
        /**
         * <p>The default chunking strategy. This strategy is used when no rules are matched.</p>
         */
        @NameInMap("DefaultStrategy")
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy defaultStrategy;

        /**
         * <p>The list of override rules matched in sequence.</p>
         */
        @NameInMap("Rules")
        public java.util.List<DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules> rules;

        public static DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig build(java.util.Map<String, ?> map) throws Exception {
            DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig self = new DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig();
            return TeaModel.build(map, self);
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig setDefaultStrategy(DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy defaultStrategy) {
            this.defaultStrategy = defaultStrategy;
            return this;
        }
        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigDefaultStrategy getDefaultStrategy() {
            return this.defaultStrategy;
        }

        public DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfig setRules(java.util.List<DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules> rules) {
            this.rules = rules;
            return this;
        }
        public java.util.List<DescribeKnowledgeBaseAttributeResponseBodyShardingStrategyConfigRules> getRules() {
            return this.rules;
        }

    }

}
