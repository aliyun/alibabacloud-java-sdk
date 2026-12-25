// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetChunkResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the chunk with the specified sequence number in the currently published generation of the asset.</p>
     */
    @NameInMap("data")
    public GetChunkResponseBodyData data;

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

    public static GetChunkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetChunkResponseBody self = new GetChunkResponseBody();
        return TeaModel.build(map, self);
    }

    public GetChunkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetChunkResponseBody setData(GetChunkResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetChunkResponseBodyData getData() {
        return this.data;
    }

    public GetChunkResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetChunkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetChunkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetChunkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetChunkResponseBodyDataLocation extends TeaModel {
        /**
         * <p>The left, top, right, and bottom boundaries relative to the upper-left corner of the page in sequence. This field is omitted when the location cannot be determined.</p>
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
         * <p>The location type. page indicates a page, slide indicates a slide, paragraph indicates a paragraph, image indicates a full image, and time indicates a time interval.</p>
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
         * <p>The 1-based page number. This field is returned only when kind is page.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("page")
        public Integer page;

        /**
         * <p>The width and height in sequence. This field is omitted when the page cannot be located.</p>
         * 
         * <strong>example:</strong>
         * <p>[1200,1600]</p>
         */
        @NameInMap("pageSizePx")
        public java.util.List<Integer> pageSizePx;

        /**
         * <p>The 1-based paragraph number. This field is returned only when kind is paragraph.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("paragraph")
        public Integer paragraph;

        /**
         * <p>The 1-based slide number. This field is returned only when kind is slide.</p>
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

        public static GetChunkResponseBodyDataLocation build(java.util.Map<String, ?> map) throws Exception {
            GetChunkResponseBodyDataLocation self = new GetChunkResponseBodyDataLocation();
            return TeaModel.build(map, self);
        }

        public GetChunkResponseBodyDataLocation setBoxPx(java.util.List<Integer> boxPx) {
            this.boxPx = boxPx;
            return this;
        }
        public java.util.List<Integer> getBoxPx() {
            return this.boxPx;
        }

        public GetChunkResponseBodyDataLocation setEndMs(Long endMs) {
            this.endMs = endMs;
            return this;
        }
        public Long getEndMs() {
            return this.endMs;
        }

        public GetChunkResponseBodyDataLocation setFigure(Integer figure) {
            this.figure = figure;
            return this;
        }
        public Integer getFigure() {
            return this.figure;
        }

        public GetChunkResponseBodyDataLocation setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public GetChunkResponseBodyDataLocation setMatchedFrameMs(Long matchedFrameMs) {
            this.matchedFrameMs = matchedFrameMs;
            return this;
        }
        public Long getMatchedFrameMs() {
            return this.matchedFrameMs;
        }

        public GetChunkResponseBodyDataLocation setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public GetChunkResponseBodyDataLocation setPageSizePx(java.util.List<Integer> pageSizePx) {
            this.pageSizePx = pageSizePx;
            return this;
        }
        public java.util.List<Integer> getPageSizePx() {
            return this.pageSizePx;
        }

        public GetChunkResponseBodyDataLocation setParagraph(Integer paragraph) {
            this.paragraph = paragraph;
            return this;
        }
        public Integer getParagraph() {
            return this.paragraph;
        }

        public GetChunkResponseBodyDataLocation setSlide(Integer slide) {
            this.slide = slide;
            return this;
        }
        public Integer getSlide() {
            return this.slide;
        }

        public GetChunkResponseBodyDataLocation setStartMs(Long startMs) {
            this.startMs = startMs;
            return this;
        }
        public Long getStartMs() {
            return this.startMs;
        }

    }

    public static class GetChunkResponseBodyData extends TeaModel {
        /**
         * <p>The asset to which the chunk belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The 1-based logical sequence number within the published asset. Re-chunking may change the sequence number. You must pass back the chunkToken of this item when editing.</p>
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
         * <p>The opaque token to be passed back as-is during updates. It is verified against the current published result at the beginning of the request. An error is reported if it has expired. It does not follow new results of concurrent publishing after a pure start or stop operation. Do not parse or generate it manually.</p>
         * 
         * <strong>example:</strong>
         * <p>ct-0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("chunkToken")
        public String chunkToken;

        /**
         * <p>The chunk type. TEXT indicates text content, IMAGE indicates a standalone image or an image in a document, and AUDIO and VIDEO indicate audio and video clips. If omitted, it is processed as TEXT.</p>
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
         * <p>The text source. OCR indicates recognized text, CAPTION indicates image captions, OCR_AND_CAPTION indicates a combination of both, ASR indicates transcription, SUBTITLE indicates subtitles, MIXED indicates multiple sources, and NONE indicates no text.</p>
         * 
         * <strong>example:</strong>
         * <p>OCR</p>
         */
        @NameInMap("contentSource")
        public String contentSource;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>Indicates whether the chunk is enabled. Disabled chunks do not participate in retrieval. Administrative permissions are still required for chunk O&amp;M queries.</p>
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
         * <p>The document page number, paragraph, full image, or the start and end time of audio and video.</p>
         */
        @NameInMap("location")
        public GetChunkResponseBodyDataLocation location;

        /**
         * <p>The media access token. Valid for 15 minutes. Users with the agentcore:GetChunkMediaUrl permission for the target knowledge base can pass this token as-is to GetChunkMediaUrl to obtain the signed media URL for the chunk. Query again after it expires.</p>
         * 
         * <strong>example:</strong>
         * <p>mt-example</p>
         */
        @NameInMap("mediaToken")
        public String mediaToken;

        /**
         * <p>Follows the EB location format, such as p.3 for PDF, s.2 for PPT, or the worksheet name for a spreadsheet. The previous location is not returned if manual editing invalidates the mapping.</p>
         * 
         * <strong>example:</strong>
         * <p>p.3</p>
         */
        @NameInMap("sourceLocation")
        public String sourceLocation;

        /**
         * <p>The hierarchical heading path where the chunk is located. This field is not returned if the location cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>Product Guide &gt; Configuration</p>
         */
        @NameInMap("titlePath")
        public String titlePath;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetChunkResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetChunkResponseBodyData self = new GetChunkResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetChunkResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public GetChunkResponseBodyData setChunkSeq(Integer chunkSeq) {
            this.chunkSeq = chunkSeq;
            return this;
        }
        public Integer getChunkSeq() {
            return this.chunkSeq;
        }

        public GetChunkResponseBodyData setChunkSize(Integer chunkSize) {
            this.chunkSize = chunkSize;
            return this;
        }
        public Integer getChunkSize() {
            return this.chunkSize;
        }

        public GetChunkResponseBodyData setChunkToken(String chunkToken) {
            this.chunkToken = chunkToken;
            return this;
        }
        public String getChunkToken() {
            return this.chunkToken;
        }

        public GetChunkResponseBodyData setChunkType(String chunkType) {
            this.chunkType = chunkType;
            return this;
        }
        public String getChunkType() {
            return this.chunkType;
        }

        public GetChunkResponseBodyData setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetChunkResponseBodyData setContentSource(String contentSource) {
            this.contentSource = contentSource;
            return this;
        }
        public String getContentSource() {
            return this.contentSource;
        }

        public GetChunkResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetChunkResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetChunkResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetChunkResponseBodyData setLocation(GetChunkResponseBodyDataLocation location) {
            this.location = location;
            return this;
        }
        public GetChunkResponseBodyDataLocation getLocation() {
            return this.location;
        }

        public GetChunkResponseBodyData setMediaToken(String mediaToken) {
            this.mediaToken = mediaToken;
            return this;
        }
        public String getMediaToken() {
            return this.mediaToken;
        }

        public GetChunkResponseBodyData setSourceLocation(String sourceLocation) {
            this.sourceLocation = sourceLocation;
            return this;
        }
        public String getSourceLocation() {
            return this.sourceLocation;
        }

        public GetChunkResponseBodyData setTitlePath(String titlePath) {
            this.titlePath = titlePath;
            return this;
        }
        public String getTitlePath() {
            return this.titlePath;
        }

        public GetChunkResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
