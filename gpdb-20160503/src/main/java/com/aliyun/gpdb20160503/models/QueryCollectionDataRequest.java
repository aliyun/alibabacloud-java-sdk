// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class QueryCollectionDataRequest extends TeaModel {
    /**
     * <p>The collection name.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401503.html">ListCollections</a> operation to view the list.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>document</p>
     */
    @NameInMap("Collection")
    public String collection;

    /**
     * <p>The content used for full-text retrieval. If this parameter is left empty, only vector retrieval is used. If this parameter is not empty, both vector and full-text dual-channel retrieval are used.</p>
     * <blockquote>
     * <p>This parameter and the Vector parameter cannot be left empty at the same time.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>hello_world</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to query the details of all AnalyticDB for PostgreSQL instances in a specific region, including the instance IDs.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The filter condition for the data to be queried, in the SQL WHERE clause format. It is an expression that returns a Boolean value (true or false). The condition can be a simple comparison operator, such as equal to (=), not equal to (&lt;&gt; or !=), greater than (&gt;), less than (&lt;), greater than or equal to (&gt;=), or less than or equal to (&lt;=). It can also be a more complex expression combined with logical operators (AND, OR, NOT), or a condition that uses keywords such as IN, BETWEEN, and LIKE.</p>
     * <blockquote>
     * <ul>
     * <li>For detailed syntax, refer to <a href="https://www.postgresqltutorial.com/postgresql-tutorial/postgresql-where/">https://www.postgresqltutorial.com/postgresql-tutorial/postgresql-where/</a></li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>pipeline_id=&quot;1yhpmo0rbn&quot; AND (spu=&quot;10025667796135&quot; AND dept_id=&quot;226&quot;)</p>
     */
    @NameInMap("Filter")
    public String filter;

    /**
     * <p>The dual-channel recall algorithm. Default value: empty. If this parameter is left empty, the scores of vector and full-text index are directly compared and sorting is performed.</p>
     * <p>Valid values:</p>
     * <ul>
     * <li>RRF: Reciprocal Rank Fusion (RRF). A parameter k is used to control the fusion effect. For more information, see the HybridSearchArgs configuration.</li>
     * <li>Weight: Weighted reranking. A parameter alpha is used to control the weight of vector and full-text index scores before reranking. For more information, see the HybridSearchArgs configuration.</li>
     * <li>Cascaded: Performs full-text retrieval first, and then performs vector retrieval based on the results.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RRF</p>
     */
    @NameInMap("HybridSearch")
    public String hybridSearch;

    /**
     * <p>The algorithm parameters for hybrid search. Currently, RRF and Weight are supported:</p>
     * <ul>
     * <li>RRF: Specifies the constant k in the score calculation formula <code>1/(k+rank_i)</code>. The value must be a positive integer greater than 1. Format:</li>
     * </ul>
     * <pre><code>{ 
     *    &quot;RRF&quot;: {
     *     &quot;k&quot;: 60
     *    }
     * }
     * </code></pre>
     * <ul>
     * <li>Weight: The calculation formula is <code>alpha * vector_score + (1-alpha) * text_score</code>. The parameter alpha represents the weight of the vector and full-text search scores. The value ranges from 0 to 1, where 0 indicates full-text search only and 1 indicates vector search only. Format:</li>
     * </ul>
     * <pre><code>{ 
     *    &quot;Weight&quot;: {
     *     &quot;alpha&quot;: 0.5
     *    }
     * }
     * </code></pre>
     * 
     * <strong>example:</strong>
     * <p>{&quot;RRF&quot;:{&quot;k&quot;:60}}</p>
     */
    @NameInMap("HybridSearchArgs")
    public java.util.Map<String, java.util.Map<String, ?>> hybridSearchArgs;

    /**
     * <p>The metadata fields to be returned. Default value: empty. Separate multiple fields with commas.</p>
     * 
     * <strong>example:</strong>
     * <p>title,content</p>
     */
    @NameInMap("IncludeMetadataFields")
    public String includeMetadataFields;

    /**
     * <p>Specifies whether to return sparse vector data. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Returns sparse vector data.</li>
     * <li><strong>false</strong>: Does not return sparse vector data.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeSparseValues")
    public Boolean includeSparseValues;

    /**
     * <p>Specifies whether to return dense vector data. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Returns dense vector data.</li>
     * <li><strong>false</strong>: Does not return dense vector data.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeValues")
    public Boolean includeValues;

    /**
     * <p>The similarity algorithm used during search. Valid values:</p>
     * <ul>
     * <li><strong>l2</strong>: Euclidean distance.</li>
     * <li><strong>ip</strong>: Inner product distance.</li>
     * <li><strong>cosine</strong>: Cosine similarity.</li>
     * </ul>
     * <blockquote>
     * <p>If this parameter is left empty, the algorithm specified during index creation is used.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>cosine</p>
     */
    @NameInMap("Metrics")
    public String metrics;

    /**
     * <p>The namespace.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401502.html">ListNamespaces</a> operation to view the list.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>mynamespace</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The password for the namespace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testpassword</p>
     */
    @NameInMap("NamespacePassword")
    public String namespacePassword;

    /**
     * <p>The starting point for retrieval in a paged query. Default value: empty. This parameter is not supported in dual-channel recall scenarios.</p>
     * <p>The value must be greater than or equal to 0. If this parameter is not empty, the Total parameter is returned to indicate the total number of hits. This parameter is used together with TopK. For example, to retrieve chunks with chunk_id from 0 to 44 with a paging size of 20, you need to make three requests:</p>
     * <ul>
     * <li>Offset=0, TopK=20: returns chunks with chunk_id from 0 to 19.</li>
     * <li>Offset=20, TopK=20: returns chunks with chunk_id from 20 to 39.</li>
     * <li>Offset=30, TopK=20: returns chunks with chunk_id from 40 to 44.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Offset")
    public Integer offset;

    /**
     * <p>The field based on which the results are sorted. Default value: empty. This parameter is not supported in hybrid search scenarios.</p>
     * <p>The field must belong to the metadata or be a default field in the table, such as id. Supported formats:</p>
     * <ul>
     * <li>A single field, such as chunk_id.</li>
     * <li>Multiple fields separated by commas, such as block_id, chunk_id.</li>
     * <li>Descending order, such as block_id DESC, chunk_id DESC.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>chunk_id</p>
     */
    @NameInMap("OrderBy")
    public String orderBy;

    @NameInMap("OwnerId")
    public Long ownerId;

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
     * <p>Uses another relational table to filter vector data, similar to the JOIN operation.</p>
     * <blockquote>
     * <p>You can return the data of the relational table by setting the IncludeMetadataFields parameter. For example, rds_table_name.id indicates that the id field of the relational table is returned.</p>
     * </blockquote>
     */
    @NameInMap("RelationalTableFilter")
    public QueryCollectionDataRequestRelationalTableFilter relationalTableFilter;

    /**
     * <p>The list of sparse vector data.</p>
     */
    @NameInMap("SparseVector")
    public QueryCollectionDataRequestSparseVector sparseVector;

    /**
     * <p>The number of top results to return.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TopK")
    public Long topK;

    /**
     * <p>The vector data. The length must be consistent with the dimensions specified in the <a href="https://help.aliyun.com/document_detail/2401497.html">CreateCollection</a> operation.</p>
     * <blockquote>
     * <ul>
     * <li>If SparseVector is empty, only dense vector retrieve results are returned.</li>
     * <li>If both Vector and SparseVector are empty, only full-text retrieve results are returned.</li>
     * </ul>
     * </blockquote>
     */
    @NameInMap("Vector")
    public java.util.List<Double> vector;

    /**
     * <p>The ID of the workspace that consists of multiple database instances. This parameter and the DBInstanceId parameter cannot be left empty at the same time. If both parameters are specified, this parameter takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-ws-*****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static QueryCollectionDataRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryCollectionDataRequest self = new QueryCollectionDataRequest();
        return TeaModel.build(map, self);
    }

    public QueryCollectionDataRequest setCollection(String collection) {
        this.collection = collection;
        return this;
    }
    public String getCollection() {
        return this.collection;
    }

    public QueryCollectionDataRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public QueryCollectionDataRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public QueryCollectionDataRequest setFilter(String filter) {
        this.filter = filter;
        return this;
    }
    public String getFilter() {
        return this.filter;
    }

    public QueryCollectionDataRequest setHybridSearch(String hybridSearch) {
        this.hybridSearch = hybridSearch;
        return this;
    }
    public String getHybridSearch() {
        return this.hybridSearch;
    }

    public QueryCollectionDataRequest setHybridSearchArgs(java.util.Map<String, java.util.Map<String, ?>> hybridSearchArgs) {
        this.hybridSearchArgs = hybridSearchArgs;
        return this;
    }
    public java.util.Map<String, java.util.Map<String, ?>> getHybridSearchArgs() {
        return this.hybridSearchArgs;
    }

    public QueryCollectionDataRequest setIncludeMetadataFields(String includeMetadataFields) {
        this.includeMetadataFields = includeMetadataFields;
        return this;
    }
    public String getIncludeMetadataFields() {
        return this.includeMetadataFields;
    }

    public QueryCollectionDataRequest setIncludeSparseValues(Boolean includeSparseValues) {
        this.includeSparseValues = includeSparseValues;
        return this;
    }
    public Boolean getIncludeSparseValues() {
        return this.includeSparseValues;
    }

    public QueryCollectionDataRequest setIncludeValues(Boolean includeValues) {
        this.includeValues = includeValues;
        return this;
    }
    public Boolean getIncludeValues() {
        return this.includeValues;
    }

    public QueryCollectionDataRequest setMetrics(String metrics) {
        this.metrics = metrics;
        return this;
    }
    public String getMetrics() {
        return this.metrics;
    }

    public QueryCollectionDataRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public QueryCollectionDataRequest setNamespacePassword(String namespacePassword) {
        this.namespacePassword = namespacePassword;
        return this;
    }
    public String getNamespacePassword() {
        return this.namespacePassword;
    }

    public QueryCollectionDataRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public QueryCollectionDataRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public QueryCollectionDataRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QueryCollectionDataRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public QueryCollectionDataRequest setRelationalTableFilter(QueryCollectionDataRequestRelationalTableFilter relationalTableFilter) {
        this.relationalTableFilter = relationalTableFilter;
        return this;
    }
    public QueryCollectionDataRequestRelationalTableFilter getRelationalTableFilter() {
        return this.relationalTableFilter;
    }

    public QueryCollectionDataRequest setSparseVector(QueryCollectionDataRequestSparseVector sparseVector) {
        this.sparseVector = sparseVector;
        return this;
    }
    public QueryCollectionDataRequestSparseVector getSparseVector() {
        return this.sparseVector;
    }

    public QueryCollectionDataRequest setTopK(Long topK) {
        this.topK = topK;
        return this;
    }
    public Long getTopK() {
        return this.topK;
    }

    public QueryCollectionDataRequest setVector(java.util.List<Double> vector) {
        this.vector = vector;
        return this;
    }
    public java.util.List<Double> getVector() {
        return this.vector;
    }

    public QueryCollectionDataRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class QueryCollectionDataRequestRelationalTableFilter extends TeaModel {
        /**
         * <p>The metadata field of the vector collection, used to associate with the fields of the vector table.</p>
         * 
         * <strong>example:</strong>
         * <p>doc_id</p>
         */
        @NameInMap("CollectionMetadataField")
        public String collectionMetadataField;

        /**
         * <p>The filter condition for the relational table.</p>
         * 
         * <strong>example:</strong>
         * <p>tags @&gt; ARRAY[&quot;art&quot;]</p>
         */
        @NameInMap("Condition")
        public String condition;

        /**
         * <p>The field of the relational table, used to associate with the metadata fields of the vector collection.</p>
         * 
         * <strong>example:</strong>
         * <p>id</p>
         */
        @NameInMap("TableField")
        public String tableField;

        /**
         * <p>The name of the relational table.</p>
         * 
         * <strong>example:</strong>
         * <p>my_rds_table</p>
         */
        @NameInMap("TableName")
        public String tableName;

        public static QueryCollectionDataRequestRelationalTableFilter build(java.util.Map<String, ?> map) throws Exception {
            QueryCollectionDataRequestRelationalTableFilter self = new QueryCollectionDataRequestRelationalTableFilter();
            return TeaModel.build(map, self);
        }

        public QueryCollectionDataRequestRelationalTableFilter setCollectionMetadataField(String collectionMetadataField) {
            this.collectionMetadataField = collectionMetadataField;
            return this;
        }
        public String getCollectionMetadataField() {
            return this.collectionMetadataField;
        }

        public QueryCollectionDataRequestRelationalTableFilter setCondition(String condition) {
            this.condition = condition;
            return this;
        }
        public String getCondition() {
            return this.condition;
        }

        public QueryCollectionDataRequestRelationalTableFilter setTableField(String tableField) {
            this.tableField = tableField;
            return this;
        }
        public String getTableField() {
            return this.tableField;
        }

        public QueryCollectionDataRequestRelationalTableFilter setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

    public static class QueryCollectionDataRequestSparseVector extends TeaModel {
        /**
         * <p>The index array.</p>
         * <blockquote>
         * <p>The list size cannot exceed 4,000.</p>
         * </blockquote>
         */
        @NameInMap("Indices")
        public java.util.List<Long> indices;

        /**
         * <p>The sparse vector array.</p>
         */
        @NameInMap("Values")
        public java.util.List<Double> values;

        public static QueryCollectionDataRequestSparseVector build(java.util.Map<String, ?> map) throws Exception {
            QueryCollectionDataRequestSparseVector self = new QueryCollectionDataRequestSparseVector();
            return TeaModel.build(map, self);
        }

        public QueryCollectionDataRequestSparseVector setIndices(java.util.List<Long> indices) {
            this.indices = indices;
            return this;
        }
        public java.util.List<Long> getIndices() {
            return this.indices;
        }

        public QueryCollectionDataRequestSparseVector setValues(java.util.List<Double> values) {
            this.values = values;
            return this;
        }
        public java.util.List<Double> getValues() {
            return this.values;
        }

    }

}
