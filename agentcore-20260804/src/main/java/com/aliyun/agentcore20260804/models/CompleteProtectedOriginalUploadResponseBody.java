// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadResponseBody extends TeaModel {
    /**
     * <p>Returns SUCCESS if the request succeeds, or the corresponding error code if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The registered original asset and its current processing status. ORIGINAL_STORED indicates that the original file is saved but the processing result is not published.</p>
     */
    @NameInMap("data")
    public CompleteProtectedOriginalUploadResponseBodyData data;

    /**
     * <p>The HTTP status code returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The processing result of the request. If the request fails, check the cause based on the code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request. Provide this ID when you troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates that the original file is merged and saved. Call ProcessProtectedOriginal to submit a processing task.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static CompleteProtectedOriginalUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CompleteProtectedOriginalUploadResponseBody self = new CompleteProtectedOriginalUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CompleteProtectedOriginalUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CompleteProtectedOriginalUploadResponseBody setData(CompleteProtectedOriginalUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CompleteProtectedOriginalUploadResponseBodyData getData() {
        return this.data;
    }

    public CompleteProtectedOriginalUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CompleteProtectedOriginalUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CompleteProtectedOriginalUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CompleteProtectedOriginalUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules self = new CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>The heading split level. This parameter is required when the strategy is BY_HEADING and ranges from 1 to 6. Headings at or below this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence splitting. Documents without headings fall back to intelligent splitting. This parameter is ignored for other strategies and is verified by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk length, which ranges from 1 to 6,000 characters. This parameter uses the character length metric of EB and is not the number of tokens. If this parameter is omitted, the server default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap length in characters. This parameter takes effect only when the strategy is BY_LENGTH. The default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The length after overlapping must not exceed the maximum chunk length. This parameter is ignored for other strategies and is verified by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules before splitting.</p>
         */
        @NameInMap("preprocessRules")
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole and does not use regular expressions. This parameter is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunk strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration in the first phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration self = new CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setPreprocessRules(CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. This parameter does not return internal task identifiers, stacks, or storage addresses.</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The desensitized error summary that can be displayed to users.</p>
         * 
         * <strong>example:</strong>
         * <p>File parsing failed</p>
         */
        @NameInMap("message")
        public String message;

        public static CompleteProtectedOriginalUploadResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataLastError self = new CompleteProtectedOriginalUploadResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataMetadata extends TeaModel {
        /**
         * <p>The field name declared in metadataSchema. The field name cannot be duplicated in the same request. Fixed value and system variable fields are generated by the server and cannot be overwritten by customers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The string parsed according to the schema type. If this parameter is omitted or empty during upload, it indicates that no value is assigned and the value is filled by the schema. If this parameter is omitted, null, or an empty string in UpdateAsset, it indicates that the key is deleted. Unsubmitted keys remain unchanged. For DATETIME, ISO 8601 with time zone, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd is accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static CompleteProtectedOriginalUploadResponseBodyDataMetadata build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataMetadata self = new CompleteProtectedOriginalUploadResponseBodyDataMetadata();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyData extends TeaModel {
        /**
         * <p>The stable ID of the asset. You can specify this ID when you create an asset. If assetId is not specified but clientToken is provided, the platform stably derives the ID based on the resource scope and clientToken. If neither is provided, a new asset is created for each request. If overwrite is set to true, a new upload session can be registered for the same asset, and the previously published version continues to be used before the new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The valid chunk configuration used for the current asset processing. The explicitly uploaded configuration takes precedence over the knowledge base default values. Subsequent modifications to the knowledge base configuration do not change this snapshot.</p>
         */
        @NameInMap("chunkConfiguration")
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The total number of chunks in the currently published result. The value is 0 before the first publication. During re-chunking or editing, the published result is still counted.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("chunkCount")
        public Integer chunkCount;

        /**
         * <p>The MIME type of the original file uploaded for the asset.</p>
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
         * <p>Indicates whether the asset is enabled. If the asset is disabled, it does not participate in regular viewing, retrieval, and downloading. Management APIs are still controlled by management permissions.</p>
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
         * <p>The ID of the knowledge base to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The desensitized error of the current upload or processing. This parameter does not contain internal credentials, paths, or run identifiers.</p>
         */
        @NameInMap("lastError")
        public CompleteProtectedOriginalUploadResponseBodyDataLastError lastError;

        /**
         * <p>The complete list of effective metadata key-value pairs, including constants and system variable results. Patches related to retrieval projection do not overwrite old effective values before a new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;department&quot;,&quot;value&quot;:&quot;engineering&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<CompleteProtectedOriginalUploadResponseBodyDataMetadata> metadata;

        /**
         * <p>The name of the asset. By default, the uploaded file name is used. You can call UpdateAsset to modify the display name.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Indicates whether the published result is available. The value is true if a published version exists and the asset is neither disabled nor deleted. The value may still be true if re-chunking or editing fails, and is false if the first processing fails.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publishedResultAvailable")
        public Boolean publishedResultAvailable;

        /**
         * <p>The size of the current original file in bytes. This parameter is not returned before the upload is confirmed. After confirmation, the actual size verified by the OSS HEAD request is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>102400</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        /**
         * <p>The last modification time of the source file in UTC epoch milliseconds. This parameter is not returned if it is not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>1793066400000</p>
         */
        @NameInMap("sourceModifiedTime")
        public Long sourceModifiedTime;

        /**
         * <p>The import channel of the asset, such as UPLOAD or OSS. This parameter is recorded by the platform based on the trusted access path and is not used to grant access permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOAD</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The URI of the original file source. This parameter is used only for tracing. It does not authorize downloads or trigger server-side fetching.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://source-bucket/path/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>The current upload or processing status of the document. Upload, rebuild, and chunk body editing are polled by using GetAsset. PENDING indicates waiting for processing, PROCESSING indicates processing, COMPLETED indicates that the publication is completed, and FAILED indicates that the final processing failed and lastError is returned. This parameter does not indicate the result of a historical request. No readable result is available if the first processing fails. During overwrite upload, rebuild, or editing, and after a failure, the published result remains readable if the enabled and deleted statuses allow.</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The workspace to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-001</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static CompleteProtectedOriginalUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyData self = new CompleteProtectedOriginalUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setChunkConfiguration(CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setChunkCount(Integer chunkCount) {
            this.chunkCount = chunkCount;
            return this;
        }
        public Integer getChunkCount() {
            return this.chunkCount;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setLastError(CompleteProtectedOriginalUploadResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public CompleteProtectedOriginalUploadResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setMetadata(java.util.List<CompleteProtectedOriginalUploadResponseBodyDataMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<CompleteProtectedOriginalUploadResponseBodyDataMetadata> getMetadata() {
            return this.metadata;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
