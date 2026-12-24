// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WorkspaceGroupMetricSchedule extends TeaModel {
    /**
     * <p>当前轮次的认领次数。</p>
     */
    @NameInMap("attempts")
    public Integer attempts;

    /**
     * <p>最近一次指标配置或成员完成通知版本。</p>
     */
    @NameInMap("desiredVersion")
    public Long desiredVersion;

    /**
     * <p>安全的错误分类，不含原始异常。</p>
     */
    @NameInMap("errorType")
    public String errorType;

    /**
     * <p>UTC ISO 8601 时间；不代表目标发送成功。</p>
     */
    @NameInMap("lastRoundFinishedAt")
    public String lastRoundFinishedAt;

    /**
     * <p>UTC ISO 8601 时间；为空表示未安排周期执行。</p>
     */
    @NameInMap("nextDueAt")
    public String nextDueAt;

    /**
     * <p>已保存的处理计数，不是精确进度百分比。</p>
     */
    @NameInMap("processedCount")
    public Long processedCount;

    /**
     * <p>当前调度轮次消费的通知版本。</p>
     */
    @NameInMap("roundVersion")
    public Long roundVersion;

    /**
     * <p>UTC ISO 8601 时间。</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    public static WorkspaceGroupMetricSchedule build(java.util.Map<String, ?> map) throws Exception {
        WorkspaceGroupMetricSchedule self = new WorkspaceGroupMetricSchedule();
        return TeaModel.build(map, self);
    }

    public WorkspaceGroupMetricSchedule setAttempts(Integer attempts) {
        this.attempts = attempts;
        return this;
    }
    public Integer getAttempts() {
        return this.attempts;
    }

    public WorkspaceGroupMetricSchedule setDesiredVersion(Long desiredVersion) {
        this.desiredVersion = desiredVersion;
        return this;
    }
    public Long getDesiredVersion() {
        return this.desiredVersion;
    }

    public WorkspaceGroupMetricSchedule setErrorType(String errorType) {
        this.errorType = errorType;
        return this;
    }
    public String getErrorType() {
        return this.errorType;
    }

    public WorkspaceGroupMetricSchedule setLastRoundFinishedAt(String lastRoundFinishedAt) {
        this.lastRoundFinishedAt = lastRoundFinishedAt;
        return this;
    }
    public String getLastRoundFinishedAt() {
        return this.lastRoundFinishedAt;
    }

    public WorkspaceGroupMetricSchedule setNextDueAt(String nextDueAt) {
        this.nextDueAt = nextDueAt;
        return this;
    }
    public String getNextDueAt() {
        return this.nextDueAt;
    }

    public WorkspaceGroupMetricSchedule setProcessedCount(Long processedCount) {
        this.processedCount = processedCount;
        return this;
    }
    public Long getProcessedCount() {
        return this.processedCount;
    }

    public WorkspaceGroupMetricSchedule setRoundVersion(Long roundVersion) {
        this.roundVersion = roundVersion;
        return this;
    }
    public Long getRoundVersion() {
        return this.roundVersion;
    }

    public WorkspaceGroupMetricSchedule setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

}
