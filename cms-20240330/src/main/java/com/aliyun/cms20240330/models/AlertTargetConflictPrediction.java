// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictPrediction extends TeaModel {
    /**
     * <p>The predicted action. Valid values: CREATE_OBS, UPDATE_OBS, KEEP_OBS, and REQUIRES_REVIEW. This parameter is returned only when the prediction is available.</p>
     * 
     * <strong>example:</strong>
     * <p>UPDATE_OBS</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The predicted reason, such as TARGET_ABSENT, CONTENT_EQUAL, SOURCE_NEWER, TYPE_IMMUTABLE, or SAME_SOURCE_TIME_AMBIGUOUS. This is a security rule code.</p>
     * 
     * <strong>example:</strong>
     * <p>The preferred source CMS for the policy has available candidates</p>
     */
    @NameInMap("reason")
    public String reason;

    /**
     * <p>The security reference of the selected candidate. This parameter is empty when no candidate is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-cms-1</p>
     */
    @NameInMap("selectedCandidateRef")
    public String selectedCandidateRef;

    /**
     * <p>The selected source. This parameter is returned only when the algorithm can definitively select a complete source. The priority of CMS is higher than that of ARMS. A lower-priority source is not used as a fallback when the selection is unresolved.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS</p>
     */
    @NameInMap("selectedSource")
    public String selectedSource;

    /**
     * <p>The prediction state. Valid values:</p>
     * <ul>
     * <li>AVAILABLE: Predictable.</li>
     * <li>UNAVAILABLE: Unresolved due to identical source content or sequence order, and no candidate is selected.</li>
     * <li>NOT_ENABLED: The capability is not enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AVAILABLE</p>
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
