// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListChunksResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The currently published chunks. Chunks are sorted by chunkSeq within a single asset, and by assetId and chunkSeq across multiple assets.</p>
     */
    @NameInMap("items")
    public java.util.List<ListChunksResponseBodyItems> items;

    /**
     * <p>The page size used for this request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The description of the masking result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The token used to retrieve the next page of results. Pass the nextToken value from the previous response to continue pagination. If the value is empty, all results have been returned.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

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

    /**
     * <p>The total number of chunks that match the filter conditions in the currently published generation of the asset. This parameter is returned only when assetId is specified and is not returned for cross-asset queries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListChunksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListChunksResponseBody self = new ListChunksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListChunksResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListChunksResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListChunksResponseBody setItems(java.util.List<ListChunksResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListChunksResponseBodyItems> getItems() {
        return this.items;
    }

    public ListChunksResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListChunksResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListChunksResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListChunksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListChunksResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListChunksResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListChunksResponseBodyItemsLocation extends TeaModel {
        /**
         * <p>The left, top, right, and bottom boundaries relative to the upper-left corner of the page. This parameter is omitted if the image cannot be located.</p>
         * 
         * <strong>example:</strong>
         * <p>[50,80,850,620]</p>
         */
        @NameInMap("boxPx")
        public java.util.List<Integer> boxPx;

        /**
         * <p>The start time in milliseconds relative to the beginning of the original media.</p>
         * 
         * <strong>example:</strong>
         * <p>768000</p>
         */
        @NameInMap("endMs")
        public Long endMs;

        /**
         * <p>The sequence number of the image at the corresponding location, starting from 1.</p>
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
         * <p>The time in milliseconds of the video frame matched by visual search.</p>
         * 
         * <strong>example:</strong>
         * <p>754000</p>
         */
        @NameInMap("matchedFrameMs")
        public Long matchedFrameMs;

        /**
         * <p>The page number starting from 1. This parameter is returned only when kind is set to page.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("page")
        public Integer page;

        /**
         * <p>The width and height of the page in pixels. This parameter is omitted if the page cannot be located.</p>
         * 
         * <strong>example:</strong>
         * <p>[1200,1600]</p>
         */
        @NameInMap("pageSizePx")
        public java.util.List<Integer> pageSizePx;

        /**
         * <p>The paragraph number starting from 1. This parameter is returned only when kind is set to paragraph.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("paragraph")
        public Integer paragraph;

        /**
         * <p>The slide number starting from 1. This parameter is returned only when kind is set to slide.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("slide")
        public Integer slide;

        /**
         * <p>The start time in milliseconds relative to the beginning of the original media.</p>
         * 
         * <strong>example:</strong>
         * <p>750000</p>
         */
        @NameInMap("startMs")
        public Long startMs;

        public static ListChunksResponseBodyItemsLocation build(java.util.Map<String, ?> map) throws Exception {
            ListChunksResponseBodyItemsLocation self = new ListChunksResponseBodyItemsLocation();
            return TeaModel.build(map, self);
        }

        public ListChunksResponseBodyItemsLocation setBoxPx(java.util.List<Integer> boxPx) {
            this.boxPx = boxPx;
            return this;
        }
        public java.util.List<Integer> getBoxPx() {
            return this.boxPx;
        }

        public ListChunksResponseBodyItemsLocation setEndMs(Long endMs) {
            this.endMs = endMs;
            return this;
        }
        public Long getEndMs() {
            return this.endMs;
        }

        public ListChunksResponseBodyItemsLocation setFigure(Integer figure) {
            this.figure = figure;
            return this;
        }
        public Integer getFigure() {
            return this.figure;
        }

        public ListChunksResponseBodyItemsLocation setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public ListChunksResponseBodyItemsLocation setMatchedFrameMs(Long matchedFrameMs) {
            this.matchedFrameMs = matchedFrameMs;
            return this;
        }
        public Long getMatchedFrameMs() {
            return this.matchedFrameMs;
        }

        public ListChunksResponseBodyItemsLocation setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListChunksResponseBodyItemsLocation setPageSizePx(java.util.List<Integer> pageSizePx) {
            this.pageSizePx = pageSizePx;
            return this;
        }
        public java.util.List<Integer> getPageSizePx() {
            return this.pageSizePx;
        }

        public ListChunksResponseBodyItemsLocation setParagraph(Integer paragraph) {
            this.paragraph = paragraph;
            return this;
        }
        public Integer getParagraph() {
            return this.paragraph;
        }

        public ListChunksResponseBodyItemsLocation setSlide(Integer slide) {
            this.slide = slide;
            return this;
        }
        public Integer getSlide() {
            return this.slide;
        }

        public ListChunksResponseBodyItemsLocation setStartMs(Long startMs) {
            this.startMs = startMs;
            return this;
        }
        public Long getStartMs() {
            return this.startMs;
        }

    }

    public static class ListChunksResponseBodyItems extends TeaModel {
        /**
         * <p>The asset to which the chunk belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The logical sequence number starting from 1 within the published asset. Re-chunking may change the sequence number. You must pass back the chunkToken of this item when editing.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("chunkSeq")
        public Integer chunkSeq;

        /**
         * <p>The number of UTF-16 code units in the chunk content, following the ChunkSize metric of EB.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("chunkSize")
        public Integer chunkSize;

        /**
         * <p>The opaque token that must be passed back exactly as received during updates. The token is validated against the current published results at the beginning of the request. An error is returned if the token has expired. The token does not track new concurrently published results after a simple start or stop operation. Do not parse or generate this token.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>TEXT indicates body text, IMAGE indicates a standalone image or an image in a document, and AUDIO and VIDEO indicate audio and video clips.</p>
         * 
         * <strong>example:</strong>
         * <p>IMAGE</p>
         */
        @NameInMap("chunkType")
        public String chunkType;

        /**
         * <p>The content of the currently published chunk.</p>
         * 
         * <strong>example:</strong>
         * <p>Welcome to the product</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>OCR indicates recognized text, CAPTION indicates an image caption, OCR_AND_CAPTION indicates a combination of both, ASR indicates transcription, SUBTITLE indicates a subtitle, MIXED indicates multiple sources, and NONE indicates no text.</p>
         * 
         * <strong>example:</strong>
         * <p>OCR</p>
         */
        @NameInMap("contentSource")
        public String contentSource;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>Disabled chunks are not included in searches. Administrative permissions are still required for chunk O&amp;M queries.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the original file corresponding to the published chunk.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The document page number, paragraph, full image, or the start and end time of the audio or video.</p>
         */
        @NameInMap("location")
        public ListChunksResponseBodyItemsLocation location;

        /**
         * <p>The token is valid for 15 minutes. Users with the agentcore:GetChunkMediaUrl permission on the target knowledge base can pass this token exactly as received to GetChunkMediaUrl to obtain the signed media URL for the chunk. Query again if the token expires.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-example</p>
         */
        @NameInMap("mediaToken")
        public String mediaToken;

        /**
         * <p>The location in the original file, following the EB format, such as p.3 for PDF, s.2 for PPT, or the worksheet name for spreadsheets. The old location is not returned if manual editing invalidates the mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>p.3</p>
         */
        @NameInMap("sourceLocation")
        public String sourceLocation;

        /**
         * <p>The hierarchical title path where the chunk is located. This parameter is not returned if the location cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Guide &gt; Configuration</p>
         */
        @NameInMap("titlePath")
        public String titlePath;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListChunksResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListChunksResponseBodyItems self = new ListChunksResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListChunksResponseBodyItems setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public ListChunksResponseBodyItems setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public ListChunksResponseBodyItems setChunkSize(Integer chunkSize) {
            this.chunkSize = chunkSize;
            return this;
        }
        public Integer getChunkSize() {
            return this.chunkSize;
        }

        public ListChunksResponseBodyItems setChunkToken(String chunkToken) {
            this.chunkToken = chunkToken;
            return this;
        }
        public String getChunkToken() {
            return this.chunkToken;
        }

        public ListChunksResponseBodyItems setChunkType(String chunkType) {
            this.chunkType = chunkType;
            return this;
        }
        public String getChunkType() {
            return this.chunkType;
        }

        public ListChunksResponseBodyItems setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ListChunksResponseBodyItems setContentSource(String contentSource) {
            this.contentSource = contentSource;
            return this;
        }
        public String getContentSource() {
            return this.contentSource;
        }

        public ListChunksResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListChunksResponseBodyItems setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListChunksResponseBodyItems setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListChunksResponseBodyItems setLocation(ListChunksResponseBodyItemsLocation location) {
            this.location = location;
            return this;
        }
        public ListChunksResponseBodyItemsLocation getLocation() {
            return this.location;
        }

        public ListChunksResponseBodyItems setMediaToken(String mediaToken) {
            this.mediaToken = mediaToken;
            return this;
        }
        public String getMediaToken() {
            return this.mediaToken;
        }

        public ListChunksResponseBodyItems setSourceLocation(String sourceLocation) {
            this.sourceLocation = sourceLocation;
            return this;
        }
        public String getSourceLocation() {
            return this.sourceLocation;
        }

        public ListChunksResponseBodyItems setTitlePath(String titlePath) {
            this.titlePath = titlePath;
            return this;
        }
        public String getTitlePath() {
            return this.titlePath;
        }

        public ListChunksResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
