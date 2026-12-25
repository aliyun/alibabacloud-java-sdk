// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobItem extends TeaModel {
    /**
     * <p>算法</p>
     * 
     * <strong>example:</strong>
     * <p>grpo</p>
     */
    @NameInMap("Algorithm")
    public String algorithm;

    /**
     * <p>显示名</p>
     * 
     * <strong>example:</strong>
     * <p>swebench-lite-grpo-qwen27b</p>
     */
    @NameInMap("DisplayName")
    public String displayName;

    /**
     * <p>创建时间（UTC RFC 3339）</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-08T07:00:00Z</p>
     */
    @NameInMap("GmtCreateTime")
    public String gmtCreateTime;

    /**
     * <p>结束时间（UTC RFC 3339）。与 DLC GetJob 一致：优先使用作业结束时间，缺失时使用停止时间；两者均缺失时不返回。排序使用同一取值规则。</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-08T09:30:00Z</p>
     */
    @NameInMap("GmtFinishTime")
    public String gmtFinishTime;

    /**
     * <p>开始运行时间（UTC RFC 3339）</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-08T07:05:00Z</p>
     */
    @NameInMap("GmtRunningTime")
    public String gmtRunningTime;

    /**
     * <p>RLJob ID（必填，恒返回）</p>
     * 
     * <strong>example:</strong>
     * <p>dlc5yfk7eyg95lac</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>作业类型：Train</p>
     * 
     * <strong>example:</strong>
     * <p>Train</p>
     */
    @NameInMap("JobType")
    public String jobType;

    /**
     * <p>作业关联的模型名称与容器内路径。</p>
     */
    @NameInMap("Models")
    public java.util.List<RLJobModelConfig> models;

    /**
     * <p>原因码；独立字段，不得从 ReasonMessage 文本解析</p>
     * 
     * <strong>example:</strong>
     * <p>JobStoppedByUser</p>
     */
    @NameInMap("ReasonCode")
    public String reasonCode;

    /**
     * <p>原因描述</p>
     * 
     * <strong>example:</strong>
     * <p>Job is stopped by user.</p>
     */
    @NameInMap("ReasonMessage")
    public String reasonMessage;

    /**
     * <p>当前作业记录中持久化的作业级资源组/配额 ID，与 DLC GetJob 和 GetRLJob 一致，不是原始请求值。即使执行快照不可读，也从作业记录返回。</p>
     * 
     * <strong>example:</strong>
     * <p>dlc-quota</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    /**
     * <p>采用已支持的 DLC JobSettings 字段子集。列表仅返回 Settings.Tags 中的当前作业标签；完整配置请使用 GetRLJob。</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Tags&quot;:{&quot;rls.scene&quot;:&quot;code-rl&quot;}}</p>
     */
    @NameInMap("Settings")
    public RLJobSettings settings;

    /**
     * <p>作业状态；与 DLC ValidJobStatus 同词表：Creating / Queuing / Running / Stopping / Succeeded / Failed / Stopped</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>子状态，例如 Evaluating / WritingResults / EarlyStopped / Validating / Deleting / Archived</p>
     * 
     * <strong>example:</strong>
     * <p>Evaluating</p>
     */
    @NameInMap("SubStatus")
    public String subStatus;

    /**
     * <p>作业生效的训练与采样执行模式，ColocateSync 或 DisaggregateAsync。</p>
     * 
     * <strong>example:</strong>
     * <p>ColocateSync</p>
     */
    @NameInMap("TrainerMode")
    public String trainerMode;

    /**
     * <p>提交作业的用户 ID，与 DLC 的 UserId 含义一致。</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>工作空间 ID</p>
     * 
     * <strong>example:</strong>
     * <p>ws-20210126170216-mtl37ge7gkvdz</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static RLJobItem build(java.util.Map<String, ?> map) throws Exception {
        RLJobItem self = new RLJobItem();
        return TeaModel.build(map, self);
    }

    public RLJobItem setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }
    public String getAlgorithm() {
        return this.algorithm;
    }

    public RLJobItem setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public RLJobItem setGmtCreateTime(String gmtCreateTime) {
        this.gmtCreateTime = gmtCreateTime;
        return this;
    }
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    public RLJobItem setGmtFinishTime(String gmtFinishTime) {
        this.gmtFinishTime = gmtFinishTime;
        return this;
    }
    public String getGmtFinishTime() {
        return this.gmtFinishTime;
    }

    public RLJobItem setGmtRunningTime(String gmtRunningTime) {
        this.gmtRunningTime = gmtRunningTime;
        return this;
    }
    public String getGmtRunningTime() {
        return this.gmtRunningTime;
    }

    public RLJobItem setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public RLJobItem setJobType(String jobType) {
        this.jobType = jobType;
        return this;
    }
    public String getJobType() {
        return this.jobType;
    }

    public RLJobItem setModels(java.util.List<RLJobModelConfig> models) {
        this.models = models;
        return this;
    }
    public java.util.List<RLJobModelConfig> getModels() {
        return this.models;
    }

    public RLJobItem setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
        return this;
    }
    public String getReasonCode() {
        return this.reasonCode;
    }

    public RLJobItem setReasonMessage(String reasonMessage) {
        this.reasonMessage = reasonMessage;
        return this;
    }
    public String getReasonMessage() {
        return this.reasonMessage;
    }

    public RLJobItem setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public RLJobItem setSettings(RLJobSettings settings) {
        this.settings = settings;
        return this;
    }
    public RLJobSettings getSettings() {
        return this.settings;
    }

    public RLJobItem setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public RLJobItem setSubStatus(String subStatus) {
        this.subStatus = subStatus;
        return this;
    }
    public String getSubStatus() {
        return this.subStatus;
    }

    public RLJobItem setTrainerMode(String trainerMode) {
        this.trainerMode = trainerMode;
        return this;
    }
    public String getTrainerMode() {
        return this.trainerMode;
    }

    public RLJobItem setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public RLJobItem setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
