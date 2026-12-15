// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadResponseBody extends TeaModel {
    /**
     * <p>请求成功时返回 SUCCESS，失败时返回对应的错误码。</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>已登记的原件及当前加工状态。ORIGINAL_STORED 表示已保存原件但未发布加工结果。</p>
     */
    @NameInMap("data")
    public CompleteProtectedOriginalUploadResponseBodyData data;

    /**
     * <p>本次请求返回的 HTTP 状态码。</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>请求的处理结果。请求失败时，可结合 code 查看原因。</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>本次请求的唯一标识。排查问题时，请提供此 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>返回 true 表示原件已合并并保存。请调用 ProcessProtectedOriginal 提交加工任务。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static CompleteProtectedOriginalUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CompleteProtectedOriginalUploadResponseBody self = new CompleteProtectedOriginalUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CompleteProtectedOriginalUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CompleteProtectedOriginalUploadResponseBody setData(CompleteProtectedOriginalUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CompleteProtectedOriginalUploadResponseBodyData getData() {
        return this.data;
    }

    public CompleteProtectedOriginalUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CompleteProtectedOriginalUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CompleteProtectedOriginalUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CompleteProtectedOriginalUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules extends TeaModel {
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

        public static CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules self = new CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules setRemoveUrlsAndEmails(Boolean removeUrlsAndEmails) {
            this.removeUrlsAndEmails = removeUrlsAndEmails;
            return this;
        }
        public Boolean getRemoveUrlsAndEmails() {
            return this.removeUrlsAndEmails;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules setReplaceConsecutiveWhitespace(Boolean replaceConsecutiveWhitespace) {
            this.replaceConsecutiveWhitespace = replaceConsecutiveWhitespace;
            return this;
        }
        public Boolean getReplaceConsecutiveWhitespace() {
            return this.replaceConsecutiveWhitespace;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration extends TeaModel {
        /**
         * <p>BY_HEADING 下必填且范围为 1 至 6。小于等于此级数的标题均作为边界；更深标题保留在正文，超长节按段落或句子回退，无标题文档退化为智能切分。其他策略忽略，由后端按策略校验。</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("headingLevel")
        public Integer headingLevel;

        /**
         * <p>1 至 6000 字符，沿用 EB 的字符长度口径，不是 Token 数；省略使用服务端默认值。</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("maxChunkSize")
        public Integer maxChunkSize;

        /**
         * <p>仅 BY_LENGTH 生效，单位为字符，缺省为 0；有效值须大于等于 0 且小于有效 maxChunkSize，重叠后仍不超过最大分块长度。其他策略忽略，由后端按策略校验。</p>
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
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules preprocessRules;

        /**
         * <p>BY_SEPARATOR 下必填且非空，按字面字符串整体匹配，不使用正则；其他策略忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>\n\n</p>
         */
        @NameInMap("separator")
        public String separator;

        /**
         * <p>返回已保存的分块策略。AUTO 为自动分块，BY_SEPARATOR 为分隔符分块；BY_LENGTH 和 BY_HEADING 仅为历史配置兼容返回，新建或更新配置时一期仅接受 AUTO 和 BY_SEPARATOR。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AUTO</p>
         */
        @NameInMap("strategy")
        public String strategy;

        public static CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration self = new CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setHeadingLevel(Integer headingLevel) {
            this.headingLevel = headingLevel;
            return this;
        }
        public Integer getHeadingLevel() {
            return this.headingLevel;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setMaxChunkSize(Integer maxChunkSize) {
            this.maxChunkSize = maxChunkSize;
            return this;
        }
        public Integer getMaxChunkSize() {
            return this.maxChunkSize;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setOverlapSize(Integer overlapSize) {
            this.overlapSize = overlapSize;
            return this;
        }
        public Integer getOverlapSize() {
            return this.overlapSize;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setPreprocessRules(CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules preprocessRules) {
            this.preprocessRules = preprocessRules;
            return this;
        }
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfigurationPreprocessRules getPreprocessRules() {
            return this.preprocessRules;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setSeparator(String separator) {
            this.separator = separator;
            return this;
        }
        public String getSeparator() {
            return this.separator;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration setStrategy(String strategy) {
            this.strategy = strategy;
            return this;
        }
        public String getStrategy() {
            return this.strategy;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataLastError extends TeaModel {
        /**
         * <p>稳定的产品错误码；不返回内部任务标识、堆栈或存储地址。</p>
         * 
         * <strong>example:</strong>
         * <p>ProcessingFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>可向用户展示的脱敏错误摘要。</p>
         * 
         * <strong>example:</strong>
         * <p>文件解析失败。</p>
         */
        @NameInMap("message")
        public String message;

        public static CompleteProtectedOriginalUploadResponseBodyDataLastError build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataLastError self = new CompleteProtectedOriginalUploadResponseBodyDataLastError();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataLastError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataLastError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyDataMetadata extends TeaModel {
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

        public static CompleteProtectedOriginalUploadResponseBodyDataMetadata build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyDataMetadata self = new CompleteProtectedOriginalUploadResponseBodyDataMetadata();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyDataMetadata setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CompleteProtectedOriginalUploadResponseBodyDataMetadata setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CompleteProtectedOriginalUploadResponseBodyData extends TeaModel {
        /**
         * <p>资产的稳定 ID。新建时可指定；未指定 assetId 但提供 clientToken 时由平台按资源范围和 clientToken 稳定派生，两者均未提供时每次请求创建新资产。overwrite=true 可以为同一资产登记新的上传会话，新结果发布前继续使用旧发布版本。</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>本次资产处理使用的有效分块配置。上传显式配置优先于知识库默认值；后续知识库配置修改不改变该快照。</p>
         */
        @NameInMap("chunkConfiguration")
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration chunkConfiguration;

        /**
         * <p>当前已发布结果的 Chunk 总数，首次发布前为 0；重新分块或编辑处理中仍统计已发布结果。</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("chunkCount")
        public Integer chunkCount;

        /**
         * <p>该资产上传原件的 MIME 类型。</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>ISO 8601 UTC 时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>禁用后不参与普通查看、检索和下载；管理接口仍受管理权限控制。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>当前上传原件的文件名；修改显示名称不改变此值。</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>资产所属知识库。</p>
         * 
         * <strong>example:</strong>
         * <p>kb-001</p>
         */
        @NameInMap("knowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>当前上传或处理的脱敏错误；不含内部凭据、路径和运行标识。</p>
         */
        @NameInMap("lastError")
        public CompleteProtectedOriginalUploadResponseBodyDataLastError lastError;

        /**
         * <p>已生效的完整元数据键值列表，含常量和系统变量结果；涉及检索投影的补丁在新结果发布前不覆盖旧生效值。</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;department&quot;,&quot;value&quot;:&quot;engineering&quot;}]</p>
         */
        @NameInMap("metadata")
        public java.util.List<CompleteProtectedOriginalUploadResponseBodyDataMetadata> metadata;

        /**
         * <p>默认采用上传文件名，可通过 UpdateAsset 修改显示名称。</p>
         * 
         * <strong>example:</strong>
         * <p>guide.pdf</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>已发布版本存在且资产未禁用、未删除时为 true；重新分块或编辑失败时可能仍为 true，首次处理失败时为 false。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("publishedResultAvailable")
        public Boolean publishedResultAvailable;

        /**
         * <p>当前原件字节数；上传确认前不返回，确认后返回经 OSS HEAD 校验的实际大小。</p>
         * 
         * <strong>example:</strong>
         * <p>102400</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        /**
         * <p>源文件最后修改时间，UTC epoch 毫秒；未提供时不返回。</p>
         * 
         * <strong>example:</strong>
         * <p>1793066400000</p>
         */
        @NameInMap("sourceModifiedTime")
        public Long sourceModifiedTime;

        /**
         * <p>资产导入渠道，如 UPLOAD、OSS；由平台根据可信接入路径记录，不用于授予访问权限。</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOAD</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>原件来源的 URI，仅用于溯源，不是下载授权，也不触发服务端抓取。</p>
         * 
         * <strong>example:</strong>
         * <p>oss://source-bucket/path/guide.pdf</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        /**
         * <p>文档当前上传或处理状态。上传、重建和 Chunk 正文编辑均通过 GetAsset 轮询；PENDING 为等待处理，PROCESSING 为正在处理，完成发布后为 COMPLETED，最终失败为 FAILED 并返回 lastError。不表示某次历史请求的结果。首次处理失败没有可读结果；覆盖上传、重建或编辑期间以及失败后，已发布结果在启用和删除状态允许时仍可读。</p>
         * 
         * <strong>example:</strong>
         * <p>PROCESSING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>ISO 8601 UTC 时间。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>资产所属工作空间。</p>
         * 
         * <strong>example:</strong>
         * <p>ws-001</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static CompleteProtectedOriginalUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadResponseBodyData self = new CompleteProtectedOriginalUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setChunkConfiguration(CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration chunkConfiguration) {
            this.chunkConfiguration = chunkConfiguration;
            return this;
        }
        public CompleteProtectedOriginalUploadResponseBodyDataChunkConfiguration getChunkConfiguration() {
            return this.chunkConfiguration;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setChunkCount(Integer chunkCount) {
            this.chunkCount = chunkCount;
            return this;
        }
        public Integer getChunkCount() {
            return this.chunkCount;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setLastError(CompleteProtectedOriginalUploadResponseBodyDataLastError lastError) {
            this.lastError = lastError;
            return this;
        }
        public CompleteProtectedOriginalUploadResponseBodyDataLastError getLastError() {
            return this.lastError;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setMetadata(java.util.List<CompleteProtectedOriginalUploadResponseBodyDataMetadata> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.List<CompleteProtectedOriginalUploadResponseBodyDataMetadata> getMetadata() {
            return this.metadata;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setPublishedResultAvailable(Boolean publishedResultAvailable) {
            this.publishedResultAvailable = publishedResultAvailable;
            return this;
        }
        public Boolean getPublishedResultAvailable() {
            return this.publishedResultAvailable;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSourceModifiedTime(Long sourceModifiedTime) {
            this.sourceModifiedTime = sourceModifiedTime;
            return this;
        }
        public Long getSourceModifiedTime() {
            return this.sourceModifiedTime;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public CompleteProtectedOriginalUploadResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
