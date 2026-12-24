// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictPrediction extends TeaModel {
    /**
     * <p>CREATE_OBS、UPDATE_OBS、KEEP_OBS 或 REQUIRES_REVIEW；仅在预判可用时返回。</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>例如 TARGET_ABSENT、CONTENT_EQUAL、SOURCE_NEWER、TYPE_IMMUTABLE、SAME_SOURCE_TIME_AMBIGUOUS；是安全规则码。</p>
     */
    @NameInMap("reason")
    public String reason;

    /**
     * <p>选定候选的安全引用，未能选定时为空。</p>
     */
    @NameInMap("selectedCandidateRef")
    public String selectedCandidateRef;

    /**
     * <p>仅算法确实可选定完整来源时返回，优先级 CMS 高于 ARMS；未决时不以低优先来源兜底。</p>
     */
    @NameInMap("selectedSource")
    public String selectedSource;

    /**
     * <p>AVAILABLE：可预判；UNAVAILABLE：同源内容或时间等未决，不任选候选；NOT_ENABLED：能力未启用。</p>
     */
    @NameInMap("state")
    public String state;

    public static AlertTargetConflictPrediction build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictPrediction self = new AlertTargetConflictPrediction();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictPrediction setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public AlertTargetConflictPrediction setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public AlertTargetConflictPrediction setSelectedCandidateRef(String selectedCandidateRef) {
        this.selectedCandidateRef = selectedCandidateRef;
        return this;
    }
    public String getSelectedCandidateRef() {
        return this.selectedCandidateRef;
    }

    public AlertTargetConflictPrediction setSelectedSource(String selectedSource) {
        this.selectedSource = selectedSource;
        return this;
    }
    public String getSelectedSource() {
        return this.selectedSource;
    }

    public AlertTargetConflictPrediction setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
