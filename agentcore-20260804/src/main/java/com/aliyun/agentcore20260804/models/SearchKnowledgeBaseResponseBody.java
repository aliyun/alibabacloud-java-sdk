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

    public static class SearchKnowledgeBaseResponseBodyDataChunksLocation extends TeaModel {
        /**
         * <p>相对于页面左上角，依次为左、上、右、下边界，无法定位时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>[50,80,850,620]</p>
         */
        @NameInMap("boxPx")
        public java.util.List<Integer> boxPx;

        /**
         * <p>相对原始媒体起点的毫秒数。</p>
         * 
         * <strong>example:</strong>
         * <p>768000</p>
         */
        @NameInMap("endMs")
        public Long endMs;

        /**
         * <p>图片在对应位置的序号，从 1 开始。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("figure")
        public Integer figure;

        /**
         * <p>page 表示页，slide 表示幻灯片，paragraph 表示段落，image 表示整图，time 表示时间区间。</p>
         * 
         * <strong>example:</strong>
         * <p>page</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>视觉检索命中视频画面的毫秒位置。</p>
         * 
         * <strong>example:</strong>
         * <p>754000</p>
         */
        @NameInMap("matchedFrameMs")
        public Long matchedFrameMs;

        /**
         * <p>从 1 开始，仅在 kind 为 page 时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("page")
        public Integer page;

        /**
         * <p>依次为宽和高，无法定位页面时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>[1200,1600]</p>
         */
        @NameInMap("pageSizePx")
        public java.util.List<Integer> pageSizePx;

        /**
         * <p>从 1 开始，仅在 kind 为 paragraph 时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("paragraph")
        public Integer paragraph;

        /**
         * <p>从 1 开始，仅在 kind 为 slide 时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("slide")
        public Integer slide;

        /**
         * <p>相对原始媒体起点的毫秒数。</p>
         * 
         * <strong>example:</strong>
         * <p>750000</p>
         */
        @NameInMap("startMs")
        public Long startMs;

        public static SearchKnowledgeBaseResponseBodyDataChunksLocation build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseResponseBodyDataChunksLocation self = new SearchKnowledgeBaseResponseBodyDataChunksLocation();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setBoxPx(java.util.List<Integer> boxPx) {
            this.boxPx = boxPx;
            return this;
        }
        public java.util.List<Integer> getBoxPx() {
            return this.boxPx;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setEndMs(Long endMs) {
            this.endMs = endMs;
            return this;
        }
        public Long getEndMs() {
            return this.endMs;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setFigure(Integer figure) {
            this.figure = figure;
            return this;
        }
        public Integer getFigure() {
            return this.figure;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setMatchedFrameMs(Long matchedFrameMs) {
            this.matchedFrameMs = matchedFrameMs;
            return this;
        }
        public Long getMatchedFrameMs() {
            return this.matchedFrameMs;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setPageSizePx(java.util.List<Integer> pageSizePx) {
            this.pageSizePx = pageSizePx;
            return this;
        }
        public java.util.List<Integer> getPageSizePx() {
            return this.pageSizePx;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setParagraph(Integer paragraph) {
            this.paragraph = paragraph;
            return this;
        }
        public Integer getParagraph() {
            return this.paragraph;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setSlide(Integer slide) {
            this.slide = slide;
            return this;
        }
        public Integer getSlide() {
            return this.slide;
        }

        public SearchKnowledgeBaseResponseBodyDataChunksLocation setStartMs(Long startMs) {
            this.startMs = startMs;
            return this;
        }
        public Long getStartMs() {
            return this.startMs;
        }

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

        /**
         * <p>图文模型的视觉向量通道归一化分数，仅视觉向量命中时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>0.85</p>
         */
        @NameInMap("visual")
        public Double visual;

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

        public SearchKnowledgeBaseResponseBodyDataChunksScores setVisual(Double visual) {
            this.visual = visual;
            return this;
        }
        public Double getVisual() {
            return this.visual;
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
         * <p>TEXT 表示正文，IMAGE 表示独立图片或文档中的图片，AUDIO 和 VIDEO 表示音视频片段。省略时按 TEXT 处理。</p>
         * 
         * <strong>example:</strong>
         * <p>IMAGE</p>
         */
        @NameInMap("chunkType")
        public String chunkType;

        /**
         * <p>The chunk content that has passed permission, enablement status, and published version validations.</p>
         * 
         * <strong>example:</strong>
         * <p>Welcome to the product</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>OCR 为识别文字，CAPTION 为图注，OCR_AND_CAPTION 为两者合并，ASR 为转写，SUBTITLE 为字幕，MIXED 为多来源，NONE 为无文字。</p>
         * 
         * <strong>example:</strong>
         * <p>OCR</p>
         */
        @NameInMap("contentSource")
        public String contentSource;

        /**
         * <p>签名地址对应媒体文件的 MIME 类型。</p>
         * 
         * <strong>example:</strong>
         * <p>video/mp4</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>媒体签名地址过期的 UTC 时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-17T10:00:45Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The file name that matches the published original file. It is not affected by changes to the asset display name.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>文档页码、段落、整图或音视频起止时间。</p>
         */
        @NameInMap("location")
        public SearchKnowledgeBaseResponseBodyDataChunksLocation location;

        /**
         * <p>有效期 15 分钟。拥有目标知识库 agentcore:GetChunkMediaUrl 权限的用户可将此令牌原样传给 GetChunkMediaUrl，获取该切片的媒体签名地址。过期后请重新查询。</p>
         * 
         * <strong>example:</strong>
         * <p>mt-example</p>
         */
        @NameInMap("mediaToken")
        public String mediaToken;

        /**
         * <p>URL 模式直返的媒体签名地址，有效期 15 分钟，以 expiresAt 为准。请勿持久保存或写入日志。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/media/clip.mp4">https://example.com/media/clip.mp4</a></p>
         */
        @NameInMap("mediaUrl")
        public String mediaUrl;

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

        public SearchKnowledgeBaseResponseBodyDataChunks setChunkType(String chunkType) {
            this.chunkType = chunkType;
            return this;
        }
        public String getChunkType() {
            return this.chunkType;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setContentSource(String contentSource) {
            this.contentSource = contentSource;
            return this;
        }
        public String getContentSource() {
            return this.contentSource;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setLocation(SearchKnowledgeBaseResponseBodyDataChunksLocation location) {
            this.location = location;
            return this;
        }
        public SearchKnowledgeBaseResponseBodyDataChunksLocation getLocation() {
            return this.location;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setMediaToken(String mediaToken) {
            this.mediaToken = mediaToken;
            return this;
        }
        public String getMediaToken() {
            return this.mediaToken;
        }

        public SearchKnowledgeBaseResponseBodyDataChunks setMediaUrl(String mediaUrl) {
            this.mediaUrl = mediaUrl;
            return this;
        }
        public String getMediaUrl() {
            return this.mediaUrl;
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
