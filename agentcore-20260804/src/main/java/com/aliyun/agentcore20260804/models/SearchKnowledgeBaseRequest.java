// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class SearchKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The search text and the search configuration overrides for the current request. If mode, count, fusion, and reranking parameters are omitted, the knowledge base configuration is used. If the knowledge base is not configured, the system default values specified in each field description are used. If metadataFilter is omitted, no metadata filtering is applied.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public SearchKnowledgeBaseRequestBody body;

    public static SearchKnowledgeBaseRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchKnowledgeBaseRequest self = new SearchKnowledgeBaseRequest();
        return TeaModel.build(map, self);
    }

    public SearchKnowledgeBaseRequest setBody(SearchKnowledgeBaseRequestBody body) {
        this.body = body;
        return this;
    }
    public SearchKnowledgeBaseRequestBody getBody() {
        return this.body;
    }

    public static class SearchKnowledgeBaseRequestBodyAudios extends TeaModel {
        /**
         * <p>The pure Base64-encoded audio content. The decoded size cannot exceed 3 MiB, and the maximum duration is 30 seconds. Do not include URL or data URI prefixes.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAHGZ0eXBpc29t</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>The audio format. MP3, WAV, and M4A are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>mp3</p>
         */
        @NameInMap("format")
        public String format;

        public static SearchKnowledgeBaseRequestBodyAudios build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseRequestBodyAudios self = new SearchKnowledgeBaseRequestBodyAudios();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseRequestBodyAudios setData(String data) {
            this.data = data;
            return this;
        }
        public String getData() {
            return this.data;
        }

        public SearchKnowledgeBaseRequestBodyAudios setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class SearchKnowledgeBaseRequestBodyImages extends TeaModel {
        /**
         * <p>The pure Base64-encoded image content. The decoded size cannot exceed 5 MiB, and the total number of pixels cannot exceed 20 million. Do not include URL or data URI prefixes.</p>
         * 
         * <strong>example:</strong>
         * <p>iVBORw0KGgo=</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>The image format. PNG and JPEG are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>png</p>
         */
        @NameInMap("format")
        public String format;

        public static SearchKnowledgeBaseRequestBodyImages build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseRequestBodyImages self = new SearchKnowledgeBaseRequestBodyImages();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseRequestBodyImages setData(String data) {
            this.data = data;
            return this;
        }
        public String getData() {
            return this.data;
        }

        public SearchKnowledgeBaseRequestBodyImages setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class SearchKnowledgeBaseRequestBodyTags extends TeaModel {
        /**
         * <p>The document must contain all the specified tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;,&quot;水泵&quot;]</p>
         */
        @NameInMap("andAll")
        public java.util.List<String> andAll;

        /**
         * <p>The document matches if it contains any of the specified tags.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;,&quot;水泵&quot;]</p>
         */
        @NameInMap("orAll")
        public java.util.List<String> orAll;

        public static SearchKnowledgeBaseRequestBodyTags build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseRequestBodyTags self = new SearchKnowledgeBaseRequestBodyTags();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseRequestBodyTags setAndAll(java.util.List<String> andAll) {
            this.andAll = andAll;
            return this;
        }
        public java.util.List<String> getAndAll() {
            return this.andAll;
        }

        public SearchKnowledgeBaseRequestBodyTags setOrAll(java.util.List<String> orAll) {
            this.orAll = orAll;
            return this;
        }
        public java.util.List<String> getOrAll() {
            return this.orAll;
        }

    }

    public static class SearchKnowledgeBaseRequestBodyVideos extends TeaModel {
        /**
         * <p>The pure Base64-encoded video content. The decoded size cannot exceed 5 MiB, and the maximum duration is 60 seconds. Do not include URL or data URI prefixes.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAHGZ0eXBpc29t</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>The video format. MP4, MOV, and WebM are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>mp4</p>
         */
        @NameInMap("format")
        public String format;

        public static SearchKnowledgeBaseRequestBodyVideos build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseRequestBodyVideos self = new SearchKnowledgeBaseRequestBodyVideos();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseRequestBodyVideos setData(String data) {
            this.data = data;
            return this;
        }
        public String getData() {
            return this.data;
        }

        public SearchKnowledgeBaseRequestBodyVideos setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class SearchKnowledgeBaseRequestBody extends TeaModel {
        /**
         * <p>The audio query. If this parameter is provided, you must provide both the format and the pure Base64-encoded data. MP3, WAV, and M4A formats are supported. The decoded size cannot exceed 3 MiB, and the maximum duration is 30 seconds.</p>
         */
        @NameInMap("audios")
        public java.util.List<SearchKnowledgeBaseRequestBodyAudios> audios;

        /**
         * <p>The image query. If this parameter is provided, you must provide both the format and the pure Base64-encoded data. PNG and JPEG formats are supported. The decoded size cannot exceed 5 MiB, and the total number of pixels cannot exceed 20 million.</p>
         */
        @NameInMap("images")
        public java.util.List<SearchKnowledgeBaseRequestBodyImages> images;

        /**
         * <p>The media return mode. Default value: REFERENCE. For ready media results, a mediaToken is returned. You can use the mediaToken to call agentcore:GetChunkMediaUrl to obtain the media download URL. In URL mode, the mediaUrl, expiresAt, and contentType are returned directly based on search permissions. The tokens and signed URLs in both modes are valid for 15 minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("mediaReturnMode")
        public String mediaReturnMode;

        /**
         * <p>The JSON expression tree used to filter search results based on document metadata. The maximum length is 8,192 characters. Logical nodes include {&quot;AndAll&quot;:[child nodes...]} (all conditions met), {&quot;OrAll&quot;:[child nodes...]} (any condition met), and {&quot;NotAll&quot;:[child nodes...]} (no conditions met). Nesting is supported. Leaf nodes are formatted as {&quot;Key&quot;:field name,&quot;Operator&quot;:operator,&quot;Value&quot;:value}. For In and NotIn operators, use &quot;Values&quot;:[values...]. Valid operators are Equals, NotEquals, In, NotIn, GreaterThan, GreaterThanOrEqual, LessThan, LessThanOrEqual, StartsWith, and StringContains. Range operators apply only to LONG, DOUBLE, and DATETIME types. String operators apply only to the STRING type. Fields must be declared in the knowledge base metadataSchema. The nesting depth cannot exceed 5, and the total number of leaf conditions cannot exceed 20. DATETIME values accept ISO-8601 format with time zones, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd. OTS DSL, system fields, and tenant-controlled fields are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AndAll&quot;:[{&quot;Key&quot;:&quot;env&quot;,&quot;Operator&quot;:&quot;In&quot;,&quot;Values&quot;:[&quot;prod&quot;,&quot;staging&quot;]},{&quot;Key&quot;:&quot;score&quot;,&quot;Operator&quot;:&quot;GreaterThan&quot;,&quot;Value&quot;:&quot;0.8&quot;}]}</p>
         */
        @NameInMap("metadataFilter")
        public String metadataFilter;

        /**
         * <p>The retrieval mode. KEYWORD indicates keyword retrieval, VECTOR indicates vector retrieval, and HYBRID indicates hybrid retrieval. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is HYBRID.</p>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The text used for both keyword retrieval and vector retrieval. The maximum length is 4,096 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Product documentation</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The fusion algorithm. RRF indicates reciprocal rank fusion, and WEIGHTED indicates weighted normalization fusion. This parameter takes effect only in HYBRID mode. If WEIGHTED is explicitly passed in a non-HYBRID mode, an InvalidParameter error is returned. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is RRF.</p>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to enable reranking. This parameter applies to the KEYWORD, VECTOR, and HYBRID modes. An explicit value overrides the knowledge base configuration. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is false.</p>
         */
        @NameInMap("rerank")
        public Boolean rerank;

        /**
         * <p>The reranking model. This parameter takes effect in all search modes when reranking is enabled. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is qwen3-rerank. Score distributions of different models cannot be compared horizontally. Use the same model for a specific knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>The returned chunk types. You can specify a combination of TEXT, IMAGE, AUDIO, or VIDEO. Empty arrays or duplicate values are not allowed. If omitted, all chunk types supported by the knowledge base are searched. For plain text knowledge bases, only TEXT is searched. This parameter can also be omitted when using image, audio, or video queries. Specify TEXT to search only the body text.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;]</p>
         */
        @NameInMap("resultTypes")
        public java.util.List<String> resultTypes;

        /**
         * <p>The RRF fusion parameter k that overrides the knowledge base configuration for the current request. This parameter takes effect only in HYBRID mode and must be greater than 0. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 60.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>The document tag filter used to filter chunks. If omitted, no tag filtering is applied. If specified, you can fill in only one of orAll and andAll. Each item supports 1 to 64 tags. Each tag must be 1 to 128 characters in length. Duplicate tags are automatically deduplicated. If metadataFilter is also specified, the document must meet both the tag and metadata filtering conditions.</p>
         */
        @NameInMap("tags")
        public SearchKnowledgeBaseRequestBodyTags tags;

        /**
         * <p>The expected number of results. Valid values: 1 to 100. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 10. The actual number of results may be smaller after permission and filtering verification.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED fusion. Valid values: 0 to 1. The keyword path weight is 1 minus this value. If omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 0.7.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        /**
         * <p>The video query. If this parameter is provided, you must provide both the format and the pure Base64-encoded data. MP4, MOV, and WebM formats are supported. The decoded size cannot exceed 5 MiB, and the maximum duration is 60 seconds.</p>
         */
        @NameInMap("videos")
        public java.util.List<SearchKnowledgeBaseRequestBodyVideos> videos;

        public static SearchKnowledgeBaseRequestBody build(java.util.Map<String, ?> map) throws Exception {
            SearchKnowledgeBaseRequestBody self = new SearchKnowledgeBaseRequestBody();
            return TeaModel.build(map, self);
        }

        public SearchKnowledgeBaseRequestBody setAudios(java.util.List<SearchKnowledgeBaseRequestBodyAudios> audios) {
            this.audios = audios;
            return this;
        }
        public java.util.List<SearchKnowledgeBaseRequestBodyAudios> getAudios() {
            return this.audios;
        }

        public SearchKnowledgeBaseRequestBody setImages(java.util.List<SearchKnowledgeBaseRequestBodyImages> images) {
            this.images = images;
            return this;
        }
        public java.util.List<SearchKnowledgeBaseRequestBodyImages> getImages() {
            return this.images;
        }

        public SearchKnowledgeBaseRequestBody setMediaReturnMode(String mediaReturnMode) {
            this.mediaReturnMode = mediaReturnMode;
            return this;
        }
        public String getMediaReturnMode() {
            return this.mediaReturnMode;
        }

        public SearchKnowledgeBaseRequestBody setMetadataFilter(String metadataFilter) {
            this.metadataFilter = metadataFilter;
            return this;
        }
        public String getMetadataFilter() {
            return this.metadataFilter;
        }

        public SearchKnowledgeBaseRequestBody setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public SearchKnowledgeBaseRequestBody setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public SearchKnowledgeBaseRequestBody setRankAlgorithm(String rankAlgorithm) {
            this.rankAlgorithm = rankAlgorithm;
            return this;
        }
        public String getRankAlgorithm() {
            return this.rankAlgorithm;
        }

        public SearchKnowledgeBaseRequestBody setRerank(Boolean rerank) {
            this.rerank = rerank;
            return this;
        }
        public Boolean getRerank() {
            return this.rerank;
        }

        public SearchKnowledgeBaseRequestBody setRerankModel(String rerankModel) {
            this.rerankModel = rerankModel;
            return this;
        }
        public String getRerankModel() {
            return this.rerankModel;
        }

        public SearchKnowledgeBaseRequestBody setResultTypes(java.util.List<String> resultTypes) {
            this.resultTypes = resultTypes;
            return this;
        }
        public java.util.List<String> getResultTypes() {
            return this.resultTypes;
        }

        public SearchKnowledgeBaseRequestBody setRrfK(Integer rrfK) {
            this.rrfK = rrfK;
            return this;
        }
        public Integer getRrfK() {
            return this.rrfK;
        }

        public SearchKnowledgeBaseRequestBody setTags(SearchKnowledgeBaseRequestBodyTags tags) {
            this.tags = tags;
            return this;
        }
        public SearchKnowledgeBaseRequestBodyTags getTags() {
            return this.tags;
        }

        public SearchKnowledgeBaseRequestBody setTopK(Integer topK) {
            this.topK = topK;
            return this;
        }
        public Integer getTopK() {
            return this.topK;
        }

        public SearchKnowledgeBaseRequestBody setVectorWeight(Double vectorWeight) {
            this.vectorWeight = vectorWeight;
            return this;
        }
        public Double getVectorWeight() {
            return this.vectorWeight;
        }

        public SearchKnowledgeBaseRequestBody setVideos(java.util.List<SearchKnowledgeBaseRequestBodyVideos> videos) {
            this.videos = videos;
            return this;
        }
        public java.util.List<SearchKnowledgeBaseRequestBodyVideos> getVideos() {
            return this.videos;
        }

    }

}
