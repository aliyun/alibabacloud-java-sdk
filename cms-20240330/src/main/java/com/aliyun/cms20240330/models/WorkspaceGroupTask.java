// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WorkspaceGroupTask extends TeaModel {
    /**
     * <p>已经认领执行的次数。</p>
     */
    @NameInMap("attempts")
    public Integer attempts;

    /**
     * <p>UTC ISO 8601 时间。</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>安全的错误分类，不包含凭证或原始云端错误。</p>
     */
    @NameInMap("errorType")
    public String errorType;

    /**
     * <p>PENDING、COMPILING、PUBLISHING、WAITING_ACTIVATION、SCANNING、VERIFYING、MEMBERSHIP_SUCCEEDED 或 SUPERSEDED；排队不表示已打标。</p>
     */
    @NameInMap("phase")
    public String phase;

    /**
     * <p>已保存检查点对应的处理数量；不是精确百分比。</p>
     */
    @NameInMap("processedCount")
    public Long processedCount;

    /**
     * <p>UTC ISO 8601 时间；为空表示没有安排延迟重试。</p>
     */
    @NameInMap("retryAt")
    public String retryAt;

    /**
     * <p>本任务被新版本替代后的任务 UUID。</p>
     */
    @NameInMap("supersededBy")
    public String supersededBy;

    /**
     * <p>本任务期望执行的规则版本。</p>
     */
    @NameInMap("targetVersion")
    public Long targetVersion;

    /**
     * <p>持久化任务 UUID。</p>
     */
    @NameInMap("taskId")
    public String taskId;

    /**
     * <p>UTC ISO 8601 时间。</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    public static WorkspaceGroupTask build(java.util.Map<String, ?> map) throws Exception {
        WorkspaceGroupTask self = new WorkspaceGroupTask();
        return TeaModel.build(map, self);
    }

    public WorkspaceGroupTask setAttempts(Integer attempts) {
        this.attempts = attempts;
        return this;
    }
    public Integer getAttempts() {
        return this.attempts;
    }

    public WorkspaceGroupTask setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public WorkspaceGroupTask setErrorType(String errorType) {
        this.errorType = errorType;
        return this;
    }
    public String getErrorType() {
        return this.errorType;
    }

    public WorkspaceGroupTask setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public WorkspaceGroupTask setProcessedCount(Long processedCount) {
        this.processedCount = processedCount;
        return this;
    }
    public Long getProcessedCount() {
        return this.processedCount;
    }

    public WorkspaceGroupTask setRetryAt(String retryAt) {
        this.retryAt = retryAt;
        return this;
    }
    public String getRetryAt() {
        return this.retryAt;
    }

    public WorkspaceGroupTask setSupersededBy(String supersededBy) {
        this.supersededBy = supersededBy;
        return this;
    }
    public String getSupersededBy() {
        return this.supersededBy;
    }

    public WorkspaceGroupTask setTargetVersion(Long targetVersion) {
        this.targetVersion = targetVersion;
        return this;
    }
    public Long getTargetVersion() {
        return this.targetVersion;
    }

    public WorkspaceGroupTask setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public WorkspaceGroupTask setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

}
