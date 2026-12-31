// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListKnowledgeBasesResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The actual HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The list of knowledge bases returned on the current page.</p>
     */
    @NameInMap("items")
    public java.util.List<ListKnowledgeBasesResponseBodyItems> items;

    /**
     * <p>The page size used for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The description of the data masking result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The token used to retrieve the next page of results. Pass the nextToken value from the previous response as is to continue pagination. An empty value indicates the end of pagination.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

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

    /**
     * <p>The total number of knowledge bases in the current workspace. Pagination ends when nextToken is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListKnowledgeBasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListKnowledgeBasesResponseBody self = new ListKnowledgeBasesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListKnowledgeBasesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListKnowledgeBasesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListKnowledgeBasesResponseBody setItems(java.util.List<ListKnowledgeBasesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListKnowledgeBasesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListKnowledgeBasesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListKnowledgeBasesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListKnowledgeBasesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListKnowledgeBasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListKnowledgeBasesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListKnowledgeBasesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules extends TeaModel {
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

        public static ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules self = new ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level. This parameter is required for BY_HEADING. Valid values: 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size. Valid values: 1 to 6000 characters. This value follows the character length metric of EB and is not the token count. If omitted, the server default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap size in characters. This parameter takes effect only for BY_LENGTH. Default value: 0. Valid values: greater than or equal to 0 and less than the effective maxChunkSize. The chunk length after overlapping must not exceed the maximum chunk length. This parameter is ignored for other strategies and validated by the backend based on the strategy.</p>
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
        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. Required and non-empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The saved chunking strategy. Valid values:</p>
         * <ul>
         * <li>AUTO: automatic chunking.</li>
         * <li>BY_SEPARATOR: chunking by separator.</li>
         * <li>BY_LENGTH: chunking by length. This value is returned only for backward compatibility with historical configurations.</li>
         * <li>BY_HEADING: chunking by heading. This value is returned only for backward compatibility with historical configurations.
         * Only AUTO and BY_SEPARATOR are accepted when creating or updating configurations.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static ListKnowledgeBasesResponseBodyItemsChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsChunkConfiguration self = new ListKnowledgeBasesResponseBodyItemsChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setPreprocessRules(ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsEncryption extends TeaModel {
        /**
         * <p>The version of the verified coverage list.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-customer-envelope-index-v1</p>
         */
        @NameInMap("coverageVersion")
        public String coverageVersion;

        /**
         * <p>The key status returned by the current key probe. Valid values: AVAILABLE, ACCESS_DENIED, KEY_DISABLED, KEY_PENDING_DELETION, KEY_NOT_FOUND, and DEPENDENCY_UNAVAILABLE. If real-time probing is not performed, the value is PENDING_VERIFICATION.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("keyStatus")
        public String keyStatus;

        /**
         * <p>The masked key ID returned for identification purposes only.</p>
         * 
         * <strong>example:</strong>
         * <p>****b1c2d3</p>
         */
        @NameInMap("maskedKeyId")
        public String maskedKeyId;

        /**
         * <p>The encryption mode. Valid values:</p>
         * <ul>
         * <li>NONE: resource-level KMS encryption is not enabled.</li>
         * <li>PLATFORM_MANAGED: platform-managed encryption.</li>
         * <li>CUSTOMER_MANAGED: customer-managed key.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CUSTOMER_MANAGED</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>Indicates whether protected processing is enabled for the resource. The key is still verified before processing.</p>
         */
        @NameInMap("protectedProcessingEnabled")
        public Boolean protectedProcessingEnabled;

        /**
         * <p>Indicates whether you can query published versions of the knowledge base through existing search endpoints. This is independent of the verification status of physical encryption for index replicas.</p>
         */
        @NameInMap("protectedSearchEnabled")
        public Boolean protectedSearchEnabled;

        /**
         * <p>The encryption coverage scope. This field is omitted in NONE mode. Valid values:</p>
         * <ul>
         * <li>UNVERIFIED: coverage to be verified.</li>
         * <li>ORIGINALS_ONLY: original files.</li>
         * <li>ORIGINALS_AND_PROCESSING: original files and processed artifacts.</li>
         * <li>OTS_BASE_TABLES_AND_OSS_BUCKET: default encryption configuration for OTS base tables and OSS buckets.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ORIGINALS_ONLY</p>
         */
        @NameInMap("scope")
        public String scope;

        public static ListKnowledgeBasesResponseBodyItemsEncryption build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsEncryption self = new ListKnowledgeBasesResponseBodyItemsEncryption();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setProtectedProcessingEnabled(Boolean protectedProcessingEnabled) {
            this.protectedProcessingEnabled = protectedProcessingEnabled;
            return this;
        }
        public Boolean getProtectedProcessingEnabled() {
            return this.protectedProcessingEnabled;
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setProtectedSearchEnabled(Boolean protectedSearchEnabled) {
            this.protectedSearchEnabled = protectedSearchEnabled;
            return this;
        }
        public Boolean getProtectedSearchEnabled() {
            return this.protectedSearchEnabled;
        }

        public ListKnowledgeBasesResponseBodyItemsEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsLastError extends TeaModel {
        /**
         * <p>The stable product error code. Internal task identifiers, stack traces, or storage addresses are not returned.</p>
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

        public static ListKnowledgeBasesResponseBodyItemsLastError build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsLastError self = new ListKnowledgeBasesResponseBodyItemsLastError();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ListKnowledgeBasesResponseBodyItemsLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMetadataSchema extends TeaModel {
        /**
         * <p>The name of the metadata field for the knowledge base in the workspace. It must be unique within the same schema and cannot occupy system control fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The field type. Valid values: STRING, LONG, DOUBLE, BOOLEAN, and DATETIME. Uploaded and updated string values are parsed by the backend based on this type. Nested objects are not accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The fixed value or system variable name. The following variables are supported: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. DOCUMENT_* refers to the original asset in this operation, and the variable names are retained for EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>The value mode. Valid values: CONSTANT and SYSTEM_VARIABLE. CONSTANT indicates a constant: a fixed value is used when the value is not empty, and the value is assigned during upload if not configured. SYSTEM_VARIABLE indicates that the value is generated by the system and cannot be overwritten by customers. The schema cannot be modified after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static ListKnowledgeBasesResponseBodyItemsMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMetadataSchema self = new ListKnowledgeBasesResponseBodyItemsMetadataSchema();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public ListKnowledgeBasesResponseBodyItemsMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodalAudio extends TeaModel {
        /**
         * <p>The audio chunking strategy. Valid values:</p>
         * <ul>
         * <li>AUTO: automatically chunks audio based on speech content.</li>
         * <li>FIXED_DURATION: chunks audio by a fixed duration.
         * Default value: AUTO.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The audio chunk duration in seconds. Valid values: 1 to 600. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not specify this parameter for automatic chunking.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static ListKnowledgeBasesResponseBodyItemsMultimodalAudio build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodalAudio self = new ListKnowledgeBasesResponseBodyItemsMultimodalAudio();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalAudio setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalAudio setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodalImage extends TeaModel {
        /**
         * <p>The image slicing strategy. AUTO indicates automatic slicing by the system. SINGLE_IMAGE indicates one slice per image. Default value in intelligent mode: AUTO. Default value in custom mode: SINGLE_IMAGE.</p>
         * 
         * <strong>example:</strong>
         * <p>SINGLE_IMAGE</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The image embedding dimension. If omitted, it is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The embedding model shared by embedded images in documents and independent images. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static ListKnowledgeBasesResponseBodyItemsMultimodalImage build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodalImage self = new ListKnowledgeBasesResponseBodyItemsMultimodalImage();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalImage setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalImage setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalImage setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules extends TeaModel {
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

        public static ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules self = new ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level used for splitting. This parameter takes effect only when the strategy is BY_HEADING. Valid values: 1 to 6. Headings with a level number less than or equal to this value are used as chunk boundaries.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum number of characters per chunk. Valid values: 1 to 6000. Default value: 512.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The number of overlapping characters between adjacent chunks. This parameter takes effect only when the strategy is BY_LENGTH. The value must be greater than or equal to 0 and less than maxChunkSize. Default value: 0.</p>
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
        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. Required and non-empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The chunking strategy. Default value: AUTO, which indicates automatic chunking based on content. BY_SEPARATOR indicates chunking based on a separator.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration self = new ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration setPreprocessRules(ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodalText extends TeaModel {
        /**
         * <p>The text chunking configuration. Automatic chunking is used by default. Modifications apply to newly uploaded or reprocessed documents.</p>
         */
        @NameInMap("chunkConfiguration")
        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration chunkConfiguration;

        /**
         * <p>The text embedding dimension. Default value: 1024. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The text embedding model. Optional in custom mode. Default value: text-embedding-v4. Omit this parameter in intelligent mode. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static ListKnowledgeBasesResponseBodyItemsMultimodalText build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodalText self = new ListKnowledgeBasesResponseBodyItemsMultimodalText();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalText setChunkConfiguration(ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodalTextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalText setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalText setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodalVideo extends TeaModel {
        /**
         * <p>The video chunking strategy. Valid values:</p>
         * <ul>
         * <li>AUTO: automatically chunks video based on content.</li>
         * <li>FIXED_DURATION: chunks video by a fixed duration, with the last chunk retaining the remaining duration.
         * Default value: AUTO.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The image embedding dimension. If omitted, it is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The embedding model used for video chunk frames. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        /**
         * <p>The video chunk duration in seconds. Valid values: 1 to 600. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not specify this parameter for automatic chunking.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static ListKnowledgeBasesResponseBodyItemsMultimodalVideo build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodalVideo self = new ListKnowledgeBasesResponseBodyItemsMultimodalVideo();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalVideo setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalVideo setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalVideo setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodalVideo setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsMultimodal extends TeaModel {
        /**
         * <p>The file types allowed for upload. If multimodal capabilities are disabled, only DOCUMENT is allowed. If multimodal capabilities are enabled and this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, or [&quot;IMAGE&quot;] to allow only independent images. When multimodal capabilities are enabled and document upload is allowed, not selecting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actual file types allowed for upload.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
         */
        @NameInMap("assetTypes")
        public java.util.List<String> assetTypes;

        /**
         * <p>The audio processing configuration. Settings can be specified only when AUDIO uploads are allowed. A text embedding model is used after audio transcription. Omit this parameter to use the default configurations.</p>
         */
        @NameInMap("audio")
        public ListKnowledgeBasesResponseBodyItemsMultimodalAudio audio;

        /**
         * <p>Specifies whether to enable multimodal capabilities. Default value: false. If set to false, only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and independent media are supported. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The image processing configuration. It applies to both embedded images in documents and independent images. Omit the image parameter to use the default configurations.</p>
         */
        @NameInMap("image")
        public ListKnowledgeBasesResponseBodyItemsMultimodalImage image;

        /**
         * <p>The text embedding model, dimension, and chunking configuration in custom mode. It can be omitted during creation. This field is not returned in intelligent mode.</p>
         */
        @NameInMap("text")
        public ListKnowledgeBasesResponseBodyItemsMultimodalText text;

        /**
         * <p>The video processing configuration. Settings can be specified only when VIDEO uploads are allowed. Omit this parameter to use the default configurations.</p>
         */
        @NameInMap("video")
        public ListKnowledgeBasesResponseBodyItemsMultimodalVideo video;

        public static ListKnowledgeBasesResponseBodyItemsMultimodal build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsMultimodal self = new ListKnowledgeBasesResponseBodyItemsMultimodal();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodal setAssetTypes(java.util.List<String> assetTypes) {
            this.assetTypes = assetTypes;
            return this;
        }
        public java.util.List<String> getAssetTypes() {
            return this.assetTypes;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodal setAudio(ListKnowledgeBasesResponseBodyItemsMultimodalAudio audio) {
            this.audio = audio;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodalAudio getAudio() {
            return this.audio;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodal setImage(ListKnowledgeBasesResponseBodyItemsMultimodalImage image) {
            this.image = image;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodalImage getImage() {
            return this.image;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodal setText(ListKnowledgeBasesResponseBodyItemsMultimodalText text) {
            this.text = text;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodalText getText() {
            return this.text;
        }

        public ListKnowledgeBasesResponseBodyItemsMultimodal setVideo(ListKnowledgeBasesResponseBodyItemsMultimodalVideo video) {
            this.video = video;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodalVideo getVideo() {
            return this.video;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItemsSearchConfiguration extends TeaModel {
        /**
         * <p>The search mode. Valid values:</p>
         * <ul>
         * <li>KEYWORD: keyword retrieve.</li>
         * <li>VECTOR: vector retrieve.</li>
         * <li>HYBRID: hybrid retrieve.
         * The request configuration takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The fusion algorithm. This parameter takes effect only for HYBRID search. Valid values:</p>
         * <ul>
         * <li>RRF: reciprocal rank fusion.</li>
         * <li>WEIGHTED: weighted normalization fusion.
         * Default value: RRF.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether reranking is enabled. This parameter applies to all three search modes. The request configuration overrides this configuration when explicitly specified. If neither is configured, the value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>The reranking model. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request configuration takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>The k parameter for RRF. The value must be greater than 0. Default value: 60.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>The default number of results to return. Maximum value: 100. The request configuration takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of returned results may be less than this value after permission and published version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED fusion. Default value: 0.7. The keyword path weight is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static ListKnowledgeBasesResponseBodyItemsSearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItemsSearchConfiguration self = new ListKnowledgeBasesResponseBodyItemsSearchConfiguration();
            return TeaModel.build(map, self);
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class ListKnowledgeBasesResponseBodyItems extends TeaModel {
        /**
         * <p>The default chunking configuration with resolved default values. This configuration affects only subsequently uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        @Deprecated
        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration chunkConfiguration;

        /**
         * <p>The configuration mode selected during creation. AUTO indicates intelligent configuration, and CUSTOM indicates custom configuration. The configuration mode cannot be changed after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("configurationMode")
        public String configurationMode;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Product documentation</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The vector dimensions that actually take effect. Default value: 1024. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        @Deprecated
        public Integer embeddingDimension;

        /**
         * <p>The name of the model that actually takes effect. It cannot be modified after creation. Default value: text-embedding-v4.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        @Deprecated
        public String embeddingModel;

        /**
         * <p>The encryption configuration of the knowledge base. To query the real-time key usage status, call GetKnowledgeBase.</p>
         */
        @NameInMap("encryption")
        public ListKnowledgeBasesResponseBodyItemsEncryption encryption;

        /**
         * <p>The stable knowledge base ID generated by the platform. It is persistently bound to the tenantId and workspaceId. Queries and modifications must verify all three identifiers simultaneously. Access based solely on the ID is not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The desensitized error summary when a lifecycle operation fails.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastError")
        public ListKnowledgeBasesResponseBodyItemsLastError lastError;

        /**
         * <p>The metadata schema determined during creation. It cannot be modified after creation and includes constant or system variable configurations.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<ListKnowledgeBasesResponseBodyItemsMetadataSchema> metadataSchema;

        /**
         * <p>In intelligent mode, only the multimodal switch enabled and the actually allowed file types assetTypes are returned. In custom mode, text configuration is returned through multimodal.text, and the enabled image, audio, and video configurations are returned. When creating a knowledge base, if any of embeddingModel, embeddingDimension, or chunkConfiguration is passed at the top level, the response also returns these three items at the top level. Updates do not change the return location.</p>
         */
        @NameInMap("multimodal")
        public ListKnowledgeBasesResponseBodyItemsMultimodal multimodal;

        /**
         * <p>The display name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The region where the knowledge base resides. This is consistent with the associated workspace and maintained by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The default search configuration with resolved platform default values. This configuration can be overridden by a single search request.</p>
         */
        @NameInMap("searchConfiguration")
        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration searchConfiguration;

        /**
         * <p>The lifecycle status. You can call GetKnowledgeBase and ListKnowledgeBases to query the creation progress. Creating indicates that the knowledge base is being created, Active indicates that the creation succeeded, and CreateFailed indicates that the creation failed. The deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion request is accepted, GetKnowledgeBase returns that the resource does not exist, ListKnowledgeBases no longer displays the resource, and the backend continues the cleanup process. For the cause of a creation failure, see lastError.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The read-only tenant ownership. It is resolved by Magic based on the trusted gateway call identity and bound during creation. It matches the tenant of the associated workspace. Client specification or modification is not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The creation time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The AgentCore workspace to which the resource belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-001</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static ListKnowledgeBasesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListKnowledgeBasesResponseBodyItems self = new ListKnowledgeBasesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public ListKnowledgeBasesResponseBodyItems setChunkConfiguration(ListKnowledgeBasesResponseBodyItemsChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public ListKnowledgeBasesResponseBodyItems setConfigurationMode(String configurationMode) {
            this.configurationMode = configurationMode;
            return this;
        }
        public String getConfigurationMode() {
            return this.configurationMode;
        }

        public ListKnowledgeBasesResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListKnowledgeBasesResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        @Deprecated
        public ListKnowledgeBasesResponseBodyItems setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        @Deprecated
        public ListKnowledgeBasesResponseBodyItems setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public ListKnowledgeBasesResponseBodyItems setEncryption(ListKnowledgeBasesResponseBodyItemsEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsEncryption getEncryption() {
            return this.encryption;
        }

        public ListKnowledgeBasesResponseBodyItems setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public ListKnowledgeBasesResponseBodyItems setLastError(ListKnowledgeBasesResponseBodyItemsLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsLastError getLastError() {
            return this.lastError;
        }

        public ListKnowledgeBasesResponseBodyItems setMetadataSchema(java.util.List<ListKnowledgeBasesResponseBodyItemsMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<ListKnowledgeBasesResponseBodyItemsMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public ListKnowledgeBasesResponseBodyItems setMultimodal(ListKnowledgeBasesResponseBodyItemsMultimodal multimodal) {
            this.multimodal = multimodal;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsMultimodal getMultimodal() {
            return this.multimodal;
        }

        public ListKnowledgeBasesResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListKnowledgeBasesResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListKnowledgeBasesResponseBodyItems setSearchConfiguration(ListKnowledgeBasesResponseBodyItemsSearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public ListKnowledgeBasesResponseBodyItemsSearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public ListKnowledgeBasesResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListKnowledgeBasesResponseBodyItems setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public ListKnowledgeBasesResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListKnowledgeBasesResponseBodyItems setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
