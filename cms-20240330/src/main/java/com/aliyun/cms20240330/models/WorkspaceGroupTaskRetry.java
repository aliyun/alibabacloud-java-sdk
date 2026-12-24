// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WorkspaceGroupTaskRetry extends TeaModel {
    /**
     * <p>true 表示已提前退避时间或已经到期；仍由 worker 正常认领执行。</p>
     */
    @NameInMap("accepted")
    public Boolean accepted;

    /**
     * <p>数据库记录的 UTC ISO 8601 最早可重试时间。</p>
     */
    @NameInMap("retryAt")
    public String retryAt;

    /**
     * <p>被安排重试的当前任务 UUID。</p>
     */
    @NameInMap("taskId")
    public String taskId;

    public static WorkspaceGroupTaskRetry build(java.util.Map<String, ?> map) throws Exception {
        WorkspaceGroupTaskRetry self = new WorkspaceGroupTaskRetry();
        return TeaModel.build(map, self);
    }

    public WorkspaceGroupTaskRetry setAccepted(Boolean accepted) {
        this.accepted = accepted;
        return this;
    }
    public Boolean getAccepted() {
        return this.accepted;
    }

    public WorkspaceGroupTaskRetry setRetryAt(String retryAt) {
        this.retryAt = retryAt;
        return this;
    }
    public String getRetryAt() {
        return this.retryAt;
    }

    public WorkspaceGroupTaskRetry setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
