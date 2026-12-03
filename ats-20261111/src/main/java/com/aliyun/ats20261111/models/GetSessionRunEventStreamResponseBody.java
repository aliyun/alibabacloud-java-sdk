// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetSessionRunEventStreamResponseBody extends TeaModel {
    /**
     * <p>按 type 读取条件字段。AG-UI 字段使用原生大小写。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Event")
    public GetSessionRunEventStreamResponseBodyEvent event;

    /**
     * <p>协议版本。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0</p>
     */
    @NameInMap("ProtocolVersion")
    public String protocolVersion;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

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
     * <p>与 SSE id 相同的持久化会话事件序号（十进制字符串），过滤后允许跳号。心跳没有 Sequence。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Sequence")
    public String sequence;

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
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetSessionRunEventStreamResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSessionRunEventStreamResponseBody self = new GetSessionRunEventStreamResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSessionRunEventStreamResponseBody setEvent(GetSessionRunEventStreamResponseBodyEvent event) {
        this.event = event;
        return this;
    }
    public GetSessionRunEventStreamResponseBodyEvent getEvent() {
        return this.event;
    }

    public GetSessionRunEventStreamResponseBody setProtocolVersion(String protocolVersion) {
        this.protocolVersion = protocolVersion;
        return this;
    }
    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    public GetSessionRunEventStreamResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSessionRunEventStreamResponseBody setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public GetSessionRunEventStreamResponseBody setSequence(String sequence) {
        this.sequence = sequence;
        return this;
    }
    public String getSequence() {
        return this.sequence;
    }

    public GetSessionRunEventStreamResponseBody setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public GetSessionRunEventStreamResponseBody setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput extends TeaModel {
        /**
         * <p>调用方提交的补充输入标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3be6bfba-66b0-524a-8e02-c5a88f5b71dc</p>
         */
        @NameInMap("inputId")
        public String inputId;

        /**
         * <p>该输入在目标轮内的受理顺序，从 1 开始。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ordinal")
        public Long ordinal;

        /**
         * <p>服务端提供的处理说明，有值时返回。</p>
         * 
         * <strong>example:</strong>
         * <p>继续执行</p>
         */
        @NameInMap("reply")
        public String reply;

        /**
         * <p>这条补充输入的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>accepted</p>
         */
        @NameInMap("status")
        public String status;

        public static GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput self = new GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput setInputId(String inputId) {
            this.inputId = inputId;
            return this;
        }
        public String getInputId() {
            return this.inputId;
        }

        public GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput setOrdinal(Long ordinal) {
            this.ordinal = ordinal;
            return this;
        }
        public Long getOrdinal() {
            return this.ordinal;
        }

        public GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput setReply(String reply) {
            this.reply = reply;
            return this;
        }
        public String getReply() {
            return this.reply;
        }

        public GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventMessagesMetadata extends TeaModel {
        /**
         * <p>按 inputId 关联这条补充的处理状态。</p>
         */
        @NameInMap("runtimeInput")
        public GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput runtimeInput;

        public static GetSessionRunEventStreamResponseBodyEventMessagesMetadata build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventMessagesMetadata self = new GetSessionRunEventStreamResponseBodyEventMessagesMetadata();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventMessagesMetadata setRuntimeInput(GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput runtimeInput) {
            this.runtimeInput = runtimeInput;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventMessagesMetadataRuntimeInput getRuntimeInput() {
            return this.runtimeInput;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventMessages extends TeaModel {
        /**
         * <p>内容。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>验证登录流程</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>不透明消息标识。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>补充输入的公开处理状态。</p>
         */
        @NameInMap("metadata")
        public GetSessionRunEventStreamResponseBodyEventMessagesMetadata metadata;

        /**
         * <p>角色。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        public static GetSessionRunEventStreamResponseBodyEventMessages build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventMessages self = new GetSessionRunEventStreamResponseBodyEventMessages();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventMessages setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetSessionRunEventStreamResponseBodyEventMessages setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionRunEventStreamResponseBodyEventMessages setMetadata(GetSessionRunEventStreamResponseBodyEventMessagesMetadata metadata) {
            this.metadata = metadata;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventMessagesMetadata getMetadata() {
            return this.metadata;
        }

        public GetSessionRunEventStreamResponseBodyEventMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventOutcome extends TeaModel {
        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        @NameInMap("type")
        public String type;

        public static GetSessionRunEventStreamResponseBodyEventOutcome build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventOutcome self = new GetSessionRunEventStreamResponseBodyEventOutcome();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventOutcome setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope extends TeaModel {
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

        public static GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope self = new GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope setEnvironment(String environment) {
            this.environment = environment;
            return this;
        }
        public String getEnvironment() {
            return this.environment;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope setModificationAssets(java.util.List<String> modificationAssets) {
            this.modificationAssets = modificationAssets;
            return this;
        }
        public java.util.List<String> getModificationAssets() {
            return this.modificationAssets;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope setRoundCount(Long roundCount) {
            this.roundCount = roundCount;
            return this;
        }
        public Long getRoundCount() {
            return this.roundCount;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope setScopeTemplateDigest(String scopeTemplateDigest) {
            this.scopeTemplateDigest = scopeTemplateDigest;
            return this;
        }
        public String getScopeTemplateDigest() {
            return this.scopeTemplateDigest;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef extends TeaModel {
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

        public static GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef self = new GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef setPlanRevision(Long planRevision) {
            this.planRevision = planRevision;
            return this;
        }
        public Long getPlanRevision() {
            return this.planRevision;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy extends TeaModel {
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

        public static GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy self = new GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy setCaseConcurrency(Long caseConcurrency) {
            this.caseConcurrency = caseConcurrency;
            return this;
        }
        public Long getCaseConcurrency() {
            return this.caseConcurrency;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy setTimeoutSeconds(Double timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Double getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef extends TeaModel {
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

        public static GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef self = new GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt extends TeaModel {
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
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope authorizationScope;

        /**
         * <p>本次待办绑定的业务测试任务。使用 Id 读取 GetTestingTask。</p>
         */
        @NameInMap("BusinessTaskRef")
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef businessTaskRef;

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
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy executionStrategy;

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
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef targetTaskRef;

        public static GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt self = new GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setAnswerSchema(java.util.Map<String, ?> answerSchema) {
            this.answerSchema = answerSchema;
            return this;
        }
        public java.util.Map<String, ?> getAnswerSchema() {
            return this.answerSchema;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setAuthorizationScope(GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope authorizationScope) {
            this.authorizationScope = authorizationScope;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptAuthorizationScope getAuthorizationScope() {
            return this.authorizationScope;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setBusinessTaskRef(GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef businessTaskRef) {
            this.businessTaskRef = businessTaskRef;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptBusinessTaskRef getBusinessTaskRef() {
            return this.businessTaskRef;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setDecisionKind(String decisionKind) {
            this.decisionKind = decisionKind;
            return this;
        }
        public String getDecisionKind() {
            return this.decisionKind;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setExecutionStrategy(GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy executionStrategy) {
            this.executionStrategy = executionStrategy;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptExecutionStrategy getExecutionStrategy() {
            return this.executionStrategy;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setInterruptId(String interruptId) {
            this.interruptId = interruptId;
            return this;
        }
        public String getInterruptId() {
            return this.interruptId;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setPlanRevision(Long planRevision) {
            this.planRevision = planRevision;
            return this;
        }
        public Long getPlanRevision() {
            return this.planRevision;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setScopeDigest(String scopeDigest) {
            this.scopeDigest = scopeDigest;
            return this;
        }
        public String getScopeDigest() {
            return this.scopeDigest;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setScopeRevision(Long scopeRevision) {
            this.scopeRevision = scopeRevision;
            return this;
        }
        public Long getScopeRevision() {
            return this.scopeRevision;
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt setTargetTaskRef(GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef targetTaskRef) {
            this.targetTaskRef = targetTaskRef;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterruptTargetTaskRef getTargetTaskRef() {
            return this.targetTaskRef;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventSnapshot extends TeaModel {
        /**
         * <p>待处理中断。</p>
         */
        @NameInMap("PendingInterrupt")
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt pendingInterrupt;

        public static GetSessionRunEventStreamResponseBodyEventSnapshot build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventSnapshot self = new GetSessionRunEventStreamResponseBodyEventSnapshot();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventSnapshot setPendingInterrupt(GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt pendingInterrupt) {
            this.pendingInterrupt = pendingInterrupt;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventSnapshotPendingInterrupt getPendingInterrupt() {
            return this.pendingInterrupt;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEventValue extends TeaModel {
        /**
         * <p>获取有界快照的 Action。</p>
         * 
         * <strong>example:</strong>
         * <p>GetSession</p>
         */
        @NameInMap("action")
        public String action;

        public static GetSessionRunEventStreamResponseBodyEventValue build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEventValue self = new GetSessionRunEventStreamResponseBodyEventValue();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEventValue setAction(String action) {
            this.action = action;
            return this;
        }
        public String getAction() {
            return this.action;
        }

    }

    public static class GetSessionRunEventStreamResponseBodyEvent extends TeaModel {
        /**
         * <p>RUN_ERROR 必填，本轮失败的错误码。</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>TEXT_MESSAGE_CONTENT 必填。按顺序把本段文本追加到相同 messageId。</p>
         * 
         * <strong>example:</strong>
         * <p>开始执行</p>
         */
        @NameInMap("delta")
        public String delta;

        /**
         * <p>RUN_ERROR 必填，给调用方展示的错误信息。</p>
         * 
         * <strong>example:</strong>
         * <p>登录用例已完成</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>TEXT_MESSAGE_START、TEXT_MESSAGE_CONTENT、TEXT_MESSAGE_END 必填。不透明字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
         */
        @NameInMap("messageId")
        public String messageId;

        /**
         * <p>MESSAGES_SNAPSHOT 必填，按顺序用以下消息替换本地消息。</p>
         */
        @NameInMap("messages")
        public java.util.List<GetSessionRunEventStreamResponseBodyEventMessages> messages;

        /**
         * <p>CUSTOM 必填。ats.snapshot_required 要求用指定 RunId 调 GetSession 重建快照后续读。</p>
         * 
         * <strong>example:</strong>
         * <p>ats.snapshot_required</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>RUN_FINISHED 必填，表示本轮已结束。</p>
         */
        @NameInMap("outcome")
        public GetSessionRunEventStreamResponseBodyEventOutcome outcome;

        /**
         * <p>RUN_STARTED 使用的 AG-UI 协议版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("protocolVersion")
        public String protocolVersion;

        /**
         * <p>TEXT_MESSAGE_START 必填，助手消息为 assistant。</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>RUN_STARTED 和 RUN_FINISHED 必填，等于外层 RunId。</p>
         * 
         * <strong>example:</strong>
         * <p>1cf936e7-dad9-5e91-97aa-b50a6c958174</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>STATE_SNAPSHOT 必填。存在待确认事项时读取 PendingInterrupt。</p>
         */
        @NameInMap("snapshot")
        public GetSessionRunEventStreamResponseBodyEventSnapshot snapshot;

        /**
         * <p>STEP_STARTED 和 STEP_FINISHED 必填，标识对应步骤。</p>
         * 
         * <strong>example:</strong>
         * <p>验证登录</p>
         */
        @NameInMap("stepName")
        public String stepName;

        /**
         * <p>RUN_STARTED 和 RUN_FINISHED 必填，等于外层 SessionId。</p>
         * 
         * <strong>example:</strong>
         * <p>7922d0a1-17cc-581e-b11f-b4158aa5602e</p>
         */
        @NameInMap("threadId")
        public String threadId;

        /**
         * <p>AG-UI 事件类型，区分大小写。下列字段按事件类型出现。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RUN_STARTED</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>CUSTOM 的可选恢复提示。</p>
         */
        @NameInMap("value")
        public GetSessionRunEventStreamResponseBodyEventValue value;

        public static GetSessionRunEventStreamResponseBodyEvent build(java.util.Map<String, ?> map) throws Exception {
            GetSessionRunEventStreamResponseBodyEvent self = new GetSessionRunEventStreamResponseBodyEvent();
            return TeaModel.build(map, self);
        }

        public GetSessionRunEventStreamResponseBodyEvent setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetSessionRunEventStreamResponseBodyEvent setDelta(String delta) {
            this.delta = delta;
            return this;
        }
        public String getDelta() {
            return this.delta;
        }

        public GetSessionRunEventStreamResponseBodyEvent setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetSessionRunEventStreamResponseBodyEvent setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public GetSessionRunEventStreamResponseBodyEvent setMessages(java.util.List<GetSessionRunEventStreamResponseBodyEventMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<GetSessionRunEventStreamResponseBodyEventMessages> getMessages() {
            return this.messages;
        }

        public GetSessionRunEventStreamResponseBodyEvent setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSessionRunEventStreamResponseBodyEvent setOutcome(GetSessionRunEventStreamResponseBodyEventOutcome outcome) {
            this.outcome = outcome;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventOutcome getOutcome() {
            return this.outcome;
        }

        public GetSessionRunEventStreamResponseBodyEvent setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public GetSessionRunEventStreamResponseBodyEvent setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public GetSessionRunEventStreamResponseBodyEvent setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public GetSessionRunEventStreamResponseBodyEvent setSnapshot(GetSessionRunEventStreamResponseBodyEventSnapshot snapshot) {
            this.snapshot = snapshot;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventSnapshot getSnapshot() {
            return this.snapshot;
        }

        public GetSessionRunEventStreamResponseBodyEvent setStepName(String stepName) {
            this.stepName = stepName;
            return this;
        }
        public String getStepName() {
            return this.stepName;
        }

        public GetSessionRunEventStreamResponseBodyEvent setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

        public GetSessionRunEventStreamResponseBodyEvent setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetSessionRunEventStreamResponseBodyEvent setValue(GetSessionRunEventStreamResponseBodyEventValue value) {
            this.value = value;
            return this;
        }
        public GetSessionRunEventStreamResponseBodyEventValue getValue() {
            return this.value;
        }

    }

}
