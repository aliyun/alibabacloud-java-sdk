// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class SearchKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The search text and the search configuration overrides for the current request. If the mode, count, fusion, and reranking parameters are omitted, the knowledge base configuration is used. If the knowledge base is not configured, the system default values specified in each field description are used. If metadataFilter is omitted, no metadata filtering is applied.</p>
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
         * <p>纯 Base64 编码，解码后不超过 3 MiB。最长 30 秒。禁止传入 URL 或 data URI 前缀。</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAHGZ0eXBpc29t</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>支持 mp3、wav、m4a。</p>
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
         * <p>纯 Base64 编码，解码后不超过 5 MiB，像素总数不超过 2000 万。禁止传入 URL 或 data URI 前缀。</p>
         * 
         * <strong>example:</strong>
         * <p>iVBORw0KGgo=</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>支持 png 和 jpeg。</p>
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
         * <p>文档必须同时包含全部指定标签。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;,&quot;水泵&quot;]</p>
         */
        @NameInMap("andAll")
        public java.util.List<String> andAll;

        /**
         * <p>文档包含任一指定标签即可。</p>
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
         * <p>纯 Base64 编码，解码后不超过 5 MiB，最长 60 秒。禁止传入 URL 或 data URI 前缀。</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAHGZ0eXBpc29t</p>
         */
        @NameInMap("data")
        public String data;

        /**
         * <p>支持 mp4、mov、webm。</p>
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
         * <p>提供此项时，须同时提供 format 和纯 Base64 编码的 data。支持 mp3、wav、m4a，解码后不超过 3 MiB，最长 30 秒。</p>
         */
        @NameInMap("audios")
        public java.util.List<SearchKnowledgeBaseRequestBodyAudios> audios;

        /**
         * <p>提供此项时，须同时提供 format 和纯 Base64 编码的 data。支持 png 和 jpeg，解码后不超过 5 MiB，像素总数不超过 2000 万。</p>
         */
        @NameInMap("images")
        public java.util.List<SearchKnowledgeBaseRequestBodyImages> images;

        /**
         * <p>默认 REFERENCE。已就绪的媒体结果返回 mediaToken，使用 mediaToken 通过 agentcore:GetChunkMediaUrl 换取媒体下载地址。URL 模式凭检索权限直接返回 mediaUrl、expiresAt 和 contentType。两种模式的令牌和签名地址有效期均为 15 分钟。</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("mediaReturnMode")
        public String mediaReturnMode;

        /**
         * <p>The JSON expression tree used to filter search results by document metadata. The maximum length is 8,192 characters. Logical nodes include {&quot;AndAll&quot;:[child nodes...]} (all conditions met), {&quot;OrAll&quot;:[child nodes...]} (any condition met), and {&quot;NotAll&quot;:[child nodes...]} (no conditions met). Nesting is supported. Leaf nodes are formatted as {&quot;Key&quot;:field name,&quot;Operator&quot;:operator,&quot;Value&quot;:value}. For In and NotIn operators, use &quot;Values&quot;:[values...]. Valid operators include Equals, NotEquals, In, NotIn, GreaterThan, GreaterThanOrEqual, LessThan, LessThanOrEqual, StartsWith, and StringContains. Range operators apply only to LONG, DOUBLE, and DATETIME types. String operators apply only to the STRING type. Fields must be declared in the metadataSchema of the knowledge base. The nesting depth cannot exceed 5, and the total number of leaf conditions cannot exceed 20. DATETIME values accept ISO-8601 format with time zones, yyyy-MM-dd HH:mm:ss, or yyyy-MM-dd. OTS DSL, system fields, and tenant control fields are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;AndAll&quot;:[{&quot;Key&quot;:&quot;env&quot;,&quot;Operator&quot;:&quot;In&quot;,&quot;Values&quot;:[&quot;prod&quot;,&quot;staging&quot;]},{&quot;Key&quot;:&quot;score&quot;,&quot;Operator&quot;:&quot;GreaterThan&quot;,&quot;Value&quot;:&quot;0.8&quot;}]}</p>
         */
        @NameInMap("metadataFilter")
        public String metadataFilter;

        /**
         * <p>The retrieve mode. Valid values:</p>
         * <ul>
         * <li>KEYWORD: Keyword retrieve.</li>
         * <li>VECTOR: Vector retrieve.</li>
         * <li>HYBRID: Hybrid retrieve.
         * If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is HYBRID.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HYBRID</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The text used for both keyword retrieve and vector retrieve. The maximum length is 4,096 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Product documentation</p>
         */
        @NameInMap("query")
        public String query;

        /**
         * <p>The fusion algorithm. Valid values:</p>
         * <ul>
         * <li>RRF: Reciprocal rank fusion.</li>
         * <li>WEIGHTED: Weighted normalization fusion.
         * This parameter takes effect only in HYBRID mode. If WEIGHTED is explicitly passed in a non-HYBRID mode, an InvalidParameter error is returned. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is RRF.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RRF</p>
         */
        @NameInMap("rankAlgorithm")
        public String rankAlgorithm;

        /**
         * <p>Specifies whether to rerank the results. This parameter applies to the KEYWORD, VECTOR, and HYBRID modes. An explicit value overrides the knowledge base configuration. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is false.</p>
         */
        @NameInMap("rerank")
        public Boolean rerank;

        /**
         * <p>The reranking model. This parameter takes effect in all search modes when reranking is enabled. Valid values: qwen3-rerank, qwen3.7-text-rerank, gte-rerank-v2, and qwen3-vl-rerank. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is qwen3-rerank. Score distributions across different models are not comparable. Use a fixed model for each knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-rerank</p>
         */
        @NameInMap("rerankModel")
        public String rerankModel;

        /**
         * <p>可组合指定 TEXT、IMAGE、AUDIO 或 VIDEO，不允许空数组或重复值。省略时检索知识库支持的全部切片类型，纯文本库仅检索 TEXT。使用图片、音频或视频查询时也可省略。仅检索正文时请指定 TEXT。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;IMAGE&quot;]</p>
         */
        @NameInMap("resultTypes")
        public java.util.List<String> resultTypes;

        /**
         * <p>The RRF fusion parameter k that overrides the knowledge base configuration for the current request. This parameter takes effect only in HYBRID mode and must be greater than 0. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 60.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("rrfK")
        public Integer rrfK;

        /**
         * <p>按文档标签筛选切片。省略时不按标签过滤。指定时只能填写 orAll 和 andAll 中的一项。每项支持 1 至 64 个标签，每个标签为 1 至 128 个字符，重复标签会去重。同时指定 metadataFilter 时，文档必须同时满足标签和元数据过滤条件。</p>
         */
        @NameInMap("tags")
        public SearchKnowledgeBaseRequestBodyTags tags;

        /**
         * <p>The expected number of results. Valid values: 1 to 100. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 10. The actual number of results may be smaller after permission and filtering verification.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("topK")
        public Integer topK;

        /**
         * <p>The vector path weight for WEIGHTED fusion. Valid values: 0 to 1. The keyword path weight is 1 minus this value. If this parameter is omitted, the knowledge base configuration is used. If the knowledge base is not configured, the default value is 0.7.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("vectorWeight")
        public Double vectorWeight;

        /**
         * <p>提供此项时，须同时提供 format 和纯 Base64 编码的 data。支持 mp4、mov、webm，解码后不超过 5 MiB，最长 60 秒。</p>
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
