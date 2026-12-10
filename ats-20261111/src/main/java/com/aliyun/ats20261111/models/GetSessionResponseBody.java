// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetSessionResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public GetSessionResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSessionResponseBody self = new GetSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSessionResponseBody setData(GetSessionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSessionResponseBodyData getData() {
        return this.data;
    }

    public GetSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetSessionResponseBodyDataCapabilitiesObjectTypes extends TeaModel {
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

        public static GetSessionResponseBodyDataCapabilitiesObjectTypes build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataCapabilitiesObjectTypes self = new GetSessionResponseBodyDataCapabilitiesObjectTypes();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataCapabilitiesObjectTypes setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetSessionResponseBodyDataCapabilitiesObjectTypes setSupportsCaseGeneration(Boolean supportsCaseGeneration) {
            this.supportsCaseGeneration = supportsCaseGeneration;
            return this;
        }
        public Boolean getSupportsCaseGeneration() {
            return this.supportsCaseGeneration;
        }

        public GetSessionResponseBodyDataCapabilitiesObjectTypes setSupportsConversationTesting(Boolean supportsConversationTesting) {
            this.supportsConversationTesting = supportsConversationTesting;
            return this;
        }
        public Boolean getSupportsConversationTesting() {
            return this.supportsConversationTesting;
        }

        public GetSessionResponseBodyDataCapabilitiesObjectTypes setSupportsStructuredTesting(Boolean supportsStructuredTesting) {
            this.supportsStructuredTesting = supportsStructuredTesting;
            return this;
        }
        public Boolean getSupportsStructuredTesting() {
            return this.supportsStructuredTesting;
        }

    }

    public static class GetSessionResponseBodyDataCapabilities extends TeaModel {
        /**
         * <p>操作列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Actions")
        public java.util.List<String> actions;

        /**
         * <p>对象类型列表。</p>
         */
        @NameInMap("ObjectTypes")
        public java.util.List<GetSessionResponseBodyDataCapabilitiesObjectTypes> objectTypes;

        /**
         * <p>协议版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("ProtocolVersion")
        public String protocolVersion;

        /**
         * <p>运行时输入版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RuntimeInputVersion")
        public Long runtimeInputVersion;

        /**
         * <p>是否支持事件恢复。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("SupportsEventResume")
        public Boolean supportsEventResume;

        /**
         * <p>上传用途列表。</p>
         */
        @NameInMap("UploadPurposes")
        public java.util.List<String> uploadPurposes;

        public static GetSessionResponseBodyDataCapabilities build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataCapabilities self = new GetSessionResponseBodyDataCapabilities();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataCapabilities setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        public GetSessionResponseBodyDataCapabilities setObjectTypes(java.util.List<GetSessionResponseBodyDataCapabilitiesObjectTypes> objectTypes) {
            this.objectTypes = objectTypes;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataCapabilitiesObjectTypes> getObjectTypes() {
            return this.objectTypes;
        }

        public GetSessionResponseBodyDataCapabilities setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public GetSessionResponseBodyDataCapabilities setRuntimeInputVersion(Long runtimeInputVersion) {
            this.runtimeInputVersion = runtimeInputVersion;
            return this;
        }
        public Long getRuntimeInputVersion() {
            return this.runtimeInputVersion;
        }

        public GetSessionResponseBodyDataCapabilities setSupportsEventResume(Boolean supportsEventResume) {
            this.supportsEventResume = supportsEventResume;
            return this;
        }
        public Boolean getSupportsEventResume() {
            return this.supportsEventResume;
        }

        public GetSessionResponseBodyDataCapabilities setUploadPurposes(java.util.List<String> uploadPurposes) {
            this.uploadPurposes = uploadPurposes;
            return this;
        }
        public java.util.List<String> getUploadPurposes() {
            return this.uploadPurposes;
        }

    }

    public static class GetSessionResponseBodyDataMessagesRuntimeInput extends TeaModel {
        /**
         * <p>调用方提交的补充输入标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3be6bfba-66b0-524a-8e02-c5a88f5b71dc</p>
         */
        @NameInMap("InputId")
        public String inputId;

        /**
         * <p>该输入在目标轮内的受理顺序，从 1 开始。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Ordinal")
        public Long ordinal;

        /**
         * <p>服务端提供的处理说明，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>继续执行</p>
         */
        @NameInMap("Reply")
        public String reply;

        /**
         * <p>这条补充输入的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        @NameInMap("Status")
        public String status;

        public static GetSessionResponseBodyDataMessagesRuntimeInput build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataMessagesRuntimeInput self = new GetSessionResponseBodyDataMessagesRuntimeInput();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataMessagesRuntimeInput setInputId(String inputId) {
            this.inputId = inputId;
            return this;
        }
        public String getInputId() {
            return this.inputId;
        }

        public GetSessionResponseBodyDataMessagesRuntimeInput setOrdinal(Long ordinal) {
            this.ordinal = ordinal;
            return this;
        }
        public Long getOrdinal() {
            return this.ordinal;
        }

        public GetSessionResponseBodyDataMessagesRuntimeInput setReply(String reply) {
            this.reply = reply;
            return this;
        }
        public String getReply() {
            return this.reply;
        }

        public GetSessionResponseBodyDataMessagesRuntimeInput setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetSessionResponseBodyDataMessages extends TeaModel {
        /**
         * <p>创建时刻，示例使用 ISO 8601 格式。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>不透明字符串。适用于用户及服务端分配的助手消息标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
         */
        @NameInMap("MessageId")
        public String messageId;

        /**
         * <p>角色。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>运行 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
         */
        @NameInMap("RunId")
        public String runId;

        /**
         * <p>仅补充输入消息携带，状态变化时按 InputId 更新对应消息。</p>
         */
        @NameInMap("RuntimeInput")
        public GetSessionResponseBodyDataMessagesRuntimeInput runtimeInput;

        /**
         * <p>文本。</p>
         * 
         * <strong>example:</strong>
         * <p>验证登录是否成功</p>
         */
        @NameInMap("Text")
        public String text;

        public static GetSessionResponseBodyDataMessages build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataMessages self = new GetSessionResponseBodyDataMessages();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataMessages setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetSessionResponseBodyDataMessages setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public GetSessionResponseBodyDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public GetSessionResponseBodyDataMessages setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public GetSessionResponseBodyDataMessages setRuntimeInput(GetSessionResponseBodyDataMessagesRuntimeInput runtimeInput) {
            this.runtimeInput = runtimeInput;
            return this;
        }
        public GetSessionResponseBodyDataMessagesRuntimeInput getRuntimeInput() {
            return this.runtimeInput;
        }

        public GetSessionResponseBodyDataMessages setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class GetSessionResponseBodyDataPendingInterruptAuthorizationScope extends TeaModel {
        /**
         * <p>本次请求执行的动作。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Actions")
        public java.util.List<String> actions;

        /**
         * <p>执行所用环境。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>staging</p>
         */
        @NameInMap("Environment")
        public String environment;

        /**
         * <p>允许修改的资产标识，可为空数组。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ModificationAssets")
        public java.util.List<String> modificationAssets;

        /**
         * <p>模板授权覆盖的轮数，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RoundCount")
        public Long roundCount;

        /**
         * <p>授权范围模板摘要，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("ScopeTemplateDigest")
        public String scopeTemplateDigest;

        /**
         * <p>被授权的目标标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>a762c545-b02d-49e1-8ec7-5f820703b030</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static GetSessionResponseBodyDataPendingInterruptAuthorizationScope build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataPendingInterruptAuthorizationScope self = new GetSessionResponseBodyDataPendingInterruptAuthorizationScope();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope setEnvironment(String environment) {
            this.environment = environment;
            return this;
        }
        public String getEnvironment() {
            return this.environment;
        }

        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope setModificationAssets(java.util.List<String> modificationAssets) {
            this.modificationAssets = modificationAssets;
            return this;
        }
        public java.util.List<String> getModificationAssets() {
            return this.modificationAssets;
        }

        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope setRoundCount(Long roundCount) {
            this.roundCount = roundCount;
            return this;
        }
        public Long getRoundCount() {
            return this.roundCount;
        }

        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope setScopeTemplateDigest(String scopeTemplateDigest) {
            this.scopeTemplateDigest = scopeTemplateDigest;
            return this;
        }
        public String getScopeTemplateDigest() {
            return this.scopeTemplateDigest;
        }

        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class GetSessionResponseBodyDataPendingInterruptBusinessTaskRef extends TeaModel {
        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>该业务任务在本次绑定时的计划版本，有持久化版本时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PlanRevision")
        public Long planRevision;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testing_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetSessionResponseBodyDataPendingInterruptBusinessTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataPendingInterruptBusinessTaskRef self = new GetSessionResponseBodyDataPendingInterruptBusinessTaskRef();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataPendingInterruptBusinessTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataPendingInterruptBusinessTaskRef setPlanRevision(Long planRevision) {
            this.planRevision = planRevision;
            return this;
        }
        public Long getPlanRevision() {
            return this.planRevision;
        }

        public GetSessionResponseBodyDataPendingInterruptBusinessTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionResponseBodyDataPendingInterruptExecutionStrategy extends TeaModel {
        /**
         * <p>并行用例数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("CaseConcurrency")
        public Long caseConcurrency;

        /**
         * <p>执行超时，单位为秒，可含小数且必须大于零。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("TimeoutSeconds")
        public Double timeoutSeconds;

        public static GetSessionResponseBodyDataPendingInterruptExecutionStrategy build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataPendingInterruptExecutionStrategy self = new GetSessionResponseBodyDataPendingInterruptExecutionStrategy();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataPendingInterruptExecutionStrategy setCaseConcurrency(Long caseConcurrency) {
            this.caseConcurrency = caseConcurrency;
            return this;
        }
        public Long getCaseConcurrency() {
            return this.caseConcurrency;
        }

        public GetSessionResponseBodyDataPendingInterruptExecutionStrategy setTimeoutSeconds(Double timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Double getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

    }

    public static class GetSessionResponseBodyDataPendingInterruptTargetTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>会话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetSessionResponseBodyDataPendingInterruptTargetTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataPendingInterruptTargetTaskRef self = new GetSessionResponseBodyDataPendingInterruptTargetTaskRef();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataPendingInterruptTargetTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetSessionResponseBodyDataPendingInterruptTargetTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataPendingInterruptTargetTaskRef setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetSessionResponseBodyDataPendingInterruptTargetTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionResponseBodyDataPendingInterrupt extends TeaModel {
        /**
         * <p>AnswerSchema 为领域提供的 JSON Schema。原样读取自定义属性名和值，用于验证 resolved 时的 Payload。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("AnswerSchema")
        public java.util.Map<String, ?> answerSchema;

        /**
         * <p>本次执行确认需要核对的授权范围。</p>
         */
        @NameInMap("AuthorizationScope")
        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope authorizationScope;

        /**
         * <p>本次待办绑定的业务测试任务。使用 Id 读取 GetTestingTask。</p>
         */
        @NameInMap("BusinessTaskRef")
        public GetSessionResponseBodyDataPendingInterruptBusinessTaskRef businessTaskRef;

        /**
         * <p>决策类别。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>confirm</p>
         */
        @NameInMap("DecisionKind")
        public String decisionKind;

        /**
         * <p>对该条目内容或用途的说明。</p>
         * 
         * <strong>example:</strong>
         * <p>验证测试环境中的登录功能</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>本次执行确认采用的默认策略。</p>
         */
        @NameInMap("ExecutionStrategy")
        public GetSessionResponseBodyDataPendingInterruptExecutionStrategy executionStrategy;

        /**
         * <p>过期时刻，示例使用 ISO 8601 格式。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-12T00:00:00Z</p>
         */
        @NameInMap("ExpiresAt")
        public String expiresAt;

        /**
         * <p>中断 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>13d81395-d3b1-5966-828e-a579284fe723</p>
         */
        @NameInMap("InterruptId")
        public String interruptId;

        /**
         * <p>本次待办绑定的业务计划版本。可与报告引用的 PlanRevision 匹配。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PlanRevision")
        public Long planRevision;

        /**
         * <p>范围摘要值。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("ScopeDigest")
        public String scopeDigest;

        /**
         * <p>范围修订版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ScopeRevision")
        public Long scopeRevision;

        /**
         * <p>目标任务引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TargetTaskRef")
        public GetSessionResponseBodyDataPendingInterruptTargetTaskRef targetTaskRef;

        public static GetSessionResponseBodyDataPendingInterrupt build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataPendingInterrupt self = new GetSessionResponseBodyDataPendingInterrupt();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataPendingInterrupt setAnswerSchema(java.util.Map<String, ?> answerSchema) {
            this.answerSchema = answerSchema;
            return this;
        }
        public java.util.Map<String, ?> getAnswerSchema() {
            return this.answerSchema;
        }

        public GetSessionResponseBodyDataPendingInterrupt setAuthorizationScope(GetSessionResponseBodyDataPendingInterruptAuthorizationScope authorizationScope) {
            this.authorizationScope = authorizationScope;
            return this;
        }
        public GetSessionResponseBodyDataPendingInterruptAuthorizationScope getAuthorizationScope() {
            return this.authorizationScope;
        }

        public GetSessionResponseBodyDataPendingInterrupt setBusinessTaskRef(GetSessionResponseBodyDataPendingInterruptBusinessTaskRef businessTaskRef) {
            this.businessTaskRef = businessTaskRef;
            return this;
        }
        public GetSessionResponseBodyDataPendingInterruptBusinessTaskRef getBusinessTaskRef() {
            return this.businessTaskRef;
        }

        public GetSessionResponseBodyDataPendingInterrupt setDecisionKind(String decisionKind) {
            this.decisionKind = decisionKind;
            return this;
        }
        public String getDecisionKind() {
            return this.decisionKind;
        }

        public GetSessionResponseBodyDataPendingInterrupt setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSessionResponseBodyDataPendingInterrupt setExecutionStrategy(GetSessionResponseBodyDataPendingInterruptExecutionStrategy executionStrategy) {
            this.executionStrategy = executionStrategy;
            return this;
        }
        public GetSessionResponseBodyDataPendingInterruptExecutionStrategy getExecutionStrategy() {
            return this.executionStrategy;
        }

        public GetSessionResponseBodyDataPendingInterrupt setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public GetSessionResponseBodyDataPendingInterrupt setInterruptId(String interruptId) {
            this.interruptId = interruptId;
            return this;
        }
        public String getInterruptId() {
            return this.interruptId;
        }

        public GetSessionResponseBodyDataPendingInterrupt setPlanRevision(Long planRevision) {
            this.planRevision = planRevision;
            return this;
        }
        public Long getPlanRevision() {
            return this.planRevision;
        }

        public GetSessionResponseBodyDataPendingInterrupt setScopeDigest(String scopeDigest) {
            this.scopeDigest = scopeDigest;
            return this;
        }
        public String getScopeDigest() {
            return this.scopeDigest;
        }

        public GetSessionResponseBodyDataPendingInterrupt setScopeRevision(Long scopeRevision) {
            this.scopeRevision = scopeRevision;
            return this;
        }
        public Long getScopeRevision() {
            return this.scopeRevision;
        }

        public GetSessionResponseBodyDataPendingInterrupt setTargetTaskRef(GetSessionResponseBodyDataPendingInterruptTargetTaskRef targetTaskRef) {
            this.targetTaskRef = targetTaskRef;
            return this;
        }
        public GetSessionResponseBodyDataPendingInterruptTargetTaskRef getTargetTaskRef() {
            return this.targetTaskRef;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunBusinessTaskRefs extends TeaModel {
        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>该业务任务在本次绑定时的计划版本，有持久化版本时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PlanRevision")
        public Long planRevision;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testing_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetSessionResponseBodyDataRequestedRunBusinessTaskRefs build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunBusinessTaskRefs self = new GetSessionResponseBodyDataRequestedRunBusinessTaskRefs();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunBusinessTaskRefs setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataRequestedRunBusinessTaskRefs setPlanRevision(Long planRevision) {
            this.planRevision = planRevision;
            return this;
        }
        public Long getPlanRevision() {
            return this.planRevision;
        }

        public GetSessionResponseBodyDataRequestedRunBusinessTaskRefs setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis extends TeaModel {
        /**
         * <p>该接口操作绑定的接入配置键，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>daily</p>
         */
        @NameInMap("AccessConfigKey")
        public String accessConfigKey;

        /**
         * <p>该接口操作绑定的接入配置 ID，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-4bd9-94b4-6eb1f7613d10</p>
         */
        @NameInMap("ConfigId")
        public String configId;

        @NameInMap("DocumentedOnly")
        public Boolean documentedOnly;

        /**
         * <p>该接口操作的 HTTP 方法。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GET</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>关联接口操作的标识，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>GetOrder</p>
         */
        @NameInMap("OperationId")
        public String operationId;

        /**
         * <p>该接口操作的相对路径，可以包含路径参数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/orders/{orderId}</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>该接口操作绑定的目标 ID，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-4b9b-94b4-6eb1f7613d09</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis self = new GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setAccessConfigKey(String accessConfigKey) {
            this.accessConfigKey = accessConfigKey;
            return this;
        }
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setConfigId(String configId) {
            this.configId = configId;
            return this;
        }
        public String getConfigId() {
            return this.configId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setDocumentedOnly(Boolean documentedOnly) {
            this.documentedOnly = documentedOnly;
            return this;
        }
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations extends TeaModel {
        /**
         * <p>该接口操作绑定的接入配置键，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>daily</p>
         */
        @NameInMap("AccessConfigKey")
        public String accessConfigKey;

        /**
         * <p>该接口操作绑定的接入配置 ID，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-4bd9-94b4-6eb1f7613d10</p>
         */
        @NameInMap("ConfigId")
        public String configId;

        @NameInMap("DocumentedOnly")
        public Boolean documentedOnly;

        /**
         * <p>该接口操作的 HTTP 方法。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GET</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>关联接口操作的标识，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>GetOrder</p>
         */
        @NameInMap("OperationId")
        public String operationId;

        /**
         * <p>该接口操作的相对路径，可以包含路径参数。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/orders/{orderId}</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>该接口操作绑定的目标 ID，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-4b9b-94b4-6eb1f7613d09</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        public static GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations self = new GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setAccessConfigKey(String accessConfigKey) {
            this.accessConfigKey = accessConfigKey;
            return this;
        }
        public String getAccessConfigKey() {
            return this.accessConfigKey;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setConfigId(String configId) {
            this.configId = configId;
            return this;
        }
        public String getConfigId() {
            return this.configId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setDocumentedOnly(Boolean documentedOnly) {
            this.documentedOnly = documentedOnly;
            return this;
        }
        public Boolean getDocumentedOnly() {
            return this.documentedOnly;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios extends TeaModel {
        /**
         * <p>该业务场景的执行约束列表。</p>
         */
        @NameInMap("Constraints")
        public java.util.List<String> constraints;

        /**
         * <p>业务场景的预期结果，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>返回指定订单的详情</p>
         */
        @NameInMap("Expected")
        public String expected;

        /**
         * <p>本轮固定的业务场景 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>order-query-by-id</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>本轮固定的业务场景名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>查询已存在的订单</p>
         */
        @NameInMap("Name")
        public String name;

        @NameInMap("Operations")
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations> operations;

        /**
         * <p>该业务场景必须验证的断言列表。</p>
         */
        @NameInMap("RequiredAssertions")
        public java.util.List<String> requiredAssertions;

        public static GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios self = new GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios setConstraints(java.util.List<String> constraints) {
            this.constraints = constraints;
            return this;
        }
        public java.util.List<String> getConstraints() {
            return this.constraints;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios setExpected(String expected) {
            this.expected = expected;
            return this;
        }
        public String getExpected() {
            return this.expected;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios setOperations(java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations> operations) {
            this.operations = operations;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenariosOperations> getOperations() {
            return this.operations;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios setRequiredAssertions(java.util.List<String> requiredAssertions) {
            this.requiredAssertions = requiredAssertions;
            return this;
        }
        public java.util.List<String> getRequiredAssertions() {
            return this.requiredAssertions;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope extends TeaModel {
        @NameInMap("Apis")
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis> apis;

        /**
         * <p>固定范围引用的接入配置 ID 列表。</p>
         */
        @NameInMap("ConfigIds")
        public java.util.List<String> configIds;

        @NameInMap("Scenarios")
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios> scenarios;

        /**
         * <p>固定范围引用的目标 ID 列表。</p>
         */
        @NameInMap("TargetIds")
        public java.util.List<String> targetIds;

        public static GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope self = new GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope setApis(java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis> apis) {
            this.apis = apis;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeApis> getApis() {
            return this.apis;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope setConfigIds(java.util.List<String> configIds) {
            this.configIds = configIds;
            return this;
        }
        public java.util.List<String> getConfigIds() {
            return this.configIds;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope setScenarios(java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios> scenarios) {
            this.scenarios = scenarios;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScopeScenarios> getScenarios() {
            return this.scenarios;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope setTargetIds(java.util.List<String> targetIds) {
            this.targetIds = targetIds;
            return this;
        }
        public java.util.List<String> getTargetIds() {
            return this.targetIds;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures extends TeaModel {
        /**
         * <p>本轮固定的功能点 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("FeatureId")
        public String featureId;

        /**
         * <p>该功能点所属的模块 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9a8f246e-2767-4c38-bf44-b20b617a51c6</p>
         */
        @NameInMap("ModuleId")
        public String moduleId;

        /**
         * <p>本轮受理时记录的模块名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>订单查询</p>
         */
        @NameInMap("ModuleName")
        public String moduleName;

        /**
         * <p>本轮受理时记录的功能点名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>按订单号查询</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>本轮受理时固定的功能点修订号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("TargetScope")
        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope targetScope;

        public static GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures self = new GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures setFeatureId(String featureId) {
            this.featureId = featureId;
            return this;
        }
        public String getFeatureId() {
            return this.featureId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures setModuleId(String moduleId) {
            this.moduleId = moduleId;
            return this;
        }
        public String getModuleId() {
            return this.moduleId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures setModuleName(String moduleName) {
            this.moduleName = moduleName;
            return this;
        }
        public String getModuleName() {
            return this.moduleName;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures setTargetScope(GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope targetScope) {
            this.targetScope = targetScope;
            return this;
        }
        public GetSessionResponseBodyDataRequestedRunResolvedScopesFeaturesTargetScope getTargetScope() {
            return this.targetScope;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunResolvedScopes extends TeaModel {
        /**
         * <p>本轮受理时的对象功能目录修订号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("CatalogRevision")
        public Long catalogRevision;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Features")
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures> features;

        /**
         * <p>提交轮次时选用的范围模式，取值为 modules 或 features。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>modules</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>固定范围包含的模块 ID 列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ModuleIds")
        public java.util.List<String> moduleIds;

        /**
         * <p>本轮固定范围所关联的测试对象 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>de608ced-5ecb-48d9-94b4-6eb1f7613d12</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>本轮固定范围所关联的对象类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>service</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        public static GetSessionResponseBodyDataRequestedRunResolvedScopes build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunResolvedScopes self = new GetSessionResponseBodyDataRequestedRunResolvedScopes();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopes setCatalogRevision(Long catalogRevision) {
            this.catalogRevision = catalogRevision;
            return this;
        }
        public Long getCatalogRevision() {
            return this.catalogRevision;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopes setFeatures(java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures> features) {
            this.features = features;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopesFeatures> getFeatures() {
            return this.features;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopes setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopes setModuleIds(java.util.List<String> moduleIds) {
            this.moduleIds = moduleIds;
            return this;
        }
        public java.util.List<String> getModuleIds() {
            return this.moduleIds;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopes setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public GetSessionResponseBodyDataRequestedRunResolvedScopes setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRunTaskRefs extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>会话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetSessionResponseBodyDataRequestedRunTaskRefs build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRunTaskRefs self = new GetSessionResponseBodyDataRequestedRunTaskRefs();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRunTaskRefs setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetSessionResponseBodyDataRequestedRunTaskRefs setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataRequestedRunTaskRefs setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetSessionResponseBodyDataRequestedRunTaskRefs setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionResponseBodyDataRequestedRun extends TeaModel {
        /**
         * <p>本轮持久化绑定的业务测试任务。无已验证的绑定时返回空数组。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("BusinessTaskRefs")
        public java.util.List<GetSessionResponseBodyDataRequestedRunBusinessTaskRefs> businessTaskRefs;

        /**
         * <p>同一读视图中指定轮次的水位，替换本地快照后用作续读 AfterSequence。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LastSequence")
        public String lastSequence;

        /**
         * <p>终态时提供。</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        @NameInMap("Outcome")
        public String outcome;

        /**
         * <p>此轮受理时固定的目录范围与目标信息。仅提交结构化范围时返回。</p>
         */
        @NameInMap("ResolvedScopes")
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopes> resolvedScopes;

        /**
         * <p>运行 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
         */
        @NameInMap("RunId")
        public String runId;

        /**
         * <p>当前资源或操作的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>任务引用列表。</p>
         */
        @NameInMap("TaskRefs")
        public java.util.List<GetSessionResponseBodyDataRequestedRunTaskRefs> taskRefs;

        public static GetSessionResponseBodyDataRequestedRun build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataRequestedRun self = new GetSessionResponseBodyDataRequestedRun();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataRequestedRun setBusinessTaskRefs(java.util.List<GetSessionResponseBodyDataRequestedRunBusinessTaskRefs> businessTaskRefs) {
            this.businessTaskRefs = businessTaskRefs;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunBusinessTaskRefs> getBusinessTaskRefs() {
            return this.businessTaskRefs;
        }

        public GetSessionResponseBodyDataRequestedRun setLastSequence(String lastSequence) {
            this.lastSequence = lastSequence;
            return this;
        }
        public String getLastSequence() {
            return this.lastSequence;
        }

        public GetSessionResponseBodyDataRequestedRun setOutcome(String outcome) {
            this.outcome = outcome;
            return this;
        }
        public String getOutcome() {
            return this.outcome;
        }

        public GetSessionResponseBodyDataRequestedRun setResolvedScopes(java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopes> resolvedScopes) {
            this.resolvedScopes = resolvedScopes;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunResolvedScopes> getResolvedScopes() {
            return this.resolvedScopes;
        }

        public GetSessionResponseBodyDataRequestedRun setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public GetSessionResponseBodyDataRequestedRun setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetSessionResponseBodyDataRequestedRun setTaskRefs(java.util.List<GetSessionResponseBodyDataRequestedRunTaskRefs> taskRefs) {
            this.taskRefs = taskRefs;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataRequestedRunTaskRefs> getTaskRefs() {
            return this.taskRefs;
        }

    }

    public static class GetSessionResponseBodyDataResourceRefsAttachments extends TeaModel {
        /**
         * <p>上传 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
         */
        @NameInMap("UploadId")
        public String uploadId;

        /**
         * <p>用量。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test_input</p>
         */
        @NameInMap("Usage")
        public String usage;

        public static GetSessionResponseBodyDataResourceRefsAttachments build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataResourceRefsAttachments self = new GetSessionResponseBodyDataResourceRefsAttachments();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataResourceRefsAttachments setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

        public GetSessionResponseBodyDataResourceRefsAttachments setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

    }

    public static class GetSessionResponseBodyDataResourceRefsKnowledgeRefs extends TeaModel {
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

        public static GetSessionResponseBodyDataResourceRefsKnowledgeRefs build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataResourceRefsKnowledgeRefs self = new GetSessionResponseBodyDataResourceRefsKnowledgeRefs();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataResourceRefsKnowledgeRefs setDirectoryPath(String directoryPath) {
            this.directoryPath = directoryPath;
            return this;
        }
        public String getDirectoryPath() {
            return this.directoryPath;
        }

        public GetSessionResponseBodyDataResourceRefsKnowledgeRefs setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public GetSessionResponseBodyDataResourceRefsKnowledgeRefs setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

    }

    public static class GetSessionResponseBodyDataResourceRefsTestObjectRefs extends TeaModel {
        /**
         * <p>引用内容的摘要，用于核对所引用的版本。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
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
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>current_object</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>修订版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static GetSessionResponseBodyDataResourceRefsTestObjectRefs build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataResourceRefsTestObjectRefs self = new GetSessionResponseBodyDataResourceRefsTestObjectRefs();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataResourceRefsTestObjectRefs setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetSessionResponseBodyDataResourceRefsTestObjectRefs setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataResourceRefsTestObjectRefs setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetSessionResponseBodyDataResourceRefsTestObjectRefs setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public GetSessionResponseBodyDataResourceRefsTestObjectRefs setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class GetSessionResponseBodyDataResourceRefs extends TeaModel {
        /**
         * <p>附件列表。</p>
         */
        @NameInMap("Attachments")
        public java.util.List<GetSessionResponseBodyDataResourceRefsAttachments> attachments;

        /**
         * <p>会话历次运行累计引用的知识文件和目录。</p>
         */
        @NameInMap("KnowledgeRefs")
        public java.util.List<GetSessionResponseBodyDataResourceRefsKnowledgeRefs> knowledgeRefs;

        /**
         * <p>测试对象引用列表。</p>
         */
        @NameInMap("TestObjectRefs")
        public java.util.List<GetSessionResponseBodyDataResourceRefsTestObjectRefs> testObjectRefs;

        public static GetSessionResponseBodyDataResourceRefs build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataResourceRefs self = new GetSessionResponseBodyDataResourceRefs();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataResourceRefs setAttachments(java.util.List<GetSessionResponseBodyDataResourceRefsAttachments> attachments) {
            this.attachments = attachments;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataResourceRefsAttachments> getAttachments() {
            return this.attachments;
        }

        public GetSessionResponseBodyDataResourceRefs setKnowledgeRefs(java.util.List<GetSessionResponseBodyDataResourceRefsKnowledgeRefs> knowledgeRefs) {
            this.knowledgeRefs = knowledgeRefs;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataResourceRefsKnowledgeRefs> getKnowledgeRefs() {
            return this.knowledgeRefs;
        }

        public GetSessionResponseBodyDataResourceRefs setTestObjectRefs(java.util.List<GetSessionResponseBodyDataResourceRefsTestObjectRefs> testObjectRefs) {
            this.testObjectRefs = testObjectRefs;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataResourceRefsTestObjectRefs> getTestObjectRefs() {
            return this.testObjectRefs;
        }

    }

    public static class GetSessionResponseBodyDataTasksBusinessTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>会话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetSessionResponseBodyDataTasksBusinessTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataTasksBusinessTaskRef self = new GetSessionResponseBodyDataTasksBusinessTaskRef();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataTasksBusinessTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetSessionResponseBodyDataTasksBusinessTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataTasksBusinessTaskRef setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetSessionResponseBodyDataTasksBusinessTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionResponseBodyDataTasksTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>会话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetSessionResponseBodyDataTasksTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataTasksTaskRef self = new GetSessionResponseBodyDataTasksTaskRef();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataTasksTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetSessionResponseBodyDataTasksTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionResponseBodyDataTasksTaskRef setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetSessionResponseBodyDataTasksTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionResponseBodyDataTasks extends TeaModel {
        /**
         * <p>业务任务引用。</p>
         */
        @NameInMap("BusinessTaskRef")
        public GetSessionResponseBodyDataTasksBusinessTaskRef businessTaskRef;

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
        public Long revision;

        /**
         * <p>处理阶段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>running</p>
         */
        @NameInMap("Stage")
        public String stage;

        /**
         * <p>任务引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TaskRef")
        public GetSessionResponseBodyDataTasksTaskRef taskRef;

        public static GetSessionResponseBodyDataTasks build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyDataTasks self = new GetSessionResponseBodyDataTasks();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyDataTasks setBusinessTaskRef(GetSessionResponseBodyDataTasksBusinessTaskRef businessTaskRef) {
            this.businessTaskRef = businessTaskRef;
            return this;
        }
        public GetSessionResponseBodyDataTasksBusinessTaskRef getBusinessTaskRef() {
            return this.businessTaskRef;
        }

        public GetSessionResponseBodyDataTasks setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSessionResponseBodyDataTasks setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetSessionResponseBodyDataTasks setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetSessionResponseBodyDataTasks setTaskRef(GetSessionResponseBodyDataTasksTaskRef taskRef) {
            this.taskRef = taskRef;
            return this;
        }
        public GetSessionResponseBodyDataTasksTaskRef getTaskRef() {
            return this.taskRef;
        }

    }

    public static class GetSessionResponseBodyData extends TeaModel {
        /**
         * <p>活跃运行 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>bdcda07b-ec15-5ca6-9326-4a5e61cdf194</p>
         */
        @NameInMap("ActiveRunId")
        public String activeRunId;

        /**
         * <p>是否归档。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Archived")
        public Boolean archived;

        /**
         * <p>会话归档时间。仅在已归档且有时间记录时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("ArchivedAt")
        public String archivedAt;

        /**
         * <p>当前对象或工作空间支持的操作能力。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Capabilities")
        public GetSessionResponseBodyDataCapabilities capabilities;

        /**
         * <p>创建时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>是否还有下一页。为 true 时使用返回的 NextToken 继续查询。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>当前会话水位。重建指定轮快照后使用 RequestedRun.LastSequence 续流。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("LastSequence")
        public String lastSequence;

        /**
         * <p>最新运行 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>ae8679b3-1e19-5c9d-8a66-759a44e8e3c7</p>
         */
        @NameInMap("LatestRunId")
        public String latestRunId;

        /**
         * <p>当前生命周期版本标签。归档或删除前原样回传，保留标签内的引号。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;lifecycle-1&quot;</p>
         */
        @NameInMap("LifecycleETag")
        public String lifecycleETag;

        /**
         * <p>从旧到新排列的近期消息。空会话返回空数组。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Messages")
        public java.util.List<GetSessionResponseBodyDataMessages> messages;

        /**
         * <p>会话的新任务使用的模型档位。无法确定时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>fast</p>
         */
        @NameInMap("ModelTier")
        public String modelTier;

        /**
         * <p>HasMore 为 true 时返回。在同一会话或相同列表筛选条件下原样续页。</p>
         * 
         * <strong>example:</strong>
         * <p>eyJwYWdlIjoyfQ</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>待处理中断。</p>
         */
        @NameInMap("PendingInterrupt")
        public GetSessionResponseBodyDataPendingInterrupt pendingInterrupt;

        /**
         * <p>请求的运行。</p>
         */
        @NameInMap("RequestedRun")
        public GetSessionResponseBodyDataRequestedRun requestedRun;

        /**
         * <p>资源引用列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ResourceRefs")
        public GetSessionResponseBodyDataResourceRefs resourceRefs;

        /**
         * <p>修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>会话 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>任务列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Tasks")
        public java.util.List<GetSessionResponseBodyDataTasks> tasks;

        /**
         * <p>会话的新任务使用的思考选项。无法确定时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("ThinkingOption")
        public String thinkingOption;

        /**
         * <p>标题。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p>更新时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        public static GetSessionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSessionResponseBodyData self = new GetSessionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSessionResponseBodyData setActiveRunId(String activeRunId) {
            this.activeRunId = activeRunId;
            return this;
        }
        public String getActiveRunId() {
            return this.activeRunId;
        }

        public GetSessionResponseBodyData setArchived(Boolean archived) {
            this.archived = archived;
            return this;
        }
        public Boolean getArchived() {
            return this.archived;
        }

        public GetSessionResponseBodyData setArchivedAt(String archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }
        public String getArchivedAt() {
            return this.archivedAt;
        }

        public GetSessionResponseBodyData setCapabilities(GetSessionResponseBodyDataCapabilities capabilities) {
            this.capabilities = capabilities;
            return this;
        }
        public GetSessionResponseBodyDataCapabilities getCapabilities() {
            return this.capabilities;
        }

        public GetSessionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetSessionResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public GetSessionResponseBodyData setLastSequence(String lastSequence) {
            this.lastSequence = lastSequence;
            return this;
        }
        public String getLastSequence() {
            return this.lastSequence;
        }

        public GetSessionResponseBodyData setLatestRunId(String latestRunId) {
            this.latestRunId = latestRunId;
            return this;
        }
        public String getLatestRunId() {
            return this.latestRunId;
        }

        public GetSessionResponseBodyData setLifecycleETag(String lifecycleETag) {
            this.lifecycleETag = lifecycleETag;
            return this;
        }
        public String getLifecycleETag() {
            return this.lifecycleETag;
        }

        public GetSessionResponseBodyData setMessages(java.util.List<GetSessionResponseBodyDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataMessages> getMessages() {
            return this.messages;
        }

        public GetSessionResponseBodyData setModelTier(String modelTier) {
            this.modelTier = modelTier;
            return this;
        }
        public String getModelTier() {
            return this.modelTier;
        }

        public GetSessionResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public GetSessionResponseBodyData setPendingInterrupt(GetSessionResponseBodyDataPendingInterrupt pendingInterrupt) {
            this.pendingInterrupt = pendingInterrupt;
            return this;
        }
        public GetSessionResponseBodyDataPendingInterrupt getPendingInterrupt() {
            return this.pendingInterrupt;
        }

        public GetSessionResponseBodyData setRequestedRun(GetSessionResponseBodyDataRequestedRun requestedRun) {
            this.requestedRun = requestedRun;
            return this;
        }
        public GetSessionResponseBodyDataRequestedRun getRequestedRun() {
            return this.requestedRun;
        }

        public GetSessionResponseBodyData setResourceRefs(GetSessionResponseBodyDataResourceRefs resourceRefs) {
            this.resourceRefs = resourceRefs;
            return this;
        }
        public GetSessionResponseBodyDataResourceRefs getResourceRefs() {
            return this.resourceRefs;
        }

        public GetSessionResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetSessionResponseBodyData setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetSessionResponseBodyData setTasks(java.util.List<GetSessionResponseBodyDataTasks> tasks) {
            this.tasks = tasks;
            return this;
        }
        public java.util.List<GetSessionResponseBodyDataTasks> getTasks() {
            return this.tasks;
        }

        public GetSessionResponseBodyData setThinkingOption(String thinkingOption) {
            this.thinkingOption = thinkingOption;
            return this;
        }
        public String getThinkingOption() {
            return this.thinkingOption;
        }

        public GetSessionResponseBodyData setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public GetSessionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
