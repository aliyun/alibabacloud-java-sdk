// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetMediaInfoResponseBody extends TeaModel {
    /**
     * <p>The details of the media asset.</p>
     */
    @NameInMap("MediaInfo")
    public GetMediaInfoResponseBodyMediaInfo mediaInfo;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>A799AB26-A957-53AB-8ECE-3EE8365A9759</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. The value is <code>true</code> if the request is successful.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetMediaInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMediaInfoResponseBody self = new GetMediaInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMediaInfoResponseBody setMediaInfo(GetMediaInfoResponseBodyMediaInfo mediaInfo) {
        this.mediaInfo = mediaInfo;
        return this;
    }
    public GetMediaInfoResponseBodyMediaInfo getMediaInfo() {
        return this.mediaInfo;
    }

    public GetMediaInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMediaInfoResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetMediaInfoResponseBodyMediaInfoWatermark extends TeaModel {
        /**
         * <p>The cover URL of the watermarked media asset. This may be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce01201/cover.jpg">https://cdn.example.com/previews/fe3b2ee26aa271f1b3b1861cdce01201/cover.jpg</a></p>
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
         * <p>The duration, in milliseconds. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>The common error code for watermark failure. This is returned only when the processing fails.</p>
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
         * <p>The file name of the watermarked media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>travel-cup.png</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The size of the file, in bytes. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>245760</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>The temporary access URL of the watermarked file. This is returned only when the file is available. Query it again after it expires.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/2030/01/07/08/image/fe3b2ee26aa271f1b3b1861cdce01201.png">https://cdn.example.com/assets/2030/01/07/08/image/fe3b2ee26aa271f1b3b1861cdce01201.png</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The height in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Height")
        public Long height;

        /**
         * <p>The ID of the watermarked media asset. This is returned only when the watermark task is successful and both the original and watermarked media assets are available.</p>
         * 
         * <strong>example:</strong>
         * <p>fe3b2ee26aa271f1b3b1861cdce01201</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The media type of the watermarked version.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("MediaType")
        public String mediaType;

        /**
         * <p>The watermark processing status. PROCESSING indicates that the watermark is being processed. SUCCESS indicates that the watermark is ready. FAILED indicates that the processing failed.</p>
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
         * <p>New travel mug product display</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The width in pixels. This is returned when the watermarked media asset is available and the corresponding information exists.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Width")
        public Long width;

        public static GetMediaInfoResponseBodyMediaInfoWatermark build(java.util.Map<String, ?> map) throws Exception {
            GetMediaInfoResponseBodyMediaInfoWatermark self = new GetMediaInfoResponseBodyMediaInfoWatermark();
            return TeaModel.build(map, self);
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setCoverUrl(String coverUrl) {
            this.coverUrl = coverUrl;
            return this;
        }
        public String getCoverUrl() {
            return this.coverUrl;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setDisplayErrorMessage(String displayErrorMessage) {
            this.displayErrorMessage = displayErrorMessage;
            return this;
        }
        public String getDisplayErrorMessage() {
            return this.displayErrorMessage;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setHeight(Long height) {
            this.height = height;
            return this;
        }
        public Long getHeight() {
            return this.height;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setMediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }
        public String getMediaType() {
            return this.mediaType;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public GetMediaInfoResponseBodyMediaInfoWatermark setWidth(Long width) {
            this.width = width;
            return this;
        }
        public Long getWidth() {
            return this.width;
        }

    }

    public static class GetMediaInfoResponseBodyMediaInfo extends TeaModel {
        /**
         * <p>The temporary access URL of the cover image.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d5492a201/cover.jpg">https://cdn.example.com/previews/d493ec9b612371f1b3e6bb9d5492a201/cover.jpg</a></p>
         */
        @NameInMap("CoverUrl")
        public String coverUrl;

        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1894003200000</p>
         */
        @NameInMap("CreationTime")
        public Long creationTime;

        /**
         * <p>The duration of the media or inspiration, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>5000</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>The additional attributes of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("DynamicMetadata")
        public java.util.Map<String, String> dynamicMetadata;

        /**
         * <p>The file name. In the media asset query result, this is the downloadable name.</p>
         * 
         * <strong>example:</strong>
         * <p>travel-cup.png</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>The size of the file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>245760</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>The temporary access URL of the file. Do not treat this as a permanent URL. Query it again after it expires.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png">https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</a></p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>The height in pixels. This value may be empty if media probing is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Height")
        public Long height;

        /**
         * <p>The business ID of the media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>d493ec9b612371f1b3e6bb9d5492a201</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>The media type, such as <code>image</code> or <code>video</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>image</p>
         */
        @NameInMap("MediaType")
        public String mediaType;

        /**
         * <p>The source type. Valid values are defined by the corresponding module.</p>
         * 
         * <strong>example:</strong>
         * <p>LocalUpload</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The current status.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The display title. The file name extension is not included when the media asset is renamed.</p>
         * 
         * <strong>example:</strong>
         * <p>New travel mug product display</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>The watermark processing status and available watermark version information. This is provided when watermark information is available. The outer <code>MediaId</code> identifies the original media asset.</p>
         */
        @NameInMap("Watermark")
        public GetMediaInfoResponseBodyMediaInfoWatermark watermark;

        /**
         * <p>The width in pixels. This value may be empty if media probing is not completed.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("Width")
        public Long width;

        public static GetMediaInfoResponseBodyMediaInfo build(java.util.Map<String, ?> map) throws Exception {
            GetMediaInfoResponseBodyMediaInfo self = new GetMediaInfoResponseBodyMediaInfo();
            return TeaModel.build(map, self);
        }

        public GetMediaInfoResponseBodyMediaInfo setCoverUrl(String coverUrl) {
            this.coverUrl = coverUrl;
            return this;
        }
        public String getCoverUrl() {
            return this.coverUrl;
        }

        public GetMediaInfoResponseBodyMediaInfo setCreationTime(Long creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public Long getCreationTime() {
            return this.creationTime;
        }

        public GetMediaInfoResponseBodyMediaInfo setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public GetMediaInfoResponseBodyMediaInfo setDynamicMetadata(java.util.Map<String, String> dynamicMetadata) {
            this.dynamicMetadata = dynamicMetadata;
            return this;
        }
        public java.util.Map<String, String> getDynamicMetadata() {
            return this.dynamicMetadata;
        }

        public GetMediaInfoResponseBodyMediaInfo setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetMediaInfoResponseBodyMediaInfo setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public GetMediaInfoResponseBodyMediaInfo setFileUrl(String fileUrl) {
            this.fileUrl = fileUrl;
            return this;
        }
        public String getFileUrl() {
            return this.fileUrl;
        }

        public GetMediaInfoResponseBodyMediaInfo setHeight(Long height) {
            this.height = height;
            return this;
        }
        public Long getHeight() {
            return this.height;
        }

        public GetMediaInfoResponseBodyMediaInfo setMediaId(String mediaId) {
            this.mediaId = mediaId;
            return this;
        }
        public String getMediaId() {
            return this.mediaId;
        }

        public GetMediaInfoResponseBodyMediaInfo setMediaType(String mediaType) {
            this.mediaType = mediaType;
            return this;
        }
        public String getMediaType() {
            return this.mediaType;
        }

        public GetMediaInfoResponseBodyMediaInfo setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public GetMediaInfoResponseBodyMediaInfo setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMediaInfoResponseBodyMediaInfo setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public GetMediaInfoResponseBodyMediaInfo setWatermark(GetMediaInfoResponseBodyMediaInfoWatermark watermark) {
            this.watermark = watermark;
            return this;
        }
        public GetMediaInfoResponseBodyMediaInfoWatermark getWatermark() {
            return this.watermark;
        }

        public GetMediaInfoResponseBodyMediaInfo setWidth(Long width) {
            this.width = width;
            return this;
        }
        public Long getWidth() {
            return this.width;
        }

    }

}
