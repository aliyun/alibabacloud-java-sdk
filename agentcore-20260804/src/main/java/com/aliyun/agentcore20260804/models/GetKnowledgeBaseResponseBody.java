// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetKnowledgeBaseResponseBody extends TeaModel {
    /**
     * <p>The stable result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the specified knowledge base.</p>
     */
    @NameInMap("data")
    public GetKnowledgeBaseResponseBodyData data;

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

    public static GetKnowledgeBaseResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetKnowledgeBaseResponseBody self = new GetKnowledgeBaseResponseBody();
        return TeaModel.build(map, self);
    }

    public GetKnowledgeBaseResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetKnowledgeBaseResponseBody setData(GetKnowledgeBaseResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetKnowledgeBaseResponseBodyData getData() {
        return this.data;
    }

    public GetKnowledgeBaseResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetKnowledgeBaseResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetKnowledgeBaseResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetKnowledgeBaseResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules self = new GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>This parameter is required for BY_HEADING and ranges from 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraphs or sentences. Documents without headings fall back to intelligent segmentation. This parameter is ignored for other strategies and validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The value ranges from 1 to 6000 characters. This follows the character length metric of EB, not the token count. If omitted, the server default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>This parameter takes effect only for BY_LENGTH. The unit is characters, and the default value is 0. A valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The length after overlapping must not exceed the maximum chunk length. This parameter is ignored for other strategies and validated by the backend based on the strategy.</p>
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
        public GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. It is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Returns the saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration in the first phase.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static GetKnowledgeBaseResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataChunkConfiguration self = new GetKnowledgeBaseResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfiguration setPreprocessRules(GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public GetKnowledgeBaseResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataEncryption extends TeaModel {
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
         * <p>Only the masked key ID used for identification is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>****b1c2d3</p>
         */
        @NameInMap("maskedKeyId")
        public String maskedKeyId;

        /**
         * <p>NONE indicates that resource-level KMS encryption is disabled. PLATFORM_MANAGED indicates platform-managed encryption. CUSTOMER_MANAGED indicates customer-managed keys.</p>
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
         * <p>Specifies whether you can query published versions of the knowledge base through existing search endpoints. This is independent of the verification status of physical encryption for index replicas.</p>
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

        public static GetKnowledgeBaseResponseBodyDataEncryption build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataEncryption self = new GetKnowledgeBaseResponseBodyDataEncryption();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setCoverageVersion(String coverageVersion) {
            this.coverageVersion = coverageVersion;
            return this;
        }
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setKeyStatus(String keyStatus) {
            this.keyStatus = keyStatus;
            return this;
        }
        public String getKeyStatus() {
            return this.keyStatus;
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setMaskedKeyId(String maskedKeyId) {
            this.maskedKeyId = maskedKeyId;
            return this;
        }
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setProtectedProcessingEnabled(Boolean protectedProcessingEnabled) {
            this.protectedProcessingEnabled = protectedProcessingEnabled;
            return this;
        }
        public Boolean getProtectedProcessingEnabled() {
            return this.protectedProcessingEnabled;
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setProtectedSearchEnabled(Boolean protectedSearchEnabled) {
            this.protectedSearchEnabled = protectedSearchEnabled;
            return this;
        }
        public Boolean getProtectedSearchEnabled() {
            return this.protectedSearchEnabled;
        }

        public GetKnowledgeBaseResponseBodyDataEncryption setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataLastError extends TeaModel {
        /**
         * <p>The stable product error code. Internal task identifiers, stacks, or storage addresses are not returned.</p>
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

        public static GetKnowledgeBaseResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataLastError self = new GetKnowledgeBaseResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetKnowledgeBaseResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMetadataSchema extends TeaModel {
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
         * <p>The fixed value or system variable name. The following system variables are supported: DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. In this operation, DOCUMENT_* refers to the original asset, and the variable names are retained for EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>The value mode. Valid values: CONSTANT indicates a constant. If the value is not empty, a fixed value is used. If no value is configured, the value is assigned during upload. SYSTEM_VARIABLE indicates that the value is generated by the system and cannot be overwritten by the customer. The value mode cannot be modified after the schema is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static GetKnowledgeBaseResponseBodyDataMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMetadataSchema self = new GetKnowledgeBaseResponseBodyDataMetadataSchema();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetKnowledgeBaseResponseBodyDataMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetKnowledgeBaseResponseBodyDataMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public GetKnowledgeBaseResponseBodyDataMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodalAudio extends TeaModel {
        /**
         * <p>AUTO indicates automatic slicing based on voice content. FIXED_DURATION indicates slicing by fixed duration. Default value: AUTO.</p>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The value is an integer from 1 to 600, in seconds. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not specify this parameter for automatic segmentation.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static GetKnowledgeBaseResponseBodyDataMultimodalAudio build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodalAudio self = new GetKnowledgeBaseResponseBodyDataMultimodalAudio();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalAudio setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalAudio setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodalImage extends TeaModel {
        /**
         * <p>AUTO indicates automatic slicing by the system. SINGLE_IMAGE indicates one slice per image. The default value is AUTO in intelligent mode and SINGLE_IMAGE in custom mode.</p>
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
         * <p>The embedding model shared by embedded images in documents and independent images. If omitted, the model is selected based on the region where the knowledge base is located. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static GetKnowledgeBaseResponseBodyDataMultimodalImage build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodalImage self = new GetKnowledgeBaseResponseBodyDataMultimodalImage();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalImage setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalImage setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalImage setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules extends TeaModel {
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

        public static GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules self = new GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration extends TeaModel {
        /**
         * <p>Takes effect only when the strategy is BY_HEADING. The heading level ranges from 1 to 6. Headings with a level number less than or equal to this value are used as chunk boundaries.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum number of characters in a chunk ranges from 1 to 6000. Default value: 512.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Takes effect only when the strategy is BY_LENGTH. The number of overlapping characters between adjacent chunks. The value must be greater than or equal to 0 and less than maxChunkSize. Default value: 0.</p>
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
        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. It is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>If omitted, the default value is AUTO, which indicates automatic chunking based on content. BY_SEPARATOR indicates chunking by separator.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration self = new GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setPreprocessRules(GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodalText extends TeaModel {
        /**
         * <p>Automatic chunking is used by default. Modifications apply to newly uploaded or reprocessed documents.</p>
         */
        @NameInMap("chunkConfiguration")
        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration chunkConfiguration;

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

        public static GetKnowledgeBaseResponseBodyDataMultimodalText build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodalText self = new GetKnowledgeBaseResponseBodyDataMultimodalText();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalText setChunkConfiguration(GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodalTextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalText setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalText setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodalVideo extends TeaModel {
        /**
         * <p>Default value: AUTO. Segments the video automatically based on its content. If explicitly set to FIXED_DURATION, the video is segmented by a fixed duration, and the last segment retains the remaining duration.</p>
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
         * <p>The embedding model used for video segment frames. If omitted, the model is selected based on the region of the knowledge base. Select a model available in the current region.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-vl-embedding</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        /**
         * <p>This parameter is required only when chunkStrategy is set to FIXED_DURATION. The value is an integer from 1 to 600, in seconds. Do not specify this parameter for automatic segmentation.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static GetKnowledgeBaseResponseBodyDataMultimodalVideo build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodalVideo self = new GetKnowledgeBaseResponseBodyDataMultimodalVideo();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalVideo setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalVideo setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalVideo setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodalVideo setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataMultimodal extends TeaModel {
        /**
         * <p>When multimodal is disabled, only DOCUMENT is allowed. When multimodal is enabled and this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, and [&quot;IMAGE&quot;] to allow only independent images. When multimodal is enabled and document upload is allowed, not selecting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actually allowed upload types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
         */
        @NameInMap("assetTypes")
        public java.util.List<String> assetTypes;

        /**
         * <p>Settings can be configured only when AUDIO upload is allowed. The text embedding model is used after audio transcription. Omit the audio parameter when using the default configurations.</p>
         */
        @NameInMap("audio")
        public GetKnowledgeBaseResponseBodyDataMultimodalAudio audio;

        /**
         * <p>Default value: false. Only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and independent media are supported. It cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>Applies to embedded images in documents and independent images. Omit the image parameter when using the default configurations.</p>
         */
        @NameInMap("image")
        public GetKnowledgeBaseResponseBodyDataMultimodalImage image;

        /**
         * <p>The text embedding model, dimension, and chunking configuration in custom mode. It can be omitted during creation. This field is not returned in intelligent mode.</p>
         */
        @NameInMap("text")
        public GetKnowledgeBaseResponseBodyDataMultimodalText text;

        /**
         * <p>Settings apply only when VIDEO uploads are allowed. Omit video to use the default configurations.</p>
         */
        @NameInMap("video")
        public GetKnowledgeBaseResponseBodyDataMultimodalVideo video;

        public static GetKnowledgeBaseResponseBodyDataMultimodal build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataMultimodal self = new GetKnowledgeBaseResponseBodyDataMultimodal();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataMultimodal setAssetTypes(java.util.List<String> assetTypes) {
            this.assetTypes = assetTypes;
            return this;
        }
        public java.util.List<String> getAssetTypes() {
            return this.assetTypes;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodal setAudio(GetKnowledgeBaseResponseBodyDataMultimodalAudio audio) {
            this.audio = audio;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodalAudio getAudio() {
            return this.audio;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodal setImage(GetKnowledgeBaseResponseBodyDataMultimodalImage image) {
            this.image = image;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodalImage getImage() {
            return this.image;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodal setText(GetKnowledgeBaseResponseBodyDataMultimodalText text) {
            this.text = text;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodalText getText() {
            return this.text;
        }

        public GetKnowledgeBaseResponseBodyDataMultimodal setVideo(GetKnowledgeBaseResponseBodyDataMultimodalVideo video) {
            this.video = video;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodalVideo getVideo() {
            return this.video;
        }

    }

    public static class GetKnowledgeBaseResponseBodyDataSearchConfiguration extends TeaModel {
        /**
         * <p>KEYWORD indicates keyword retrieve, VECTOR indicates AISearch retrieve, and HYBRID indicates hybrid retrieve. The request configuration takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only for HYBRID. The system default is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Applies to all three search modes. If explicitly specified in the request, this configuration is overridden. If neither is configured, the value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>Supports qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request configuration takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>The k parameter for RRF. The system default is 60. The value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>A maximum of 100 results are returned. The request configuration takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of results may be less than this value after permission and published version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector branch weight for WEIGHTED. The system default is 0.7. The keyword branch weight is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static GetKnowledgeBaseResponseBodyDataSearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyDataSearchConfiguration self = new GetKnowledgeBaseResponseBodyDataSearchConfiguration();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public GetKnowledgeBaseResponseBodyDataSearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class GetKnowledgeBaseResponseBodyData extends TeaModel {
        /**
         * <p>Specifies whether asset tags can be set and filtered by using the tags parameter of SearchKnowledgeBase.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("assetTagsEnabled")
        public Boolean assetTagsEnabled;

        /**
         * <p>The valid configuration with default values resolved. This configuration affects only subsequently uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        @Deprecated
        public GetKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>The configuration mode selected during creation. AUTO indicates intelligent configuration, and CUSTOM indicates custom configuration. The mode cannot be switched after creation.</p>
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
         * <p>The encryption configuration of the knowledge base. To query the real-time key usage status, call GetKnowledgeBase.</p>
         */
        @NameInMap("encryption")
        public GetKnowledgeBaseResponseBodyDataEncryption encryption;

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
        public GetKnowledgeBaseResponseBodyDataLastError lastError;

        /**
         * <p>The metadata field definition. It is determined during creation and cannot be modified afterward. It includes configurations for constants or system variables.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<GetKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema;

        /**
         * <p>In intelligent mode, only the multimodal switch enabled and the actually allowed file types assetTypes are returned. In custom mode, text configuration is returned through multimodal.text, and the enabled image, audio, and video configurations are returned. When you create a knowledge base, if you pass any of embeddingModel, embeddingDimension, or chunkConfiguration at the top level, the response also returns these three items at the top level. Updates do not change the return location.</p>
         */
        @NameInMap("multimodal")
        public GetKnowledgeBaseResponseBodyDataMultimodal multimodal;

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
         * <p>The valid search configuration with platform default values resolved. This configuration can be overridden by a single search request.</p>
         */
        @NameInMap("searchConfiguration")
        public GetKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration;

        /**
         * <p>You can call the GetKnowledgeBase and ListKnowledgeBases operations to query the creation progress. Creating indicates that the knowledge base is being created. Active indicates that the knowledge base is created. CreateFailed indicates that the creation failed. The deletion acceptance response may return Deleting, DeleteFailed, or Deleted. After a deletion request is accepted, GetKnowledgeBase returns a resource not found error, ListKnowledgeBases no longer displays the resource, and the backend continues to clean up the resource. For the cause of a creation failure, see lastError.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The read-only tenant ownership. It is resolved by Magic based on the trusted gateway call identity and bound during creation. It is consistent with the tenant of the workspace to which the resource belongs. Client-specified or modified values are not accepted.</p>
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

        public static GetKnowledgeBaseResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetKnowledgeBaseResponseBodyData self = new GetKnowledgeBaseResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetKnowledgeBaseResponseBodyData setAssetTagsEnabled(Boolean assetTagsEnabled) {
            this.assetTagsEnabled = assetTagsEnabled;
            return this;
        }
        public Boolean getAssetTagsEnabled() {
            return this.assetTagsEnabled;
        }

        @Deprecated
        public GetKnowledgeBaseResponseBodyData setChunkConfiguration(GetKnowledgeBaseResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public GetKnowledgeBaseResponseBodyData setConfigurationMode(String configurationMode) {
            this.configurationMode = configurationMode;
            return this;
        }
        public String getConfigurationMode() {
            return this.configurationMode;
        }

        public GetKnowledgeBaseResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetKnowledgeBaseResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        @Deprecated
        public GetKnowledgeBaseResponseBodyData setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        @Deprecated
        public GetKnowledgeBaseResponseBodyData setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public GetKnowledgeBaseResponseBodyData setEncryption(GetKnowledgeBaseResponseBodyDataEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataEncryption getEncryption() {
            return this.encryption;
        }

        public GetKnowledgeBaseResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public GetKnowledgeBaseResponseBodyData setLastError(GetKnowledgeBaseResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public GetKnowledgeBaseResponseBodyData setMetadataSchema(java.util.List<GetKnowledgeBaseResponseBodyDataMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<GetKnowledgeBaseResponseBodyDataMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public GetKnowledgeBaseResponseBodyData setMultimodal(GetKnowledgeBaseResponseBodyDataMultimodal multimodal) {
            this.multimodal = multimodal;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataMultimodal getMultimodal() {
            return this.multimodal;
        }

        public GetKnowledgeBaseResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetKnowledgeBaseResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetKnowledgeBaseResponseBodyData setSearchConfiguration(GetKnowledgeBaseResponseBodyDataSearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public GetKnowledgeBaseResponseBodyDataSearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

        public GetKnowledgeBaseResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetKnowledgeBaseResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetKnowledgeBaseResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetKnowledgeBaseResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
