// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateDocumentCollectionRequest extends TeaModel {
    /**
     * <p>The vector index algorithm.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>hnswflat: HNSW index without quantization compression (default).</li>
     * <li>novam: Graph index without quantization compression, suitable for high-performance scenarios such as real-time recommendation.</li>
     * <li>novad: Partitioned index with RaBitQ quantization, suitable for large-scale, low-cost retrieval scenarios.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hnswflat</p>
     */
    @NameInMap("Algorithm")
    public String algorithm;

    /**
     * <p>The name of the document library to be created.</p>
     * <blockquote>
     * <p>The name must comply with PostgreSQL object naming limits.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>document</p>
     */
    @NameInMap("Collection")
    public String collection;

    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specific region, including the instance IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The vector dimensions. The default value is the dimension supported by the vectorization algorithm.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("Dimension")
    public Integer dimension;

    /**
     * <p>The vectorization algorithm. Default value: text-embedding-v3.</p>
     * <blockquote>
     * <p>Supported algorithms:</p>
     * <ul>
     * <li>text-embedding-v3 (recommended, default): 1024, 768, or 512 dimensions.</li>
     * <li>multimodal-embedding-v1 (recommended): 1024 dimensions, multimodal embedding algorithm.</li>
     * <li>text-embedding-v1: 1536 dimensions.</li>
     * <li>text-embedding-v2: 1536 dimensions.</li>
     * <li>text2vec (not recommended): 1024 dimensions.</li>
     * <li>m3e-base (not recommended): 768 dimensions.</li>
     * <li>m3e-small (not recommended): 512 dimensions.</li>
     * <li>clip-vit-b-32 (not recommended): CLIP ViT-B/32 model, 512 dimensions, image vectorization algorithm.</li>
     * <li>clip-vit-b-16 (not recommended): CLIP ViT-B/16 model, 512 dimensions, image vectorization algorithm.</li>
     * <li>clip-vit-l-14 (not recommended): CLIP ViT-L/14 model, 768 dimensions, image vectorization algorithm.</li>
     * <li>clip-vit-l-14-336px (not recommended): CLIP ViT-L/14@336px model, 768 dimensions, image vectorization algorithm.</li>
     * <li>clip-rn50 (not recommended): CLIP RN50 model, 1024 dimensions, image vectorization algorithm.</li>
     * <li>clip-rn101 (not recommended): CLIP RN101 model, 512 dimensions, image vectorization algorithm.</li>
     * <li>clip-rn50x4 (not recommended): CLIP RN50x4 model, 640 dimensions, image vectorization algorithm.</li>
     * <li>clip-rn50x16 (not recommended): CLIP RN50x16 model, 768 dimensions, image vectorization algorithm.</li>
     * <li>clip-rn50x64 (not recommended): CLIP RN50x64 model, 1024 dimensions, image vectorization algorithm.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>text-embedding-v1</p>
     */
    @NameInMap("EmbeddingModel")
    public String embeddingModel;

    /**
     * <p>Specifies whether to enable knowledge graph construction. Default value: false.</p>
     * <blockquote>
     * <p>Before you use this parameter, the instance must be upgraded to a version that supports the graph engine. (During the public preview, submit a ticket to upgrade the version.)</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableGraph")
    public Boolean enableGraph;

    /**
     * <p>The list of entity types.</p>
     * <blockquote>
     * <p>This parameter is required when knowledge graph construction is enabled.</p>
     * </blockquote>
     */
    @NameInMap("EntityTypes")
    public java.util.List<String> entityTypes;

    /**
     * <p>Specifies whether to use mmap to build the HNSW index. Default value: 0. If data deletion is not required and high data upload speed is required, we recommend that you set this parameter to 1.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>0: Uses segment-page storage to build the index by default. This mode can use shared_buffer in PostgreSQL for caching and supports operations such as deletion and updates.</li>
     * <li>1: Uses mmap to build the index. This mode does not support operations such as deletion and updates.</li>
     * </ul>
     * <blockquote>
     * <p>Notice: The ExternalStorage parameter is supported only in V6.0. It is not supported in V7.0.</notice></p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("ExternalStorage")
    public Integer externalStorage;

    /**
     * <p>The fields used for full-text retrieval. Separate multiple fields with commas (,). The fields must be keys defined in Metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>title,page</p>
     */
    @NameInMap("FullTextRetrievalFields")
    public String fullTextRetrievalFields;

    /**
     * <p>The size of the candidate set when the HNSW algorithm builds the index. The value must be greater than or equal to 2*HNSW_M.</p>
     * <blockquote>
     * <p>Valid values:</p>
     * <ul>
     * <li>AnalyticDB for PostgreSQL V6.0 instances: 40 to 4000.</li>
     * <li>AnalyticDB for PostgreSQL V7.0 instances: 4 to 1000. Default value: 64.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("HnswEfConstruction")
    public String hnswEfConstruction;

    /**
     * <p>The maximum number of neighbors in the HNSW algorithm. The operation automatically sets this value based on the vector dimensions. Manual configuration is generally not required.</p>
     * <blockquote>
     * <p>Valid values:</p>
     * <ul>
     * <li>AnalyticDB for PostgreSQL V6.0 instances: 1 to 1000.</li>
     * <li>AnalyticDB for PostgreSQL V7.0 instances: 2 to 100. Default value: 16.</li>
     * </ul>
     * </blockquote>
     * <blockquote>
     * <p>Recommended settings based on vector dimensions:</p>
     * <ul>
     * <li>Less than or equal to 384: 16.</li>
     * <li>Greater than 384 and less than or equal to 768: 32.</li>
     * <li>Greater than 768 and less than or equal to 1024: 64.</li>
     * <li>Greater than 1024: 128.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>64</p>
     */
    @NameInMap("HnswM")
    public Integer hnswM;

    /**
     * <p>The name of the LLM model. Valid values:</p>
     * <ul>
     * <li>knowledge-extract-standard: Default value.</li>
     * <li>knowledge-extract-mini<blockquote>
     * <p>This parameter takes effect only when knowledge graph construction is enabled.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>knowledge-extract-standard</p>
     */
    @NameInMap("LLMModel")
    public String LLMModel;

    /**
     * <p>The language used to construct the knowledge graph. Valid values:</p>
     * <ul>
     * <li>Simplified Chinese: Simplified Chinese. Default value.</li>
     * <li>English: English.<blockquote>
     * <p>This parameter takes effect only when knowledge graph construction is enabled.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Simplified Chinese</p>
     */
    @NameInMap("Language")
    public String language;

    /**
     * <p>The name of the administrator account that has the rds_superuser permission.</p>
     * <blockquote>
     * <p>You can create an account in the console by navigating to Account Management, or call the <a href="https://help.aliyun.com/document_detail/2361789.html">CreateAccount</a> operation.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testaccount</p>
     */
    @NameInMap("ManagerAccount")
    public String managerAccount;

    /**
     * <p>The password of the administrator account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testpassword</p>
     */
    @NameInMap("ManagerAccountPassword")
    public String managerAccountPassword;

    /**
     * <p>The metadata of the vector data, which is a JSON string in MAP format. The key represents the field name, and the value represents the data type.</p>
     * <blockquote>
     * <p>Supported data types:</p>
     * <ul>
     * <li>For the list of data types, see <a href="https://help.aliyun.com/document_detail/424383.html">Data types</a>.</li>
     * <li>The money type is not supported.</li>
     * </ul>
     * </blockquote>
     * <blockquote>
     * <p>Warning: The id, vector, doc_name, content, loader_metadata, source, and to_tsvector fields are reserved and cannot be used.</warning></p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;text&quot;,&quot;page&quot;:&quot;int&quot;}</p>
     */
    @NameInMap("Metadata")
    public String metadata;

    /**
     * <p>The scalar index fields. Separate multiple fields with commas (,). The fields must be keys defined in Metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>title</p>
     */
    @NameInMap("MetadataIndices")
    public String metadataIndices;

    /**
     * <p>The method used to build the vector index.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li><strong>l2</strong>: Euclidean distance.</li>
     * <li><strong>ip</strong>: Dot product (inner product) distance.</li>
     * <li><strong>cosine</strong> (default): Cosine similarity.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cosine</p>
     */
    @NameInMap("Metrics")
    public String metrics;

    /**
     * <p>The namespace. Default value: public.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401495.html">CreateNamespace</a> operation to create a namespace, or call the <a href="https://help.aliyun.com/document_detail/2401502.html">ListNamespaces</a> operation to view the namespace list.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>mynamespace</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The tokenizer used for full-text retrieval. Default value: zh_cn.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Parser")
    public String parser;

    /**
     * <p>Specifies whether to enable the Product Quantization (PQ) algorithm to accelerate the index. We recommend that you enable this feature when the data volume exceeds 500,000. Valid values:</p>
     * <ul>
     * <li>0: Disabled.</li>
     * <li>1: Enabled (default).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PqEnable")
    public Integer pqEnable;

    /**
     * <p>The region ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The list of relationship edge types.</p>
     * <blockquote>
     * <p>This parameter is required when knowledge graph construction is enabled.</p>
     * </blockquote>
     */
    @NameInMap("RelationshipTypes")
    public java.util.List<String> relationshipTypes;

    /**
     * <p>The metadata fields used to construct sparse vectors. Separate multiple fields with commas (,). The fields must be keys defined in Metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>title,abstract</p>
     */
    @NameInMap("SparseRetrievalFields")
    public String sparseRetrievalFields;

    /**
     * <p>The sparse vector index configuration. If this parameter is passed, a sparse vector index is created.</p>
     */
    @NameInMap("SparseVectorIndexConfig")
    public CreateDocumentCollectionRequestSparseVectorIndexConfig sparseVectorIndexConfig;

    /**
     * <p>Specifies whether to support sparse vectors. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("SupportSparse")
    public Boolean supportSparse;

    /**
     * <p>The dense vector index configuration.</p>
     */
    @NameInMap("VectorIndexConfig")
    public CreateDocumentCollectionRequestVectorIndexConfig vectorIndexConfig;

    public static CreateDocumentCollectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDocumentCollectionRequest self = new CreateDocumentCollectionRequest();
        return TeaModel.build(map, self);
    }

    public CreateDocumentCollectionRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }
    public String getAlgorithm() {
        return this.algorithm;
    }

    public CreateDocumentCollectionRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }
    public String getCollection() {
        return this.collection;
    }

    public CreateDocumentCollectionRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateDocumentCollectionRequest setDimension(Integer dimension) {
        this.dimension = dimension;
        return this;
    }
    public Integer getDimension() {
        return this.dimension;
    }

    public CreateDocumentCollectionRequest setEmbeddingModel(String embeddingModel) {
        this.embeddingModel = embeddingModel;
        return this;
    }
    public String getEmbeddingModel() {
        return this.embeddingModel;
    }

    public CreateDocumentCollectionRequest setEnableGraph(Boolean enableGraph) {
        this.enableGraph = enableGraph;
        return this;
    }
    public Boolean getEnableGraph() {
        return this.enableGraph;
    }

    public CreateDocumentCollectionRequest setEntityTypes(java.util.List<String> entityTypes) {
        this.entityTypes = entityTypes;
        return this;
    }
    public java.util.List<String> getEntityTypes() {
        return this.entityTypes;
    }

    public CreateDocumentCollectionRequest setExternalStorage(Integer externalStorage) {
        this.externalStorage = externalStorage;
        return this;
    }
    public Integer getExternalStorage() {
        return this.externalStorage;
    }

    public CreateDocumentCollectionRequest setFullTextRetrievalFields(String fullTextRetrievalFields) {
        this.fullTextRetrievalFields = fullTextRetrievalFields;
        return this;
    }
    public String getFullTextRetrievalFields() {
        return this.fullTextRetrievalFields;
    }

    public CreateDocumentCollectionRequest setHnswEfConstruction(String hnswEfConstruction) {
        this.hnswEfConstruction = hnswEfConstruction;
        return this;
    }
    public String getHnswEfConstruction() {
        return this.hnswEfConstruction;
    }

    public CreateDocumentCollectionRequest setHnswM(Integer hnswM) {
        this.hnswM = hnswM;
        return this;
    }
    public Integer getHnswM() {
        return this.hnswM;
    }

    public CreateDocumentCollectionRequest setLLMModel(String LLMModel) {
        this.LLMModel = LLMModel;
        return this;
    }
    public String getLLMModel() {
        return this.LLMModel;
    }

    public CreateDocumentCollectionRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public CreateDocumentCollectionRequest setManagerAccount(String managerAccount) {
        this.managerAccount = managerAccount;
        return this;
    }
    public String getManagerAccount() {
        return this.managerAccount;
    }

    public CreateDocumentCollectionRequest setManagerAccountPassword(String managerAccountPassword) {
        this.managerAccountPassword = managerAccountPassword;
        return this;
    }
    public String getManagerAccountPassword() {
        return this.managerAccountPassword;
    }

    public CreateDocumentCollectionRequest setMetadata(String metadata) {
        this.metadata = metadata;
        return this;
    }
    public String getMetadata() {
        return this.metadata;
    }

    public CreateDocumentCollectionRequest setMetadataIndices(String metadataIndices) {
        this.metadataIndices = metadataIndices;
        return this;
    }
    public String getMetadataIndices() {
        return this.metadataIndices;
    }

    public CreateDocumentCollectionRequest setMetrics(String metrics) {
        this.metrics = metrics;
        return this;
    }
    public String getMetrics() {
        return this.metrics;
    }

    public CreateDocumentCollectionRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CreateDocumentCollectionRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateDocumentCollectionRequest setParser(String parser) {
        this.parser = parser;
        return this;
    }
    public String getParser() {
        return this.parser;
    }

    public CreateDocumentCollectionRequest setPqEnable(Integer pqEnable) {
        this.pqEnable = pqEnable;
        return this;
    }
    public Integer getPqEnable() {
        return this.pqEnable;
    }

    public CreateDocumentCollectionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateDocumentCollectionRequest setRelationshipTypes(java.util.List<String> relationshipTypes) {
        this.relationshipTypes = relationshipTypes;
        return this;
    }
    public java.util.List<String> getRelationshipTypes() {
        return this.relationshipTypes;
    }

    public CreateDocumentCollectionRequest setSparseRetrievalFields(String sparseRetrievalFields) {
        this.sparseRetrievalFields = sparseRetrievalFields;
        return this;
    }
    public String getSparseRetrievalFields() {
        return this.sparseRetrievalFields;
    }

    public CreateDocumentCollectionRequest setSparseVectorIndexConfig(CreateDocumentCollectionRequestSparseVectorIndexConfig sparseVectorIndexConfig) {
        this.sparseVectorIndexConfig = sparseVectorIndexConfig;
        return this;
    }
    public CreateDocumentCollectionRequestSparseVectorIndexConfig getSparseVectorIndexConfig() {
        return this.sparseVectorIndexConfig;
    }

    public CreateDocumentCollectionRequest setSupportSparse(Boolean supportSparse) {
        this.supportSparse = supportSparse;
        return this;
    }
    public Boolean getSupportSparse() {
        return this.supportSparse;
    }

    public CreateDocumentCollectionRequest setVectorIndexConfig(CreateDocumentCollectionRequestVectorIndexConfig vectorIndexConfig) {
        this.vectorIndexConfig = vectorIndexConfig;
        return this;
    }
    public CreateDocumentCollectionRequestVectorIndexConfig getVectorIndexConfig() {
        return this.vectorIndexConfig;
    }

    public static class CreateDocumentCollectionRequestSparseVectorIndexConfig extends TeaModel {
        /**
         * <p>The vector index algorithm.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>hnswflat: HNSW index without quantization compression (default).</li>
         * <li>novam: Graph index without quantization compression, suitable for high-performance scenarios such as real-time recommendation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hnswflat</p>
         */
        @NameInMap("Algorithm")
        public String algorithm;

        /**
         * <p>The size of the candidate set when the HNSW algorithm builds the index. Valid values: 4 to 1000. Default value: 64.</p>
         * <blockquote>
         * <p>This value is required only for AnalyticDB for PostgreSQL V7.0 instances, and the value must be greater than or equal to 2*HNSW_M.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("HnswEfConstruction")
        public Integer hnswEfConstruction;

        /**
         * <p>The maximum number of neighbors in the HNSW algorithm. The operation automatically sets this value based on the vector dimensions. Manual configuration is generally not required.</p>
         * <blockquote>
         * <p>Valid values:</p>
         * <ul>
         * <li>AnalyticDB for PostgreSQL V6.0 instances: 1 to 1000.</li>
         * <li>AnalyticDB for PostgreSQL V7.0 instances: 2 to 100. Default value: 16.</li>
         * </ul>
         * </blockquote>
         * <blockquote>
         * <p>Recommended settings based on vector dimensions:</p>
         * <ul>
         * <li>Less than or equal to 384: 16.</li>
         * <li>Greater than 384 and less than or equal to 768: 32.</li>
         * <li>Greater than 768 and less than or equal to 1024: 64.</li>
         * <li>Greater than 1024: 128.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>64</p>
         */
        @NameInMap("HnswM")
        public Integer hnswM;

        public static CreateDocumentCollectionRequestSparseVectorIndexConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateDocumentCollectionRequestSparseVectorIndexConfig self = new CreateDocumentCollectionRequestSparseVectorIndexConfig();
            return TeaModel.build(map, self);
        }

        public CreateDocumentCollectionRequestSparseVectorIndexConfig setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public CreateDocumentCollectionRequestSparseVectorIndexConfig setHnswEfConstruction(Integer hnswEfConstruction) {
            this.hnswEfConstruction = hnswEfConstruction;
            return this;
        }
        public Integer getHnswEfConstruction() {
            return this.hnswEfConstruction;
        }

        public CreateDocumentCollectionRequestSparseVectorIndexConfig setHnswM(Integer hnswM) {
            this.hnswM = hnswM;
            return this;
        }
        public Integer getHnswM() {
            return this.hnswM;
        }

    }

    public static class CreateDocumentCollectionRequestVectorIndexConfig extends TeaModel {
        /**
         * <p>The number of Novad lists (partitions). Valid values: [2, 1073741824]. Default value: 256.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("Nlist")
        public Integer nlist;

        /**
         * <p>The number of RaBitQ compression bits. Valid values: [1, 8]. Default value: 3.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RabitqBits")
        public Integer rabitqBits;

        public static CreateDocumentCollectionRequestVectorIndexConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateDocumentCollectionRequestVectorIndexConfig self = new CreateDocumentCollectionRequestVectorIndexConfig();
            return TeaModel.build(map, self);
        }

        public CreateDocumentCollectionRequestVectorIndexConfig setNlist(Integer nlist) {
            this.nlist = nlist;
            return this;
        }
        public Integer getNlist() {
            return this.nlist;
        }

        public CreateDocumentCollectionRequestVectorIndexConfig setRabitqBits(Integer rabitqBits) {
            this.rabitqBits = rabitqBits;
            return this;
        }
        public Integer getRabitqBits() {
            return this.rabitqBits;
        }

    }

}
