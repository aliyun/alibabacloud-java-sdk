// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictSummary extends TeaModel {
    /**
     * <p>检测时保存的完整候选数组；新检测的业务标识与名称原样返回，不脱敏；同一来源允许多项，不用来源到单值的映射覆盖。</p>
     */
    @NameInMap("candidates")
    public java.util.List<AlertTargetConflictCandidate> candidates;

    /**
     * <p>非互斥标签：来源间、来源与目标、同源候选差异。</p>
     */
    @NameInMap("conflictKinds")
    public java.util.List<String> conflictKinds;

    /**
     * <p>参与冲突的 CMS、ARMS、OBS 来源标签。</p>
     */
    @NameInMap("conflictSources")
    public java.util.List<String> conflictSources;

    /**
     * <p>检测时保存的差异字段名或路径；新检测保留动态键原文，不脱敏。</p>
     */
    @NameInMap("differenceFields")
    public java.util.List<String> differenceFields;

    /**
     * <p>稳定不透明目标身份键；不是裸标识、内容 hash 或授权凭据。</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT 或 WEBHOOK；不包含排班。</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>ISO 8601 格式，包含时区；本身份最后完整评估的观察时间。</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>与检测一并保存的预判；未启用时 State 为 NOT_ENABLED。</p>
     */
    @NameInMap("prediction")
    public AlertTargetConflictPrediction prediction;

    public static AlertTargetConflictSummary build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictSummary self = new AlertTargetConflictSummary();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictSummary setCandidates(java.util.List<AlertTargetConflictCandidate> candidates) {
        this.candidates = candidates;
        return this;
    }
    public java.util.List<AlertTargetConflictCandidate> getCandidates() {
        return this.candidates;
    }

    public AlertTargetConflictSummary setConflictKinds(java.util.List<String> conflictKinds) {
        this.conflictKinds = conflictKinds;
        return this;
    }
    public java.util.List<String> getConflictKinds() {
        return this.conflictKinds;
    }

    public AlertTargetConflictSummary setConflictSources(java.util.List<String> conflictSources) {
        this.conflictSources = conflictSources;
        return this;
    }
    public java.util.List<String> getConflictSources() {
        return this.conflictSources;
    }

    public AlertTargetConflictSummary setDifferenceFields(java.util.List<String> differenceFields) {
        this.differenceFields = differenceFields;
        return this;
    }
    public java.util.List<String> getDifferenceFields() {
        return this.differenceFields;
    }

    public AlertTargetConflictSummary setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public AlertTargetConflictSummary setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public AlertTargetConflictSummary setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictSummary setPrediction(AlertTargetConflictPrediction prediction) {
        this.prediction = prediction;
        return this;
    }
    public AlertTargetConflictPrediction getPrediction() {
        return this.prediction;
    }

}
