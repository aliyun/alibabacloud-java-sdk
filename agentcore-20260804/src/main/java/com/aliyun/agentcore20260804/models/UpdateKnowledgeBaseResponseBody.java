// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeBaseResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The updated knowledge base details.</p>
     */
    @NameInMap("data")
    public UpdateKnowledgeBaseResponseBodyData data;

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

    public static UpdateKnowledgeBaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeBaseResponseBody self = new UpdateKnowledgeBaseResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeBaseResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateKnowledgeBaseResponseBody setData(UpdateKnowledgeBaseResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateKnowledgeBaseResponseBodyData getData() {
        return this.data;
    }

    public UpdateKnowledgeBaseResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateKnowledgeBaseResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateKnowledgeBaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateKnowledgeBaseResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules self = new UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>Required under BY_HEADING, with a range of 1 to 6. Headings at or above this level serve as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. Ignored for other strategies and validated by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>Ranges from 1 to 6000 characters, following the character length metric of EB, not the token count. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Applicable only to BY_LENGTH, in characters, with a default of 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize, ensuring the total length after overlapping does not exceed the maximum chunk size. Ignored for other strategies and validated by the backend according to the strategy.</p>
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
        public UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty under BY_SEPARATOR. Matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Returns the saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted in phase 1 when creating or updating configurations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static UpdateKnowledgeBaseResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataChunkConfiguration self = new UpdateKnowledgeBaseResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration setPreprocessRules(UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataEncryption extends TeaModel {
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
         * <p>Valid values: NONE indicates that resource-level KMS encryption is disabled, PLATFORM_MANAGED indicates platform-managed encryption, and CUSTOMER_MANAGED indicates customer-managed keys.</p>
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
         * <p>Indicates whether you can query the published version of the knowledge base through the existing search endpoint. This is independent of the verification status of the physical encryption of the index replica.</p>
         */
        @NameInMap("protectedSearchEnabled")
        public Boolean protectedSearchEnabled;

        /**
         * <p>This field is omitted in NONE mode. Valid values: UNVERIFIED indicates that the coverage is pending verification, ORIGINALS_ONLY indicates original files, ORIGINALS_AND_PROCESSING indicates original files and processed artifacts, and OTS_BASE_TABLES_AND_OSS_BUCKET indicates the default encryption configuration for OTS base tables and OSS buckets.</p>
         * 
         * <strong>example:</strong>
         * <p>ORIGINALS_ONLY</p>
         */
        @NameInMap("scope")
        public String scope;

        public static UpdateKnowledgeBaseResponseBodyDataEncryption build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataEncryption self = new UpdateKnowledgeBaseResponseBodyDataEncryption();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setProtectedProcessingEnabled(Boolean protectedProcessingEnabled) {
            this.protectedProcessingEnabled = protectedProcessingEnabled;
            return this;
        }
        public Boolean getProtectedProcessingEnabled() {
            return this.protectedProcessingEnabled;
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setProtectedSearchEnabled(Boolean protectedSearchEnabled) {
            this.protectedSearchEnabled = protectedSearchEnabled;
            return this;
        }
        public Boolean getProtectedSearchEnabled() {
            return this.protectedSearchEnabled;
        }

        public UpdateKnowledgeBaseResponseBodyDataEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataLastError extends TeaModel {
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

        public static UpdateKnowledgeBaseResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataLastError self = new UpdateKnowledgeBaseResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public UpdateKnowledgeBaseResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMetadataSchema extends TeaModel {
        /**
         * <p>The name of the metadata field for the knowledge base within the workspace. It must be unique within the same schema and cannot occupy system control fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The type of the field. Valid values: STRING, LONG, DOUBLE, BOOLEAN, and DATETIME. Uploaded and updated string values are parsed by the backend based on this type. Nested objects are not accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The fixed value or system variable name. The following system variables are supported: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. In this operation, DOCUMENT_* refers to the original asset, and the variable names are retained for EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>The value mode. Valid values: CONSTANT and SYSTEM_VARIABLE. CONSTANT indicates a constant. If the value is not empty, a fixed value is used. If no value is configured, the value is assigned during upload. SYSTEM_VARIABLE indicates that the value is generated by the system and cannot be overwritten. The value mode cannot be modified after the schema is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static UpdateKnowledgeBaseResponseBodyDataMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMetadataSchema self = new UpdateKnowledgeBaseResponseBodyDataMetadataSchema();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateKnowledgeBaseResponseBodyDataMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateKnowledgeBaseResponseBodyDataMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public UpdateKnowledgeBaseResponseBodyDataMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodalAudio extends TeaModel {
        /**
         * <p>AUTO indicates automatic slicing based on voice content. FIXED_DURATION indicates slicing by fixed duration. Default value: AUTO.</p>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>Valid values: an integer from 1 to 600. Unit: seconds. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not specify this parameter for automatic chunking.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static UpdateKnowledgeBaseResponseBodyDataMultimodalAudio build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodalAudio self = new UpdateKnowledgeBaseResponseBodyDataMultimodalAudio();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalAudio setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalAudio setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodalImage extends TeaModel {
        /**
         * <p>AUTO indicates automatic slicing by the system. SINGLE_IMAGE indicates one slice per image. The default value is AUTO in intelligent mode and SINGLE_IMAGE in custom mode.</p>
         * 
         * <strong>example:</strong>
         * <p>SINGLE_IMAGE</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>If omitted, the value is selected by the system. The current default value is 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The vector model shared by embedded images in documents and independent images. If omitted, the model is selected based on the region where the knowledge base is located. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static UpdateKnowledgeBaseResponseBodyDataMultimodalImage build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodalImage self = new UpdateKnowledgeBaseResponseBodyDataMultimodalImage();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalImage setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalImage setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalImage setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules extends TeaModel {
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

        public static UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules self = new UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration extends TeaModel {
        /**
         * <p>Applicable only to BY_HEADING. The heading level ranges from 1 to 6. Headings with a level number less than or equal to this value serve as chunk boundaries.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum number of characters per chunk ranges from 1 to 6000, with a default of 512.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Applicable only to BY_LENGTH. The number of overlapping characters between adjacent chunks. The value must be greater than or equal to 0 and less than maxChunkSize. Defaults to 0.</p>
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
        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty under BY_SEPARATOR. Matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Defaults to AUTO if omitted, which chunks content automatically. BY_SEPARATOR indicates chunking by separator.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration self = new UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setPreprocessRules(UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodalText extends TeaModel {
        /**
         * <p>Automatic chunking is used by default. Modifications apply to newly uploaded or reprocessed documents.</p>
         */
        @NameInMap("chunkConfiguration")
        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration chunkConfiguration;

        /**
         * <p>Default value: 1024. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>Optional in custom mode. If omitted, the default value is text-embedding-v4. Omit this parameter in intelligent mode. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static UpdateKnowledgeBaseResponseBodyDataMultimodalText build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodalText self = new UpdateKnowledgeBaseResponseBodyDataMultimodalText();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalText setChunkConfiguration(UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalText setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalText setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodalVideo extends TeaModel {
        /**
         * <p>Default value: AUTO, which automatically chunks the video based on its content. If you explicitly specify FIXED_DURATION, the video is chunked by a fixed duration, and the last chunk retains the remaining duration.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>If omitted, the value is selected by the system. The current default value is 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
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
         * <p>This parameter is required only when chunkStrategy is set to FIXED_DURATION. Valid values: an integer from 1 to 600. Unit: seconds. Do not specify this parameter for automatic chunking.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static UpdateKnowledgeBaseResponseBodyDataMultimodalVideo build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodalVideo self = new UpdateKnowledgeBaseResponseBodyDataMultimodalVideo();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalVideo setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalVideo setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalVideo setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodalVideo setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataMultimodal extends TeaModel {
        /**
         * <p>When multimodal is disabled, only DOCUMENT is allowed. When multimodal is enabled and this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, or [&quot;IMAGE&quot;] to allow only independent images. When multimodal is enabled and document upload is allowed, not selecting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actually allowed upload types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
         */
        @NameInMap("assetTypes")
        public java.util.List<String> assetTypes;

        /**
         * <p>Settings can be configured only when AUDIO upload is allowed. The text embedding model is used after audio transcription. Omit audio when using the default configurations.</p>
         */
        @NameInMap("audio")
        public UpdateKnowledgeBaseResponseBodyDataMultimodalAudio audio;

        /**
         * <p>Default value: false. Only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and independent media are supported. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>Applies to embedded images in documents and independent images. Omit image when using the default configurations.</p>
         */
        @NameInMap("image")
        public UpdateKnowledgeBaseResponseBodyDataMultimodalImage image;

        /**
         * <p>The text embedding model, dimension, and chunking configuration in custom mode. It can be omitted during creation. This field is not returned in intelligent mode.</p>
         */
        @NameInMap("text")
        public UpdateKnowledgeBaseResponseBodyDataMultimodalText text;

        /**
         * <p>Settings are available only when VIDEO uploads are allowed. Omit video when using the default configurations.</p>
         */
        @NameInMap("video")
        public UpdateKnowledgeBaseResponseBodyDataMultimodalVideo video;

        public static UpdateKnowledgeBaseResponseBodyDataMultimodal build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataMultimodal self = new UpdateKnowledgeBaseResponseBodyDataMultimodal();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodal setAssetTypes(java.util.List<String> assetTypes) {
            this.assetTypes = assetTypes;
            return this;
        }
        public java.util.List<String> getAssetTypes() {
            return this.assetTypes;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodal setAudio(UpdateKnowledgeBaseResponseBodyDataMultimodalAudio audio) {
            this.audio = audio;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodalAudio getAudio() {
            return this.audio;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodal setImage(UpdateKnowledgeBaseResponseBodyDataMultimodalImage image) {
            this.image = image;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodalImage getImage() {
            return this.image;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodal setText(UpdateKnowledgeBaseResponseBodyDataMultimodalText text) {
            this.text = text;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodalText getText() {
            return this.text;
        }

        public UpdateKnowledgeBaseResponseBodyDataMultimodal setVideo(UpdateKnowledgeBaseResponseBodyDataMultimodalVideo video) {
            this.video = video;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodalVideo getVideo() {
            return this.video;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyDataSearchConfiguration extends TeaModel {
        /**
         * <p>Valid values: KEYWORD for keyword retrieve, VECTOR for AISearch, and HYBRID for hybrid retrieve. The request configuration takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The rank fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only in HYBRID mode. The default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. If explicitly specified in the request, it overrides this configuration. If neither is configured, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>The reranking model. Supported models include qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request parameter takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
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
         * <p>The default number of results to return. A maximum of 100 results can be returned. The request parameter takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of results may be less than this value after filtering by permissions and published versions.</p>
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

        public static UpdateKnowledgeBaseResponseBodyDataSearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyDataSearchConfiguration self = new UpdateKnowledgeBaseResponseBodyDataSearchConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class UpdateKnowledgeBaseResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether asset tags can be configured and used for filtering through the tags parameter of SearchKnowledgeBase.</p>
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
        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The configuration mode selected during creation. AUTO indicates intelligent configuration, and CUSTOM indicates custom configuration. The mode cannot be switched after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("configurationMode")
        public String configurationMode;

        /**
         * <p>The creation time in ISO 8601 format in UTC.</p>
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
        public UpdateKnowledgeBaseResponseBodyDataEncryption encryption;

        /**
         * <p>The stable knowledge base ID generated by the platform. It is persistently bound to the tenantId and workspaceId. Queries and modifications must verify all three identifiers simultaneously. Access based solely on the ID is not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The masked error summary returned when a lifecycle operation fails.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("lastError")
        public UpdateKnowledgeBaseResponseBodyDataLastError lastError;

        /**
         * <p>The metadata field definition. It is determined upon creation and cannot be modified afterwards. It includes constant or system variable configurations.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<UpdateKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema;

        /**
         * <p>In intelligent mode, only the multimodal switch enabled and the actually allowed file types assetTypes are returned. In custom mode, text configurations are returned through multimodal.text, and enabled image, audio, and video configurations are returned. When creating a knowledge base, if any of embeddingModel, embeddingDimension, or chunkConfiguration is passed at the top level, the response also returns these three items at the top level. Updates do not change the return location.</p>
         */
        @NameInMap("multimodal")
        public UpdateKnowledgeBaseResponseBodyDataMultimodal multimodal;

        /**
         * <p>The display name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The region where the knowledge base resides. This is consistent with the workspace to which it belongs and is maintained by the server.</p>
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
        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration;

        /**
         * <p>You can call the GetKnowledgeBase and ListKnowledgeBases operations to query the creation progress. Creating indicates that the knowledge base is being created. Active indicates that the knowledge base is created. CreateFailed indicates that the creation failed. The deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion request is accepted, GetKnowledgeBase returns that the resource does not exist, ListKnowledgeBases no longer displays the resource, and the system continues to clean up the resource in the background. For the cause of a creation failure, see lastError.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The read-only tenant ownership. It is parsed by Magic based on the trusted gateway call identity and bound during creation. It is consistent with the tenant of the workspace to which the resource belongs. Client-specified or modified values are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The creation time in ISO 8601 format in UTC.</p>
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

        public static UpdateKnowledgeBaseResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseResponseBodyData self = new UpdateKnowledgeBaseResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseResponseBodyData setAssetTagsEnabled(Boolean assetTagsEnabled) {
            this.assetTagsEnabled = assetTagsEnabled;
            return this;
        }
        public Boolean getAssetTagsEnabled() {
            return this.assetTagsEnabled;
        }

        @Deprecated
        public UpdateKnowledgeBaseResponseBodyData setChunkConfiguration(UpdateKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public UpdateKnowledgeBaseResponseBodyData setConfigurationMode(String configurationMode) {
            this.configurationMode = configurationMode;
            return this;
        }
        public String getConfigurationMode() {
            return this.configurationMode;
        }

        public UpdateKnowledgeBaseResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateKnowledgeBaseResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        @Deprecated
        public UpdateKnowledgeBaseResponseBodyData setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        @Deprecated
        public UpdateKnowledgeBaseResponseBodyData setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public UpdateKnowledgeBaseResponseBodyData setEncryption(UpdateKnowledgeBaseResponseBodyDataEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataEncryption getEncryption() {
            return this.encryption;
        }

        public UpdateKnowledgeBaseResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public UpdateKnowledgeBaseResponseBodyData setLastError(UpdateKnowledgeBaseResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public UpdateKnowledgeBaseResponseBodyData setMetadataSchema(java.util.List<UpdateKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<UpdateKnowledgeBaseResponseBodyDataMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public UpdateKnowledgeBaseResponseBodyData setMultimodal(UpdateKnowledgeBaseResponseBodyDataMultimodal multimodal) {
            this.multimodal = multimodal;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataMultimodal getMultimodal() {
            return this.multimodal;
        }

        public UpdateKnowledgeBaseResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateKnowledgeBaseResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public UpdateKnowledgeBaseResponseBodyData setSearchConfiguration(UpdateKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public UpdateKnowledgeBaseResponseBodyDataSearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public UpdateKnowledgeBaseResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateKnowledgeBaseResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public UpdateKnowledgeBaseResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public UpdateKnowledgeBaseResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
