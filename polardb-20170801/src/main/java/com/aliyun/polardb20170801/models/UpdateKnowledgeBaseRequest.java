// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The JSON string array of PAS administrator account external IDs. The entire list is replaced when this parameter is provided, and the original list is retained when this parameter is omitted. An empty array [] clears explicit administrators without changing the owner of the personal knowledge base. Requires PolarRAG 1.0.13 or later.</p>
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
     * <p>test desc</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to inherit the space chunking strategy. Set this parameter to true to resume inheriting the space chunking strategy. In this case, you cannot specify ShardingStrategyConfig at the same time. If you explicitly set this parameter to false, you must specify ShardingStrategyConfig at the same time. Requires PolarRAG 1.0.16 or later.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("InheritSpaceStrategy")
    public Boolean inheritSpaceStrategy;

    /**
     * <p>The ID of the knowledge base to update. You can obtain the ID from the response of the CreateKnowledgeBase operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pkb-xxxxx</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The name of the knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>testName</p>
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
     * <p>The search mode. Valid values:</p>
     * <ul>
     * <li>balanced: Balanced mode. This is the default value.</li>
     * <li>precise: Precise mode.</li>
     * <li>semantic: Semantic mode.</li>
     * <li>knn: KNN mode.</li>
     * <li>rrf: RRF fusion.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>balanced</p>
     */
    @NameInMap("SearchMode")
    public String searchMode;

    /**
     * <p>The default chunking strategy configuration for the knowledge base. If this parameter and InheritSpaceStrategy are omitted, the existing chunking strategy is retained. Simple strategies and composite strategies that match by content type are supported. Requires PolarRAG 1.0.16 or later.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;DefaultStrategy&quot;:{&quot;Type&quot;:&quot;hybrid&quot;}}</p>
     */
    @NameInMap("ShardingStrategyConfig")
    public UpdateKnowledgeBaseRequestShardingStrategyConfig shardingStrategyConfig;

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

    public static UpdateKnowledgeBaseRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeBaseRequest self = new UpdateKnowledgeBaseRequest();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeBaseRequest setAdministrators(String administrators) {
        this.administrators = administrators;
        return this;
    }
    public String getAdministrators() {
        return this.administrators;
    }

    public UpdateKnowledgeBaseRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateKnowledgeBaseRequest setInheritSpaceStrategy(Boolean inheritSpaceStrategy) {
        this.inheritSpaceStrategy = inheritSpaceStrategy;
        return this;
    }
    public Boolean getInheritSpaceStrategy() {
        return this.inheritSpaceStrategy;
    }

    public UpdateKnowledgeBaseRequest setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public UpdateKnowledgeBaseRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateKnowledgeBaseRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public UpdateKnowledgeBaseRequest setSearchMode(String searchMode) {
        this.searchMode = searchMode;
        return this;
    }
    public String getSearchMode() {
        return this.searchMode;
    }

    public UpdateKnowledgeBaseRequest setShardingStrategyConfig(UpdateKnowledgeBaseRequestShardingStrategyConfig shardingStrategyConfig) {
        this.shardingStrategyConfig = shardingStrategyConfig;
        return this;
    }
    public UpdateKnowledgeBaseRequestShardingStrategyConfig getShardingStrategyConfig() {
        return this.shardingStrategyConfig;
    }

    public UpdateKnowledgeBaseRequest setSourceDeleteSyncEnabled(Boolean sourceDeleteSyncEnabled) {
        this.sourceDeleteSyncEnabled = sourceDeleteSyncEnabled;
        return this;
    }
    public Boolean getSourceDeleteSyncEnabled() {
        return this.sourceDeleteSyncEnabled;
    }

    public UpdateKnowledgeBaseRequest setStagingEnabled(Boolean stagingEnabled) {
        this.stagingEnabled = stagingEnabled;
        return this;
    }
    public Boolean getStagingEnabled() {
        return this.stagingEnabled;
    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters extends TeaModel {
        /**
         * <p>The maximum number of tokens per chunk. The value must be a positive integer.</p>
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

        public static UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters self = new UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters setMergePeers(Boolean mergePeers) {
            this.mergePeers = mergePeers;
            return this;
        }
        public Boolean getMergePeers() {
            return this.mergePeers;
        }

    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy extends TeaModel {
        /**
         * <p>The default chunking strategy parameters. You can specify MaxTokens and MergePeers only when Type is set to hybrid.</p>
         */
        @NameInMap("Parameters")
        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters parameters;

        /**
         * <p>Required when DefaultStrategy is provided. Valid values: hybrid and hierarchical.</p>
         * 
         * <strong>example:</strong>
         * <p>hybrid</p>
         */
        @NameInMap("Type")
        public String type;

        public static UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy self = new UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy setParameters(UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategyParameters getParameters() {
            return this.parameters;
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch extends TeaModel {
        /**
         * <p>Required when Match is provided. Currently, only table is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>table</p>
         */
        @NameInMap("ContentType")
        public String contentType;

        public static UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch self = new UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters extends TeaModel {
        /**
         * <p>The Markdown table processing mode. Valid values: auto, on, and off.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("MarkdownTables")
        public String markdownTables;

        /**
         * <p>The maximum number of tokens per chunk for matched content. The value must be a positive integer.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("MaxTokens")
        public Integer maxTokens;

        public static UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters self = new UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters setMarkdownTables(String markdownTables) {
            this.markdownTables = markdownTables;
            return this;
        }
        public String getMarkdownTables() {
            return this.markdownTables;
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy extends TeaModel {
        /**
         * <p>The chunking strategy parameters for the override rule. You can specify MaxTokens only when Type is set to hybrid. Valid values for MarkdownTables: auto, on, and off.</p>
         */
        @NameInMap("Parameters")
        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters parameters;

        /**
         * <p>Required when Strategy is provided. Valid values: hybrid and hierarchical.</p>
         * 
         * <strong>example:</strong>
         * <p>hierarchical</p>
         */
        @NameInMap("Type")
        public String type;

        public static UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy self = new UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy setParameters(UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters parameters) {
            this.parameters = parameters;
            return this;
        }
        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategyParameters getParameters() {
            return this.parameters;
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfigRules extends TeaModel {
        /**
         * <p>Required when a rule is provided. Matches table content based on exact match of the content type.</p>
         */
        @NameInMap("Match")
        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch match;

        /**
         * <p>Required when a rule is provided. This strategy is used after a successful match.</p>
         */
        @NameInMap("Strategy")
        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy strategy;

        public static UpdateKnowledgeBaseRequestShardingStrategyConfigRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfigRules self = new UpdateKnowledgeBaseRequestShardingStrategyConfigRules();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRules setMatch(UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch match) {
            this.match = match;
            return this;
        }
        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesMatch getMatch() {
            return this.match;
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfigRules setStrategy(UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public UpdateKnowledgeBaseRequestShardingStrategyConfigRulesStrategy getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateKnowledgeBaseRequestShardingStrategyConfig extends TeaModel {
        /**
         * <p>Required when ShardingStrategyConfig is provided. This strategy is used when no rules are matched.</p>
         */
        @NameInMap("DefaultStrategy")
        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy defaultStrategy;

        /**
         * <p>The optional list of override rules. Currently, a maximum of one rule is supported. Each rule must specify both Match and Strategy.</p>
         */
        @NameInMap("Rules")
        public java.util.List<UpdateKnowledgeBaseRequestShardingStrategyConfigRules> rules;

        public static UpdateKnowledgeBaseRequestShardingStrategyConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestShardingStrategyConfig self = new UpdateKnowledgeBaseRequestShardingStrategyConfig();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfig setDefaultStrategy(UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy defaultStrategy) {
            this.defaultStrategy = defaultStrategy;
            return this;
        }
        public UpdateKnowledgeBaseRequestShardingStrategyConfigDefaultStrategy getDefaultStrategy() {
            return this.defaultStrategy;
        }

        public UpdateKnowledgeBaseRequestShardingStrategyConfig setRules(java.util.List<UpdateKnowledgeBaseRequestShardingStrategyConfigRules> rules) {
            this.rules = rules;
            return this;
        }
        public java.util.List<UpdateKnowledgeBaseRequestShardingStrategyConfigRules> getRules() {
            return this.rules;
        }

    }

}
