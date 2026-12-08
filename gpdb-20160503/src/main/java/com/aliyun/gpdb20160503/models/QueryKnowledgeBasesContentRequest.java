// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class QueryKnowledgeBasesContentRequest extends TeaModel {
    /**
     * <p>The text content used for retrieval.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>What is ADBPG?</p>
     */
    @NameInMap("Content")
    public String content;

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
     * <p>The method used to merge results from multiple knowledge bases. Default value: RRF. Valid values:</p>
     * <ul>
     * <li>RRF</li>
     * <li>Weight</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RRF</p>
     */
    @NameInMap("MergeMethod")
    public String mergeMethod;

    /**
     * <p>The parameters for the merge method of each SourceCollection.</p>
     */
    @NameInMap("MergeMethodArgs")
    public QueryKnowledgeBasesContentRequestMergeMethodArgs mergeMethodArgs;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The region ID of the instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The reranking factor. If this value is not empty, the vector retrieve results are reranked. Valid values: 1 &lt; RerankFactor &lt;= 5.</p>
     * <blockquote>
     * <ul>
     * <li>Reranking is slow when document chunks are sparse.</li>
     * <li>We recommend that the number of reranked items (TopK × Factor, rounded up) does not exceed 50.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("RerankFactor")
    public Double rerankFactor;

    /**
     * <p>The reranking model parameters used to rerank the merged multi-channel results.</p>
     */
    @NameInMap("RerankModel")
    public QueryKnowledgeBasesContentRequestRerankModel rerankModel;

    /**
     * <p>The information about multiple collections to be retrieved.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("SourceCollection")
    public java.util.List<QueryKnowledgeBasesContentRequestSourceCollection> sourceCollection;

    /**
     * <p>The number of top results to return after the multi-channel recall results are merged.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TopK")
    public Long topK;

    public static QueryKnowledgeBasesContentRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryKnowledgeBasesContentRequest self = new QueryKnowledgeBasesContentRequest();
        return TeaModel.build(map, self);
    }

    public QueryKnowledgeBasesContentRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public QueryKnowledgeBasesContentRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public QueryKnowledgeBasesContentRequest setMergeMethod(String mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }
    public String getMergeMethod() {
        return this.mergeMethod;
    }

    public QueryKnowledgeBasesContentRequest setMergeMethodArgs(QueryKnowledgeBasesContentRequestMergeMethodArgs mergeMethodArgs) {
        this.mergeMethodArgs = mergeMethodArgs;
        return this;
    }
    public QueryKnowledgeBasesContentRequestMergeMethodArgs getMergeMethodArgs() {
        return this.mergeMethodArgs;
    }

    public QueryKnowledgeBasesContentRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QueryKnowledgeBasesContentRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public QueryKnowledgeBasesContentRequest setRerankFactor(Double rerankFactor) {
        this.rerankFactor = rerankFactor;
        return this;
    }
    public Double getRerankFactor() {
        return this.rerankFactor;
    }

    public QueryKnowledgeBasesContentRequest setRerankModel(QueryKnowledgeBasesContentRequestRerankModel rerankModel) {
        this.rerankModel = rerankModel;
        return this;
    }
    public QueryKnowledgeBasesContentRequestRerankModel getRerankModel() {
        return this.rerankModel;
    }

    public QueryKnowledgeBasesContentRequest setSourceCollection(java.util.List<QueryKnowledgeBasesContentRequestSourceCollection> sourceCollection) {
        this.sourceCollection = sourceCollection;
        return this;
    }
    public java.util.List<QueryKnowledgeBasesContentRequestSourceCollection> getSourceCollection() {
        return this.sourceCollection;
    }

    public QueryKnowledgeBasesContentRequest setTopK(Long topK) {
        this.topK = topK;
        return this;
    }
    public Long getTopK() {
        return this.topK;
    }

    public static class QueryKnowledgeBasesContentRequestMergeMethodArgsRrf extends TeaModel {
        /**
         * <p>The constant k in the score calculation formula 1/(k+rank_i). The value must be a positive integer greater than 1.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("K")
        public Long k;

        public static QueryKnowledgeBasesContentRequestMergeMethodArgsRrf build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestMergeMethodArgsRrf self = new QueryKnowledgeBasesContentRequestMergeMethodArgsRrf();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestMergeMethodArgsRrf setK(Long k) {
            this.k = k;
            return this;
        }
        public Long getK() {
            return this.k;
        }

    }

    public static class QueryKnowledgeBasesContentRequestMergeMethodArgsWeight extends TeaModel {
        /**
         * <p>The weight array for each SourceCollection.</p>
         */
        @NameInMap("Weights")
        public java.util.List<Double> weights;

        public static QueryKnowledgeBasesContentRequestMergeMethodArgsWeight build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestMergeMethodArgsWeight self = new QueryKnowledgeBasesContentRequestMergeMethodArgsWeight();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestMergeMethodArgsWeight setWeights(java.util.List<Double> weights) {
            this.weights = weights;
            return this;
        }
        public java.util.List<Double> getWeights() {
            return this.weights;
        }

    }

    public static class QueryKnowledgeBasesContentRequestMergeMethodArgs extends TeaModel {
        /**
         * <p>The configurable parameters when MergeMethod is set to RRF.</p>
         */
        @NameInMap("Rrf")
        public QueryKnowledgeBasesContentRequestMergeMethodArgsRrf rrf;

        /**
         * <p>The configurable parameters when MergeMethod is set to Weight.</p>
         */
        @NameInMap("Weight")
        public QueryKnowledgeBasesContentRequestMergeMethodArgsWeight weight;

        public static QueryKnowledgeBasesContentRequestMergeMethodArgs build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestMergeMethodArgs self = new QueryKnowledgeBasesContentRequestMergeMethodArgs();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestMergeMethodArgs setRrf(QueryKnowledgeBasesContentRequestMergeMethodArgsRrf rrf) {
            this.rrf = rrf;
            return this;
        }
        public QueryKnowledgeBasesContentRequestMergeMethodArgsRrf getRrf() {
            return this.rrf;
        }

        public QueryKnowledgeBasesContentRequestMergeMethodArgs setWeight(QueryKnowledgeBasesContentRequestMergeMethodArgsWeight weight) {
            this.weight = weight;
            return this;
        }
        public QueryKnowledgeBasesContentRequestMergeMethodArgsWeight getWeight() {
            return this.weight;
        }

    }

    public static class QueryKnowledgeBasesContentRequestRerankModel extends TeaModel {
        /**
         * <p>This parameter can be set when RerankModel.Name is set to qwen3-rerank. Adds a custom sorting task type description. This parameter guides the model to adopt different sorting strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>Given a web search query, retrieve relevant passages that answer the query</p>
         */
        @NameInMap("Instruct")
        public String instruct;

        /**
         * <p>The name of the reranking model. Valid values: qwen3-rerank and gte-rerank-v2.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("Name")
        public String name;

        public static QueryKnowledgeBasesContentRequestRerankModel build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestRerankModel self = new QueryKnowledgeBasesContentRequestRerankModel();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestRerankModel setInstruct(String instruct) {
            this.instruct = instruct;
            return this;
        }
        public String getInstruct() {
            return this.instruct;
        }

        public QueryKnowledgeBasesContentRequestRerankModel setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs extends TeaModel {
        /**
         * <p>The number of top entities and relationship edges to return. Default value: 60.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("GraphTopK")
        public Long graphTopK;

        public static QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs self = new QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs setGraphTopK(Long graphTopK) {
            this.graphTopK = graphTopK;
            return this;
        }
        public Long getGraphTopK() {
            return this.graphTopK;
        }

    }

    public static class QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel extends TeaModel {
        /**
         * <p>This parameter can be set when RerankModel.Name is set to qwen3-rerank. Adds a custom sorting task type description. This parameter guides the model to adopt different sorting strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>Given a web search query, retrieve relevant passages that answer the query</p>
         */
        @NameInMap("Instruct")
        public String instruct;

        /**
         * <p>The name of the reranking model. Valid values: qwen3-rerank and gte-rerank-v2.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The metadata fields that participate in reranking. Separate multiple fields with commas (,). By default, only the document content (content) is used for reranking. The field names must be defined in the metadata of the collection.</p>
         * 
         * <strong>example:</strong>
         * <p>title</p>
         */
        @NameInMap("RerankMetadataFields")
        public String rerankMetadataFields;

        public static QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel self = new QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel setInstruct(String instruct) {
            this.instruct = instruct;
            return this;
        }
        public String getInstruct() {
            return this.instruct;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel setRerankMetadataFields(String rerankMetadataFields) {
            this.rerankMetadataFields = rerankMetadataFields;
            return this;
        }
        public String getRerankMetadataFields() {
            return this.rerankMetadataFields;
        }

    }

    public static class QueryKnowledgeBasesContentRequestSourceCollectionQueryParams extends TeaModel {
        /**
         * <p>The filter condition for the data to be queried, in the SQL WHERE clause format. This is an expression that returns a Boolean value (true or false). The condition can be a simple comparison operator, such as equal to (=), not equal to (&lt;&gt; or !=), greater than (&gt;), less than (&lt;), greater than or equal to (&gt;=), or less than or equal to (&lt;=). It can also be a more complex expression that combines logical operators (AND, OR, NOT), or a condition that uses keywords such as IN, BETWEEN, and LIKE.</p>
         * <blockquote>
         * <ul>
         * <li>For detailed syntax, refer to <a href="https://www.postgresqltutorial.com/postgresql-tutorial/postgresql-where/">https://www.postgresqltutorial.com/postgresql-tutorial/postgresql-where/</a>.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>id = &quot;llm-52tvykqt6u67iw73_j6ovptwjk7_file_6ce3da1f7e69495d9f491f2180c86973_11967297&quot;</p>
         */
        @NameInMap("Filter")
        public String filter;

        /**
         * <p>Specifies whether to enable knowledge graph enhancement. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("GraphEnhance")
        public Boolean graphEnhance;

        /**
         * <p>The number of top entities and relationship edges to return. Default value: 60.</p>
         */
        @NameInMap("GraphSearchArgs")
        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs graphSearchArgs;

        /**
         * <p>The multi-channel recall algorithm. Default value: empty, which means the scores of dense vectors and full-text retrieve are directly compared and reranked.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>RRF: Reciprocal Rank Fusion. A parameter k is used to control the fusion effect. For more information, see the HybridSearchArgs configuration.</li>
         * <li>Weight: Weighted reranking. Parameters are used to control the score weights of vectors and full-text retrieve before reranking. For more information, see the HybridSearchArgs configuration.</li>
         * <li>Cascaded: full-text retrieve is performed first, followed by vector retrieve based on the full-text retrieve results.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Cascaded</p>
         */
        @NameInMap("HybridSearch")
        public String hybridSearch;

        /**
         * <p>The algorithm parameters for multi-channel recall. RRF and Weight are supported. You can use HybridPathsSetting to specify the recall of dense vectors, sparse vectors, and full-text retrieve. If this value is empty, dense vectors and full-text retrieve are recalled by default.</p>
         * <ul>
         * <li>RRF: Specifies the constant k in the score calculation formula <code>1/(k+rank_i)</code>. The value must be a positive integer greater than 1. Format:</li>
         * </ul>
         * <pre><code>{
         *   &quot;HybridPathsSetting&quot;: {
         *     &quot;paths&quot;: &quot;dense,fulltext&quot;
         *   },
         *   &quot;RRF&quot;: {
         *     &quot;k&quot;: 60
         *   }
         * }
         * </code></pre>
         * <ul>
         * <li>Weight: <ul>
         * <li>Dual-channel recall (HybridPathsSetting is not specified, and only alpha is specified):<ul>
         * <li>Calculation formula: alpha * dense_score + (1-alpha) * fulltext_score. The alpha parameter represents the retrieve score weight of dense vectors and full-text retrieve. Valid values: 0 to 1. A value of 0 indicates full-text retrieve only, and a value of 1 indicates dense vectors only. Format:</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * <pre><code>{ 
         *    &quot;Weight&quot;: {
         *     &quot;alpha&quot;: 0.5
         *    }
         * }
         * </code></pre>
         * <ul>
         * <li>Triple-channel recall pattern:<ul>
         * <li>Calculation formula: normalized_dense * dense_score + normalized_sparse * sparse_score + normalized_fulltext * fulltext_score. The dense, sparse, and fulltext parameters represent the weights of dense vectors, sparse vectors, and full-text retrieve, respectively. Valid values: greater than or equal to 0. The system automatically performs normalization of the weights to 0 to 1 (that is, normalized_x = x / (dense + sparse + fulltext)). Format:</li>
         * </ul>
         * </li>
         * </ul>
         * <pre><code>{
         *   &quot;HybridPathsSetting&quot;: {
         *      &quot;paths&quot;: &quot;dense,sparse,fulltext&quot;
         *    },
         *   &quot;Weight&quot;: {
         *     &quot;dense&quot;: 0.5,
         *     &quot;sparse&quot;: 0.3,
         *     &quot;fulltext&quot;: 0.2
         *   }
         * }
         * </code></pre>
         * 
         * <strong>example:</strong>
         * <p>{&quot;RRF&quot;:{&quot;k&quot;:60}}</p>
         */
        @NameInMap("HybridSearchArgs")
        public java.util.Map<String, ?> hybridSearchArgs;

        /**
         * <p>The method used to build the vector index. Valid values:</p>
         * <ul>
         * <li>l2: Euclidean distance.</li>
         * <li>ip: Dot product (inner product) distance.</li>
         * <li>cosine: Cosine similarity.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cosine</p>
         */
        @NameInMap("Metrics")
        public String metrics;

        /**
         * <p>The offset used for paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Offset")
        public Integer offset;

        /**
         * <p>The field based on which the results are sorted. Default value: empty.</p>
         * <p>The field must belong to metadata or be a default field in the table, such as id. Supported formats:</p>
         * <p>A single field, such as chunk_id.
         * Multiple fields separated by commas, such as block_id, chunk_id.
         * Descending order, such as block_id DESC, chunk_id DESC.</p>
         * 
         * <strong>example:</strong>
         * <p>file_id,sort_num</p>
         */
        @NameInMap("OrderBy")
        public String orderBy;

        /**
         * <p>The recall window. If this value is not empty, the context of the retrieval results is additionally returned. The value must be an array of two elements in the List&lt;A, B&gt; format, where -10 &lt;= A &lt;= 0 and 0 &lt;= B &lt;= 10.</p>
         * <blockquote>
         * <ul>
         * <li>We recommend that you use this parameter when document chunks are too small and retrieval may lose context information.</li>
         * <li>Reranking takes precedence over windowing. That is, reranking is performed before windowing.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[0,0]</p>
         */
        @NameInMap("RecallWindow")
        public java.util.List<Long> recallWindow;

        /**
         * <p>The reranking factor. If this value is not empty, the vector retrieve results are reranked. Valid values: 1 &lt; RerankFactor &lt;= 5.</p>
         * <blockquote>
         * <ul>
         * <li>Reranking is slow when document chunks are sparse.</li>
         * <li>We recommend that the number of reranked items (TopK × Factor, rounded up) does not exceed 50.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2.0</p>
         */
        @NameInMap("RerankFactor")
        public Double rerankFactor;

        /**
         * <p>The reranking model parameters.</p>
         */
        @NameInMap("RerankModel")
        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel rerankModel;

        /**
         * <p>The number of top results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>776</p>
         */
        @NameInMap("TopK")
        public Long topK;

        /**
         * <p>Specifies whether to use full-text retrieve (dual-channel recall). Default value: false, which indicates that only vector retrieve is used.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("UseFullTextRetrieval")
        public Boolean useFullTextRetrieval;

        public static QueryKnowledgeBasesContentRequestSourceCollectionQueryParams build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestSourceCollectionQueryParams self = new QueryKnowledgeBasesContentRequestSourceCollectionQueryParams();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setFilter(String filter) {
            this.filter = filter;
            return this;
        }
        public String getFilter() {
            return this.filter;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setGraphEnhance(Boolean graphEnhance) {
            this.graphEnhance = graphEnhance;
            return this;
        }
        public Boolean getGraphEnhance() {
            return this.graphEnhance;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setGraphSearchArgs(QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs graphSearchArgs) {
            this.graphSearchArgs = graphSearchArgs;
            return this;
        }
        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsGraphSearchArgs getGraphSearchArgs() {
            return this.graphSearchArgs;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setHybridSearch(String hybridSearch) {
            this.hybridSearch = hybridSearch;
            return this;
        }
        public String getHybridSearch() {
            return this.hybridSearch;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setHybridSearchArgs(java.util.Map<String, ?> hybridSearchArgs) {
            this.hybridSearchArgs = hybridSearchArgs;
            return this;
        }
        public java.util.Map<String, ?> getHybridSearchArgs() {
            return this.hybridSearchArgs;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setMetrics(String metrics) {
            this.metrics = metrics;
            return this;
        }
        public String getMetrics() {
            return this.metrics;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setOffset(Integer offset) {
            this.offset = offset;
            return this;
        }
        public Integer getOffset() {
            return this.offset;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setOrderBy(String orderBy) {
            this.orderBy = orderBy;
            return this;
        }
        public String getOrderBy() {
            return this.orderBy;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setRecallWindow(java.util.List<Long> recallWindow) {
            this.recallWindow = recallWindow;
            return this;
        }
        public java.util.List<Long> getRecallWindow() {
            return this.recallWindow;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setRerankFactor(Double rerankFactor) {
            this.rerankFactor = rerankFactor;
            return this;
        }
        public Double getRerankFactor() {
            return this.rerankFactor;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setRerankModel(QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParamsRerankModel getRerankModel() {
            return this.rerankModel;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setTopK(Long topK) {
            this.topK = topK;
            return this;
        }
        public Long getTopK() {
            return this.topK;
        }

        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams setUseFullTextRetrieval(Boolean useFullTextRetrieval) {
            this.useFullTextRetrieval = useFullTextRetrieval;
            return this;
        }
        public Boolean getUseFullTextRetrieval() {
            return this.useFullTextRetrieval;
        }

    }

    public static class QueryKnowledgeBasesContentRequestSourceCollection extends TeaModel {
        /**
         * <p>The name of the document collection.</p>
         * <blockquote>
         * <p>The document collection is created by calling the <a href="https://help.aliyun.com/document_detail/2618448.html">CreateDocumentCollection</a> operation. You can call the <a href="https://help.aliyun.com/document_detail/2618452.html">ListDocumentCollections</a> operation to view the created document collections.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>knowledge22</p>
         */
        @NameInMap("Collection")
        public String collection;

        /**
         * <p>The namespace.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/2401495.html">CreateNamespace</a> operation to create a namespace and call the <a href="https://help.aliyun.com/document_detail/2401502.html">ListNamespaces</a> operation to view the namespace list.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>ns_cloud_index</p>
         */
        @NameInMap("Namespace")
        public String namespace;

        /**
         * <p>The password for the namespace.</p>
         * <blockquote>
         * <p>This value is specified when you call the <a href="https://help.aliyun.com/document_detail/2401495.html">CreateNamespace</a> operation.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ns_password</p>
         */
        @NameInMap("NamespacePassword")
        public String namespacePassword;

        /**
         * <p>The filter condition for the data, in the SQL WHERE clause format.</p>
         */
        @NameInMap("QueryParams")
        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams queryParams;

        public static QueryKnowledgeBasesContentRequestSourceCollection build(java.util.Map<String, ?> map) throws Exception {
            QueryKnowledgeBasesContentRequestSourceCollection self = new QueryKnowledgeBasesContentRequestSourceCollection();
            return TeaModel.build(map, self);
        }

        public QueryKnowledgeBasesContentRequestSourceCollection setCollection(String collection) {
            this.collection = collection;
            return this;
        }
        public String getCollection() {
            return this.collection;
        }

        public QueryKnowledgeBasesContentRequestSourceCollection setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public QueryKnowledgeBasesContentRequestSourceCollection setNamespacePassword(String namespacePassword) {
            this.namespacePassword = namespacePassword;
            return this;
        }
        public String getNamespacePassword() {
            return this.namespacePassword;
        }

        public QueryKnowledgeBasesContentRequestSourceCollection setQueryParams(QueryKnowledgeBasesContentRequestSourceCollectionQueryParams queryParams) {
            this.queryParams = queryParams;
            return this;
        }
        public QueryKnowledgeBasesContentRequestSourceCollectionQueryParams getQueryParams() {
            return this.queryParams;
        }

    }

}
