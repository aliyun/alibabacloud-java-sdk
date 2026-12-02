// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class SearchKnowledgeBaseResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>Contains only published results that the caller is authorized to access.</p>
     */
    @NameInMap("data")
    public SearchKnowledgeBaseResponseBodyData data;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the data masking result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request trace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static SearchKnowledgeBaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SearchKnowledgeBaseResponseBody self = new SearchKnowledgeBaseResponseBody();
        return TeaModel.build(map, self);
    }

    public SearchKnowledgeBaseResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SearchKnowledgeBaseResponseBody setData(SearchKnowledgeBaseResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SearchKnowledgeBaseResponseBodyData getData() {
        return this.data;
    }

    public SearchKnowledgeBaseResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public SearchKnowledgeBaseResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SearchKnowledgeBaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SearchKnowledgeBaseResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SearchKnowledgeBaseResponseBodyDataChunksScores extends TeaModel {
        /**
         * <p>The normalized score for the fusion stage. It is not returned if this stage is not involved.</p>
         * 
         * <strong>example:</strong>
         * <p>0.85</p>
         */
        @NameInMap("fusion")
        public Double fusion;

        /**
         * <p>The normalized score for the keyword channel. It is not returned if this stage is not involved.</p>
         * 
         * <strong>example:</strong>
         * <p>0.8</p>
         */
        @NameInMap("keyword")
        public Double keyword;

        /**
         * <p>The normalized score for the reranking stage. It is not returned if this stage is not involved.</p>
         * 
         * <strong>example:</strong>
         * <p>0.92</p>
         */
        @NameInMap("rerank")
        public Double rerank;

        /**
         * <p>The normalized score for the vector channel. It is not returned if this stage is not involved.</p>
         * 
         * <strong>example:</strong>
         * <p>0.9</p>
         */
        @NameInMap("vector")
        public Double vector;

        public static SearchKnowledgeBaseResponseBodyDataChunksScores build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseResponseBodyDataChunksScores self = new SearchKnowledgeBaseResponseBodyDataChunksScores();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseResponseBodyDataChunksScores setFusion(Double fusion) {
            this.fusion = fusion;
            return this;
        }
        public Double getFusion() {
            return this.fusion;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksScores setKeyword(Double keyword) {
            this.keyword = keyword;
            return this;
        }
        public Double getKeyword() {
            return this.keyword;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksScores setRerank(Double rerank) {
            this.rerank = rerank;
            return this;
        }
        public Double getRerank() {
            return this.rerank;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksScores setVector(Double vector) {
            this.vector = vector;
            return this;
        }
        public Double getVector() {
            return this.vector;
        }

    }

    public static class SearchKnowledgeBaseResponseBodyDataChunks extends TeaModel {
        /**
         * <p>The asset to which the matched chunk belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The display name of the matched asset.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("assetName")
        public String assetName;

        /**
         * <p>The 1-based logical sequence number within the published asset.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>An opaque token to be passed back as-is during updates. It is validated against the current published results at the beginning of the request, and an error is returned if it has expired. It does not track concurrently published new results after pure start-stop operations, and must not be parsed or generated manually.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>The chunk content that has passed permission, enablement status, and published version validations.</p>
         * 
         * <strong>example:</strong>
         * <p>Welcome to the product</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The file name that matches the published original file. It is not affected by changes to the asset display name.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The ranking score interpreted by scoreType. It is not guaranteed to be normalized and cannot be directly compared across different modes or queries.</p>
         * 
         * <strong>example:</strong>
         * <p>0.0325</p>
         */
        @NameInMap("score")
        public Double score;

        /**
         * <p>Retains the detailed normalized scores for the vector, keyword, fusion, and reranking stages. Stages not involved are not returned.</p>
         */
        @NameInMap("scores")
        public SearchKnowledgeBaseResponseBodyDataChunksScores scores;

        /**
         * <p>The source location, such as p.3 for PDF pages, s.2 for PPT slides, or a worksheet name. It is not returned if it cannot be mapped.</p>
         * 
         * <strong>example:</strong>
         * <p>p.3</p>
         */
        @NameInMap("sourceLocation")
        public String sourceLocation;

        /**
         * <p>The title hierarchy to which the matched chunk belongs. It is not returned if it cannot be located.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Guide &gt; Configuration</p>
         */
        @NameInMap("titlePath")
        public String titlePath;

        public static SearchKnowledgeBaseResponseBodyDataChunks build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseResponseBodyDataChunks self = new SearchKnowledgeBaseResponseBodyDataChunks();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setAssetName(String assetName) {
            this.assetName = assetName;
            return this;
        }
        public String getAssetName() {
            return this.assetName;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setChunkToken(String chunkToken) {
            this.chunkToken = chunkToken;
            return this;
        }
        public String getChunkToken() {
            return this.chunkToken;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setScore(Double score) {
            this.score = score;
            return this;
        }
        public Double getScore() {
            return this.score;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setScores(SearchKnowledgeBaseResponseBodyDataChunksScores scores) {
            this.scores = scores;
            return this;
        }
        public SearchKnowledgeBaseResponseBodyDataChunksScores getScores() {
            return this.scores;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setSourceLocation(String sourceLocation) {
            this.sourceLocation = sourceLocation;
            return this;
        }
        public String getSourceLocation() {
            return this.sourceLocation;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setTitlePath(String titlePath) {
            this.titlePath = titlePath;
            return this;
        }
        public String getTitlePath() {
            return this.titlePath;
        }

    }

    public static class SearchKnowledgeBaseResponseBodyData extends TeaModel {
        /**
         * <p>The final authorized and published candidates, which may be fewer than topK. Backend failures return an error rather than faking success with empty results.</p>
         */
        @NameInMap("chunks")
        public java.util.List<SearchKnowledgeBaseResponseBodyDataChunks> chunks;

        /**
         * <p>Specifies the actual final ranking stage: keyword, vector, rrf, weighted, or rerank. This does not replace the detailed scores.</p>
         * 
         * <strong>example:</strong>
         * <p>rrf</p>
         */
        @NameInMap("scoreType")
        public String scoreType;

        /**
         * <p>The server-side processing duration for this knowledge base retrieval, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("timeSpent")
        public Long timeSpent;

        public static SearchKnowledgeBaseResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseResponseBodyData self = new SearchKnowledgeBaseResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseResponseBodyData setChunks(java.util.List<SearchKnowledgeBaseResponseBodyDataChunks> chunks) {
            this.chunks = chunks;
            return this;
        }
        public java.util.List<SearchKnowledgeBaseResponseBodyDataChunks> getChunks() {
            return this.chunks;
        }

        public SearchKnowledgeBaseResponseBodyData setScoreType(String scoreType) {
            this.scoreType = scoreType;
            return this;
        }
        public String getScoreType() {
            return this.scoreType;
        }

        public SearchKnowledgeBaseResponseBodyData setTimeSpent(Long timeSpent) {
            this.timeSpent = timeSpent;
            return this;
        }
        public Long getTimeSpent() {
            return this.timeSpent;
        }

    }

}
