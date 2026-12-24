// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictPair extends TeaModel {
    /**
     * <p>SOURCE_SOURCE_DIFFERENCE：来源之间不同；SOURCE_TARGET_DIFFERENCE：来源与 OBS 不同；SAME_SOURCE_DIFFERENCE：同源候选不同。</p>
     */
    @NameInMap("conflictKind")
    public String conflictKind;

    /**
     * <p>检测时保存的差异字段名或路径；新检测保留动态键原文，不脱敏。</p>
     */
    @NameInMap("differenceFields")
    public java.util.List<String> differenceFields;

    /**
     * <p>对应 Candidates 数组中的 CandidateRef。</p>
     */
    @NameInMap("leftCandidateRef")
    public String leftCandidateRef;

    /**
     * <p>保存的比较对不透明标识，可作为详情请求 Pair；仅在本结果版本和 ObjectKey 内有效。</p>
     */
    @NameInMap("pair")
    public String pair;

    /**
     * <p>对应 Candidates 数组中的 CandidateRef。</p>
     */
    @NameInMap("rightCandidateRef")
    public String rightCandidateRef;

    public static AlertTargetConflictPair build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictPair self = new AlertTargetConflictPair();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictPair setConflictKind(String conflictKind) {
        this.conflictKind = conflictKind;
        return this;
    }
    public String getConflictKind() {
        return this.conflictKind;
    }

    public AlertTargetConflictPair setDifferenceFields(java.util.List<String> differenceFields) {
        this.differenceFields = differenceFields;
        return this;
    }
    public java.util.List<String> getDifferenceFields() {
        return this.differenceFields;
    }

    public AlertTargetConflictPair setLeftCandidateRef(String leftCandidateRef) {
        this.leftCandidateRef = leftCandidateRef;
        return this;
    }
    public String getLeftCandidateRef() {
        return this.leftCandidateRef;
    }

    public AlertTargetConflictPair setPair(String pair) {
        this.pair = pair;
        return this;
    }
    public String getPair() {
        return this.pair;
    }

    public AlertTargetConflictPair setRightCandidateRef(String rightCandidateRef) {
        this.rightCandidateRef = rightCandidateRef;
        return this;
    }
    public String getRightCandidateRef() {
        return this.rightCandidateRef;
    }

}
