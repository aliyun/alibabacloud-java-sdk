// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictPair extends TeaModel {
    /**
     * <p>The conflict category. SOURCE_SOURCE_DIFFERENCE indicates differences between sources. SOURCE_TARGET_DIFFERENCE indicates differences between the source and OBS. SAME_SOURCE_DIFFERENCE indicates differences between candidates from the same source.</p>
     * 
     * <strong>example:</strong>
     * <p>SOURCE_SOURCE_DIFFERENCE</p>
     */
    @NameInMap("conflictKind")
    public String conflictKind;

    /**
     * <p>The names or paths of the difference fields saved during detection. New detections retain the original text of dynamic keys without masking.</p>
     */
    @NameInMap("differenceFields")
    public java.util.List<String> differenceFields;

    /**
     * <p>The CandidateRef in the Candidates array.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-cms-1</p>
     */
    @NameInMap("leftCandidateRef")
    public String leftCandidateRef;

    /**
     * <p>The opaque identifier of the saved comparison pair, which can be used as the Pair parameter in detail requests. It is valid only within the current result version and ObjectKey.</p>
     * 
     * <strong>example:</strong>
     * <p>pair-0001</p>
     */
    @NameInMap("pair")
    public String pair;

    /**
     * <p>The CandidateRef in the Candidates array.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-obs-1</p>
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
