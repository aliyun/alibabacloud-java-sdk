// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictDetail extends TeaModel {
    /**
     * <p>所有检测时保存的候选；新检测的业务标识与名称原样返回，不脱敏，保留同源多值与原点。</p>
     */
    @NameInMap("candidates")
    public java.util.List<AlertTargetConflictCandidate> candidates;

    /**
     * <p>来源间、来源与目标、同源候选差异的非互斥标签。</p>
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
     * <p>本次详情页的字段行；新检测的字段值与路径不脱敏，保留原值及类型；页大小及游标在响应顶层 MaxResults、NextToken，TotalCount 是所选比较对和视图的字段行总数。</p>
     */
    @NameInMap("fieldRows")
    public java.util.List<AlertTargetConflictFieldRow> fieldRows;

    /**
     * <p>当前成功结果中的稳定不透明目标身份键。</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT 或 WEBHOOK。</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>ISO 8601 格式，包含时区；本身份最后完整观察时间，不是当前配置时间。</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>通过 Pair 或左右 CandidateRef 选择已保存比较对，不能选择其他对象或版本中的引用。</p>
     */
    @NameInMap("pairs")
    public java.util.List<AlertTargetConflictPair> pairs;

    /**
     * <p>检测阶段保存的预判，不在详情查询时重新计算。</p>
     */
    @NameInMap("prediction")
    public AlertTargetConflictPrediction prediction;

    /**
     * <p>DIFFERENCES 仅差异字段；COMPARED_FIELDS 全部比较白名单字段；新检测不屏蔽这些字段中的业务值，不新增或支持 RAW 视图。</p>
     */
    @NameInMap("view")
    public String view;

    public static AlertTargetConflictDetail build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictDetail self = new AlertTargetConflictDetail();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictDetail setCandidates(java.util.List<AlertTargetConflictCandidate> candidates) {
        this.candidates = candidates;
        return this;
    }
    public java.util.List<AlertTargetConflictCandidate> getCandidates() {
        return this.candidates;
    }

    public AlertTargetConflictDetail setConflictKinds(java.util.List<String> conflictKinds) {
        this.conflictKinds = conflictKinds;
        return this;
    }
    public java.util.List<String> getConflictKinds() {
        return this.conflictKinds;
    }

    public AlertTargetConflictDetail setConflictSources(java.util.List<String> conflictSources) {
        this.conflictSources = conflictSources;
        return this;
    }
    public java.util.List<String> getConflictSources() {
        return this.conflictSources;
    }

    public AlertTargetConflictDetail setDifferenceFields(java.util.List<String> differenceFields) {
        this.differenceFields = differenceFields;
        return this;
    }
    public java.util.List<String> getDifferenceFields() {
        return this.differenceFields;
    }

    public AlertTargetConflictDetail setFieldRows(java.util.List<AlertTargetConflictFieldRow> fieldRows) {
        this.fieldRows = fieldRows;
        return this;
    }
    public java.util.List<AlertTargetConflictFieldRow> getFieldRows() {
        return this.fieldRows;
    }

    public AlertTargetConflictDetail setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public AlertTargetConflictDetail setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public AlertTargetConflictDetail setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictDetail setPairs(java.util.List<AlertTargetConflictPair> pairs) {
        this.pairs = pairs;
        return this;
    }
    public java.util.List<AlertTargetConflictPair> getPairs() {
        return this.pairs;
    }

    public AlertTargetConflictDetail setPrediction(AlertTargetConflictPrediction prediction) {
        this.prediction = prediction;
        return this;
    }
    public AlertTargetConflictPrediction getPrediction() {
        return this.prediction;
    }

    public AlertTargetConflictDetail setView(String view) {
        this.view = view;
        return this;
    }
    public String getView() {
        return this.view;
    }

}
