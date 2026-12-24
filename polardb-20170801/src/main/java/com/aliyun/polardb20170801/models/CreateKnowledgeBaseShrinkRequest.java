// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseShrinkRequest extends TeaModel {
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
    public String shardingStrategyConfigShrink;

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

    public static CreateKnowledgeBaseShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseShrinkRequest self = new CreateKnowledgeBaseShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseShrinkRequest setAdministrators(String administrators) {
        this.administrators = administrators;
        return this;
    }
    public String getAdministrators() {
        return this.administrators;
    }

    public CreateKnowledgeBaseShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateKnowledgeBaseShrinkRequest setEmbeddingDimension(Integer embeddingDimension) {
        this.embeddingDimension = embeddingDimension;
        return this;
    }
    public Integer getEmbeddingDimension() {
        return this.embeddingDimension;
    }

    public CreateKnowledgeBaseShrinkRequest setEmbeddingModel(String embeddingModel) {
        this.embeddingModel = embeddingModel;
        return this;
    }
    public String getEmbeddingModel() {
        return this.embeddingModel;
    }

    public CreateKnowledgeBaseShrinkRequest setIndexMode(String indexMode) {
        this.indexMode = indexMode;
        return this;
    }
    public String getIndexMode() {
        return this.indexMode;
    }

    public CreateKnowledgeBaseShrinkRequest setKnowledgeBaseType(String knowledgeBaseType) {
        this.knowledgeBaseType = knowledgeBaseType;
        return this;
    }
    public String getKnowledgeBaseType() {
        return this.knowledgeBaseType;
    }

    public CreateKnowledgeBaseShrinkRequest setKnowledgeSpaceId(String knowledgeSpaceId) {
        this.knowledgeSpaceId = knowledgeSpaceId;
        return this;
    }
    public String getKnowledgeSpaceId() {
        return this.knowledgeSpaceId;
    }

    public CreateKnowledgeBaseShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateKnowledgeBaseShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateKnowledgeBaseShrinkRequest setRerankModel(String rerankModel) {
        this.rerankModel = rerankModel;
        return this;
    }
    public String getRerankModel() {
        return this.rerankModel;
    }

    public CreateKnowledgeBaseShrinkRequest setSearchMode(String searchMode) {
        this.searchMode = searchMode;
        return this;
    }
    public String getSearchMode() {
        return this.searchMode;
    }

    public CreateKnowledgeBaseShrinkRequest setShardingStrategyConfigShrink(String shardingStrategyConfigShrink) {
        this.shardingStrategyConfigShrink = shardingStrategyConfigShrink;
        return this;
    }
    public String getShardingStrategyConfigShrink() {
        return this.shardingStrategyConfigShrink;
    }

    public CreateKnowledgeBaseShrinkRequest setSourceDeleteSyncEnabled(Boolean sourceDeleteSyncEnabled) {
        this.sourceDeleteSyncEnabled = sourceDeleteSyncEnabled;
        return this;
    }
    public Boolean getSourceDeleteSyncEnabled() {
        return this.sourceDeleteSyncEnabled;
    }

    public CreateKnowledgeBaseShrinkRequest setStagingEnabled(Boolean stagingEnabled) {
        this.stagingEnabled = stagingEnabled;
        return this;
    }
    public Boolean getStagingEnabled() {
        return this.stagingEnabled;
    }

}
