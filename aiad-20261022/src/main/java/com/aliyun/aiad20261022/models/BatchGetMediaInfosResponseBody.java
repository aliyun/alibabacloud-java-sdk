// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class BatchGetMediaInfosResponseBody extends TeaModel {
    /**
     * <p>未能返回详情的媒资 ID 列表。</p>
     */
    @NameInMap("IgnoredList")
    public java.util.List<String> ignoredList;

    /**
     * <p>媒资详情列表。</p>
     */
    @NameInMap("MediaInfos")
    public java.util.List<BatchGetMediaInfosResponseBodyMediaInfos> mediaInfos;

    /**
     * <p>本次请求标识。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>成功响应固定为 true</p>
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
         * <p>水印媒资封面地址，可能省略。</p>
         */
        @NameInMap("CoverUrl")
        public String coverUrl;

        /**
         * <p>水印失败的展示错误信息。</p>
         */
        @NameInMap("DisplayErrorMessage")
        public String displayErrorMessage;

        /**
         * <p>时长，毫秒。水印媒资可用且对应信息存在时返回。</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>水印失败的公共错误码，仅失败时返回。</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>水印失败的公共英文错误信息。</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>水印媒资文件名。</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>文件大小，字节。水印媒资可用且对应信息存在时返回。</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>水印文件临时访问地址，仅可用时返回，失效后重新查询。</p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>像素高度。水印媒资可用且对应信息存在时返回。</p>
         */
        @NameInMap("Height")
        public Long height;

        /**
         * <p>水印媒资 ID；仅水印任务成功且原始/水印媒资均可用时返回。</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>水印媒资类型，使用媒资服务的返回值。</p>
         */
        @NameInMap("MediaType")
        public String mediaType;

        /**
         * <p>水印交付状态：PROCESSING 处理中、SUCCESS 可用、FAILED 失败；与外层原始媒资状态独立。</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>水印媒资展示标题。</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>像素宽度。水印媒资可用且对应信息存在时返回。</p>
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
         * <p>封面临时访问地址。</p>
         */
        @NameInMap("CoverUrl")
        public String coverUrl;

        /**
         * <p>创建时间，Unix 毫秒时间戳。 单位毫秒（宽高不在此列）。</p>
         */
        @NameInMap("CreationTime")
        public Long creationTime;

        /**
         * <p>媒体或灵感时长，毫秒。 单位毫秒（宽高不在此列）。</p>
         */
        @NameInMap("DurationMs")
        public Long durationMs;

        /**
         * <p>可见动态元数据；默认仅允许的产品字段，不是任意内部元数据。</p>
         */
        @NameInMap("DynamicMetadata")
        public java.util.Map<String, String> dynamicMetadata;

        /**
         * <p>文件名；媒资查询结果中为可下载名称。</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>文件大小，字节。</p>
         */
        @NameInMap("FileSize")
        public Long fileSize;

        /**
         * <p>文件临时访问地址；不要视为永久 URL，失效后重新查询。</p>
         */
        @NameInMap("FileUrl")
        public String fileUrl;

        /**
         * <p>像素高度；尚未探测完成时可能为空。</p>
         */
        @NameInMap("Height")
        public Long height;

        /**
         * <p>媒资业务 ID。</p>
         */
        @NameInMap("MediaId")
        public String mediaId;

        /**
         * <p>媒体类型；模型配置使用 image/video，媒资返回值以实际上游为准。</p>
         */
        @NameInMap("MediaType")
        public String mediaType;

        /**
         * <p>来源类型；取值按对应模块定义。</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>状态；不同模块的枚举见状态说明。</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>展示标题；媒资改名时不带扩展名。</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>独立水印处理信息。POP 保留外层原始媒资并附带本对象；水印功能关闭或没有映射记录时省略。本对象的成功或失败不改变原任务计费结算。</p>
         */
        @NameInMap("Watermark")
        public BatchGetMediaInfosResponseBodyMediaInfosWatermark watermark;

        /**
         * <p>像素宽度；尚未探测完成时可能为空。</p>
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
