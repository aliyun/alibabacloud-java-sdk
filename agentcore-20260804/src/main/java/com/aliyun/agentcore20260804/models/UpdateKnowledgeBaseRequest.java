// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>Provide at least one field to update. Unprovided fields remain unchanged. You can pass an empty string for the description field to clear it, or omit the field to keep it unchanged.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateKnowledgeBaseRequestBody body;

    /**
     * <p>Optional. For the same knowledge base, a retry with the same client token and identical update content returns an accepted result without making further modifications. If the content differs, an IdempotencyConflict error is returned.</p>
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
         * <p>Required when the strategy is BY_HEADING. Valid values: 1 to 6. Headings with a level less than or equal to this value are used as boundaries. Deeper headings are retained in the body text. Overlong sections fall back to paragraph or sentence chunking. Documents without headings fall back to intelligent chunking. Ignored for other strategies and validated by the backend based on the strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>The maximum number of characters per chunk, ranging from 1 to 6000. This follows the character length metric of EB and is not the token count. If omitted, the server-side default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>Applies only to the BY_LENGTH strategy. The unit is characters, and the default value is 0. Valid values must be greater than or equal to 0 and less than the valid maxChunkSize, ensuring the total length does not exceed the maximum chunk size after overlapping. Ignored for other strategies and validated by the backend based on the strategy.</p>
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
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. Matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Returns the saved chunking strategy. AUTO indicates automatic chunking, and BY_SEPARATOR indicates separator-based chunking. BY_LENGTH and BY_HEADING are returned only for backward compatibility with historical configurations. Only AUTO and BY_SEPARATOR are accepted when creating or updating configurations in the first phase.</p>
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

    public static class UpdateKnowledgeBaseRequestBodyMultimodalAudio extends TeaModel {
        /**
         * <p>AUTO chunks audio automatically based on speech content. FIXED_DURATION chunks audio by a fixed duration. If omitted, the current chunking method is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The duration of each audio chunk in seconds. Valid values: integers from 1 to 600. This parameter is required when switching to FIXED_DURATION. If the current method is already FIXED_DURATION, you can modify this parameter independently. This parameter cannot be specified when using AUTO.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static UpdateKnowledgeBaseRequestBodyMultimodalAudio build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodalAudio self = new UpdateKnowledgeBaseRequestBodyMultimodalAudio();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalAudio setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalAudio setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyMultimodalImage extends TeaModel {
        /**
         * <p>AUTO allows the system to chunk images automatically. SINGLE_IMAGE creates one chunk per image.</p>
         * 
         * <strong>example:</strong>
         * <p>SINGLE_IMAGE</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        public static UpdateKnowledgeBaseRequestBodyMultimodalImage build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodalImage self = new UpdateKnowledgeBaseRequestBodyMultimodalImage();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalImage setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules extends TeaModel {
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

        public static UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules self = new UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration extends TeaModel {
        /**
         * <p>Applies only to the BY_HEADING strategy. The heading level ranges from 1 to 6. Headings with a level less than or equal to this value are used as chunk boundaries.</p>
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
         * <p>Applies only to the BY_LENGTH strategy. The number of overlapping characters between adjacent chunks. Valid values: 0 to a value less than maxChunkSize. Default value: 0.</p>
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
        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>Required and non-empty when the strategy is BY_SEPARATOR. Matches the literal string as a whole without using regular expressions. Ignored for other strategies.</p>
         * 
         * <strong>example:</strong>
         * <p>\\n\\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>Defaults to AUTO if omitted, which chunks text automatically based on content. BY_SEPARATOR chunks text based on separators.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration self = new UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setPreprocessRules(UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyMultimodalText extends TeaModel {
        /**
         * <p>The default chunking configuration for documents. Can only be modified in custom mode.</p>
         */
        @NameInMap("chunkConfiguration")
        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration chunkConfiguration;

        public static UpdateKnowledgeBaseRequestBodyMultimodalText build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodalText self = new UpdateKnowledgeBaseRequestBodyMultimodalText();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalText setChunkConfiguration(UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodalTextChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyMultimodalVideo extends TeaModel {
        /**
         * <p>AUTO chunks video automatically based on video content. FIXED_DURATION chunks video by a fixed duration. If omitted, the current chunking method is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>FIXED_DURATION</p>
         */
        @NameInMap("chunkStrategy")
        public String chunkStrategy;

        /**
         * <p>The duration of each audio chunk in seconds. Valid values: integers from 1 to 600. This parameter is required when switching to FIXED_DURATION. If the current method is already FIXED_DURATION, you can modify this parameter independently. This parameter cannot be specified when using AUTO.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("segmentSeconds")
        public Integer segmentSeconds;

        public static UpdateKnowledgeBaseRequestBodyMultimodalVideo build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodalVideo self = new UpdateKnowledgeBaseRequestBodyMultimodalVideo();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalVideo setChunkStrategy(String chunkStrategy) {
            this.chunkStrategy = chunkStrategy;
            return this;
        }
        public String getChunkStrategy() {
            return this.chunkStrategy;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodalVideo setSegmentSeconds(Integer segmentSeconds) {
            this.segmentSeconds = segmentSeconds;
            return this;
        }
        public Integer getSegmentSeconds() {
            return this.segmentSeconds;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodyMultimodal extends TeaModel {
        /**
         * <p>The audio chunking method or duration can be modified only when the assetTypes of the knowledge base includes AUDIO.</p>
         */
        @NameInMap("audio")
        public UpdateKnowledgeBaseRequestBodyMultimodalAudio audio;

        /**
         * <p>Modifies the chunking method for embedded and standalone images in documents.</p>
         */
        @NameInMap("image")
        public UpdateKnowledgeBaseRequestBodyMultimodalImage image;

        /**
         * <p>Modifies the default text chunking configuration for documents.</p>
         */
        @NameInMap("text")
        public UpdateKnowledgeBaseRequestBodyMultimodalText text;

        /**
         * <p>The video chunking method or duration can be modified only when the assetTypes of the knowledge base includes VIDEO.</p>
         */
        @NameInMap("video")
        public UpdateKnowledgeBaseRequestBodyMultimodalVideo video;

        public static UpdateKnowledgeBaseRequestBodyMultimodal build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBodyMultimodal self = new UpdateKnowledgeBaseRequestBodyMultimodal();
            return TeaModel.build(map, self);
        }

        public UpdateKnowledgeBaseRequestBodyMultimodal setAudio(UpdateKnowledgeBaseRequestBodyMultimodalAudio audio) {
            this.audio = audio;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodalAudio getAudio() {
            return this.audio;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodal setImage(UpdateKnowledgeBaseRequestBodyMultimodalImage image) {
            this.image = image;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodalImage getImage() {
            return this.image;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodal setText(UpdateKnowledgeBaseRequestBodyMultimodalText text) {
            this.text = text;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodalText getText() {
            return this.text;
        }

        public UpdateKnowledgeBaseRequestBodyMultimodal setVideo(UpdateKnowledgeBaseRequestBodyMultimodalVideo video) {
            this.video = video;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodalVideo getVideo() {
            return this.video;
        }

    }

    public static class UpdateKnowledgeBaseRequestBodySearchConfiguration extends TeaModel {
        /**
         * <p>Specifies the retrieval mode. Valid values: KEYWORD for keyword retrieval, VECTOR for vector retrieval, and HYBRID for hybrid retrieval. The request parameter takes precedence over the knowledge base configuration. If neither is configured, HYBRID is used.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>Specifies the fusion algorithm. Valid values: RRF for reciprocal rank fusion, and WEIGHTED for weighted normalization fusion. This parameter takes effect only when the search mode is HYBRID. Default value: RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking by default. This parameter applies to all three search modes. If explicitly specified in the request, the request parameter overrides this configuration. If neither is configured, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("rerankEnabled")
        public Boolean rerankEnabled;

        /**
         * <p>Specifies the reranking model. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. The request parameter takes precedence over this configuration. If neither is configured, qwen3-rerank is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>Specifies the k parameter for RRF. The value must be greater than 0. Default value: 60.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>Specifies the maximum number of results to return. The maximum value is 100. The request parameter takes precedence over the knowledge base configuration. If neither is configured, 10 is used. The actual number of returned results may be less than this value after permission and published version filtering.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>Specifies the vector branch weight for the WEIGHTED algorithm. The keyword branch weight is 1 minus this value. Default value: 0.7.</p>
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
         * <p>The valid configuration with parsed default values. This configuration only affects subsequently uploaded or explicitly reprocessed assets.</p>
         */
        @NameInMap("chunkConfiguration")
        @Deprecated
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
         * <p>Can only be modified in custom mode (CUSTOM). Use multimodal.text.chunkConfiguration to set text chunking rules, multimodal.image.chunkStrategy to set image chunking methods, and the chunkStrategy and segmentSeconds under multimodal.audio or multimodal.video to set audio or video chunking methods and durations.</p>
         */
        @NameInMap("multimodal")
        public UpdateKnowledgeBaseRequestBodyMultimodal multimodal;

        /**
         * <p>The updated name of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>product-docs-v2</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>Updates the default search configuration at the knowledge base level, which takes effect immediately for subsequent search requests. If omitted, the configuration remains unchanged.</p>
         */
        @NameInMap("searchConfiguration")
        public UpdateKnowledgeBaseRequestBodySearchConfiguration searchConfiguration;

        public static UpdateKnowledgeBaseRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateKnowledgeBaseRequestBody self = new UpdateKnowledgeBaseRequestBody();
            return TeaModel.build(map, self);
        }

        @Deprecated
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

        public UpdateKnowledgeBaseRequestBody setMultimodal(UpdateKnowledgeBaseRequestBodyMultimodal multimodal) {
            this.multimodal = multimodal;
            return this;
        }
        public UpdateKnowledgeBaseRequestBodyMultimodal getMultimodal() {
            return this.multimodal;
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
