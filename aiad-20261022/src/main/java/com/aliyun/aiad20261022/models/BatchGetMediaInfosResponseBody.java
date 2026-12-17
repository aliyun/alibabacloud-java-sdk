// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class BatchGetMediaInfosResponseBody extends TeaModel {
    /**
     * <p>The IDs of the media assets whose details are not returned in this request. The request can still be successful even if some IDs appear in this list.</p>
     */
    @NameInMap("IgnoredList")
    public java.util.List<String> ignoredList;

    /**
     * <p>The media assets whose details can be returned, arranged in the relative order of the request. If the same visible media asset is requested multiple times, the corresponding duplicates appear in the result.</p>
     */
    @NameInMap("MediaInfos")
    public java.util.List<BatchGetMediaInfosResponseBodyMediaInfos> mediaInfos;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7C05EDF2-AC7B-5CD7-85D6-B8D8AD10A1D4</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the query is successful. If the value is true, some media assets may still be listed in IgnoredList.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static BatchGetMediaInfosResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchGetMediaInfosResponseBody self = new BatchGetMediaInfosResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchGetMediaInfosResponseBody setIgnoredList(java.util.List<String> ignoredList) {
        this.ignoredList = ignoredList;
        return this;
    }
    public java.util.List<String> getIgnoredList() {
        return this.ignoredList;
    }

    public BatchGetMediaInfosResponseBody setMediaInfos(java.util.List<BatchGetMediaInfosResponseBodyMediaInfos> mediaInfos) {
        this.mediaInfos = mediaInfos;
        return this;
    }
    public java.util.List<BatchGetMediaInfosResponseBodyMediaInfos> getMediaInfos() {
        return this.mediaInfos;
    }

    public BatchGetMediaInfosResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchGetMediaInfosResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BatchGetMediaInfosResponseBodyMediaInfosWatermark extends TeaModel {
        /**
         * <p>The cover URL of the watermarked media asset. This may be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce06002.jpg">https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce06002.jpg</a></p>
         */
        @NameInMap("CoverUrl")
        public String coverUrl;

        /**
         * <p>The display error message for watermark failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Resource not found</p>
         */
        @NameInMap("DisplayErrorMessage")
        public String displayErrorMessage;

        /**
         * <p>The duration of the watermarked version in milliseconds. This is returned when the watermark is available and the duration is obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>The common error code for watermark failure. This is returned only when the watermark processing fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The common English error message for watermark failure.</p>
         * 
         * <strong>example:</strong>
         * <p>The requested resource was not found</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The recommended download file name for the watermarked version. This is returned when the watermarked version is available.</p>
         * 
         * <strong>example:</strong>
         * <p>Travel Mug New Product Display.mp4</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The file size in bytes. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>2814080</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>The temporary access URL of the watermarked file. This is returned only when it is available. Query it again after it expires.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/fe3b2ee26aa271f1b3b1861cdce06002.mp4">https://cdn.example.com/assets/fe3b2ee26aa271f1b3b1861cdce06002.mp4</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The height in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        @NameInMap("Height")
        public Long height;

        /**
         * <p>The ID of the watermarked media asset. This is returned only when the watermark task is successful and both the original and watermarked media assets are available.</p>
         * 
         * <strong>example:</strong>
         * <p>fe3b2ee26aa271f1b3b1861cdce06002</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The media type of the watermarked version.</p>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        @NameInMap("MediaType")
        public String mediaType;

        /**
         * <p>The watermark status. <code>PROCESSING</code> indicates that the watermark is being processed, <code>SUCCESS</code> indicates that the watermark is available, and <code>FAILED</code> indicates that the watermark processing failed.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The display title of the watermarked media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>Travel Mug New Product Display</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The width in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>1280</p>
         */
        @NameInMap("Width")
        public Long width;

        public static BatchGetMediaInfosResponseBodyMediaInfosWatermark build(java.util.Map<String, ?> map) throws Exception {
            BatchGetMediaInfosResponseBodyMediaInfosWatermark self = new BatchGetMediaInfosResponseBodyMediaInfosWatermark();
            return TeaModel.build(map, self);
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setCoverUrl(String coverUrl) {
            this.coverUrl = coverUrl;
            return this;
        }
        public String getCoverUrl() {
            return this.coverUrl;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setDisplayErrorMessage(String displayErrorMessage) {
            this.displayErrorMessage = displayErrorMessage;
            return this;
        }
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setHeight(Long height) {
            this.height = height;
            return this;
        }
        public Long getHeight() {
            return this.height;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setMediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }
        public String getMediaType() {
            return this.mediaType;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public BatchGetMediaInfosResponseBodyMediaInfosWatermark setWidth(Long width) {
            this.width = width;
            return this;
        }
        public Long getWidth() {
            return this.width;
        }

    }

    public static class BatchGetMediaInfosResponseBodyMediaInfos extends TeaModel {
        /**
         * <p>The temporary access URL of the media asset cover. This is provided when the media asset status is Normal and a cover exists.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d54926602.jpg">https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d54926602.jpg</a></p>
         */
        @NameInMap("CoverUrl")
        public String coverUrl;

        /**
         * <p>The creation time. It is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1894003200000</p>
         */
        @NameInMap("CreationTime")
        public Long creationTime;

        /**
         * <p>The duration of the media asset in milliseconds. This can be empty if no duration is available.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>The additional attributes of the media asset. You can read the asset type through MediaAssetType, such as Image or Video. If this attribute is missing, treat it as a null value.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("DynamicMetadata")
        public java.util.Map<String, String> dynamicMetadata;

        /**
         * <p>The recommended file name for downloading, which usually consists of the display title and the file extension.</p>
         * 
         * <strong>example:</strong>
         * <p>Travel Mug New Product Display.mp4</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The file size in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>2949120</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>The temporary access URL of the media asset file. This is provided only when the media asset status is Normal and an available URL exists. You can query it again after the URL expires.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/d493ec9b612371f1b3e6bb9d54926602.mp4">https://cdn.example.com/assets/d493ec9b612371f1b3e6bb9d54926602.mp4</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The height in pixels. This may be empty if detection is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>720</p>
         */
        @NameInMap("Height")
        public Long height;

        /**
         * <p>The business ID of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>d493ec9b612371f1b3e6bb9d54926602</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The media type, such as <code>image</code> or <code>video</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>video</p>
         */
        @NameInMap("MediaType")
        public String mediaType;

        /**
         * <p>The source of the media asset. For example, LocalUpload indicates local upload, RemoteImport indicates import by URL, and Generation indicates output from a generation task.</p>
         * 
         * <strong>example:</strong>
         * <p>Generation</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The current status of the media asset. For example, Normal indicates normal, Uploading indicates uploading, Processing indicates processing, and Blocked indicates restricted. For returned media assets that are not in the Normal status, the file URL, cover URL, and watermark information are unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The display title. The extension is not included when the media asset is renamed.</p>
         * 
         * <strong>example:</strong>
         * <p>Travel Mug New Product Display</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>Returned when the original media asset is available and watermark processing information exists. If the status is PROCESSING, you can query it later. If the status is SUCCESS, you can read the watermarked version. If the status is FAILED, you can view the error message.</p>
         */
        @NameInMap("Watermark")
        public BatchGetMediaInfosResponseBodyMediaInfosWatermark watermark;

        /**
         * <p>The width in pixels. This may be empty if detection is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1280</p>
         */
        @NameInMap("Width")
        public Long width;

        public static BatchGetMediaInfosResponseBodyMediaInfos build(java.util.Map<String, ?> map) throws Exception {
            BatchGetMediaInfosResponseBodyMediaInfos self = new BatchGetMediaInfosResponseBodyMediaInfos();
            return TeaModel.build(map, self);
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setCoverUrl(String coverUrl) {
            this.coverUrl = coverUrl;
            return this;
        }
        public String getCoverUrl() {
            return this.coverUrl;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setCreationTime(Long creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public Long getCreationTime() {
            return this.creationTime;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setDynamicMetadata(java.util.Map<String, String> dynamicMetadata) {
            this.dynamicMetadata = dynamicMetadata;
            return this;
        }
        public java.util.Map<String, String> getDynamicMetadata() {
            return this.dynamicMetadata;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setHeight(Long height) {
            this.height = height;
            return this;
        }
        public Long getHeight() {
            return this.height;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setMediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }
        public String getMediaType() {
            return this.mediaType;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setWatermark(BatchGetMediaInfosResponseBodyMediaInfosWatermark watermark) {
            this.watermark = watermark;
            return this;
        }
        public BatchGetMediaInfosResponseBodyMediaInfosWatermark getWatermark() {
            return this.watermark;
        }

        public BatchGetMediaInfosResponseBodyMediaInfos setWidth(Long width) {
            this.width = width;
            return this;
        }
        public Long getWidth() {
            return this.width;
        }

    }

}
