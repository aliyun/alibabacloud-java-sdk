// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteAssetUploadResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The asset management properties, actual file size, source, metadata, chunking configuration, and processing status after the upload is confirmed. Acceptance does not mean that the new result is published. Poll the status by calling GetAsset until it reaches COMPLETED or FAILED. For the cause of failure, see lastError.</p>
     */
    @NameInMap("data")
    public CompleteAssetUploadResponseBodyData data;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the redacted result.</p>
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

    public static CompleteAssetUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CompleteAssetUploadResponseBody self = new CompleteAssetUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CompleteAssetUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CompleteAssetUploadResponseBody setData(CompleteAssetUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CompleteAssetUploadResponseBodyData getData() {
        return this.data;
    }

    public CompleteAssetUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CompleteAssetUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CompleteAssetUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CompleteAssetUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
        /**
         * <p>Specifies whether to remove URLs and email addresses during parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("removeUrlsAndEmails")
        public Boolean removeUrlsAndEmails;

        /**
         * <p>Specifies whether to replace consecutive spaces, line breaks, and tabs with a single space.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("replaceConsecutiveWhitespace")
        public Boolean replaceConsecutiveWhitespace;

        public static CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules self = new CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CompleteAssetUploadResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>Required when the strategy is BY_HEADING. Valid values range from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence splitting. Documents without headings fall back to intelligent splitting. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size ranges from 1 to 6,000 characters. This value follows the character length metric of EB and is not the number of tokens. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Effective only when the strategy is BY_LENGTH. The unit is characters, and the default value is 0. A valid value must be greater than or equal to 0 and less than the effective maxChunkSize. The total length after overlapping must not exceed the maximum chunk size. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules applied before splitting.</p>
         */
        @NameInMap("preprocessRules")
        public CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. The separator is matched as a whole literal string without using regular expressions. This parameter is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when creating or updating configurations in the current phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CompleteAssetUploadResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CompleteAssetUploadResponseBodyDataChunkConfiguration self = new CompleteAssetUploadResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CompleteAssetUploadResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CompleteAssetUploadResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CompleteAssetUploadResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CompleteAssetUploadResponseBodyDataChunkConfiguration setPreprocessRules(CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CompleteAssetUploadResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CompleteAssetUploadResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CompleteAssetUploadResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CompleteAssetUploadResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. This code does not return internal task IDs, stack traces, or storage addresses.</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The redacted error summary that can be displayed to users.</p>
         * 
         * <strong>example:</strong>
         * <p>File parsing failed</p>
         */
        @NameInMap("message")
        public String message;

        public static CompleteAssetUploadResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            CompleteAssetUploadResponseBodyDataLastError self = new CompleteAssetUploadResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public CompleteAssetUploadResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CompleteAssetUploadResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class CompleteAssetUploadResponseBodyDataMetadata extends TeaModel {
        /**
         * <p>The field name declared in metadataSchema. This name must be unique within the same request. Fixed values and system variable fields are generated by the server and cannot be overwritten by customers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The string parsed based on the schema type. If omitted or set to null during upload, the value is considered unassigned and is populated by the schema. In the UpdateAsset operation, omitting the field, setting it to null, or providing an empty string deletes the key. Unsubmitted keys remain unchanged. For the DATETIME type, the accepted formats are ISO 8601 with time zone, yyyy-MM-dd HH:mm:ss, and yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static CompleteAssetUploadResponseBodyDataMetadata build(java.util.Map<String, ?> map) throws Exception {
            CompleteAssetUploadResponseBodyDataMetadata self = new CompleteAssetUploadResponseBodyDataMetadata();
            return TeaModel.build(map, self);
        }

        public CompleteAssetUploadResponseBodyDataMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CompleteAssetUploadResponseBodyDataMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CompleteAssetUploadResponseBodyData extends TeaModel {
        /**
         * <p>The stable ID of the asset. You can specify this ID when creating an asset. If assetId is not specified but clientToken is provided, the platform stably derives the ID based on the resource scope and clientToken. If neither is provided, a new asset is created for each request. Setting overwrite=true allows you to register a new upload session for the same asset, and the previously published version continues to be used until the new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>当前已发布的音频片段数量。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("audioChunkCount")
        public Integer audioChunkCount;

        /**
         * <p>The effective chunking configuration used for processing this asset. Explicitly uploaded configurations take precedence over the default knowledge base values. Subsequent modifications to the knowledge base configuration do not change this snapshot.</p>
         */
        @NameInMap("chunkConfiguration")
        public CompleteAssetUploadResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The total number of chunks in the currently published result. This value is 0 before the first publication. During re-chunking or editing, it still counts the published result.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("chunkCount")
        public Integer chunkCount;

        /**
         * <p>The MIME type of the uploaded original file for this asset.</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>音频或视频总时长，单位为毫秒。</p>
         * 
         * <strong>example:</strong>
         * <p>3600000</p>
         */
        @NameInMap("durationMs")
        public Long durationMs;

        /**
         * <p>Specifies whether the asset is enabled. If disabled, the asset does not participate in regular viewing, retrieval, and downloading. Management APIs are still controlled by management permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The file name of the currently uploaded original file. Modifying the display name does not change this value.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>当前已发布结果中独立图片和文档内嵌图片的切片数。无已发布图片时为 0。</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("imageChunkCount")
        public Integer imageChunkCount;

        /**
         * <p>The ID of the knowledge base to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The redacted error for the current upload or processing. This error does not contain internal credentials, paths, or run IDs.</p>
         */
        @NameInMap("lastError")
        public CompleteAssetUploadResponseBodyDataLastError lastError;

        /**
         * <p>The complete list of effective metadata key-value pairs, including constants and system variable results. Patches related to retrieval projection do not overwrite the old effective values until the new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;department&quot;,&quot;value&quot;:&quot;engineering&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<CompleteAssetUploadResponseBodyDataMetadata> metadata;

        /**
         * <p>The default name is the uploaded file name. You can modify the display name by calling UpdateAsset.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Indicates whether the published result is available. This value is true if a published version exists and the asset is neither disabled nor deleted. This value may still be true if re-chunking or editing fails, and is false if the first processing fails.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publishedResultAvailable")
        public Boolean publishedResultAvailable;

        /**
         * <p>The size of the current original file in bytes. This value is not returned before the upload is confirmed. After confirmation, the actual size verified by the OSS HEAD request is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>102400</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        /**
         * <p>The last modification time of the source file in UTC epoch milliseconds. This value is not returned if it is not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>1793066400000</p>
         */
        @NameInMap("sourceModifiedTime")
        public Long sourceModifiedTime;

        /**
         * <p>The import channel of the asset, such as UPLOAD or OSS. This value is recorded by the platform based on the trusted access path and is not used to grant access permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOAD</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The URI of the original source. This value is used only for tracing. It does not grant download authorization or trigger server-side fetching.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://source-bucket/path/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>The current upload or processing status of the document. Upload, rebuild, and chunk body editing are all polled through GetAsset. PENDING indicates waiting for processing, PROCESSING indicates processing, COMPLETED indicates that the publication is finished, and FAILED indicates a final failure with lastError returned. This status does not represent the result of a specific historical request. No readable result is available if the first processing fails. During overwrite upload, rebuild, or editing, and after a failure, the published result remains readable if the enabled and deletion statuses allow it.</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>当前已发布的资产标签，未打标签时为空数组。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>已发布的视频片段数量，代表帧不单独计数。</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("videoChunkCount")
        public Integer videoChunkCount;

        /**
         * <p>The workspace to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-001</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static CompleteAssetUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CompleteAssetUploadResponseBodyData self = new CompleteAssetUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CompleteAssetUploadResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public CompleteAssetUploadResponseBodyData setAudioChunkCount(Integer audioChunkCount) {
            this.audioChunkCount = audioChunkCount;
            return this;
        }
        public Integer getAudioChunkCount() {
            return this.audioChunkCount;
        }

        public CompleteAssetUploadResponseBodyData setChunkConfiguration(CompleteAssetUploadResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CompleteAssetUploadResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CompleteAssetUploadResponseBodyData setChunkCount(Integer chunkCount) {
            this.chunkCount = chunkCount;
            return this;
        }
        public Integer getChunkCount() {
            return this.chunkCount;
        }

        public CompleteAssetUploadResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public CompleteAssetUploadResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CompleteAssetUploadResponseBodyData setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public CompleteAssetUploadResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CompleteAssetUploadResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public CompleteAssetUploadResponseBodyData setImageChunkCount(Integer imageChunkCount) {
            this.imageChunkCount = imageChunkCount;
            return this;
        }
        public Integer getImageChunkCount() {
            return this.imageChunkCount;
        }

        public CompleteAssetUploadResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public CompleteAssetUploadResponseBodyData setLastError(CompleteAssetUploadResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public CompleteAssetUploadResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public CompleteAssetUploadResponseBodyData setMetadata(java.util.List<CompleteAssetUploadResponseBodyDataMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<CompleteAssetUploadResponseBodyDataMetadata> getMetadata() {
            return this.metadata;
        }

        public CompleteAssetUploadResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CompleteAssetUploadResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public CompleteAssetUploadResponseBodyData setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public CompleteAssetUploadResponseBodyData setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public CompleteAssetUploadResponseBodyData setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public CompleteAssetUploadResponseBodyData setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public CompleteAssetUploadResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CompleteAssetUploadResponseBodyData setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public CompleteAssetUploadResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public CompleteAssetUploadResponseBodyData setVideoChunkCount(Integer videoChunkCount) {
            this.videoChunkCount = videoChunkCount;
            return this;
        }
        public Integer getVideoChunkCount() {
            return this.videoChunkCount;
        }

        public CompleteAssetUploadResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
