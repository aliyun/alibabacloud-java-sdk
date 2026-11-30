// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetMediaInfoResponseBody extends TeaModel {
    /**
     * <p>媒资详情。</p>
     */
    @NameInMap("MediaInfo")
    public GetMediaInfoResponseBodyMediaInfo mediaInfo;

    /**
     * <p>本次请求标识。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>POP 成功响应固定为 true；由 PopResponseAdvice 在 DTO 外补充。</p>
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
        public GetMediaInfoResponseBodyMediaInfoWatermark watermark;

        /**
         * <p>像素宽度；尚未探测完成时可能为空。</p>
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
