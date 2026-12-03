// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public GetTestObjectResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetTestObjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectResponseBody self = new GetTestObjectResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTestObjectResponseBody setData(GetTestObjectResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTestObjectResponseBodyData getData() {
        return this.data;
    }

    public GetTestObjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetTestObjectResponseBodyDataAccessConfigs extends TeaModel {
        /**
         * <p>认证类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>none</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>环境。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>staging</p>
         */
        @NameInMap("Environment")
        public String environment;

        /**
         * <p>是否配置了凭证引用。此字段仅返回布尔值。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasCredentialRefs")
        public Boolean hasCredentialRefs;

        /**
         * <p>键。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>staging</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>方式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        public static GetTestObjectResponseBodyDataAccessConfigs build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataAccessConfigs self = new GetTestObjectResponseBodyDataAccessConfigs();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataAccessConfigs setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setEnvironment(String environment) {
            this.environment = environment;
            return this;
        }
        public String getEnvironment() {
            return this.environment;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setHasCredentialRefs(Boolean hasCredentialRefs) {
            this.hasCredentialRefs = hasCredentialRefs;
            return this;
        }
        public Boolean getHasCredentialRefs() {
            return this.hasCredentialRefs;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetTestObjectResponseBodyDataCapabilities extends TeaModel {
        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>是否支持基于该对象生成测试用例。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsCaseGeneration")
        public Boolean supportsCaseGeneration;

        /**
         * <p>是否支持通过对话发起测试。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsConversationTesting")
        public Boolean supportsConversationTesting;

        /**
         * <p>是否支持使用结构化测试任务。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsStructuredTesting")
        public Boolean supportsStructuredTesting;

        public static GetTestObjectResponseBodyDataCapabilities build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataCapabilities self = new GetTestObjectResponseBodyDataCapabilities();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataCapabilities setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetTestObjectResponseBodyDataCapabilities setSupportsCaseGeneration(Boolean supportsCaseGeneration) {
            this.supportsCaseGeneration = supportsCaseGeneration;
            return this;
        }
        public Boolean getSupportsCaseGeneration() {
            return this.supportsCaseGeneration;
        }

        public GetTestObjectResponseBodyDataCapabilities setSupportsConversationTesting(Boolean supportsConversationTesting) {
            this.supportsConversationTesting = supportsConversationTesting;
            return this;
        }
        public Boolean getSupportsConversationTesting() {
            return this.supportsConversationTesting;
        }

        public GetTestObjectResponseBodyDataCapabilities setSupportsStructuredTesting(Boolean supportsStructuredTesting) {
            this.supportsStructuredTesting = supportsStructuredTesting;
            return this;
        }
        public Boolean getSupportsStructuredTesting() {
            return this.supportsStructuredTesting;
        }

    }

    public static class GetTestObjectResponseBodyDataExecutionTargetRef extends TeaModel {
        /**
         * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent_snapshot</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static GetTestObjectResponseBodyDataExecutionTargetRef build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataExecutionTargetRef self = new GetTestObjectResponseBodyDataExecutionTargetRef();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataExecutionTargetRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetTestObjectResponseBodyDataExecutionTargetRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetTestObjectResponseBodyDataExecutionTargetRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetTestObjectResponseBodyDataExecutionTargetRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public GetTestObjectResponseBodyDataExecutionTargetRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class GetTestObjectResponseBodyDataKnowledgeRefs extends TeaModel {
        /**
         * <p>相对于知识库根目录的路径。</p>
         * 
         * <strong>example:</strong>
         * <p>regression/login</p>
         */
        @NameInMap("DirectoryPath")
        public String directoryPath;

        /**
         * <p>文件 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
         */
        @NameInMap("FileId")
        public String fileId;

        /**
         * <p>知识库 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        public static GetTestObjectResponseBodyDataKnowledgeRefs build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataKnowledgeRefs self = new GetTestObjectResponseBodyDataKnowledgeRefs();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataKnowledgeRefs setDirectoryPath(String directoryPath) {
            this.directoryPath = directoryPath;
            return this;
        }
        public String getDirectoryPath() {
            return this.directoryPath;
        }

        public GetTestObjectResponseBodyDataKnowledgeRefs setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public GetTestObjectResponseBodyDataKnowledgeRefs setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

    }

    public static class GetTestObjectResponseBodyDataTestObjectRef extends TeaModel {
        /**
         * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent_snapshot</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static GetTestObjectResponseBodyDataTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataTestObjectRef self = new GetTestObjectResponseBodyDataTestObjectRef();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetTestObjectResponseBodyDataTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetTestObjectResponseBodyDataTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetTestObjectResponseBodyDataTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public GetTestObjectResponseBodyDataTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class GetTestObjectResponseBodyData extends TeaModel {
        /**
         * <p>测试对象在不同环境下的接入配置。</p>
         */
        @NameInMap("AccessConfigs")
        public java.util.List<GetTestObjectResponseBodyDataAccessConfigs> accessConfigs;

        /**
         * <p>当前对象或工作空间支持的操作能力。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Capabilities")
        public GetTestObjectResponseBodyDataCapabilities capabilities;

        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>引用内容的摘要，用于核对所引用的版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>执行测试时使用的目标对象引用。</p>
         */
        @NameInMap("ExecutionTargetRef")
        public GetTestObjectResponseBodyDataExecutionTargetRef executionTargetRef;

        /**
         * <p>关联知识库中的文件或目录引用。</p>
         */
        @NameInMap("KnowledgeRefs")
        public java.util.List<GetTestObjectResponseBodyDataKnowledgeRefs> knowledgeRefs;

        /**
         * <p>名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public String revision;

        /**
         * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TestObjectRef")
        public GetTestObjectResponseBodyDataTestObjectRef testObjectRef;

        /**
         * <p>本次测试覆盖的功能或对象范围。</p>
         */
        @NameInMap("TestScope")
        public java.util.Map<String, ?> testScope;

        public static GetTestObjectResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyData self = new GetTestObjectResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyData setAccessConfigs(java.util.List<GetTestObjectResponseBodyDataAccessConfigs> accessConfigs) {
            this.accessConfigs = accessConfigs;
            return this;
        }
        public java.util.List<GetTestObjectResponseBodyDataAccessConfigs> getAccessConfigs() {
            return this.accessConfigs;
        }

        public GetTestObjectResponseBodyData setCapabilities(GetTestObjectResponseBodyDataCapabilities capabilities) {
            this.capabilities = capabilities;
            return this;
        }
        public GetTestObjectResponseBodyDataCapabilities getCapabilities() {
            return this.capabilities;
        }

        public GetTestObjectResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetTestObjectResponseBodyData setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetTestObjectResponseBodyData setExecutionTargetRef(GetTestObjectResponseBodyDataExecutionTargetRef executionTargetRef) {
            this.executionTargetRef = executionTargetRef;
            return this;
        }
        public GetTestObjectResponseBodyDataExecutionTargetRef getExecutionTargetRef() {
            return this.executionTargetRef;
        }

        public GetTestObjectResponseBodyData setKnowledgeRefs(java.util.List<GetTestObjectResponseBodyDataKnowledgeRefs> knowledgeRefs) {
            this.knowledgeRefs = knowledgeRefs;
            return this;
        }
        public java.util.List<GetTestObjectResponseBodyDataKnowledgeRefs> getKnowledgeRefs() {
            return this.knowledgeRefs;
        }

        public GetTestObjectResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetTestObjectResponseBodyData setRevision(String revision) {
            this.revision = revision;
            return this;
        }
        public String getRevision() {
            return this.revision;
        }

        public GetTestObjectResponseBodyData setTestObjectRef(GetTestObjectResponseBodyDataTestObjectRef testObjectRef) {
            this.testObjectRef = testObjectRef;
            return this;
        }
        public GetTestObjectResponseBodyDataTestObjectRef getTestObjectRef() {
            return this.testObjectRef;
        }

        public GetTestObjectResponseBodyData setTestScope(java.util.Map<String, ?> testScope) {
            this.testScope = testScope;
            return this;
        }
        public java.util.Map<String, ?> getTestScope() {
            return this.testScope;
        }

    }

}
