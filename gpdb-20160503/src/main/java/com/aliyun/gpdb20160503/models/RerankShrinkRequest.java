// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class RerankShrinkRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86911.html">DescribeDBInstances</a> operation to view the details of all AnalyticDB for PostgreSQL instances in the specified region, including instance IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gp-xxxxxxxxx</p>
     */
    @NameInMap("DBInstanceId")
    public String DBInstanceId;

    /**
     * <p>The list of documents to be reranked.</p>
     * 
     * <strong>example:</strong>
     * <p>ADBPG is an Alibaba Cloud OLAP database.</p>
     */
    @NameInMap("Documents")
    public String documentsShrink;

    /**
     * <p>The description of the custom ranking task type. This parameter can be set when RerankModel.Name is qwen3-rerank. It guides the model to use different ranking strategies.</p>
     * 
     * <strong>example:</strong>
     * <p>Given a web search query, retrieve relevant passages that answer the query</p>
     */
    @NameInMap("Instruct")
    public String instruct;

    /**
     * <p>The maximum number of chunks allowed when the text exceeds the model window. Valid values:</p>
     * <ul>
     * <li>bge-reranker-v2-m3: 10. This is the default value.</li>
     * <li>bge-reranker-v2-minicpm-layerwise: 5. This is the default value.</li>
     * </ul>
     * <blockquote>
     * <p>Chunking example</p>
     * <ul>
     * <li>If you use the bge-reranker-v2-minicpm-layerwise model, the maximum single inference window is 2,048 tokens. If the query is 48 tokens and a single document parameter contains 9,000 tokens, the document is split into chunks: tokens 1 to 2,000 form the first chunk, tokens 2,001 to 4,000 form the second chunk, and so on. If the number of chunks exceeds the value of MaxChunksPerDoc, the subsequent text is discarded.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxChunksPerDoc")
    public Integer maxChunksPerDoc;

    /**
     * <p>The rerank model. Valid values:</p>
     * <ul>
     * <li>bge-reranker-v2-m3: provides good performance and supports up to 8,192 tokens for a single inference. Text that exceeds this limit is split into chunks, which may degrade performance. This is the default value.</li>
     * <li>bge-reranker-v2-minicpm-layerwise: provides better performance than bge-reranker-v2-m3 and supports up to 2,048 tokens for a single inference. Text that exceeds this limit is split into chunks, which may degrade performance.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>bge-reranker-v2-m3</p>
     */
    @NameInMap("Model")
    public String model;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The query statement for reranking.</p>
     * 
     * <strong>example:</strong>
     * <p>What is ADBPG?</p>
     */
    @NameInMap("Query")
    public String query;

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
     * <p>Specifies whether to return the document text. If this parameter is set to false, the document text is not returned. Only the indexes and rerank scores of the sorted documents are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReturnDocuments")
    public Boolean returnDocuments;

    /**
     * <p>The number of most relevant documents to return.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("TopK")
    public Integer topK;

    public static RerankShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RerankShrinkRequest self = new RerankShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RerankShrinkRequest setDBInstanceId(String DBInstanceId) {
        this.DBInstanceId = DBInstanceId;
        return this;
    }
    public String getDBInstanceId() {
        return this.DBInstanceId;
    }

    public RerankShrinkRequest setDocumentsShrink(String documentsShrink) {
        this.documentsShrink = documentsShrink;
        return this;
    }
    public String getDocumentsShrink() {
        return this.documentsShrink;
    }

    public RerankShrinkRequest setInstruct(String instruct) {
        this.instruct = instruct;
        return this;
    }
    public String getInstruct() {
        return this.instruct;
    }

    public RerankShrinkRequest setMaxChunksPerDoc(Integer maxChunksPerDoc) {
        this.maxChunksPerDoc = maxChunksPerDoc;
        return this;
    }
    public Integer getMaxChunksPerDoc() {
        return this.maxChunksPerDoc;
    }

    public RerankShrinkRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public RerankShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public RerankShrinkRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public RerankShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public RerankShrinkRequest setReturnDocuments(Boolean returnDocuments) {
        this.returnDocuments = returnDocuments;
        return this;
    }
    public Boolean getReturnDocuments() {
        return this.returnDocuments;
    }

    public RerankShrinkRequest setTopK(Integer topK) {
        this.topK = topK;
        return this;
    }
    public Integer getTopK() {
        return this.topK;
    }

}
