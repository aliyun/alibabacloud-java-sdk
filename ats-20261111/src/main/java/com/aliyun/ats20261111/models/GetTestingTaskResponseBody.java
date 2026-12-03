// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestingTaskResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public GetTestingTaskResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetTestingTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetTestingTaskResponseBody self = new GetTestingTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetTestingTaskResponseBody setData(GetTestingTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetTestingTaskResponseBodyData getData() {
        return this.data;
    }

    public GetTestingTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetTestingTaskResponseBodyDataReadyScope extends TeaModel {
        /**
         * <p>轮 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cc072db3-afe0-5850-9dc4-b56223c28a20</p>
         */
        @NameInMap("RoundId")
        public String roundId;

        /**
         * <p>范围摘要值。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("ScopeDigest")
        public String scopeDigest;

        /**
         * <p>范围修订版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ScopeRevision")
        public Long scopeRevision;

        public static GetTestingTaskResponseBodyDataReadyScope build(java.util.Map<String, ?> map) throws Exception {
            GetTestingTaskResponseBodyDataReadyScope self = new GetTestingTaskResponseBodyDataReadyScope();
            return TeaModel.build(map, self);
        }

        public GetTestingTaskResponseBodyDataReadyScope setRoundId(String roundId) {
            this.roundId = roundId;
            return this;
        }
        public String getRoundId() {
            return this.roundId;
        }

        public GetTestingTaskResponseBodyDataReadyScope setScopeDigest(String scopeDigest) {
            this.scopeDigest = scopeDigest;
            return this;
        }
        public String getScopeDigest() {
            return this.scopeDigest;
        }

        public GetTestingTaskResponseBodyDataReadyScope setScopeRevision(Long scopeRevision) {
            this.scopeRevision = scopeRevision;
            return this;
        }
        public Long getScopeRevision() {
            return this.scopeRevision;
        }

    }

    public static class GetTestingTaskResponseBodyDataReportRefsTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>对话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>f82b63b0-3703-54e8-9fde-1b967ef09b8e</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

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
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testing_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetTestingTaskResponseBodyDataReportRefsTaskRef build(java.util.Map<String, ?> map) throws Exception {
            GetTestingTaskResponseBodyDataReportRefsTaskRef self = new GetTestingTaskResponseBodyDataReportRefsTaskRef();
            return TeaModel.build(map, self);
        }

        public GetTestingTaskResponseBodyDataReportRefsTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public GetTestingTaskResponseBodyDataReportRefsTaskRef setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetTestingTaskResponseBodyDataReportRefsTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetTestingTaskResponseBodyDataReportRefsTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetTestingTaskResponseBodyDataReportRefs extends TeaModel {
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
         * <p>该报告是否为当前计划的任务级主报告。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("IsPrimary")
        public Boolean isPrimary;

        /**
         * <p>报告所属的业务计划版本。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PlanRevision")
        public Long planRevision;

        /**
         * <p>报告 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dd16db5f-5870-5714-ba84-04815d924c4b</p>
         */
        @NameInMap("ReportId")
        public String reportId;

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
         * <p>任务引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TaskRef")
        public GetTestingTaskResponseBodyDataReportRefsTaskRef taskRef;

        public static GetTestingTaskResponseBodyDataReportRefs build(java.util.Map<String, ?> map) throws Exception {
            GetTestingTaskResponseBodyDataReportRefs self = new GetTestingTaskResponseBodyDataReportRefs();
            return TeaModel.build(map, self);
        }

        public GetTestingTaskResponseBodyDataReportRefs setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetTestingTaskResponseBodyDataReportRefs setIsPrimary(Boolean isPrimary) {
            this.isPrimary = isPrimary;
            return this;
        }
        public Boolean getIsPrimary() {
            return this.isPrimary;
        }

        public GetTestingTaskResponseBodyDataReportRefs setPlanRevision(Long planRevision) {
            this.planRevision = planRevision;
            return this;
        }
        public Long getPlanRevision() {
            return this.planRevision;
        }

        public GetTestingTaskResponseBodyDataReportRefs setReportId(String reportId) {
            this.reportId = reportId;
            return this;
        }
        public String getReportId() {
            return this.reportId;
        }

        public GetTestingTaskResponseBodyDataReportRefs setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetTestingTaskResponseBodyDataReportRefs setTaskRef(GetTestingTaskResponseBodyDataReportRefsTaskRef taskRef) {
            this.taskRef = taskRef;
            return this;
        }
        public GetTestingTaskResponseBodyDataReportRefsTaskRef getTaskRef() {
            return this.taskRef;
        }

    }

    public static class GetTestingTaskResponseBodyData extends TeaModel {
        /**
         * <p>执行完成后清理阶段的状态。</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("CleanupStatus")
        public String cleanupStatus;

        /**
         * <p>对话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>f82b63b0-3703-54e8-9fde-1b967ef09b8e</p>
         */
        @NameInMap("ConversationId")
        public String conversationId;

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
         * <p>执行结果评估阶段的状态。</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("EvaluationStatus")
        public String evaluationStatus;

        /**
         * <p>测试执行阶段的状态。</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("ExecutionStatus")
        public String executionStatus;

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
         * <p>阶段。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>EXECUTE</p>
         */
        @NameInMap("Phase")
        public String phase;

        /**
         * <p>准备错误。</p>
         */
        @NameInMap("PreparationError")
        public java.util.Map<String, ?> preparationError;

        /**
         * <p>准备状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("PreparationStatus")
        public String preparationStatus;

        /**
         * <p>就绪范围。</p>
         */
        @NameInMap("ReadyScope")
        public GetTestingTaskResponseBodyDataReadyScope readyScope;

        /**
         * <p>报告引用列表。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ReportRefs")
        public java.util.List<GetTestingTaskResponseBodyDataReportRefs> reportRefs;

        /**
         * <p>要求的输入列表。</p>
         */
        @NameInMap("RequiredInputs")
        public java.util.List<java.util.Map<String, ?>> requiredInputs;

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
         * <p>当前资源或操作的处理状态。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>目标 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>a762c545-b02d-49e1-8ec7-5f820703b030</p>
         */
        @NameInMap("TargetId")
        public String targetId;

        /**
         * <p>任务 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f627f57a-8eda-5120-aa65-a5548a5e21f1</p>
         */
        @NameInMap("TaskId")
        public String taskId;

        /**
         * <p>更新时刻，示例使用 ISO 8601 格式。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-11T00:00:00Z</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        /**
         * <p>判定。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PASS</p>
         */
        @NameInMap("Verdict")
        public String verdict;

        public static GetTestingTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetTestingTaskResponseBodyData self = new GetTestingTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetTestingTaskResponseBodyData setCleanupStatus(String cleanupStatus) {
            this.cleanupStatus = cleanupStatus;
            return this;
        }
        public String getCleanupStatus() {
            return this.cleanupStatus;
        }

        public GetTestingTaskResponseBodyData setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public GetTestingTaskResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetTestingTaskResponseBodyData setEvaluationStatus(String evaluationStatus) {
            this.evaluationStatus = evaluationStatus;
            return this;
        }
        public String getEvaluationStatus() {
            return this.evaluationStatus;
        }

        public GetTestingTaskResponseBodyData setExecutionStatus(String executionStatus) {
            this.executionStatus = executionStatus;
            return this;
        }
        public String getExecutionStatus() {
            return this.executionStatus;
        }

        public GetTestingTaskResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetTestingTaskResponseBodyData setPhase(String phase) {
            this.phase = phase;
            return this;
        }
        public String getPhase() {
            return this.phase;
        }

        public GetTestingTaskResponseBodyData setPreparationError(java.util.Map<String, ?> preparationError) {
            this.preparationError = preparationError;
            return this;
        }
        public java.util.Map<String, ?> getPreparationError() {
            return this.preparationError;
        }

        public GetTestingTaskResponseBodyData setPreparationStatus(String preparationStatus) {
            this.preparationStatus = preparationStatus;
            return this;
        }
        public String getPreparationStatus() {
            return this.preparationStatus;
        }

        public GetTestingTaskResponseBodyData setReadyScope(GetTestingTaskResponseBodyDataReadyScope readyScope) {
            this.readyScope = readyScope;
            return this;
        }
        public GetTestingTaskResponseBodyDataReadyScope getReadyScope() {
            return this.readyScope;
        }

        public GetTestingTaskResponseBodyData setReportRefs(java.util.List<GetTestingTaskResponseBodyDataReportRefs> reportRefs) {
            this.reportRefs = reportRefs;
            return this;
        }
        public java.util.List<GetTestingTaskResponseBodyDataReportRefs> getReportRefs() {
            return this.reportRefs;
        }

        public GetTestingTaskResponseBodyData setRequiredInputs(java.util.List<java.util.Map<String, ?>> requiredInputs) {
            this.requiredInputs = requiredInputs;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getRequiredInputs() {
            return this.requiredInputs;
        }

        public GetTestingTaskResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetTestingTaskResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetTestingTaskResponseBodyData setTargetId(String targetId) {
            this.targetId = targetId;
            return this;
        }
        public String getTargetId() {
            return this.targetId;
        }

        public GetTestingTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetTestingTaskResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetTestingTaskResponseBodyData setVerdict(String verdict) {
            this.verdict = verdict;
            return this;
        }
        public String getVerdict() {
            return this.verdict;
        }

    }

}
