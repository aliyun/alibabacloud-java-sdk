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
     * <p>Includes only published results that the caller has permission to access.</p>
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
     * <p>The request tracking ID.</p>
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
         * <p>The left, top, right, and bottom boundaries relative to the upper-left corner of the page, in that order. It is omitted if the image cannot be located.</p>
         * 
         * <strong>example:</strong>
         * <p>[50,80,850,620]</p>
         */
        @NameInMap("boxPx")
        public java.util.List<Integer> boxPx;

        /**
         * <p>The number of milliseconds relative to the start of the original media.</p>
         * 
         * <strong>example:</strong>
         * <p>768000</p>
         */
        @NameInMap("endMs")
        public Long endMs;

        /**
         * <p>The 1-based sequence number of the image at the corresponding location.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("figure")
        public Integer figure;

        /**
         * <p>page indicates a page, slide indicates a slide, paragraph indicates a paragraph, image indicates a full image, and time indicates a time interval.</p>
         * 
         * <strong>example:</strong>
         * <p>page</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The millisecond position of the video frame matched by visual retrieval.</p>
         * 
         * <strong>example:</strong>
         * <p>754000</p>
         */
        @NameInMap("matchedFrameMs")
        public Long matchedFrameMs;

        /**
         * <p>The 1-based page number. It is returned only when kind is page.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("page")
        public Integer page;

        /**
         * <p>The width and height in that order. It is omitted if the page cannot be located.</p>
         * 
         * <strong>example:</strong>
         * <p>[1200,1600]</p>
         */
        @NameInMap("pageSizePx")
        public java.util.List<Integer> pageSizePx;

        /**
         * <p>The 1-based paragraph number. It is returned only when kind is paragraph.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("paragraph")
        public Integer paragraph;

        /**
         * <p>The 1-based slide number. It is returned only when kind is slide.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("slide")
        public Integer slide;

        /**
         * <p>The number of milliseconds relative to the start of the original media.</p>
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
         * <p>The normalized score of the fusion stage. This score is not returned if the stage is not used.</p>
         * 
         * <strong>example:</strong>
         * <p>0.85</p>
         */
        @NameInMap("fusion")
        public Double fusion;

        /**
         * <p>The normalized score of the keyword channel. This score is not returned if the channel is not used.</p>
         * 
         * <strong>example:</strong>
         * <p>0.8</p>
         */
        @NameInMap("keyword")
        public Double keyword;

        /**
         * <p>The normalized score of the reranking stage. This score is not returned if the stage is not used.</p>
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
         * <p>The normalized score of the visual vector channel for the image-text model. This score is returned only when a visual vector match occurs.</p>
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
         * <p>The opaque token passed back as-is during updates. It is validated against the current published results at the start of the request, and an error is returned if it has expired. It does not track concurrently published new results after a basic start or stop operation, and must not be parsed or generated manually.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>TEXT indicates body text, IMAGE indicates a standalone image or an image in a document, and AUDIO and VIDEO indicate audio and video segments. If omitted, it is processed as TEXT.</p>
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
         * <p>OCR indicates recognized text, CAPTION indicates image captions, OCR_AND_CAPTION indicates a combination of both, ASR indicates transcription, SUBTITLE indicates subtitles, MIXED indicates multiple sources, and NONE indicates no text.</p>
         * 
         * <strong>example:</strong>
         * <p>OCR</p>
         */
        @NameInMap("contentSource")
        public String contentSource;

        /**
         * <p>The MIME type of the media file corresponding to the signed URL.</p>
         * 
         * <strong>example:</strong>
         * <p>video/mp4</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>The UTC time when the signed media URL expires.</p>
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
         * <p>The document page number, paragraph, full image, or audio and video start and end times.</p>
         */
        @NameInMap("location")
        public SearchKnowledgeBaseResponseBodyDataChunksLocation location;

        /**
         * <p>Valid for 15 minutes. Users with the agentcore:GetChunkMediaUrl permission for the target knowledge base can pass this token as-is to GetChunkMediaUrl to obtain the signed media URL for the chunk. Query again after it expires.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-example</p>
         */
        @NameInMap("mediaToken")
        public String mediaToken;

        /**
         * <p>The signed media URL returned directly in URL mode. It is valid for 15 minutes, subject to expiresAt. Do not persist or log this URL.</p>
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
         * <p>The normalized score details for the vector, keyword, fusion, and reranking stages. Stages that are not involved are not returned.</p>
         */
        @NameInMap("scores")
        public SearchKnowledgeBaseResponseBodyDataChunksScores scores;

        /**
         * <p>The source location, such as a PDF page (for example, p.3), a PPT slide (for example, s.2), or a worksheet name. It is not returned if it cannot be mapped.</p>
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
         * <p>The final authorized and published candidates. The number of candidates may be less than topK. If a backend failure occurs, an error is returned instead of faking success with empty results.</p>
         */
        @NameInMap("chunks")
        public java.util.List<SearchKnowledgeBaseResponseBodyDataChunks> chunks;

        /**
         * <p>The actual final ranking stage, such as keyword, vector, rrf, weighted, or rerank. This does not replace the score details.</p>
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
