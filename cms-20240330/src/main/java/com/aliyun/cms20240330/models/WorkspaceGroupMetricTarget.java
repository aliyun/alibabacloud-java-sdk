// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WorkspaceGroupMetricTarget extends TeaModel {
    /**
     * <p>当前批次实际发送尝试次数。</p>
     */
    @NameInMap("attempts")
    public Integer attempts;

    /**
     * <p>本目标计划对应的通知版本，可能尚未追上最新版本。</p>
     */
    @NameInMap("configurationVersion")
    public Long configurationVersion;

    /**
     * <p>安全的错误分类，不返回原始异常或凭证。</p>
     */
    @NameInMap("errorType")
    public String errorType;

    /**
     * <p>授权后的 Prometheus 实例 ID。</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>完整计划所有批次确认后记录的采样时间，不保证查询已可见。</p>
     */
    @NameInMap("lastSuccessfulSampleAt")
    public String lastSuccessfulSampleAt;

    /**
     * <p>UTC ISO 8601 时间；不是重试发送时间。</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>READY、REPLACING、SENDING、UNKNOWN、BLOCKED、IDLE、RETIRED 或 UNRECOGNIZED；IDLE 不表示最新规则已全部输出。</p>
     */
    @NameInMap("phase")
    public String phase;

    /**
     * <p>授权后的 Prometheus 目标地域。</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>是否为已移除目标执行清理。</p>
     */
    @NameInMap("retiring")
    public Boolean retiring;

    /**
     * <p>UTC ISO 8601 时间。</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    public static WorkspaceGroupMetricTarget build(java.util.Map<String, ?> map) throws Exception {
        WorkspaceGroupMetricTarget self = new WorkspaceGroupMetricTarget();
        return TeaModel.build(map, self);
    }

    public WorkspaceGroupMetricTarget setAttempts(Integer attempts) {
        this.attempts = attempts;
        return this;
    }
    public Integer getAttempts() {
        return this.attempts;
    }

    public WorkspaceGroupMetricTarget setConfigurationVersion(Long configurationVersion) {
        this.configurationVersion = configurationVersion;
        return this;
    }
    public Long getConfigurationVersion() {
        return this.configurationVersion;
    }

    public WorkspaceGroupMetricTarget setErrorType(String errorType) {
        this.errorType = errorType;
        return this;
    }
    public String getErrorType() {
        return this.errorType;
    }

    public WorkspaceGroupMetricTarget setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public WorkspaceGroupMetricTarget setLastSuccessfulSampleAt(String lastSuccessfulSampleAt) {
        this.lastSuccessfulSampleAt = lastSuccessfulSampleAt;
        return this;
    }
    public String getLastSuccessfulSampleAt() {
        return this.lastSuccessfulSampleAt;
    }

    public WorkspaceGroupMetricTarget setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public WorkspaceGroupMetricTarget setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public WorkspaceGroupMetricTarget setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public WorkspaceGroupMetricTarget setRetiring(Boolean retiring) {
        this.retiring = retiring;
        return this;
    }
    public Boolean getRetiring() {
        return this.retiring;
    }

    public WorkspaceGroupMetricTarget setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

}
