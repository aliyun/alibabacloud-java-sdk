// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictSummary extends TeaModel {
    /**
     * <p>The complete candidate array saved during detection. Business identifiers and names from new detections are returned as-is without masking. Multiple items from the same source are allowed, and source-to-single-value mapping overrides are not used.</p>
     */
    @NameInMap("candidates")
    public java.util.List<AlertTargetConflictCandidate> candidates;

    /**
     * <p>The non-mutually exclusive tags, including inter-source, source-to-target, and same-source candidate differences.</p>
     */
    @NameInMap("conflictKinds")
    public java.util.List<String> conflictKinds;

    /**
     * <p>The CMS, ARMS, and OBS source tags involved in the conflict.</p>
     */
    @NameInMap("conflictSources")
    public java.util.List<String> conflictSources;

    /**
     * <p>The difference field names or paths saved during detection. The original text of dynamic keys from new detections is retained without masking.</p>
     */
    @NameInMap("differenceFields")
    public java.util.List<String> differenceFields;

    /**
     * <p>The stable and opaque target identity key, which is not a raw identifier, content hash, or authorization credential.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-example-contact-key</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>The object type, such as CONTACT, CONTACT_GROUP, ALERT_ROBOT, or WEBHOOK. Schedules are not included.</p>
     * 
     * <strong>example:</strong>
     * <p>CONTACT</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>The observation time in ISO 8601 format with time zone, indicating the last complete evaluation time for this identity.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>The prediction saved along with the detection. When disabled, the state is NOT_ENABLED.</p>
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
