// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class BatchEditWorkspaceQueuesReceipt extends TeaModel {
    /**
     * <p>这些队列的目标形态会在工作流里被逐步写下去。</p>
     */
    @NameInMap("acceptedQueues")
    public java.util.List<String> acceptedQueues;

    /**
     * <p>现值已经等于目标值，无需任何写入。</p>
     */
    @NameInMap("skippedQueues")
    public java.util.List<String> skippedQueues;

    /**
     * <p>为 null 表示本次请求的全部队列都已经是目标形态，没有起工作流（幂等 no-op）。</p>
     * 
     * <strong>example:</strong>
     * <p>9527</p>
     */
    @NameInMap("workflowInstanceId")
    public Long workflowInstanceId;

    /**
     * <p>工作空间id。</p>
     * 
     * <strong>example:</strong>
     * <p>w-1234abcd</p>
     */
    @NameInMap("workspaceId")
    public String workspaceId;

    public static BatchEditWorkspaceQueuesReceipt build(java.util.Map<String, ?> map) throws Exception {
        BatchEditWorkspaceQueuesReceipt self = new BatchEditWorkspaceQueuesReceipt();
        return TeaModel.build(map, self);
    }

    public BatchEditWorkspaceQueuesReceipt setAcceptedQueues(java.util.List<String> acceptedQueues) {
        this.acceptedQueues = acceptedQueues;
        return this;
    }
    public java.util.List<String> getAcceptedQueues() {
        return this.acceptedQueues;
    }

    public BatchEditWorkspaceQueuesReceipt setSkippedQueues(java.util.List<String> skippedQueues) {
        this.skippedQueues = skippedQueues;
        return this;
    }
    public java.util.List<String> getSkippedQueues() {
        return this.skippedQueues;
    }

    public BatchEditWorkspaceQueuesReceipt setWorkflowInstanceId(Long workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
        return this;
    }
    public Long getWorkflowInstanceId() {
        return this.workflowInstanceId;
    }

    public BatchEditWorkspaceQueuesReceipt setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
