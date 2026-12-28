// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the knowledge base that has entered the creation process, including the tenant ownership, status, and lastError. You can call the GetKnowledgeBase or ListKnowledgeBases operation to query the creation result.</p>
     */
    @NameInMap("data")
    public CreateKnowledgeBaseResponseBodyData data;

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

    public static CreateKnowledgeBaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseResponseBody self = new CreateKnowledgeBaseResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateKnowledgeBaseResponseBody setData(CreateKnowledgeBaseResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateKnowledgeBaseResponseBodyData getData() {
        return this.data;
    }

    public CreateKnowledgeBaseResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateKnowledgeBaseResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateKnowledgeBaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateKnowledgeBaseResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules self = new CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>Required for BY_HEADING, ranging from 1 to 6. Headings with a level less than or equal to this value are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraphs or sentences. Documents without headings fall back to intelligent chunking. Ignored for other strategies and validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>Ranges from 1 to 6000 characters. Uses the character length metric of EB, not the token count. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Takes effect only for BY_LENGTH, in characters. Default value: 0. Valid values must be greater than or equal to 0 and less than the effective maxChunkSize, ensuring the length does not exceed the maximum chunk size after overlapping. Ignored for other strategies and validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules before chunking.</p>
         */
        @NameInMap("preprocessRules")
        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. Matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Returns the saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when creating or updating configurations in the initial phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CreateKnowledgeBaseResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataChunkConfiguration self = new CreateKnowledgeBaseResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setPreprocessRules(CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataEncryption extends TeaModel {
        /**
         * <p>The version of the verified coverage list.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-customer-envelope-index-v1</p>
         */
        @NameInMap("coverageVersion")
        public String coverageVersion;

        /**
         * <p>The status of the key based on the current key probe. Valid values: AVAILABLE, ACCESS_DENIED, KEY_DISABLED, KEY_PENDING_DELETION, KEY_NOT_FOUND, and DEPENDENCY_UNAVAILABLE. If real-time probing is not performed, the value is PENDING_VERIFICATION.</p>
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
         * <p>NONE indicates that resource-level KMS encryption is not enabled, PLATFORM_MANAGED indicates platform-managed encryption, and CUSTOMER_MANAGED indicates customer-managed keys.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOMER_MANAGED</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>Specifies whether protected processing is enabled for the resource. The key is still verified before processing.</p>
         */
        @NameInMap("protectedProcessingEnabled")
        public Boolean protectedProcessingEnabled;

        /**
         * <p>Specifies whether the published version of the knowledge base can be queried through existing search endpoints. This is independent of the verification status for the physical encryption of index replicas.</p>
         */
        @NameInMap("protectedSearchEnabled")
        public Boolean protectedSearchEnabled;

        /**
         * <p>This field is omitted in NONE mode. UNVERIFIED indicates that the coverage is pending verification. ORIGINALS_ONLY indicates original files. ORIGINALS_AND_PROCESSING indicates original files and processed artifacts. OTS_BASE_TABLES_AND_OSS_BUCKET indicates the default encryption configuration for OTS base tables and OSS buckets.</p>
         * 
         * <strong>example:</strong>
         * <p>ORIGINALS_ONLY</p>
         */
        @NameInMap("scope")
        public String scope;

        public static CreateKnowledgeBaseResponseBodyDataEncryption build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataEncryption self = new CreateKnowledgeBaseResponseBodyDataEncryption();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setProtectedProcessingEnabled(Boolean protectedProcessingEnabled) {
            this.protectedProcessingEnabled = protectedProcessingEnabled;
            return this;
        }
        public Boolean getProtectedProcessingEnabled() {
            return this.protectedProcessingEnabled;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setProtectedSearchEnabled(Boolean protectedSearchEnabled) {
            this.protectedSearchEnabled = protectedSearchEnabled;
            return this;
        }
        public Boolean getProtectedSearchEnabled() {
            return this.protectedSearchEnabled;
        }

        public CreateKnowledgeBaseResponseBodyDataEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataLastError extends TeaModel {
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

        public static CreateKnowledgeBaseResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataLastError self = new CreateKnowledgeBaseResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CreateKnowledgeBaseResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMetadataSchema extends TeaModel {
        /**
         * <p>The name of the metadata field for the knowledge base in the workspace. It must be unique within the same schema and cannot occupy system-controlled fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The type of the field. Valid values: STRING, LONG, DOUBLE, BOOLEAN, and DATETIME. Uploaded and updated string values are parsed by the backend according to this type. Nested objects are not accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The fixed value or system variable name. The following variables are retained: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. DOCUMENT_* refers to the original asset in this operation, and the variable names are retained for EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>CONSTANT indicates a constant. If the value is not empty, a fixed value is used. If no value is configured, the value is assigned during upload. SYSTEM_VARIABLE indicates that the value is generated by the system and cannot be overwritten by the customer. The value mode cannot be modified after the schema is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static CreateKnowledgeBaseResponseBodyDataMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMetadataSchema self = new CreateKnowledgeBaseResponseBodyDataMetadataSchema();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public CreateKnowledgeBaseResponseBodyDataMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodalAudio extends TeaModel {
        /**
         * <p>AUTO slices audio automatically based on speech content. FIXED_DURATION slices audio by fixed duration. Default value: AUTO.</p>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>An integer from 1 to 600, in seconds. Required only when chunkStrategy is set to FIXED_DURATION. Do not pass this parameter for automatic slicing.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static CreateKnowledgeBaseResponseBodyDataMultimodalAudio build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodalAudio self = new CreateKnowledgeBaseResponseBodyDataMultimodalAudio();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalAudio setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalAudio setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodalImage extends TeaModel {
        /**
         * <p>AUTO allows the system to slice images automatically. SINGLE_IMAGE creates one slice per image. Default value in intelligent mode: AUTO. Default value in custom mode: SINGLE_IMAGE.</p>
         * 
         * <strong>example:</strong>
         * <p>SINGLE_IMAGE</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The embedding model shared by embedded images in documents and standalone images. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static CreateKnowledgeBaseResponseBodyDataMultimodalImage build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodalImage self = new CreateKnowledgeBaseResponseBodyDataMultimodalImage();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalImage setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalImage setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalImage setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules self = new CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration extends TeaModel {
        /**
         * <p>Takes effect only when BY_HEADING is used. The heading level ranges from 1 to 6. Headings with a level number less than or equal to this value are used as chunk boundaries.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum number of characters per chunk ranges from 1 to 6000. Default value: 512.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Takes effect only when BY_LENGTH is used. The number of overlapping characters between adjacent chunks. Valid values: greater than or equal to 0 and less than maxChunkSize. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>The text preprocessing rules before chunking.</p>
         */
        @NameInMap("preprocessRules")
        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. Matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Default value: AUTO, which chunks text automatically based on content. BY_SEPARATOR chunks text by separator.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration self = new CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setPreprocessRules(CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodalText extends TeaModel {
        /**
         * <p>Automatic chunking is used by default. Modifications apply to newly uploaded or reprocessed documents.</p>
         */
        @NameInMap("chunkConfiguration")
        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration chunkConfiguration;

        /**
         * <p>Default value: 1024. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>Optional in custom mode. Default value: text-embedding-v4. Omit this parameter in intelligent mode. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static CreateKnowledgeBaseResponseBodyDataMultimodalText build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodalText self = new CreateKnowledgeBaseResponseBodyDataMultimodalText();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalText setChunkConfiguration(CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalText setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalText setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodalVideo extends TeaModel {
        /**
         * <p>Default value: AUTO. Slices video automatically based on video content. When explicitly set to FIXED_DURATION, slices video by fixed duration, and the last segment retains the remaining duration.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The embedding model used for video slice frames. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        /**
         * <p>Required only when chunkStrategy is set to FIXED_DURATION. An integer from 1 to 600, in seconds. Do not pass this parameter for automatic slicing.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static CreateKnowledgeBaseResponseBodyDataMultimodalVideo build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodalVideo self = new CreateKnowledgeBaseResponseBodyDataMultimodalVideo();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalVideo setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalVideo setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalVideo setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodalVideo setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataMultimodal extends TeaModel {
        /**
         * <p>When multimodal is not enabled, only DOCUMENT is allowed. When enabled, if this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, or [&quot;IMAGE&quot;] to allow only standalone images. When multimodal is enabled and document uploads are allowed, omitting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actual allowed upload types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
         */
        @NameInMap("assetTypes")
        public java.util.List<String> assetTypes;

        /**
         * <p>Settings are available only when AUDIO uploads are allowed. After audio transcription, the text embedding model is used. Omit audio when using the default configurations.</p>
         */
        @NameInMap("audio")
        public CreateKnowledgeBaseResponseBodyDataMultimodalAudio audio;

        /**
         * <p>Default value: false. Only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and standalone media are supported. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>Applies to images embedded in documents and standalone images. Omit image when using the default configurations.</p>
         */
        @NameInMap("image")
        public CreateKnowledgeBaseResponseBodyDataMultimodalImage image;

        /**
         * <p>The text embedding model, dimensions, and chunking configuration in custom mode. This parameter can be omitted during creation. This field is not returned in intelligent mode.</p>
         */
        @NameInMap("text")
        public CreateKnowledgeBaseResponseBodyDataMultimodalText text;

        /**
         * <p>Settings can be configured only when VIDEO uploads are allowed. Omit video when using the default configurations.</p>
         */
        @NameInMap("video")
        public CreateKnowledgeBaseResponseBodyDataMultimodalVideo video;

        public static CreateKnowledgeBaseResponseBodyDataMultimodal build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataMultimodal self = new CreateKnowledgeBaseResponseBodyDataMultimodal();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodal setAssetTypes(java.util.List<String> assetTypes) {
            this.assetTypes = assetTypes;
            return this;
        }
        public java.util.List<String> getAssetTypes() {
            return this.assetTypes;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodal setAudio(CreateKnowledgeBaseResponseBodyDataMultimodalAudio audio) {
            this.audio = audio;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodalAudio getAudio() {
            return this.audio;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodal setImage(CreateKnowledgeBaseResponseBodyDataMultimodalImage image) {
            this.image = image;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodalImage getImage() {
            return this.image;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodal setText(CreateKnowledgeBaseResponseBodyDataMultimodalText text) {
            this.text = text;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodalText getText() {
            return this.text;
        }

        public CreateKnowledgeBaseResponseBodyDataMultimodal setVideo(CreateKnowledgeBaseResponseBodyDataMultimodalVideo video) {
            this.video = video;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodalVideo getVideo() {
            return this.video;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyDataSearchConfiguration extends TeaModel {
        /**
         * <p>KEYWORD indicates keyword retrieve, VECTOR indicates AISearch, and HYBRID indicates hybrid retrieve. The request configuration takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The rank fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only when the search mode is HYBRID. The default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether reranking is enabled by default. This parameter applies to all three search modes. The value explicitly specified in the request overrides this configuration. If neither is specified, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>The reranking model. Supported models include qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The value specified in the request takes precedence over this configuration. If neither is specified, qwen3-rerank is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>The k parameter for RRF. The default value is 60. The value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>The default number of results to return. A maximum of 100 results can be returned. The value specified in the request takes precedence over the knowledge base configuration. If neither is specified, 10 is used. The actual number of returned results may be less than this value after permission and published version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED fusion. The default value is 0.7. The keyword path weight is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static CreateKnowledgeBaseResponseBodyDataSearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyDataSearchConfiguration self = new CreateKnowledgeBaseResponseBodyDataSearchConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class CreateKnowledgeBaseResponseBodyData extends TeaModel {
        /**
         * <p>Specifies whether asset tags can be set and filtered by using the tags parameter of SearchKnowledgeBase.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("assetTagsEnabled")
        public Boolean assetTagsEnabled;

        /**
         * <p>The valid configuration with parsed default values. Affects only subsequently newly uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        @Deprecated
        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The configuration mode selected during creation. AUTO indicates intelligent configuration, and CUSTOM indicates custom configuration. This mode cannot be changed after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("configurationMode")
        public String configurationMode;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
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
         * <p>The encryption configuration of the knowledge base. To query the real-time key status, call GetKnowledgeBase.</p>
         */
        @NameInMap("encryption")
        public CreateKnowledgeBaseResponseBodyDataEncryption encryption;

        /**
         * <p>The stable knowledge base ID generated by the platform. It is persistently bound to the tenantId and workspaceId. Queries and modifications must verify all three identifiers simultaneously. Access based solely on the ID is not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The masked error summary when a lifecycle operation fails.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastError")
        public CreateKnowledgeBaseResponseBodyDataLastError lastError;

        /**
         * <p>The metadata field definition determined during creation. It cannot be modified after creation and includes constant or system variable configurations.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<CreateKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema;

        /**
         * <p>In intelligent mode, only the multimodal switch enabled and the actually allowed file types assetTypes are returned. In custom mode, the text configuration is returned through multimodal.text, and the enabled image, audio, and video configurations are also returned. When creating a knowledge base, if any of embeddingModel, embeddingDimension, or chunkConfiguration is passed at the top level, the response also returns these three items at the top level. Updates do not change the return positions.</p>
         */
        @NameInMap("multimodal")
        public CreateKnowledgeBaseResponseBodyDataMultimodal multimodal;

        /**
         * <p>The display name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The region where the knowledge base is located. This is consistent with the workspace to which it belongs and is maintained by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The effective search configuration with resolved platform default values. This configuration can be overridden by a single search request.</p>
         */
        @NameInMap("searchConfiguration")
        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration;

        /**
         * <p>You can call the GetKnowledgeBase and ListKnowledgeBases operations to query the creation progress. Creating indicates that the knowledge base is being created. Active indicates that the creation is successful. CreateFailed indicates that the creation failed. The deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion is accepted, GetKnowledgeBase returns that the resource does not exist, and ListKnowledgeBases no longer displays the resource while the backend continues the cleanup process. For the cause of a creation failure, see lastError.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The read-only tenant ownership. It is resolved by Magic based on the trusted gateway call identity and bound during creation. It is consistent with the tenant of the workspace to which the knowledge base belongs. Client-specified values or modifications are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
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

        public static CreateKnowledgeBaseResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseResponseBodyData self = new CreateKnowledgeBaseResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseResponseBodyData setAssetTagsEnabled(Boolean assetTagsEnabled) {
            this.assetTagsEnabled = assetTagsEnabled;
            return this;
        }
        public Boolean getAssetTagsEnabled() {
            return this.assetTagsEnabled;
        }

        @Deprecated
        public CreateKnowledgeBaseResponseBodyData setChunkConfiguration(CreateKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CreateKnowledgeBaseResponseBodyData setConfigurationMode(String configurationMode) {
            this.configurationMode = configurationMode;
            return this;
        }
        public String getConfigurationMode() {
            return this.configurationMode;
        }

        public CreateKnowledgeBaseResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CreateKnowledgeBaseResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        @Deprecated
        public CreateKnowledgeBaseResponseBodyData setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        @Deprecated
        public CreateKnowledgeBaseResponseBodyData setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public CreateKnowledgeBaseResponseBodyData setEncryption(CreateKnowledgeBaseResponseBodyDataEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataEncryption getEncryption() {
            return this.encryption;
        }

        public CreateKnowledgeBaseResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public CreateKnowledgeBaseResponseBodyData setLastError(CreateKnowledgeBaseResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public CreateKnowledgeBaseResponseBodyData setMetadataSchema(java.util.List<CreateKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<CreateKnowledgeBaseResponseBodyDataMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public CreateKnowledgeBaseResponseBodyData setMultimodal(CreateKnowledgeBaseResponseBodyDataMultimodal multimodal) {
            this.multimodal = multimodal;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataMultimodal getMultimodal() {
            return this.multimodal;
        }

        public CreateKnowledgeBaseResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeBaseResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateKnowledgeBaseResponseBodyData setSearchConfiguration(CreateKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public CreateKnowledgeBaseResponseBodyDataSearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public CreateKnowledgeBaseResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateKnowledgeBaseResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public CreateKnowledgeBaseResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public CreateKnowledgeBaseResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
