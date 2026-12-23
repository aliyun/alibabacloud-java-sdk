// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomRun extends TeaModel {
    /**
     * <p>本次运行所执行的分析名称。</p>
     * 
     * <strong>example:</strong>
     * <p>daily_overlap_stats</p>
     */
    @NameInMap("analysisName")
    public String analysisName;

    /**
     * <p>启动运行时冻结的各引用资产版本与 Paimon Snapshot ID，仅 GetCleanRoomRun 返回。</p>
     */
    @NameInMap("assets")
    public java.util.List<CleanRoomRunAsset> assets;

    /**
     * <p>本次运行所属 Clean Room 的 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("cleanRoomId")
    public String cleanRoomId;

    /**
     * <p>本次运行冻结的分析代码 64 位小写十六进制 SHA-256 校验值。</p>
     * 
     * <strong>example:</strong>
     * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
     */
    @NameInMap("contentSha256")
    public String contentSha256;

    /**
     * <p>运行记录提交时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>运行失败时的脱敏错误摘要（最长 2048 个字符），运行未失败时为空。</p>
     * 
     * <strong>example:</strong>
     * <p>Output table overlap_summary exceeded maxRows limit 10000.</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>运行进入终态（SUCCEEDED 或 FAILED）的时间，Unix 毫秒时间戳，未结束时为空。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689720000</p>
     */
    @NameInMap("finishedAt")
    public Long finishedAt;

    /**
     * <p>本次运行产生的输出表状态与交付信息，仅 GetCleanRoomRun 返回。</p>
     */
    @NameInMap("outputs")
    public java.util.List<CleanRoomRunOutput> outputs;

    /**
     * <p>本次运行解析生效的参数键值映射（包含显式传入值及补齐的默认值）。</p>
     */
    @NameInMap("parameters")
    public java.util.Map<String, String> parameters;

    /**
     * <p>本次运行所执行的已批准分析版本号。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Integer revision;

    /**
     * <p>运行唯一标识，由服务端生成，格式为 crr- 加 UUID。</p>
     * 
     * <strong>example:</strong>
     * <p>crr-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("runId")
    public String runId;

    /**
     * <p>发起本次运行的参与方别名。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("runnerAlias")
    public String runnerAlias;

    /**
     * <p>本次运行使用的计算运行时类型，当前取值：MANAGED_SANDBOX。</p>
     * 
     * <strong>example:</strong>
     * <p>MANAGED_SANDBOX</p>
     */
    @NameInMap("runtimeType")
    public String runtimeType;

    /**
     * <p>运行时开始执行作业的时间，Unix 毫秒时间戳，尚未开始时为空。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689615000</p>
     */
    @NameInMap("startedAt")
    public Long startedAt;

    /**
     * <p>当前执行状态，取值：PENDING（待调度）、DISPATCHING（派发中）、RUNNING（运行中）、SUCCEEDED（成功）、FAILED（失败）。</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCEEDED</p>
     */
    @NameInMap("status")
    public String status;

    public static CleanRoomRun build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomRun self = new CleanRoomRun();
        return TeaModel.build(map, self);
    }

    public CleanRoomRun setAnalysisName(String analysisName) {
        this.analysisName = analysisName;
        return this;
    }
    public String getAnalysisName() {
        return this.analysisName;
    }

    public CleanRoomRun setAssets(java.util.List<CleanRoomRunAsset> assets) {
        this.assets = assets;
        return this;
    }
    public java.util.List<CleanRoomRunAsset> getAssets() {
        return this.assets;
    }

    public CleanRoomRun setCleanRoomId(String cleanRoomId) {
        this.cleanRoomId = cleanRoomId;
        return this;
    }
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    public CleanRoomRun setContentSha256(String contentSha256) {
        this.contentSha256 = contentSha256;
        return this;
    }
    public String getContentSha256() {
        return this.contentSha256;
    }

    public CleanRoomRun setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CleanRoomRun setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public CleanRoomRun setFinishedAt(Long finishedAt) {
        this.finishedAt = finishedAt;
        return this;
    }
    public Long getFinishedAt() {
        return this.finishedAt;
    }

    public CleanRoomRun setOutputs(java.util.List<CleanRoomRunOutput> outputs) {
        this.outputs = outputs;
        return this;
    }
    public java.util.List<CleanRoomRunOutput> getOutputs() {
        return this.outputs;
    }

    public CleanRoomRun setParameters(java.util.Map<String, String> parameters) {
        this.parameters = parameters;
        return this;
    }
    public java.util.Map<String, String> getParameters() {
        return this.parameters;
    }

    public CleanRoomRun setRevision(Integer revision) {
        this.revision = revision;
        return this;
    }
    public Integer getRevision() {
        return this.revision;
    }

    public CleanRoomRun setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public CleanRoomRun setRunnerAlias(String runnerAlias) {
        this.runnerAlias = runnerAlias;
        return this;
    }
    public String getRunnerAlias() {
        return this.runnerAlias;
    }

    public CleanRoomRun setRuntimeType(String runtimeType) {
        this.runtimeType = runtimeType;
        return this;
    }
    public String getRuntimeType() {
        return this.runtimeType;
    }

    public CleanRoomRun setStartedAt(Long startedAt) {
        this.startedAt = startedAt;
        return this;
    }
    public Long getStartedAt() {
        return this.startedAt;
    }

    public CleanRoomRun setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
