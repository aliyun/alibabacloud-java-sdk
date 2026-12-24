// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The JSON string array of the external_id of PAS administrator accounts. A public knowledge base supports up to 100 administrators, and a personal knowledge base supports up to 1 administrator who becomes the owner. This parameter is required when staging is enabled. Requires PolarRAG 1.0.15 or later.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;alice&quot;]</p>
     */
    @NameInMap("Administrators")
    public String administrators;

    /**
     * <p>The description of the knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>testkbDesc</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The vector dimensions of the dedicated knowledge base. The value must be a dimension supported by the selected embedding model.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("EmbeddingDimension")
    public Integer embeddingDimension;

    /**
     * <p>The embedding model used by the dedicated knowledge base. If this parameter is omitted, the configuration of the knowledge space is inherited.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3.7-text-embedding</p>
     */
    @NameInMap("EmbeddingModel")
    public String embeddingModel;

    /**
     * <p>The index mode. Valid values: shared and dedicated. The shared value indicates a shared index, and the dedicated value indicates a dedicated index. Default value: shared. A dedicated index requires PolarRAG 1.0.16 or later.</p>
     * 
     * <strong>example:</strong>
     * <p>dedicated</p>
     */
    @NameInMap("IndexMode")
    public String indexMode;

    /**
     * <p>The type of the knowledge base. Valid values: PERSONAL and PUBLIC.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("KnowledgeBaseType")
    public String knowledgeBaseType;

    /**
     * <p>The unique identifier of the knowledge space.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pks-xxxxxx</p>
     */
    @NameInMap("KnowledgeSpaceId")
    public String knowledgeSpaceId;

    /**
     * <p>The name of the knowledge base.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testkb</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The rerank model used by the dedicated knowledge base. If this parameter is omitted, the configuration of the knowledge space is used.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen3-vl-rerank</p>
     */
    @NameInMap("RerankModel")
    public String rerankModel;

    /**
     * <p>The search mode. Valid values:</p>
     * <ul>
     * <li>balanced: Uses the balanced mode. This is the default value.</li>
     * <li>precise: Uses the precise mode.</li>
     * <li>semantic: Uses the semantic mode.</li>
     * <li>knn: Uses the KNN mode.</li>
     * <li>rrf: Uses the RRF fusion mode.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>balanced</p>
     */
    @NameInMap("SearchMode")
    public String searchMode;

    /**
     * <p>The default chunking strategy configuration of the knowledge base. If this parameter is omitted, the strategy of the knowledge space is inherited. Simple strategies and composite strategies matched by content type are supported. Requires PolarRAG 1.0.16 or later.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DefaultStrategy&quot;:{&quot;Type&quot;:&quot;hybrid&quot;}}</p>
     */
    @NameInMap("ShardingStrategyConfig")
    public CreateKnowledgeBaseRequestShardingStrategyConfig shardingStrategyConfig;

    /**
     * <p>Specifies whether to enable source deletion synchronization.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SourceDeleteSyncEnabled")
    public Boolean sourceDeleteSyncEnabled;

    /**
     * <p>Specifies whether to enable staging review. After this feature is enabled, newly uploaded and synchronized documents can be retrieved only after they are reviewed and published. An administrator is required. Requires PolarRAG 1.0.15 or later.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("StagingEnabled")
    public Boolean stagingEnabled;

    public static CreateKnowledgeBaseRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseRequest self = new CreateKnowledgeBaseRequest();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseRequest setAdministrators(String administrators) {
        this.administrators = administrators;
        return this;
    }
    public String getAdministrators() {
        return this.administrators;
    }

    public CreateKnowledgeBaseRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateKnowledgeBaseRequest setEmbeddingDimension(Integer embeddingDimension) {
        this.embeddingDimension = embeddingDimension;
        return this;
    }
    public Integer getEmbeddingDimension() {
        return this.embeddingDimension;
    }

    public CreateKnowledgeBaseRequest setEmbeddingModel(String embeddingModel) {
        this.embeddingModel = embeddingModel;
        return this;
    }
    public String getEmbeddingModel() {
        return this.embeddingModel;
    }

    public CreateKnowledgeBaseRequest setIndexMode(String indexMode) {
        this.indexMode = indexMode;
        return this;
    }
    public String getIndexMode() {
        return this.indexMode;
    }

    public CreateKnowledgeBaseRequest setKnowledgeBaseType(String knowledgeBaseType) {
        this.knowledgeBaseType = knowledgeBaseType;
        return this;
    }
    public String getKnowledgeBaseType() {
        return this.knowledgeBaseType;
    }

    public CreateKnowledgeBaseRequest setKnowledgeSpaceId(String knowledgeSpaceId) {
        this.knowledgeSpaceId = knowledgeSpaceId;
        return this;
    }
    public String getKnowledgeSpaceId() {
        return this.knowledgeSpaceId;
    }

    public CreateKnowledgeBaseRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateKnowledgeBaseRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateKnowledgeBaseRequest setRerankModel(String rerankModel) {
        this.rerankModel = rerankModel;
        return this;
    }
    public String getRerankModel() {
        return this.rerankModel;
    }

    public CreateKnowledgeBaseRequest setSearchMode(String searchMode) {
        this.searchMode = searchMode;
        return this;
    }
    public String getSearchMode() {
        return this.searchMode;
    }

    public CreateKnowledgeBaseRequest setShardingStrategyConfig(CreateKnowledgeBaseRequestShardingStrategyConfig shardingStrategyConfig) {
        this.shardingStrategyConfig = shardingStrategyConfig;
        return this;
    }
    public CreateKnowledgeBaseRequestShardingStrategyConfig getShardingStrategyConfig() {
        return this.shardingStrategyConfig;
    }

    public CreateKnowledgeBaseRequest setSourceDeleteSyncEnabled(Boolean sourceDeleteSyncEnabled) {
        this.sourceDeleteSyncEnabled = sourceDeleteSyncEnabled;
        return this;
    }
    public Boolean getSourceDeleteSyncEnabled() {
        return this.sourceDeleteSyncEnabled;
    }

    public CreateKnowledgeBaseRequest setStagingEnabled(Boolean stagingEnabled) {
        this.stagingEnabled = stagingEnabled;
        return this;
    }
    public Boolean getStagingEnabled() {
        return this.stagingEnabled;
    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters extends TeaModel {
        /**
         * <p>The maximum number of tokens in a single chunk. The value must be a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("MaxTokens")
        public Integer maxTokens;

        /**
         * <p>Specifies whether to merge adjacent small chunks under the same heading.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("MergePeers")
        public Boolean mergePeers;

        public static CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters self = new CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters setMergePeers(Boolean mergePeers) {
            this.mergePeers = mergePeers;
            return this;
        }
        public Boolean getMergePeers() {
            return this.mergePeers;
        }

    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy extends TeaModel {
        /**
         * <p>The parameters of the default chunking strategy. MaxTokens and MergePeers can be specified only when Type is set to hybrid.</p>
         */
        @NameInMap("Parameters")
        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters parameters;

        /**
         * <p>This parameter is required when DefaultStrategy is passed. Valid values: hybrid and hierarchical.</p>
         * 
         * <strong>example:</strong>
         * <p>hybrid</p>
         */
        @NameInMap("Type")
        public String type;

        public static CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy self = new CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy setParameters(CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters getParameters() {
            return this.parameters;
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch extends TeaModel {
        /**
         * <p>This parameter is required when Match is passed. Currently, only table is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>table</p>
         */
        @NameInMap("ContentType")
        public String contentType;

        public static CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch self = new CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters extends TeaModel {
        /**
         * <p>The Markdown table processing mode. Valid values: auto, on, and off.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("MarkdownTables")
        public String markdownTables;

        /**
         * <p>The maximum number of tokens in a single chunk of the matched content. The value must be a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("MaxTokens")
        public Integer maxTokens;

        public static CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters self = new CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters setMarkdownTables(String markdownTables) {
            this.markdownTables = markdownTables;
            return this;
        }
        public String getMarkdownTables() {
            return this.markdownTables;
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy extends TeaModel {
        /**
         * <p>The chunking strategy parameters of the override rule. MaxTokens can be specified only when Type is set to hybrid. MarkdownTables supports auto, on, or off.</p>
         */
        @NameInMap("Parameters")
        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters parameters;

        /**
         * <p>This parameter is required when Strategy is passed. Valid values: hybrid and hierarchical.</p>
         * 
         * <strong>example:</strong>
         * <p>hierarchical</p>
         */
        @NameInMap("Type")
        public String type;

        public static CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy self = new CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy setParameters(CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters getParameters() {
            return this.parameters;
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfigRules extends TeaModel {
        /**
         * <p>This parameter is required when a rule is passed. Matches table content by content type equivalence.</p>
         */
        @NameInMap("Match")
        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch match;

        /**
         * <p>This parameter is required when a rule is passed. This strategy is used after a successful match.</p>
         */
        @NameInMap("Strategy")
        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy strategy;

        public static CreateKnowledgeBaseRequestShardingStrategyConfigRules build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfigRules self = new CreateKnowledgeBaseRequestShardingStrategyConfigRules();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRules setMatch(CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch match) {
            this.match = match;
            return this;
        }
        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesMatch getMatch() {
            return this.match;
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfigRules setStrategy(CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public CreateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy getStrategy() {
            return this.strategy;
        }

    }

    public static class CreateKnowledgeBaseRequestShardingStrategyConfig extends TeaModel {
        /**
         * <p>This parameter is required when ShardingStrategyConfig is passed. This strategy is used when no rules are hit.</p>
         */
        @NameInMap("DefaultStrategy")
        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy defaultStrategy;

        /**
         * <p>The list of optional override rules. Currently, up to one rule is supported. Each rule must specify both Match and Strategy.</p>
         */
        @NameInMap("Rules")
        public java.util.List<CreateKnowledgeBaseRequestShardingStrategyConfigRules> rules;

        public static CreateKnowledgeBaseRequestShardingStrategyConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestShardingStrategyConfig self = new CreateKnowledgeBaseRequestShardingStrategyConfig();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfig setDefaultStrategy(CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy defaultStrategy) {
            this.defaultStrategy = defaultStrategy;
            return this;
        }
        public CreateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy getDefaultStrategy() {
            return this.defaultStrategy;
        }

        public CreateKnowledgeBaseRequestShardingStrategyConfig setRules(java.util.List<CreateKnowledgeBaseRequestShardingStrategyConfigRules> rules) {
            this.rules = rules;
            return this;
        }
        public java.util.List<CreateKnowledgeBaseRequestShardingStrategyConfigRules> getRules() {
            return this.rules;
        }

    }

}
