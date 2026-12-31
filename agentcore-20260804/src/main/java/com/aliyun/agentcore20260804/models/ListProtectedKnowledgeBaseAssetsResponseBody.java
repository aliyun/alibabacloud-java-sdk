// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListProtectedKnowledgeBaseAssetsResponseBody extends TeaModel {
    /**
     * <p>The business status code. SUCCESS is returned if the request succeeds, and the corresponding error code is returned if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The HTTP status code returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The protected assets that are verified and visible on the current page.</p>
     */
    @NameInMap("items")
    public java.util.List<ListProtectedKnowledgeBaseAssetsResponseBodyItems> items;

    /**
     * <p>The page size used for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The processing result of the request. If the request fails, check the cause based on the code parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The token used to continue pagination. Pass this token as is to retrieve the next page. If it is empty, pagination ends. Do not use totalCount to determine the next page. Cross-page snapshots are not guaranteed during concurrent uploads, overwrites, deletions, or status changes.</p>
     * 
     * <strong>example:</strong>
     * <p>asset-020</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request. Provide this ID when troubleshooting issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ListProtectedKnowledgeBaseAssetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListProtectedKnowledgeBaseAssetsResponseBody self = new ListProtectedKnowledgeBaseAssetsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setItems(java.util.List<ListProtectedKnowledgeBaseAssetsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListProtectedKnowledgeBaseAssetsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListProtectedKnowledgeBaseAssetsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules extends TeaModel {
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

        public static ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules self = new ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration extends TeaModel {
        /**
         * <p>The heading split level. This parameter is required when the strategy is BY_HEADING, and the value ranges from 1 to 6. Headings at or below this level are used as boundaries. Deeper headings are kept in the body text. Overlong sections fall back to paragraphs or sentences. Documents without headings fall back to intelligent splitting. It is ignored for other strategies and verified by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk length. The value ranges from 1 to 6000 characters. It follows the character length standard of EB and is not the number of tokens. If omitted, the server default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap length. This parameter takes effect only when the strategy is BY_LENGTH. The unit is characters, and the default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The length after overlapping still does not exceed the maximum chunk length. It is ignored for other strategies and verified by the backend based on the strategy.</p>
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
        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole and does not use regular expressions. It is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when creating or updating configurations in the first phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration self = new ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration setPreprocessRules(ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError extends TeaModel {
        /**
         * <p>The stable product error code. It does not return internal task identifiers, stacks, or storage addresses.</p>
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

        public static ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError build(java.util.Map<String, ?> map) throws Exception {
            ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError self = new ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError();
            return TeaModel.build(map, self);
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata extends TeaModel {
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
         * <p>The string parsed according to the schema type. If omitted or empty during upload, it indicates that no value is assigned and it is filled by the schema. If omitted, null, or an empty string in UpdateAsset, it indicates that the key is deleted, and unsubmitted keys remain unchanged. DATETIME accepts ISO 8601 with time zone, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata build(java.util.Map<String, ?> map) throws Exception {
            ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata self = new ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata();
            return TeaModel.build(map, self);
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListProtectedKnowledgeBaseAssetsResponseBodyItems extends TeaModel {
        /**
         * <p>The stable ID of the asset. You can specify it when creating an asset. If assetId is not specified but clientToken is provided, the platform stably derives it based on the resource scope and clientToken. If neither is provided, a new asset is created for each request. If overwrite is set to true, a new upload session can be registered for the same asset, and the old published version continues to be used before the new result is published.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The effective chunk configuration used for the current asset processing. The explicit configuration uploaded takes precedence over the knowledge base default value. Subsequent modifications to the knowledge base configuration do not change this snapshot.</p>
         */
        @NameInMap("chunkConfiguration")
        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration chunkConfiguration;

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
         * <p>Indicates whether the asset is enabled. If disabled, it is excluded from normal viewing, retrieval, and downloading. Management APIs remain subject to management permissions.</p>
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
         * <p>The desensitized error of the current upload or processing. It does not contain internal credentials, paths, or run identifiers.</p>
         */
        @NameInMap("lastError")
        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError lastError;

        /**
         * <p>The complete list of effective metadata key-value pairs, including constants and system variable results. Patches involving retrieval projections do not overwrite old effective values before new results are published.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;department&quot;,&quot;value&quot;:&quot;engineering&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata> metadata;

        /**
         * <p>The display name of the asset. The default value is the uploaded file name. You can call UpdateAsset to modify the display name.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Indicates whether the published result is available. The value is true if a published version exists and the asset is not disabled or deleted. It may still be true if re-chunking or editing fails, and is false if the first processing fails.</p>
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
         * <p>The import channel of the asset, such as UPLOAD or OSS. It is recorded by the platform based on the trusted access path and is not used to grant access permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOAD</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The URI of the original file source. It is used only for tracing, not for download authorization, and does not trigger server-side fetching.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://source-bucket/path/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>The current upload or processing status of the document. Uploads, rebuilds, and chunk body edits are polled through GetAsset. PENDING indicates waiting for processing, PROCESSING indicates processing, COMPLETED indicates that the publication is complete, and FAILED indicates that the final processing failed and lastError is returned. It does not represent the result of a historical request. There is no readable result if the first processing fails. During overwrite uploads, rebuilds, or edits, and after failures, the published result remains readable if the enabled and deleted statuses allow it.</p>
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

        public static ListProtectedKnowledgeBaseAssetsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListProtectedKnowledgeBaseAssetsResponseBodyItems self = new ListProtectedKnowledgeBaseAssetsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setChunkConfiguration(ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setChunkCount(Integer chunkCount) {
            this.chunkCount = chunkCount;
            return this;
        }
        public Integer getChunkCount() {
            return this.chunkCount;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setLastError(ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public ListProtectedKnowledgeBaseAssetsResponseBodyItemsLastError getLastError() {
            return this.lastError;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setMetadata(java.util.List<ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<ListProtectedKnowledgeBaseAssetsResponseBodyItemsMetadata> getMetadata() {
            return this.metadata;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListProtectedKnowledgeBaseAssetsResponseBodyItems setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
