// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BeginAssetUploadRequest extends TeaModel {
    /**
     * <p>新建资产或为已有资产申请上传地址。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public BeginAssetUploadRequestBody body;

    /**
     * <p>可选的幂等标识，最长 128 个字符，不能仅包含空白。仅对该资产最近一次上传请求有效。以相同标识重试时，请保持所有参数一致，否则返回 409。再次发起上传会替换前一次标识。</p>
     * 
     * <strong>example:</strong>
     * <p>asset-upload-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static BeginAssetUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        BeginAssetUploadRequest self = new BeginAssetUploadRequest();
        return TeaModel.build(map, self);
    }

    public BeginAssetUploadRequest setBody(BeginAssetUploadRequestBody body) {
        this.body = body;
        return this;
    }
    public BeginAssetUploadRequestBody getBody() {
        return this.body;
    }

    public BeginAssetUploadRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules extends TeaModel {
        /**
         * <p>是否在解析时删除 URL 和邮箱地址。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("removeUrlsAndEmails")
        public Boolean removeUrlsAndEmails;

        /**
         * <p>是否将连续空格、换行、制表符替换为单个空格。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("replaceConsecutiveWhitespace")
        public Boolean replaceConsecutiveWhitespace;

        public static BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules self = new BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class BeginAssetUploadRequestBodyChunkConfiguration extends TeaModel {
        /**
         * <p>仅 BY_HEADING 生效。标题层级为 1 至 6，层级数字小于或等于该值的标题作为分块边界。</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>分块的最大字符数，取值为 1 至 6000。</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>仅 BY_LENGTH 生效。相邻分块的重叠字符数，取值大于等于 0 且小于 maxChunkSize，默认为 0。</p>
         * 
         * <strong>example:</strong>
         * <p>40</p>
         */
        @NameInMap("overlapSize")
        public Integer overlapSize;

        /**
         * <p>切分前的文本预处理规则。</p>
         */
        @NameInMap("preprocessRules")
        public BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>BY_SEPARATOR 下必填且非空，按字面字符串整体匹配，不使用正则；其他策略忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>分块策略。AUTO 表示自动分块，BY_SEPARATOR 表示按分隔符分块。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static BeginAssetUploadRequestBodyChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            BeginAssetUploadRequestBodyChunkConfiguration self = new BeginAssetUploadRequestBodyChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public BeginAssetUploadRequestBodyChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public BeginAssetUploadRequestBodyChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public BeginAssetUploadRequestBodyChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public BeginAssetUploadRequestBodyChunkConfiguration setPreprocessRules(BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public BeginAssetUploadRequestBodyChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public BeginAssetUploadRequestBodyChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public BeginAssetUploadRequestBodyChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class BeginAssetUploadRequestBodyMetadata extends TeaModel {
        /**
         * <p>metadataSchema 中声明的字段名；同一请求中不得重复。固定值及系统变量字段由服务端生成，不接受客户覆盖。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>department</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>按 schema 类型解析的字符串。上传时省略或空值表示未赋值，由 schema 填充；UpdateAsset 中省略、null 或空串表示删除该 key，未提交的 key 保持不变。DATETIME 接受 ISO 8601 含时区、yyyy-MM-dd HH:mm:ss 或 yyyy-MM-dd。</p>
         * 
         * <strong>example:</strong>
         * <p>engineering</p>
         */
        @NameInMap("value")
        public String value;

        public static BeginAssetUploadRequestBodyMetadata build(java.util.Map<String, ?> map) throws Exception {
            BeginAssetUploadRequestBodyMetadata self = new BeginAssetUploadRequestBodyMetadata();
            return TeaModel.build(map, self);
        }

        public BeginAssetUploadRequestBodyMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public BeginAssetUploadRequestBodyMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class BeginAssetUploadRequestBody extends TeaModel {
        /**
         * <p>资产标识。省略时自动生成。如果同时省略 clientToken，每次请求都将创建新资产。覆盖上传时请指定已有资产的 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>智能模式下请省略。自定义模式可设置本次上传的文档分块策略。支持 AUTO 和 BY_SEPARATOR。maxChunkSize 为 1 至 6000 个字符。省略时使用知识库默认配置。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;strategy&quot;:&quot;AUTO&quot;,&quot;maxChunkSize&quot;:1000}</p>
         */
        @NameInMap("chunkConfiguration")
        public BeginAssetUploadRequestBodyChunkConfiguration chunkConfiguration;

        /**
         * <p>原件 MIME 类型，省略时根据 fileName 推断。PUT 请求须原样携带响应 headers 中的 Content-Type。</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>原件文件名，最长 255 个字符，不得携带路径。新增和覆盖时，文件类型必须在知识库允许的上传范围内。多模态库的允许类型可通过 GetKnowledgeBase 返回的 multimodal.assetTypes 查看。图片支持 png、jpg、jpeg，音频支持 mp3、wav、m4a，视频支持 mp4、mov、webm。文档内嵌图片不受独立图片上传限制。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>资产级元数据键值对，仅允许 metadataSchema 声明的字段，value 使用字符串表示并按字段类型校验。value 省略、为 null 或空字符串时视为未提供，按 schema 中的固定值或系统变量自动填充；客户端显式覆盖固定值或系统变量字段时由后端拒绝。</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;category&quot;,&quot;value&quot;:&quot;manual&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<BeginAssetUploadRequestBodyMetadata> metadata;

        /**
         * <p>是否允许覆盖同一 assetId 的资产，默认为 false。设置为 true 时，若满足 sourceETag 的复用条件，则复用上传会话。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overwrite")
        public Boolean overwrite;

        /**
         * <p>来源文件的版本标识，如源对象的 ETag，最长 1024 个字符，不能为空或仅包含空白。指定 assetId 和 overwrite=true 时，如果来源、版本、导入参数及处理配置均未改变，可复用当前有效会话。省略该字段则不按来源版本去重。</p>
         * 
         * <strong>example:</strong>
         * <p>source-etag-v1</p>
         */
        @NameInMap("sourceETag")
        public String sourceETag;

        /**
         * <p>可选的上游源系统最后修改时间，epoch 毫秒，由客户声明、系统不核实；用于 SOURCE_MODIFIED_TIME 系统变量，不传时该变量为空，事件流导入时由系统维护。</p>
         * 
         * <strong>example:</strong>
         * <p>1788000000000</p>
         */
        @NameInMap("sourceModifiedTime")
        public Long sourceModifiedTime;

        /**
         * <p>可选的上游原件出处，最长 1024 个字符，由客户声明、系统不核实；用于 SOURCE_URI 系统变量，不传时该变量为空，事件流导入时由系统维护。</p>
         * 
         * <strong>example:</strong>
         * <p>oss://my-bucket/docs/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>当前资产的标签，最多 64 个，每个为 1 至 128 个字符。重复标签会去重。覆盖上传时省略则保留已发布的标签。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;设备维护&quot;]</p>
         */
        @NameInMap("tags")
        public java.util.List<String> tags;

        public static BeginAssetUploadRequestBody build(java.util.Map<String, ?> map) throws Exception {
            BeginAssetUploadRequestBody self = new BeginAssetUploadRequestBody();
            return TeaModel.build(map, self);
        }

        public BeginAssetUploadRequestBody setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public BeginAssetUploadRequestBody setChunkConfiguration(BeginAssetUploadRequestBodyChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public BeginAssetUploadRequestBodyChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public BeginAssetUploadRequestBody setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public BeginAssetUploadRequestBody setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public BeginAssetUploadRequestBody setMetadata(java.util.List<BeginAssetUploadRequestBodyMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<BeginAssetUploadRequestBodyMetadata> getMetadata() {
            return this.metadata;
        }

        public BeginAssetUploadRequestBody setOverwrite(Boolean overwrite) {
            this.overwrite = overwrite;
            return this;
        }
        public Boolean getOverwrite() {
            return this.overwrite;
        }

        public BeginAssetUploadRequestBody setSourceETag(String sourceETag) {
            this.sourceETag = sourceETag;
            return this;
        }
        public String getSourceETag() {
            return this.sourceETag;
        }

        public BeginAssetUploadRequestBody setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public BeginAssetUploadRequestBody setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public BeginAssetUploadRequestBody setTags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<String> getTags() {
            return this.tags;
        }

    }

}
