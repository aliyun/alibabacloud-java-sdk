// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateVectorIndexRequest extends TeaModel {
    /**
     * <p>The vector index algorithm. Valid values:</p>
     * <ul>
     * <li>hnswflat: HNSW index without quantization compression (default).</li>
     * <li>novam: graph index without quantization compression, suitable for high-performance scenarios such as real-time recommendation.</li>
     * <li>novad: partitioned index with RaBitQ quantization, suitable for large-scale, low-cost retrieval scenarios.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>hnswflat</p>
     */
    @NameInMap("Algorithm")
    public String algorithm;

    /**
     * <p>The collection name.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401503.html">ListCollections</a> operation to query the list.</p>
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
     * <p>The vector dimensions.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required for dense vectors.</li>
     * <li>The value must be the same as the length of the vector data Rows.Vector in the <a href="https://help.aliyun.com/document_detail/2401493.html">UpsertCollectionData</a> operation.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("Dimension")
    public Integer dimension;

    /**
     * <p>Specifies whether to use mmap to build the HNSW index. Default value: 0. If data does not need to be deleted and you have high requirements for data upload speed, we recommend that you set this parameter to 1.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>0: uses the default segment-page storage to build the index. In this mode, shared_buffer in PostgreSQL can be used for caching, and operations such as deletion and update are supported.</li>
     * <li>1: uses mmap to build the index. This mode does not support operations such as deletion and update.</li>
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
     * <p>The size of the candidate set when the HNSW algorithm builds the index. Valid values: 4 to 1000. Default value: 64.</p>
     * <blockquote>
     * <p>This parameter is required only for AnalyticDB for PostgreSQL V7.0 instances, and the value must be greater than or equal to 2 × HNSW_M.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("HnswEfConstruction")
    public Integer hnswEfConstruction;

    /**
     * <p>The maximum number of neighbors in the HNSW algorithm. The operation automatically sets this value based on the vector dimensions. You do not need to manually set this value in most cases.</p>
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
     * <li>384 or less: 16</li>
     * <li>Greater than 384 and less than or equal to 768: 32</li>
     * <li>Greater than 768 and less than or equal to 1024: 64</li>
     * <li>Greater than 1024: 128</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>64</p>
     */
    @NameInMap("HnswM")
    public Integer hnswM;

    /**
     * <p>The name of the management account that has the rds_superuser permission.</p>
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
     * <p>The password of the management account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testpassword</p>
     */
    @NameInMap("ManagerAccountPassword")
    public String managerAccountPassword;

    /**
     * <p>The distance metric used to build the vector index. Valid values:</p>
     * <ul>
     * <li>l2: Euclidean distance.</li>
     * <li>ip: inner product.</li>
     * <li>cosine: cosine similarity.</li>
     * </ul>
     * <blockquote>
     * <p>Only ip is supported for sparse vectors.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cosine</p>
     */
    @NameInMap("Metrics")
    public String metrics;

    /**
     * <p>The namespace. Default value: public.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401502.html">ListNamespaces</a> operation to query the list.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>mynamespace</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The number of lists (partitions) for Novad. Valid values: 2 to 1073741824. Default value: 256.</p>
     * 
     * <strong>example:</strong>
     * <p>256</p>
     */
    @NameInMap("Nlist")
    public Integer nlist;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>Specifies whether to enable product quantization (PQ) algorithm acceleration for the index. We recommend that you enable this feature when the data volume exceeds 500,000. Valid values:</p>
     * <ul>
     * <li>0: disabled.</li>
     * <li>1: enabled (default).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PqEnable")
    public Integer pqEnable;

    /**
     * <p>The number of bits for RaBitQ compression. Valid values: 1 to 8. Default value: 3.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("RabitqBits")
    public Integer rabitqBits;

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
     * <p>The vector type. Valid values:</p>
     * <ul>
     * <li>Dense: dense vector (default).</li>
     * <li>Sparse: sparse vector.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Dense</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateVectorIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVectorIndexRequest self = new CreateVectorIndexRequest();
        return TeaModel.build(map, self);
    }

    public CreateVectorIndexRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }
    public String getAlgorithm() {
        return this.algorithm;
    }

    public CreateVectorIndexRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }
    public String getCollection() {
        return this.collection;
    }

    public CreateVectorIndexRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public CreateVectorIndexRequest setDimension(Integer dimension) {
        this.dimension = dimension;
        return this;
    }
    public Integer getDimension() {
        return this.dimension;
    }

    public CreateVectorIndexRequest setExternalStorage(Integer externalStorage) {
        this.externalStorage = externalStorage;
        return this;
    }
    public Integer getExternalStorage() {
        return this.externalStorage;
    }

    public CreateVectorIndexRequest setHnswEfConstruction(Integer hnswEfConstruction) {
        this.hnswEfConstruction = hnswEfConstruction;
        return this;
    }
    public Integer getHnswEfConstruction() {
        return this.hnswEfConstruction;
    }

    public CreateVectorIndexRequest setHnswM(Integer hnswM) {
        this.hnswM = hnswM;
        return this;
    }
    public Integer getHnswM() {
        return this.hnswM;
    }

    public CreateVectorIndexRequest setManagerAccount(String managerAccount) {
        this.managerAccount = managerAccount;
        return this;
    }
    public String getManagerAccount() {
        return this.managerAccount;
    }

    public CreateVectorIndexRequest setManagerAccountPassword(String managerAccountPassword) {
        this.managerAccountPassword = managerAccountPassword;
        return this;
    }
    public String getManagerAccountPassword() {
        return this.managerAccountPassword;
    }

    public CreateVectorIndexRequest setMetrics(String metrics) {
        this.metrics = metrics;
        return this;
    }
    public String getMetrics() {
        return this.metrics;
    }

    public CreateVectorIndexRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CreateVectorIndexRequest setNlist(Integer nlist) {
        this.nlist = nlist;
        return this;
    }
    public Integer getNlist() {
        return this.nlist;
    }

    public CreateVectorIndexRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateVectorIndexRequest setPqEnable(Integer pqEnable) {
        this.pqEnable = pqEnable;
        return this;
    }
    public Integer getPqEnable() {
        return this.pqEnable;
    }

    public CreateVectorIndexRequest setRabitqBits(Integer rabitqBits) {
        this.rabitqBits = rabitqBits;
        return this;
    }
    public Integer getRabitqBits() {
        return this.rabitqBits;
    }

    public CreateVectorIndexRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateVectorIndexRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
