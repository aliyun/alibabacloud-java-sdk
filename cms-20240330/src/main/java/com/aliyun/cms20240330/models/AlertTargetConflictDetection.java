// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictDetection extends TeaModel {
    /**
     * <p>ISO 8601 格式，包含时区；检测成功或失败的结束时间，运行中为空。</p>
     */
    @NameInMap("completedAt")
    public String completedAt;

    /**
     * <p>最近一次检测的不透明标识，不是查询任意历史任务的凭据。</p>
     */
    @NameInMap("detectionId")
    public String detectionId;

    /**
     * <p>允许同一身份被重复评估，不等于最终去重对象数。</p>
     */
    @NameInMap("evaluatedCount")
    public Long evaluatedCount;

    /**
     * <p>失败时返回安全码和通用说明；不包含 SQL、原始配置、凭证或解析 cause，其他状态可为空。</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("failure")
    public AlertTargetConflictFailure failure;

    /**
     * <p>READ_AND_COMPARE：读取与比较；FINALIZE：冻结结果并汇总；PUBLISH：原子发布。排队时可为空。</p>
     */
    @NameInMap("phase")
    public String phase;

    /**
     * <p>进度计数，不是独立对象总量，不用于计算精确百分比。</p>
     */
    @NameInMap("processedRows")
    public Long processedRows;

    /**
     * <p>ISO 8601 格式，包含时区；表示持久接纳时间，不表示已开始读取。</p>
     */
    @NameInMap("queuedAt")
    public String queuedAt;

    /**
     * <p>ISO 8601 格式，包含时区；读取未完成时为空。</p>
     */
    @NameInMap("readCompletedAt")
    public String readCompletedAt;

    /**
     * <p>ISO 8601 格式，包含时区；不是整户一致性快照时间。</p>
     */
    @NameInMap("readStartedAt")
    public String readStartedAt;

    /**
     * <p>ISO 8601 格式，包含时区；尚未开始时为空。</p>
     */
    @NameInMap("startedAt")
    public String startedAt;

    /**
     * <p>QUEUED：已持久接纳；RUNNING：检测中；SUCCESS：完整检测并发布成功，不表示无冲突；FAILED：检测失败，上次成功结果保持不变。</p>
     */
    @NameInMap("state")
    public String state;

    public static AlertTargetConflictDetection build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictDetection self = new AlertTargetConflictDetection();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictDetection setCompletedAt(String completedAt) {
        this.completedAt = completedAt;
        return this;
    }
    public String getCompletedAt() {
        return this.completedAt;
    }

    public AlertTargetConflictDetection setDetectionId(String detectionId) {
        this.detectionId = detectionId;
        return this;
    }
    public String getDetectionId() {
        return this.detectionId;
    }

    public AlertTargetConflictDetection setEvaluatedCount(Long evaluatedCount) {
        this.evaluatedCount = evaluatedCount;
        return this;
    }
    public Long getEvaluatedCount() {
        return this.evaluatedCount;
    }

    public AlertTargetConflictDetection setFailure(AlertTargetConflictFailure failure) {
        this.failure = failure;
        return this;
    }
    public AlertTargetConflictFailure getFailure() {
        return this.failure;
    }

    public AlertTargetConflictDetection setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public AlertTargetConflictDetection setProcessedRows(Long processedRows) {
        this.processedRows = processedRows;
        return this;
    }
    public Long getProcessedRows() {
        return this.processedRows;
    }

    public AlertTargetConflictDetection setQueuedAt(String queuedAt) {
        this.queuedAt = queuedAt;
        return this;
    }
    public String getQueuedAt() {
        return this.queuedAt;
    }

    public AlertTargetConflictDetection setReadCompletedAt(String readCompletedAt) {
        this.readCompletedAt = readCompletedAt;
        return this;
    }
    public String getReadCompletedAt() {
        return this.readCompletedAt;
    }

    public AlertTargetConflictDetection setReadStartedAt(String readStartedAt) {
        this.readStartedAt = readStartedAt;
        return this;
    }
    public String getReadStartedAt() {
        return this.readStartedAt;
    }

    public AlertTargetConflictDetection setStartedAt(String startedAt) {
        this.startedAt = startedAt;
        return this;
    }
    public String getStartedAt() {
        return this.startedAt;
    }

    public AlertTargetConflictDetection setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
