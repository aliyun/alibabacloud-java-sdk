// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ProcessProtectedOriginalResponseBody extends TeaModel {
    /**
     * <p>Returns SUCCESS if the request succeeds, or the corresponding error code if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The current asset and its processing status.</p>
     */
    @NameInMap("data")
    public ProcessProtectedOriginalResponseBodyData data;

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
     * <p>Indicates whether the request is successful. A value of true indicates that the processing task is accepted. Query the publishedResultAvailable field of the asset to check whether the processing result is published.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ProcessProtectedOriginalResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ProcessProtectedOriginalResponseBody self = new ProcessProtectedOriginalResponseBody();
        return TeaModel.build(map, self);
    }

    public ProcessProtectedOriginalResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ProcessProtectedOriginalResponseBody setData(ProcessProtectedOriginalResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ProcessProtectedOriginalResponseBodyData getData() {
        return this.data;
    }

    public ProcessProtectedOriginalResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ProcessProtectedOriginalResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ProcessProtectedOriginalResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ProcessProtectedOriginalResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules self = new ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class ProcessProtectedOriginalResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level for splitting. This field is required when the strategy is BY_HEADING, and the value ranges from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence splitting. Documents without headings fall back to intelligent splitting. This field is ignored for other strategies and is verified by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size, which ranges from 1 to 6,000 characters. This follows the character length metric of EB and is not the number of tokens. If this field is omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap size in characters. This field takes effect only when the strategy is BY_LENGTH. The default value is 0. The valid value must be greater than or equal to 0 and less than the effective maxChunkSize. The size after overlapping must not exceed the maximum chunk size. This field is ignored for other strategies and is verified by the backend based on the strategy.</p>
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
        public ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This field is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This field is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static ProcessProtectedOriginalResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ProcessProtectedOriginalResponseBodyDataChunkConfiguration self = new ProcessProtectedOriginalResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration setPreprocessRules(ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public ProcessProtectedOriginalResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class ProcessProtectedOriginalResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. Internal task identifiers, stacks, or storage addresses are not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The masked error summary that can be displayed to users.</p>
         * 
         * <strong>example:</strong>
         * <p>File parsing failed</p>
         */
        @NameInMap("message")
        public String message;

        public static ProcessProtectedOriginalResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            ProcessProtectedOriginalResponseBodyDataLastError self = new ProcessProtectedOriginalResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public ProcessProtectedOriginalResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ProcessProtectedOriginalResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class ProcessProtectedOriginalResponseBodyDataMetadata extends TeaModel {
        /**
         * <p>The field name declared in metadataSchema. It must be unique within the same request. Fixed value and system variable fields are generated by the server and cannot be overwritten by customers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The string parsed according to the schema type. If omitted or empty during upload, it indicates that no value is assigned and the schema fills it. In UpdateAsset, omitting, null, or an empty string indicates that the key is deleted, and unsubmitted keys remain unchanged. For DATETIME, the value accepts ISO 8601 format with a time zone, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static ProcessProtectedOriginalResponseBodyDataMetadata build(java.util.Map<String, ?> map) throws Exception {
            ProcessProtectedOriginalResponseBodyDataMetadata self = new ProcessProtectedOriginalResponseBodyDataMetadata();
            return TeaModel.build(map, self);
        }

        public ProcessProtectedOriginalResponseBodyDataMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ProcessProtectedOriginalResponseBodyDataMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ProcessProtectedOriginalResponseBodyData extends TeaModel {
        /**
         * <p>The stable ID of the asset. You can specify this ID when you create an asset. If you do not specify assetId but provide clientToken, the platform derives a stable ID based on the resource scope and clientToken. If neither is provided, a new asset is created for each request. If overwrite=true, you can register a new upload session for the same asset, and the old published version continues to be used before the new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The effective chunk configuration used for the current asset processing. The explicit configuration uploaded takes precedence over the knowledge base default values. Subsequent modifications to the knowledge base configuration do not change this snapshot.</p>
         */
        @NameInMap("chunkConfiguration")
        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The total number of chunks in the currently published result. The value is 0 before the first publication. During re-chunking or editing, the published result is still counted.</p>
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
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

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
         * <p>The knowledge base to which the asset belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The masked error of the current upload or processing. It does not contain internal credentials, paths, or run identifiers.</p>
         */
        @NameInMap("lastError")
        public ProcessProtectedOriginalResponseBodyDataLastError lastError;

        /**
         * <p>The complete list of effective metadata key-value pairs, including constants and system variable results. Patches related to retrieval projection do not overwrite old effective values before new results are published.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;department&quot;,&quot;value&quot;:&quot;engineering&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<ProcessProtectedOriginalResponseBodyDataMetadata> metadata;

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
         * <p>The size of the current original file in bytes. This field is not returned before the upload is confirmed. After confirmation, the actual size verified by an OSS HEAD request is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>102400</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        /**
         * <p>The last modification time of the source file in UTC epoch milliseconds. This field is not returned if the time is not provided.</p>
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
         * <p>The URI of the original file source. This is used only for tracing. It does not authorize downloads or trigger server-side fetching.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://source-bucket/path/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>The current upload or processing status of the document. Upload, rebuild, and chunk body editing are all polled by using GetAsset. PENDING indicates that the task is waiting to be processed, PROCESSING indicates that the task is being processed, COMPLETED indicates that the publication is complete, and FAILED indicates that the final processing failed and lastError is returned. This field does not indicate the result of a specific historical request. No readable result is available if the first processing fails. During overwrite upload, rebuild, or editing, and after a failure, the published result remains readable if the enabled and deleted statuses allow it.</p>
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

        public static ProcessProtectedOriginalResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ProcessProtectedOriginalResponseBodyData self = new ProcessProtectedOriginalResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ProcessProtectedOriginalResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public ProcessProtectedOriginalResponseBodyData setChunkConfiguration(ProcessProtectedOriginalResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public ProcessProtectedOriginalResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public ProcessProtectedOriginalResponseBodyData setChunkCount(Integer chunkCount) {
            this.chunkCount = chunkCount;
            return this;
        }
        public Integer getChunkCount() {
            return this.chunkCount;
        }

        public ProcessProtectedOriginalResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public ProcessProtectedOriginalResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ProcessProtectedOriginalResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ProcessProtectedOriginalResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ProcessProtectedOriginalResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public ProcessProtectedOriginalResponseBodyData setLastError(ProcessProtectedOriginalResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public ProcessProtectedOriginalResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public ProcessProtectedOriginalResponseBodyData setMetadata(java.util.List<ProcessProtectedOriginalResponseBodyDataMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<ProcessProtectedOriginalResponseBodyDataMetadata> getMetadata() {
            return this.metadata;
        }

        public ProcessProtectedOriginalResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ProcessProtectedOriginalResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public ProcessProtectedOriginalResponseBodyData setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public ProcessProtectedOriginalResponseBodyData setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public ProcessProtectedOriginalResponseBodyData setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public ProcessProtectedOriginalResponseBodyData setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public ProcessProtectedOriginalResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ProcessProtectedOriginalResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ProcessProtectedOriginalResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
