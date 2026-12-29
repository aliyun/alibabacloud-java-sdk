// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The request parameters for creating a knowledge base.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateKnowledgeBaseRequestBody body;

    /**
     * <p>The optional idempotency token for the creation request. If provided, it must be a non-blank string with a maximum length of 128 characters. Within the same workspace, the same token and identical request return the original result, while a different request returns IdempotencyConflict. If not provided, each call is processed as a new request, and idempotency across request retries is not guaranteed. Creation with the same name is still subject to the name uniqueness constraint.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-create-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateKnowledgeBaseRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseRequest self = new CreateKnowledgeBaseRequest();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseRequest setBody(CreateKnowledgeBaseRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateKnowledgeBaseRequestBody getBody() {
        return this.body;
    }

    public CreateKnowledgeBaseRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules self = new CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level. This parameter is required when the strategy is BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size. Valid values: 1 to 6000 characters. This parameter uses the character length metric of EB, not the token count. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap size in characters. This parameter takes effect only when the strategy is BY_LENGTH. Default value: 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize, ensuring that the chunk size does not exceed the maximum limit after overlapping. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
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
        public CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This parameter is ignored for other strategies.</p>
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

        public static CreateKnowledgeBaseRequestBodyChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyChunkConfiguration self = new CreateKnowledgeBaseRequestBodyChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CreateKnowledgeBaseRequestBodyChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CreateKnowledgeBaseRequestBodyChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CreateKnowledgeBaseRequestBodyChunkConfiguration setPreprocessRules(CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CreateKnowledgeBaseRequestBodyChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CreateKnowledgeBaseRequestBodyChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyEncryption extends TeaModel {
        /**
         * <p>The ID of the KMS instance. Provide this parameter only when the KMS instance to which the bound key belongs needs to be explicitly located.</p>
         * 
         * <strong>example:</strong>
         * <p>kst-example</p>
         */
        @NameInMap("kmsInstanceRef")
        public String kmsInstanceRef;

        /**
         * <p>Key ID of the customer-managed key. This parameter is required when you select a customer-managed key. The value must be key ID or ARN of an immutable KMS key in the same account and region.</p>
         * 
         * <strong>example:</strong>
         * <p>key-example</p>
         */
        @NameInMap("kmsKeyId")
        public String kmsKeyId;

        /**
         * <p>The encryption pattern. NONE indicates that resource-level KMS encryption is not enabled and the default configurations of the shared OSS bucket are used. PLATFORM_MANAGED indicates platform-managed encryption. CUSTOMER_MANAGED indicates customer-managed keys. You can pass the key parameter only in the CUSTOMER_MANAGED pattern.</p>
         * 
         * <strong>example:</strong>
         * <p>NONE</p>
         */
        @NameInMap("mode")
        public String mode;

        public static CreateKnowledgeBaseRequestBodyEncryption build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyEncryption self = new CreateKnowledgeBaseRequestBodyEncryption();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyEncryption setKmsInstanceRef(String kmsInstanceRef) {
            this.kmsInstanceRef = kmsInstanceRef;
            return this;
        }
        public String getKmsInstanceRef() {
            return this.kmsInstanceRef;
        }

        public CreateKnowledgeBaseRequestBodyEncryption setKmsKeyId(String kmsKeyId) {
            this.kmsKeyId = kmsKeyId;
            return this;
        }
        public String getKmsKeyId() {
            return this.kmsKeyId;
        }

        public CreateKnowledgeBaseRequestBodyEncryption setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMetadataSchema extends TeaModel {
        /**
         * <p>The name of the metadata field for the knowledge base within the workspace. It must be unique within the same schema and cannot occupy system-controlled fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The type of the field. Valid values: STRING, LONG, DOUBLE, BOOLEAN, or DATETIME. Uploaded and updated string values are parsed by the backend according to this type. Nested objects are not accepted.</p>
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
         * <p>Specifies the value mode. Valid values:</p>
         * <ul>
         * <li>CONSTANT: Indicates a constant. If the value is not empty, a fixed value is used. If no value is configured, the value is assigned during upload.</li>
         * <li>SYSTEM_VARIABLE: Indicates that the value is generated by the system and cannot be overwritten by the customer.
         * The mode cannot be modified after the schema is created.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CONSTANT</p>
         */
        @NameInMap("valueMode")
        public String valueMode;

        public static CreateKnowledgeBaseRequestBodyMetadataSchema build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMetadataSchema self = new CreateKnowledgeBaseRequestBodyMetadataSchema();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMetadataSchema setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeBaseRequestBodyMetadataSchema setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateKnowledgeBaseRequestBodyMetadataSchema setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

        public CreateKnowledgeBaseRequestBodyMetadataSchema setValueMode(String valueMode) {
            this.valueMode = valueMode;
            return this;
        }
        public String getValueMode() {
            return this.valueMode;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodalAudio extends TeaModel {
        /**
         * <p>The audio slicing strategy. AUTO indicates automatic slicing based on speech content. FIXED_DURATION indicates slicing by fixed duration. Default value: AUTO.</p>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The duration of each audio slice in seconds. Valid values: integers from 1 to 600. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Do not pass this parameter when automatic slicing is used.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static CreateKnowledgeBaseRequestBodyMultimodalAudio build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodalAudio self = new CreateKnowledgeBaseRequestBodyMultimodalAudio();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodalAudio setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalAudio setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodalImage extends TeaModel {
        /**
         * <p>The image slicing strategy. AUTO indicates automatic slicing by the system. SINGLE_IMAGE indicates one slice per image. Default value in intelligent mode: AUTO. Default value in custom mode: SINGLE_IMAGE.</p>
         * 
         * <strong>example:</strong>
         * <p>SINGLE_IMAGE</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The image embedding dimension. If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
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

        public static CreateKnowledgeBaseRequestBodyMultimodalImage build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodalImage self = new CreateKnowledgeBaseRequestBodyMultimodalImage();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodalImage setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalImage setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalImage setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules self = new CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level for chunking. This parameter takes effect only when the strategy is BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as chunk boundaries.</p>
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
        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This parameter is required and cannot be empty when the strategy is BY_SEPARATOR. It matches the literal string as a whole without using regular expressions. This parameter is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The chunking strategy. If omitted, the default value is AUTO, which chunks content automatically. BY_SEPARATOR indicates chunking by separator.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration self = new CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setPreprocessRules(CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodalText extends TeaModel {
        /**
         * <p>The text chunking configuration. By default, automatic chunking is used. Modifications apply to newly uploaded or reprocessed documents.</p>
         */
        @NameInMap("chunkConfiguration")
        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration chunkConfiguration;

        /**
         * <p>The text embedding dimension. Default value: 1024. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>The text embedding model. This parameter is optional in custom mode. If omitted, the default value is text-embedding-v4. Omit this parameter in intelligent mode. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        public static CreateKnowledgeBaseRequestBodyMultimodalText build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodalText self = new CreateKnowledgeBaseRequestBodyMultimodalText();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodalText setChunkConfiguration(CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalText setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalText setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodalVideo extends TeaModel {
        /**
         * <p>The video slicing strategy. Default value: AUTO, which slices video content automatically. When explicitly set to FIXED_DURATION, the video is sliced by fixed duration, and the last slice retains the remaining duration.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The image embedding dimension. If omitted, the value is selected by the system. Current default value: 1024. qwen3-vl-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen2.5-vl-embedding supports 512, 768, 1024, and 2048. tongyi-embedding-vision-plus supports 64, 128, 256, 512, 1024, and 1152.</p>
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
         * <p>The duration of each video slice in seconds. This parameter is required only when chunkStrategy is set to FIXED_DURATION. Valid values: integers from 1 to 600. Do not pass this parameter when automatic slicing is used.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static CreateKnowledgeBaseRequestBodyMultimodalVideo build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodalVideo self = new CreateKnowledgeBaseRequestBodyMultimodalVideo();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodalVideo setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalVideo setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalVideo setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public CreateKnowledgeBaseRequestBodyMultimodalVideo setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class CreateKnowledgeBaseRequestBodyMultimodal extends TeaModel {
        /**
         * <p>The allowed file types for upload. When multimodal is disabled, only DOCUMENT is allowed. When multimodal is enabled and this parameter is omitted or an empty array is passed, all four types (DOCUMENT, IMAGE, AUDIO, and VIDEO) are supported by default. If a non-empty array is passed, only the listed types can be uploaded, and duplicates are not allowed. Pass [&quot;DOCUMENT&quot;] to allow only documents, or [&quot;IMAGE&quot;] to allow only standalone images. When multimodal is enabled and document uploads are allowed, omitting IMAGE does not affect the extraction and retrieval of embedded images in documents. This setting does not restrict query inputs. The response returns the actual allowed upload types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;,&quot;VIDEO&quot;]</p>
         */
        @NameInMap("assetTypes")
        public java.util.List<String> assetTypes;

        /**
         * <p>The audio processing configuration. Settings can be configured only when AUDIO uploads are allowed. After audio transcription, the text embedding model is used. Omit the audio parameter to use the default configurations.</p>
         */
        @NameInMap("audio")
        public CreateKnowledgeBaseRequestBodyMultimodalAudio audio;

        /**
         * <p>Specifies whether multimodal is enabled. Default value: false. If set to false, only the document body is parsed, and images in the document are not extracted separately. If set to true, the processing and retrieval of document illustrations and standalone media are supported. This parameter cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The image processing configuration. This configuration applies to both embedded images in documents and standalone images. Omit the image parameter to use the default configurations.</p>
         */
        @NameInMap("image")
        public CreateKnowledgeBaseRequestBodyMultimodalImage image;

        /**
         * <p>The text embedding model, dimensions, and chunking configuration in custom mode. This parameter can be omitted during creation. This field is not returned in intelligent mode.</p>
         */
        @NameInMap("text")
        public CreateKnowledgeBaseRequestBodyMultimodalText text;

        /**
         * <p>The video processing configuration. Settings can be configured only when VIDEO uploads are allowed. Omit the video parameter to use the default configurations.</p>
         */
        @NameInMap("video")
        public CreateKnowledgeBaseRequestBodyMultimodalVideo video;

        public static CreateKnowledgeBaseRequestBodyMultimodal build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodyMultimodal self = new CreateKnowledgeBaseRequestBodyMultimodal();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodyMultimodal setAssetTypes(java.util.List<String> assetTypes) {
            this.assetTypes = assetTypes;
            return this;
        }
        public java.util.List<String> getAssetTypes() {
            return this.assetTypes;
        }

        public CreateKnowledgeBaseRequestBodyMultimodal setAudio(CreateKnowledgeBaseRequestBodyMultimodalAudio audio) {
            this.audio = audio;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodalAudio getAudio() {
            return this.audio;
        }

        public CreateKnowledgeBaseRequestBodyMultimodal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateKnowledgeBaseRequestBodyMultimodal setImage(CreateKnowledgeBaseRequestBodyMultimodalImage image) {
            this.image = image;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodalImage getImage() {
            return this.image;
        }

        public CreateKnowledgeBaseRequestBodyMultimodal setText(CreateKnowledgeBaseRequestBodyMultimodalText text) {
            this.text = text;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodalText getText() {
            return this.text;
        }

        public CreateKnowledgeBaseRequestBodyMultimodal setVideo(CreateKnowledgeBaseRequestBodyMultimodalVideo video) {
            this.video = video;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodalVideo getVideo() {
            return this.video;
        }

    }

    public static class CreateKnowledgeBaseRequestBodySearchConfiguration extends TeaModel {
        /**
         * <p>The search mode. KEYWORD indicates keyword retrieval, VECTOR indicates vector retrieval, and HYBRID indicates hybrid retrieval. The value specified in the request takes precedence over the knowledge base configuration. If neither is specified, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The rank fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalized fusion. This parameter takes effect only when the search mode is HYBRID. The default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. The value explicitly specified in the request overrides this configuration. If neither is specified, the default value is false.</p>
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
         * <p>The vector weight for the WEIGHTED algorithm. The default value is 0.7. The keyword weight is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static CreateKnowledgeBaseRequestBodySearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBodySearchConfiguration self = new CreateKnowledgeBaseRequestBodySearchConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public CreateKnowledgeBaseRequestBodySearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class CreateKnowledgeBaseRequestBody extends TeaModel {
        /**
         * <p>The valid configuration with parsed default values. This configuration affects only subsequently newly uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        @Deprecated
        public CreateKnowledgeBaseRequestBodyChunkConfiguration chunkConfiguration;

        /**
         * <p>Specifies the configuration mode of the knowledge base. Valid values:</p>
         * <ul>
         * <li>AUTO: The system selects the model, dimensions, chunking, and retrieval strategies. You can specify the multimodal switch, upload type, metadata, and number of returned results.</li>
         * <li>CUSTOM: You can configure each parameter individually.
         * If omitted, CUSTOM is used. The mode cannot be changed after creation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("configurationMode")
        public String configurationMode;

        /**
         * <p>The description of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>Product documentation knowledge base</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>If omitted, the default model dimension of 1024 is used. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. The dimension cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        @Deprecated
        public Integer embeddingDimension;

        /**
         * <p>Only the listed Model Studio Qwen series models are supported. If omitted, the default value is text-embedding-v4. The model cannot be modified after creation. To change the model, you must rebuild the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        @Deprecated
        public String embeddingModel;

        /**
         * <p>The data encryption configuration. When creating a knowledge base, you can choose no encryption, platform-managed encryption, or customer-managed keys. If the encryption parameter is omitted, the default value is NONE, which means KMS encryption is not enabled for the knowledge base. The customer-managed key must belong to the same account and region as the workspace.</p>
         */
        @NameInMap("encryption")
        public CreateKnowledgeBaseRequestBodyEncryption encryption;

        /**
         * <p>Declares the metadata fields that can be used by assets. The fields cannot be modified after creation. If omitted, user metadata is not used.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<CreateKnowledgeBaseRequestBodyMetadataSchema> metadataSchema;

        /**
         * <p>The multimodal configuration. If multimodal is omitted or enabled is set to false, only document uploads and text queries are supported, and images in documents are ignored. Images, audio, and video can be configured only when enabled is explicitly set to true. When enabled, images in documents are extracted by default, and you can upload documents, images, audio, and video. If assetTypes is omitted or an empty array is passed, all four types are supported. TEXT, IMAGE, AUDIO, and VIDEO queries are not restricted by assetTypes. In intelligent mode, only enabled and assetTypes can be set. In custom mode, you can configure each content type separately by using text, image, audio, and video. The switch, upload types, embedding model, and dimensions cannot be modified after creation.</p>
         */
        @NameInMap("multimodal")
        public CreateKnowledgeBaseRequestBodyMultimodal multimodal;

        /**
         * <p>The name of the knowledge base within the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The default search configuration at the knowledge base level. It takes effect when the corresponding parameters are not specified in the search request and can be modified by calling UpdateKnowledgeBase.</p>
         */
        @NameInMap("searchConfiguration")
        public CreateKnowledgeBaseRequestBodySearchConfiguration searchConfiguration;

        public static CreateKnowledgeBaseRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBody self = new CreateKnowledgeBaseRequestBody();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public CreateKnowledgeBaseRequestBody setChunkConfiguration(CreateKnowledgeBaseRequestBodyChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CreateKnowledgeBaseRequestBody setConfigurationMode(String configurationMode) {
            this.configurationMode = configurationMode;
            return this;
        }
        public String getConfigurationMode() {
            return this.configurationMode;
        }

        public CreateKnowledgeBaseRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        @Deprecated
        public CreateKnowledgeBaseRequestBody setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        @Deprecated
        public CreateKnowledgeBaseRequestBody setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public CreateKnowledgeBaseRequestBody setEncryption(CreateKnowledgeBaseRequestBodyEncryption encryption) {
            this.encryption = encryption;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyEncryption getEncryption() {
            return this.encryption;
        }

        public CreateKnowledgeBaseRequestBody setMetadataSchema(java.util.List<CreateKnowledgeBaseRequestBodyMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<CreateKnowledgeBaseRequestBodyMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
        }

        public CreateKnowledgeBaseRequestBody setMultimodal(CreateKnowledgeBaseRequestBodyMultimodal multimodal) {
            this.multimodal = multimodal;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyMultimodal getMultimodal() {
            return this.multimodal;
        }

        public CreateKnowledgeBaseRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeBaseRequestBody setSearchConfiguration(CreateKnowledgeBaseRequestBodySearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public CreateKnowledgeBaseRequestBodySearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

    }

}
