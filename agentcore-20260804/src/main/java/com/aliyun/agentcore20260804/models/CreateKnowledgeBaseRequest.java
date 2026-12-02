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
     * <p>The optional idempotency token for the creation request. If provided, it must be a non-blank string with a maximum length of 128 characters. Within the same workspace, the same token and the same request return the original result, while different requests return IdempotencyConflict. If not provided, each request is processed as a new request, and idempotency across request retries is not guaranteed. Creation with the same name is still subject to the name uniqueness constraint.</p>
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
         * <p>Required under BY_HEADING, with a range of 1 to 6. Headings less than or equal to this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraphs or sentences. Documents without headings fall back to intelligent chunking. Ignored for other strategies and verified by the backend according to the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>1 to 6000 characters. It follows the character length metric of EB and is not the number of tokens. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Takes effect only for BY_LENGTH. The unit is characters, and the default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The length after overlapping still does not exceed the maximum chunk size. Ignored for other strategies and verified by the backend according to the strategy.</p>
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
        public CreateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty under BY_SEPARATOR. It matches the literal string as a whole and does not use regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Returns the saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for historical configuration compatibility. When creating or updating a configuration, only AUTO and BY_SEPARATOR are accepted in the first phase.</p>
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

    public static class CreateKnowledgeBaseRequestBodyMetadataSchema extends TeaModel {
        /**
         * <p>The metadata field name of the knowledge base within the workspace. It must be unique within the same schema and cannot occupy system control fields.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>STRING, LONG, DOUBLE, BOOLEAN, or DATETIME. Uploaded and updated string values are parsed by the backend according to this type. Nested objects are not accepted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The fixed value or system variable name. Retains DOCUMENT_NAME, FILE_TYPE, FILE_SIZE, DOCUMENT_UPLOAD_TIME, SOURCE_TYPE, SOURCE_URI, and SOURCE_MODIFIED_TIME. DOCUMENT_* refers to the original asset in this operation, and the variable names retain EB compatibility.</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        /**
         * <p>CONSTANT indicates a constant. If the value is not empty, a fixed value is used. If no value is configured, the value is assigned during upload. SYSTEM_VARIABLE indicates that the value is generated by the system and cannot be overwritten by users. You cannot modify the schema after creation.</p>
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

    public static class CreateKnowledgeBaseRequestBodySearchConfiguration extends TeaModel {
        /**
         * <p>The retrieve mode. Valid values: KEYWORD for keyword retrieve, VECTOR for AISearch retrieve, and HYBRID for hybrid retrieve. The request parameter takes precedence over the knowledge base configuration. If neither is specified, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The fusion algorithm. Valid values: RRF for reciprocal rank fusion and WEIGHTED for weighted normalization fusion. This parameter takes effect only when the search mode is HYBRID. The default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. If explicitly specified in the request, the request parameter overrides this configuration. If neither is specified, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>The reranking model. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request parameter takes precedence over this configuration. If neither is specified, qwen3-rerank is used.</p>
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
         * <p>The default number of results to return. A maximum of 100 results can be returned. The request parameter takes precedence over the knowledge base configuration. If neither is specified, 10 is used. The actual number of returned results may be less than this value after permission and published version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED. The default value is 0.7. The keyword path weight is 1 minus this value.</p>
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
         * <p>The valid configuration with parsed default values. It only affects subsequently newly uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        public CreateKnowledgeBaseRequestBodyChunkConfiguration chunkConfiguration;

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
         * <p>If omitted, the default model dimension of 1024 is used. text-embedding-v3 supports 64, 128, 256, 512, 768, and 1024. text-embedding-v4 supports 64, 128, 256, 512, 768, 1024, 1536, and 2048. qwen3.7-text-embedding supports 256, 512, 768, 1024, 1536, 2048, and 2560. qwen3.7-text-embedding-flash supports 256, 512, 768, and 1024. This cannot be modified after creation.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("embeddingDimension")
        public Integer embeddingDimension;

        /**
         * <p>Only the listed Model Studio Qwen series models are supported. If omitted, the default is text-embedding-v4. This cannot be modified after creation. To change the model, you must rebuild the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>text-embedding-v4</p>
         */
        @NameInMap("embeddingModel")
        public String embeddingModel;

        /**
         * <p>Declares the metadata fields that can be used by assets. This cannot be modified after creation. If omitted, user metadata is not used.</p>
         */
        @NameInMap("metadataSchema")
        public java.util.List<CreateKnowledgeBaseRequestBodyMetadataSchema> metadataSchema;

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
         * <p>The default search configuration at the knowledge base level. It takes effect when the corresponding parameters are not specified in the search request. You can modify it by calling UpdateKnowledgeBase.</p>
         */
        @NameInMap("searchConfiguration")
        public CreateKnowledgeBaseRequestBodySearchConfiguration searchConfiguration;

        public static CreateKnowledgeBaseRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeBaseRequestBody self = new CreateKnowledgeBaseRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeBaseRequestBody setChunkConfiguration(CreateKnowledgeBaseRequestBodyChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CreateKnowledgeBaseRequestBodyChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CreateKnowledgeBaseRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateKnowledgeBaseRequestBody setEmbeddingDimension(Integer embeddingDimension) {
            this.embeddingDimension = embeddingDimension;
            return this;
        }
        public Integer getEmbeddingDimension() {
            return this.embeddingDimension;
        }

        public CreateKnowledgeBaseRequestBody setEmbeddingModel(String embeddingModel) {
            this.embeddingModel = embeddingModel;
            return this;
        }
        public String getEmbeddingModel() {
            return this.embeddingModel;
        }

        public CreateKnowledgeBaseRequestBody setMetadataSchema(java.util.List<CreateKnowledgeBaseRequestBodyMetadataSchema> metadataSchema) {
            this.metadataSchema = metadataSchema;
            return this;
        }
        public java.util.List<CreateKnowledgeBaseRequestBodyMetadataSchema> getMetadataSchema() {
            return this.metadataSchema;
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
