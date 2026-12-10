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
         * <p>接入配置 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("ConfigId")
        public String configId;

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

        /**
         * <p>该接入配置的修订号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>接入配置所关联的目标 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        /**
         * <p>接入目标的显示名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>订单查询服务</p>
         */
        @NameInMap("TargetName")
        public String targetName;

        /**
         * <p>接入目标的类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>service</p>
         */
        @NameInMap("TargetType")
        public String targetType;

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

        public GetTestObjectResponseBodyDataAccessConfigs setConfigId(String configId) {
            this.configId = configId;
            return this;
        }
        public String getConfigId() {
            return this.configId;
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

        public GetTestObjectResponseBodyDataAccessConfigs setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setTargetName(String targetName) {
            this.targetName = targetName;
            return this;
        }
        public String getTargetName() {
            return this.targetName;
        }

        public GetTestObjectResponseBodyDataAccessConfigs setTargetType(String targetType) {
            this.targetType = targetType;
            return this;
        }
        public String getTargetType() {
            return this.targetType;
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

    public static class GetTestObjectResponseBodyDataCoverage extends TeaModel {
        /**
         * <p>有可见的当前版本用例覆盖的有效功能点数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Covered")
        public Long covered;

        /**
         * <p>所选目标的有效功能点总数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("Total")
        public Long total;

        public static GetTestObjectResponseBodyDataCoverage build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataCoverage self = new GetTestObjectResponseBodyDataCoverage();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataCoverage setCovered(Long covered) {
            this.covered = covered;
            return this;
        }
        public Long getCovered() {
            return this.covered;
        }

        public GetTestObjectResponseBodyDataCoverage setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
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

    public static class GetTestObjectResponseBodyDataLatestTest extends TeaModel {
        /**
         * <p>报告中的用例总数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("CaseCount")
        public Long caseCount;

        /**
         * <p>报告所属的会话标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

        /**
         * <p>执行异常的用例数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ExecutionFailed")
        public Long executionFailed;

        /**
         * <p>生成该报告的执行标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>83a60031-6fc3-4e6e-90f1-742ef5231e16</p>
         */
        @NameInMap("ExecutionId")
        public String executionId;

        /**
         * <p>断言失败的用例数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Failed")
        public Long failed;

        /**
         * <p>报告记录的 UTC 结束时间，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T06:30:00Z</p>
         */
        @NameInMap("FinishedAt")
        public String finishedAt;

        /**
         * <p>未评估的用例数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("NotEvaluated")
        public Long notEvaluated;

        /**
         * <p>通过的用例数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        @NameInMap("Passed")
        public Long passed;

        /**
         * <p>报告修订号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>报告所属的会话任务标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>5c8715e2-bc3d-46c8-bd08-c5028f32c77e</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>报告标题。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>订单查询接口回归</p>
         */
        @NameInMap("Title")
        public String title;

        public static GetTestObjectResponseBodyDataLatestTest build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectResponseBodyDataLatestTest self = new GetTestObjectResponseBodyDataLatestTest();
            return TeaModel.build(map, self);
        }

        public GetTestObjectResponseBodyDataLatestTest setCaseCount(Long caseCount) {
            this.caseCount = caseCount;
            return this;
        }
        public Long getCaseCount() {
            return this.caseCount;
        }

        public GetTestObjectResponseBodyDataLatestTest setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetTestObjectResponseBodyDataLatestTest setExecutionFailed(Long executionFailed) {
            this.executionFailed = executionFailed;
            return this;
        }
        public Long getExecutionFailed() {
            return this.executionFailed;
        }

        public GetTestObjectResponseBodyDataLatestTest setExecutionId(String executionId) {
            this.executionId = executionId;
            return this;
        }
        public String getExecutionId() {
            return this.executionId;
        }

        public GetTestObjectResponseBodyDataLatestTest setFailed(Long failed) {
            this.failed = failed;
            return this;
        }
        public Long getFailed() {
            return this.failed;
        }

        public GetTestObjectResponseBodyDataLatestTest setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetTestObjectResponseBodyDataLatestTest setNotEvaluated(Long notEvaluated) {
            this.notEvaluated = notEvaluated;
            return this;
        }
        public Long getNotEvaluated() {
            return this.notEvaluated;
        }

        public GetTestObjectResponseBodyDataLatestTest setPassed(Long passed) {
            this.passed = passed;
            return this;
        }
        public Long getPassed() {
            return this.passed;
        }

        public GetTestObjectResponseBodyDataLatestTest setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetTestObjectResponseBodyDataLatestTest setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetTestObjectResponseBodyDataLatestTest setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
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
         * <p>所选目标有有效功能点时返回覆盖计数。</p>
         */
        @NameInMap("Coverage")
        public GetTestObjectResponseBodyDataCoverage coverage;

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
         * <p>对象功能目录的修订号。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("FeatureCatalogRevision")
        public Long featureCatalogRevision;

        /**
         * <p>关联知识库中的文件或目录引用。</p>
         */
        @NameInMap("KnowledgeRefs")
        public java.util.List<GetTestObjectResponseBodyDataKnowledgeRefs> knowledgeRefs;

        /**
         * <p>所选目标最近一份调用者可见的终态报告。</p>
         */
        @NameInMap("LatestTest")
        public GetTestObjectResponseBodyDataLatestTest latestTest;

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

        public GetTestObjectResponseBodyData setCoverage(GetTestObjectResponseBodyDataCoverage coverage) {
            this.coverage = coverage;
            return this;
        }
        public GetTestObjectResponseBodyDataCoverage getCoverage() {
            return this.coverage;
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

        public GetTestObjectResponseBodyData setFeatureCatalogRevision(Long featureCatalogRevision) {
            this.featureCatalogRevision = featureCatalogRevision;
            return this;
        }
        public Long getFeatureCatalogRevision() {
            return this.featureCatalogRevision;
        }

        public GetTestObjectResponseBodyData setKnowledgeRefs(java.util.List<GetTestObjectResponseBodyDataKnowledgeRefs> knowledgeRefs) {
            this.knowledgeRefs = knowledgeRefs;
            return this;
        }
        public java.util.List<GetTestObjectResponseBodyDataKnowledgeRefs> getKnowledgeRefs() {
            return this.knowledgeRefs;
        }

        public GetTestObjectResponseBodyData setLatestTest(GetTestObjectResponseBodyDataLatestTest latestTest) {
            this.latestTest = latestTest;
            return this;
        }
        public GetTestObjectResponseBodyDataLatestTest getLatestTest() {
            return this.latestTest;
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

    }

}
