// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The request body for updating a knowledge base. You must provide at least one field to update. Fields that are not provided remain unchanged. You can pass an empty string for the description field to clear the description. If the description field is omitted, it is not modified.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateKnowledgeBaseRequestBody body;

    /**
     * <p>Optional. The client token for idempotency. If a retry is performed on the same knowledge base with the same client token and the same update content, the accepted result is returned without further modifications. If the content is different, an IdempotencyConflict error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-update-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateKnowledgeBaseRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeBaseRequest self = new UpdateKnowledgeBaseRequest();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeBaseRequest setBody(UpdateKnowledgeBaseRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateKnowledgeBaseRequestBody getBody() {
        return this.body;
    }

    public UpdateKnowledgeBaseRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules extends TeaModel {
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

        public static UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules self = new UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyChunkConfiguration extends TeaModel {
        /**
         * <p>The heading level for chunking. This parameter is required when the strategy is set to BY_HEADING. Valid values: 1 to 6. Headings at or above this level are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum chunk size. Valid values: 1 to 6000 characters. This value is measured by character length, not by the number of tokens. If this parameter is omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>The overlap size. This parameter takes effect only when the strategy is set to BY_LENGTH. The unit is characters, and the default value is 0. The valid value must be greater than or equal to 0 and less than the valid maxChunkSize. The chunk size after overlapping must not exceed the maximum chunk size. This parameter is ignored for other strategies and is validated by the backend based on the strategy.</p>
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
        public UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>The separator. This parameter is required and cannot be empty when the strategy is set to BY_SEPARATOR. The separator is matched as a whole literal string without using regular expressions. This parameter is ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>The chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates chunking by separator. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when you create or update a configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static UpdateKnowledgeBaseRequestBodyChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyChunkConfiguration self = new UpdateKnowledgeBaseRequestBodyChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfiguration setPreprocessRules(UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public UpdateKnowledgeBaseRequestBodyChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodySearchConfiguration extends TeaModel {
        /**
         * <p>The retrieval mode. KEYWORD indicates keyword retrieval, VECTOR indicates vector retrieval, and HYBRID indicates hybrid retrieval. The retrieval mode specified in the request takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only when the search mode is set to HYBRID. The default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. The value explicitly specified in the request overrides this configuration. If neither is configured, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>The reranking model. Supported models include qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The model specified in the request takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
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
         * <p>The default number of results to return. Maximum value: 100. The value specified in the request takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of returned results may be less than this value after permission and release version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The weight for the vector search path when the WEIGHTED algorithm is used. The default value is 0.7. The weight for the keyword search path is 1 minus this value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        public static UpdateKnowledgeBaseRequestBodySearchConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodySearchConfiguration self = new UpdateKnowledgeBaseRequestBodySearchConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setRerankEnabled(Boolean rerankEnabled) {
            this.rerankEnabled = rerankEnabled;
            return this;
        }
        public Boolean getRerankEnabled() {
            return this.rerankEnabled;
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public UpdateKnowledgeBaseRequestBodySearchConfiguration setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

    }

    public static class UpdateKnowledgeBaseRequestBody extends TeaModel {
        /**
         * <p>The valid configuration with resolved default values. This configuration affects only subsequently uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        public UpdateKnowledgeBaseRequestBodyChunkConfiguration chunkConfiguration;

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
         * <p>The updated name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs-v2</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The default search configuration at the knowledge base level. Updates take effect immediately for subsequent search requests. If this parameter is omitted, the configuration is not modified.</p>
         */
        @NameInMap("searchConfiguration")
        public UpdateKnowledgeBaseRequestBodySearchConfiguration searchConfiguration;

        public static UpdateKnowledgeBaseRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBody self = new UpdateKnowledgeBaseRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBody setChunkConfiguration(UpdateKnowledgeBaseRequestBodyChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public UpdateKnowledgeBaseRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateKnowledgeBaseRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateKnowledgeBaseRequestBody setSearchConfiguration(UpdateKnowledgeBaseRequestBodySearchConfiguration searchConfiguration) {
            this.searchConfiguration = searchConfiguration;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodySearchConfiguration getSearchConfiguration() {
            return this.searchConfiguration;
        }

    }

}
