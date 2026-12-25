// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateAssetResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The management attributes, chunking configuration snapshot, and processing status. Metadata is returned based on the effective view. Patches that affect retrieval return the previous effective values until asynchronous publishing is complete. Acceptance does not indicate that the new result is published. Poll the status in GetAsset until it reaches COMPLETED or FAILED. For the cause of failure, refer to lastError.</p>
     */
    @NameInMap("data")
    public UpdateAssetResponseBodyData data;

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
     * <p>The request ID.</p>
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

    public static UpdateAssetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAssetResponseBody self = new UpdateAssetResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAssetResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateAssetResponseBody setData(UpdateAssetResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateAssetResponseBodyData getData() {
        return this.data;
    }

    public UpdateAssetResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateAssetResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateAssetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateAssetResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules self = new UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class UpdateAssetResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>Required for the BY_HEADING strategy. The value ranges from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This field is ignored for other strategies and is validated by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size ranges from 1 to 6000 characters. This follows the character length metric of EB and is not the number of tokens. If omitted, the server default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Valid only for the BY_LENGTH strategy. The unit is characters, and the default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The total length after overlapping must not exceed the maximum chunk size. This field is ignored for other strategies and is validated by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules applied before chunking.</p>
         */
        @NameInMap("preprocessRules")
        public UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. The separator is matched as a whole literal string without using regular expressions. This field is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. When creating or updating a configuration in the first phase, only AUTO and BY_SEPARATOR are accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static UpdateAssetResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetResponseBodyDataChunkConfiguration self = new UpdateAssetResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateAssetResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public UpdateAssetResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public UpdateAssetResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public UpdateAssetResponseBodyDataChunkConfiguration setPreprocessRules(UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public UpdateAssetResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public UpdateAssetResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public UpdateAssetResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateAssetResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. It does not return internal task identifiers, call stacks, or storage addresses.</p>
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

        public static UpdateAssetResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetResponseBodyDataLastError self = new UpdateAssetResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public UpdateAssetResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public UpdateAssetResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class UpdateAssetResponseBodyDataMetadata extends TeaModel {
        /**
         * <p>The name of the field declared in metadataSchema. The field name must be unique within the same request. Fixed value and system variable fields are generated by the server and cannot be overwritten by customers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The string parsed according to the schema type. If omitted or empty during upload, it indicates that no value is assigned and the field is populated by the schema. In UpdateAsset, if the value is omitted, null, or an empty string, the key is deleted. Unsubmitted keys remain unchanged. For DATETIME, ISO 8601 format with time zone, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateAssetResponseBodyDataMetadata build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetResponseBodyDataMetadata self = new UpdateAssetResponseBodyDataMetadata();
            return TeaModel.build(map, self);
        }

        public UpdateAssetResponseBodyDataMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public UpdateAssetResponseBodyDataMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateAssetResponseBodyData extends TeaModel {
        /**
         * <p>The stable ID of the asset. You can specify this ID when creating an asset. If assetId is not specified but clientToken is provided, the platform stably derives the ID based on the resource scope and clientToken. If neither is provided, a new asset is created for each request. Setting overwrite=true allows you to register a new upload session for the same asset, and the previously published version continues to be used until the new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The number of currently published audio chunks.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("audioChunkCount")
        public Integer audioChunkCount;

        /**
         * <p>The effective chunking configuration used for the current asset processing. Explicitly uploaded configurations take precedence over the knowledge base default values. Subsequent modifications to the knowledge base configuration do not change this snapshot.</p>
         */
        @NameInMap("chunkConfiguration")
        public UpdateAssetResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The total number of chunks in the currently published result. This value is 0 before the first publishing. During re-chunking or editing, the count still reflects the published result.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("chunkCount")
        public Integer chunkCount;

        /**
         * <p>The MIME type of the uploaded original file for the asset.</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The total duration of the audio or video in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600000</p>
         */
        @NameInMap("durationMs")
        public Long durationMs;

        /**
         * <p>Indicates whether the asset is enabled. If disabled, the asset is excluded from normal viewing, retrieval, and downloading. Management APIs remain subject to management permissions.</p>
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
         * <p>The number of chunks for standalone images and document-embedded images in the currently published result. This value is 0 when no images are published.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("imageChunkCount")
        public Integer imageChunkCount;

        /**
         * <p>The knowledge base to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The data masking error for the current upload or processing. This does not include internal credentials, paths, and run IDs.</p>
         */
        @NameInMap("lastError")
        public UpdateAssetResponseBodyDataLastError lastError;

        /**
         * <p>The complete list of effective metadata key-value pairs, including constants and system variable results. Patches involving retrieval projections do not overwrite previous effective values until new results are published.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;department&quot;,&quot;value&quot;:&quot;engineering&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<UpdateAssetResponseBodyDataMetadata> metadata;

        /**
         * <p>The display name of the asset. By default, the uploaded file name is used. You can modify the display name by calling UpdateAsset.</p>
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
         * <p>The import channel of the asset, such as UPLOAD or OSS. This is recorded by the platform based on the trusted access path and is not used to grant access permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOAD</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The URI of the original source. This is used only for tracing, does not authorize downloads, and does not trigger server-side fetching.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://source-bucket/path/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>The current upload or processing status of the document. Poll GetAsset for upload, rebuild, and chunk text editing operations. PENDING indicates waiting for processing, PROCESSING indicates processing in progress, COMPLETED indicates that publishing is complete, and FAILED indicates a final failure with the cause returned in lastError. This does not represent the result of a specific historical request. No readable result is available if the first processing fails. During overwrite upload, rebuild, or editing, and after a failure, the published result remains readable if the enabled and deletion statuses allow it.</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The currently published tags of the asset. This is an empty array if no tags are added.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The number of published video chunks. Representative frames are not counted separately.</p>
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

        public static UpdateAssetResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateAssetResponseBodyData self = new UpdateAssetResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateAssetResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public UpdateAssetResponseBodyData setAudioChunkCount(Integer audioChunkCount) {
            this.audioChunkCount = audioChunkCount;
            return this;
        }
        public Integer getAudioChunkCount() {
            return this.audioChunkCount;
        }

        public UpdateAssetResponseBodyData setChunkConfiguration(UpdateAssetResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public UpdateAssetResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public UpdateAssetResponseBodyData setChunkCount(Integer chunkCount) {
            this.chunkCount = chunkCount;
            return this;
        }
        public Integer getChunkCount() {
            return this.chunkCount;
        }

        public UpdateAssetResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public UpdateAssetResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateAssetResponseBodyData setDurationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }
        public Long getDurationMs() {
            return this.durationMs;
        }

        public UpdateAssetResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateAssetResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public UpdateAssetResponseBodyData setImageChunkCount(Integer imageChunkCount) {
            this.imageChunkCount = imageChunkCount;
            return this;
        }
        public Integer getImageChunkCount() {
            return this.imageChunkCount;
        }

        public UpdateAssetResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public UpdateAssetResponseBodyData setLastError(UpdateAssetResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public UpdateAssetResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public UpdateAssetResponseBodyData setMetadata(java.util.List<UpdateAssetResponseBodyDataMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<UpdateAssetResponseBodyDataMetadata> getMetadata() {
            return this.metadata;
        }

        public UpdateAssetResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateAssetResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public UpdateAssetResponseBodyData setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public UpdateAssetResponseBodyData setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public UpdateAssetResponseBodyData setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public UpdateAssetResponseBodyData setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public UpdateAssetResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateAssetResponseBodyData setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

        public UpdateAssetResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public UpdateAssetResponseBodyData setVideoChunkCount(Integer videoChunkCount) {
            this.videoChunkCount = videoChunkCount;
            return this;
        }
        public Integer getVideoChunkCount() {
            return this.videoChunkCount;
        }

        public UpdateAssetResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
