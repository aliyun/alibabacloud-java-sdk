// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateCollectionRequest extends TeaModel {
    /**
     * <p>The vector index algorithm.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>hnswflat: HNSW index without quantization compression (default).</li>
     * <li>novam: Graph index without quantization compression, suitable for high-performance scenarios such as real-time recommendation.</li>
     * <li>novad: Partitioned index with rabitq quantization, suitable for large-scale, low-cost retrieval scenarios.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hnswflat</p>
     */
    @NameInMap("Algorithm")
    public String algorithm;

    /**
     * <p>The name of the collection to be created.</p>
     * <blockquote>
     * <p>The name must comply with the PostgreSQL object naming conventions.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>document</p>
     */
    @NameInMap("Collection")
    public String collection;

    /**
     * <p>Instance ID of the instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query instance IDs of all AnalyticDB for PostgreSQL instances in the target region.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>gp-bp152460513z****</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The vector dimensions.</p>
     * <blockquote>
     * <p>If you specify this value, an index is built, and the length of Rows.Vector in the subsequent <a href="https://help.aliyun.com/document_detail/2401493.html">UpsertCollectionData</a> operation for uploading vector data must be consistent with this value. If you do not specify this value, you can call the <a href="https://help.aliyun.com/document_detail/2401499.html">CreateVectorIndex</a> operation later to build an index.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("Dimension")
    public Long dimension;

    /**
     * <p>Specifies whether to use mmap to build the HNSW index. Default value: 0. If the data does not need to be deleted and you have high requirements for the data upload speed, set this parameter to 1.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>0: Build the index by using segment-page storage. This is the default value. In this mode, shared_buffers in PostgreSQL can be used for caching, and operations such as deletion and update are supported.</li>
     * <li>1: Build the index by using mmap. This mode does not support operations such as deletion and update.</li>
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
     * <p>The fields used to retrieve data via full-text index. Separate multiple fields with commas (,). The fields must be keys defined in Metadata.</p>
     * 
     * <strong>example:</strong>
     * <p>title,content</p>
     */
    @NameInMap("FullTextRetrievalFields")
    public String fullTextRetrievalFields;

    /**
     * <p>The size of the candidate set when building the index by using the HNSW algorithm. The value must be greater than or equal to 2 × HNSW_M.</p>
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
     * <p>The maximum number of neighbors in the HNSW algorithm. The operation automatically sets this value based on the vector dimensions. Typically, you do not need to manually set this value.</p>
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
     * <p>The name of the administrator account that has the rds_superuser permission.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2361789.html">CreateAccount</a> operation to create an account.</p>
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
     * <li>The money data type is not supported.</li>
     * </ul>
     * </blockquote>
     * <blockquote>
     * <p>Warning: The id, vector, to_tsvector, and source fields are reserved fields and cannot be used.</warning></p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;text&quot;,&quot;content&quot;:&quot;text&quot;,&quot;response&quot;:&quot;int&quot;}</p>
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
     * <p>The distance metric used to build the vector index. Valid values:</p>
     * <ul>
     * <li>l2: Euclidean distance.</li>
     * <li>ip: Inner product.</li>
     * <li>cosine: Cosine similarity.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cosine</p>
     */
    @NameInMap("Metrics")
    public String metrics;

    /**
     * <p>The namespace.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401495.html">CreateNamespace</a> operation to create a namespace, and call the <a href="https://help.aliyun.com/document_detail/2401502.html">ListNamespaces</a> operation to view the namespace list.</p>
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
     * <p>The tokenizer used to retrieve data via full-text index. Default value: zh_cn.</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Parser")
    public String parser;

    /**
     * <p>Specifies whether to enable the Product Quantization (PQ) algorithm to accelerate the index. Enable this feature when the data volume exceeds 500,000. Valid values:</p>
     * <ul>
     * <li>0: Disable.</li>
     * <li>1: Enable (default).</li>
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
     * <p>The sparse vector index configuration. If this parameter is passed, a sparse vector index is created.</p>
     */
    @NameInMap("SparseVectorIndexConfig")
    public CreateCollectionRequestSparseVectorIndexConfig sparseVectorIndexConfig;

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
    public CreateCollectionRequestVectorIndexConfig vectorIndexConfig;

    /**
     * <p>The ID of the workspace that consists of multiple database instances. This parameter and the DBInstanceId parameter cannot be empty at the same time. If both parameters are specified, this parameter takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-ws-*****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateCollectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCollectionRequest self = new CreateCollectionRequest();
        return TeaModel.build(map, self);
    }

    public CreateCollectionRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }
    public String getAlgorithm() {
        return this.algorithm;
    }

    public CreateCollectionRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }
    public String getCollection() {
        return this.collection;
    }

    public CreateCollectionRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateCollectionRequest setDimension(Long dimension) {
        this.dimension = dimension;
        return this;
    }
    public Long getDimension() {
        return this.dimension;
    }

    public CreateCollectionRequest setExternalStorage(Integer externalStorage) {
        this.externalStorage = externalStorage;
        return this;
    }
    public Integer getExternalStorage() {
        return this.externalStorage;
    }

    public CreateCollectionRequest setFullTextRetrievalFields(String fullTextRetrievalFields) {
        this.fullTextRetrievalFields = fullTextRetrievalFields;
        return this;
    }
    public String getFullTextRetrievalFields() {
        return this.fullTextRetrievalFields;
    }

    public CreateCollectionRequest setHnswEfConstruction(String hnswEfConstruction) {
        this.hnswEfConstruction = hnswEfConstruction;
        return this;
    }
    public String getHnswEfConstruction() {
        return this.hnswEfConstruction;
    }

    public CreateCollectionRequest setHnswM(Integer hnswM) {
        this.hnswM = hnswM;
        return this;
    }
    public Integer getHnswM() {
        return this.hnswM;
    }

    public CreateCollectionRequest setManagerAccount(String managerAccount) {
        this.managerAccount = managerAccount;
        return this;
    }
    public String getManagerAccount() {
        return this.managerAccount;
    }

    public CreateCollectionRequest setManagerAccountPassword(String managerAccountPassword) {
        this.managerAccountPassword = managerAccountPassword;
        return this;
    }
    public String getManagerAccountPassword() {
        return this.managerAccountPassword;
    }

    public CreateCollectionRequest setMetadata(String metadata) {
        this.metadata = metadata;
        return this;
    }
    public String getMetadata() {
        return this.metadata;
    }

    public CreateCollectionRequest setMetadataIndices(String metadataIndices) {
        this.metadataIndices = metadataIndices;
        return this;
    }
    public String getMetadataIndices() {
        return this.metadataIndices;
    }

    public CreateCollectionRequest setMetrics(String metrics) {
        this.metrics = metrics;
        return this;
    }
    public String getMetrics() {
        return this.metrics;
    }

    public CreateCollectionRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CreateCollectionRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateCollectionRequest setParser(String parser) {
        this.parser = parser;
        return this;
    }
    public String getParser() {
        return this.parser;
    }

    public CreateCollectionRequest setPqEnable(Integer pqEnable) {
        this.pqEnable = pqEnable;
        return this;
    }
    public Integer getPqEnable() {
        return this.pqEnable;
    }

    public CreateCollectionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateCollectionRequest setSparseVectorIndexConfig(CreateCollectionRequestSparseVectorIndexConfig sparseVectorIndexConfig) {
        this.sparseVectorIndexConfig = sparseVectorIndexConfig;
        return this;
    }
    public CreateCollectionRequestSparseVectorIndexConfig getSparseVectorIndexConfig() {
        return this.sparseVectorIndexConfig;
    }

    public CreateCollectionRequest setSupportSparse(Boolean supportSparse) {
        this.supportSparse = supportSparse;
        return this;
    }
    public Boolean getSupportSparse() {
        return this.supportSparse;
    }

    public CreateCollectionRequest setVectorIndexConfig(CreateCollectionRequestVectorIndexConfig vectorIndexConfig) {
        this.vectorIndexConfig = vectorIndexConfig;
        return this;
    }
    public CreateCollectionRequestVectorIndexConfig getVectorIndexConfig() {
        return this.vectorIndexConfig;
    }

    public CreateCollectionRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class CreateCollectionRequestSparseVectorIndexConfig extends TeaModel {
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
         * <p>The size of the candidate set when building the index by using the HNSW algorithm. Valid values: 4 to 1000. Default value: 64.</p>
         * <blockquote>
         * <p>This value is required only for AnalyticDB for PostgreSQL V7.0 instances, and the value must be greater than or equal to 2 × HNSW_M.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("HnswEfConstruction")
        public Integer hnswEfConstruction;

        /**
         * <p>The maximum number of neighbors in the HNSW algorithm. The operation automatically sets this value based on the vector dimensions. Typically, you do not need to manually set this value.</p>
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

        public static CreateCollectionRequestSparseVectorIndexConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateCollectionRequestSparseVectorIndexConfig self = new CreateCollectionRequestSparseVectorIndexConfig();
            return TeaModel.build(map, self);
        }

        public CreateCollectionRequestSparseVectorIndexConfig setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public CreateCollectionRequestSparseVectorIndexConfig setHnswEfConstruction(Integer hnswEfConstruction) {
            this.hnswEfConstruction = hnswEfConstruction;
            return this;
        }
        public Integer getHnswEfConstruction() {
            return this.hnswEfConstruction;
        }

        public CreateCollectionRequestSparseVectorIndexConfig setHnswM(Integer hnswM) {
            this.hnswM = hnswM;
            return this;
        }
        public Integer getHnswM() {
            return this.hnswM;
        }

    }

    public static class CreateCollectionRequestVectorIndexConfig extends TeaModel {
        /**
         * <p>The number of Novad lists (partitions). Valid values: [2, 1073741824]. Default value: 256.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("Nlist")
        public Integer nlist;

        /**
         * <p>The number of rabitq compression bits. Valid values: [1, 8]. Default value: 3.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RabitqBits")
        public Integer rabitqBits;

        public static CreateCollectionRequestVectorIndexConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateCollectionRequestVectorIndexConfig self = new CreateCollectionRequestVectorIndexConfig();
            return TeaModel.build(map, self);
        }

        public CreateCollectionRequestVectorIndexConfig setNlist(Integer nlist) {
            this.nlist = nlist;
            return this;
        }
        public Integer getNlist() {
            return this.nlist;
        }

        public CreateCollectionRequestVectorIndexConfig setRabitqBits(Integer rabitqBits) {
            this.rabitqBits = rabitqBits;
            return this;
        }
        public Integer getRabitqBits() {
            return this.rabitqBits;
        }

    }

}
