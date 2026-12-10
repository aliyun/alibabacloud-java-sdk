// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictPolicyPreview extends TeaModel {
    /**
     * <p>The expected action. Valid values: CREATE_OBS, UPDATE_OBS, KEEP_OBS, and REQUIRES_REVIEW. The value is null when the action cannot be determined. An approved branch with an unmodifiable type is KEEP_OBS, accompanied by a TYPE_IMMUTABLE_KEEP_OBS warning.</p>
     * 
     * <strong>example:</strong>
     * <p>UPDATE_OBS</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The desired policy candidate references. This is an array of actual strings that completely retains the equivalent candidate references of the desired configuration, bound to the same object in the current version. The value can be null when it cannot be determined. It is not stringified or replaced with actual retained references.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("desiredCandidateRefs")
    public java.util.List<String> desiredCandidateRefs;

    /**
     * <p>The desired configuration source that can be determined, such as CMS, ARMS, or OBS. This is used to distinguish from the actual result where content equivalence prevents writing or type constraints retain OBS. The value is null when it is not determined.</p>
     * 
     * <strong>example:</strong>
     * <p>OBS</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("desiredSource")
    public String desiredSource;

    /**
     * <p>The fallback policy. The value is KEEP_LATEST when the fallback is used. The value is null when no fallback is used. Default values are not added to mask pending states.</p>
     * 
     * <strong>example:</strong>
     * <p>KEEP_LATEST</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("fallbackPolicy")
    public String fallbackPolicy;

    /**
     * <p>Specifies whether the fallback for a missing preferred source is used. This is a Boolean value. The value is true only when the complete input confirms that the preferred source is missing. If the preferred source exists but is contradictory, fails to parse, or is unwritable, it is not treated as a missing fallback.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("fallbackUsed")
    public Boolean fallbackUsed;

    /**
     * <p>The opaque target identity key in the current result, which is associated with the object from the original List or Get operation. It is not a bare identifier, physical row ID, or authorization credential.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-example-contact-key</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>The object type, such as CONTACT, CONTACT_GROUP, ALERT_ROBOT, or WEBHOOK. Schedules are not included. The same identifier with different types or custom types are treated as independent identities.</p>
     * 
     * <strong>example:</strong>
     * <p>CONTACT</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>The observation time in ISO 8601 format, including the time zone. This is the last complete evaluation time for this identity. Switching policies does not update this time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>The preferred policy source, which corresponds to CMS, ARMS, or OBS. The value is null when KEEP_LATEST has no single preference or cannot be determined. The CMS source enumeration is not changed to CMS1.0.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("preferredSource")
    public String preferredSource;

    /**
     * <p>The configuration quality warning. This is the security warning code, such as CONFIG_QUALITY or TYPE_IMMUTABLE_KEEP_OBS. The value is null when there is no warning. A determinable retention policy does not imply that quality issues are resolved.</p>
     * 
     * <strong>example:</strong>
     * <p>The OBS candidate lacks a name, which may affect O&amp;M identification after retention</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("qualityWarning")
    public String qualityWarning;

    /**
     * <p>The preview reason. This is the security decision code saved by the backend, such as PREFERRED_SOURCE_PRESENT, PREFERRED_SOURCE_ABSENT, CONTENT_EQUAL, DIRECT_ROBOT_PREFERRED, SAME_SOURCE_DIFFERENCE, SAME_SOURCE_TIME_AMBIGUOUS, or RESULT_REDETECTION_REQUIRED. The replication policy algorithm is not executed on the page.</p>
     * 
     * <strong>example:</strong>
     * <p>The Webhook URLs of the CMS and OBS candidates are inconsistent. CMS is retained according to the policy</p>
     */
    @NameInMap("reason")
    public String reason;

    /**
     * <p>The expected retained candidate references. This is an array of actual strings that retains all equivalent origins. The references must belong to the same object candidate set in the current result. The value can be null when it cannot be determined. An empty array does not indicate successful deletion and is not converted to a JSON string.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("retainedCandidateRefs")
    public java.util.List<String> retainedCandidateRefs;

    /**
     * <p>The expected actual retained configuration source, such as CMS, ARMS, or OBS. KEEP_OBS points to the OBS that is actually kept without being written. This indicates the configuration source rather than the physical authoritative table. The value is null when it cannot be determined.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("retainedSource")
    public String retainedSource;

    /**
     * <p>The preview state. Valid values: AVAILABLE: The decision can be accurately expressed. UNAVAILABLE: The basis is missing or the candidate is pending, and the first one is not arbitrarily selected. NOT_ENABLED: The capability is not enabled. AVAILABLE does not imply that the entire account is migrated or that VERIFY has passed.</p>
     * 
     * <strong>example:</strong>
     * <p>AVAILABLE</p>
     */
    @NameInMap("state")
    public String state;

    public static AlertTargetConflictPolicyPreview build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictPolicyPreview self = new AlertTargetConflictPolicyPreview();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictPolicyPreview setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public AlertTargetConflictPolicyPreview setDesiredCandidateRefs(java.util.List<String> desiredCandidateRefs) {
        this.desiredCandidateRefs = desiredCandidateRefs;
        return this;
    }
    public java.util.List<String> getDesiredCandidateRefs() {
        return this.desiredCandidateRefs;
    }

    public AlertTargetConflictPolicyPreview setDesiredSource(String desiredSource) {
        this.desiredSource = desiredSource;
        return this;
    }
    public String getDesiredSource() {
        return this.desiredSource;
    }

    public AlertTargetConflictPolicyPreview setFallbackPolicy(String fallbackPolicy) {
        this.fallbackPolicy = fallbackPolicy;
        return this;
    }
    public String getFallbackPolicy() {
        return this.fallbackPolicy;
    }

    public AlertTargetConflictPolicyPreview setFallbackUsed(Boolean fallbackUsed) {
        this.fallbackUsed = fallbackUsed;
        return this;
    }
    public Boolean getFallbackUsed() {
        return this.fallbackUsed;
    }

    public AlertTargetConflictPolicyPreview setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public AlertTargetConflictPolicyPreview setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public AlertTargetConflictPolicyPreview setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictPolicyPreview setPreferredSource(String preferredSource) {
        this.preferredSource = preferredSource;
        return this;
    }
    public String getPreferredSource() {
        return this.preferredSource;
    }

    public AlertTargetConflictPolicyPreview setQualityWarning(String qualityWarning) {
        this.qualityWarning = qualityWarning;
        return this;
    }
    public String getQualityWarning() {
        return this.qualityWarning;
    }

    public AlertTargetConflictPolicyPreview setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public AlertTargetConflictPolicyPreview setRetainedCandidateRefs(java.util.List<String> retainedCandidateRefs) {
        this.retainedCandidateRefs = retainedCandidateRefs;
        return this;
    }
    public java.util.List<String> getRetainedCandidateRefs() {
        return this.retainedCandidateRefs;
    }

    public AlertTargetConflictPolicyPreview setRetainedSource(String retainedSource) {
        this.retainedSource = retainedSource;
        return this;
    }
    public String getRetainedSource() {
        return this.retainedSource;
    }

    public AlertTargetConflictPolicyPreview setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}
