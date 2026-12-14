// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictDetail extends TeaModel {
    /**
     * <p>The candidates saved during detection. Business identifiers and names from new detections are returned as-is without masking, preserving multi-values and origins from the same source.</p>
     */
    @NameInMap("candidates")
    public java.util.List<AlertTargetConflictCandidate> candidates;

    /**
     * <p>The non-mutually exclusive labels for differences between sources, between source and target, and among candidates from the same source.</p>
     */
    @NameInMap("conflictKinds")
    public java.util.List<String> conflictKinds;

    /**
     * <p>The source labels for CMS, ARMS, and OBS involved in the conflict.</p>
     */
    @NameInMap("conflictSources")
    public java.util.List<String> conflictSources;

    /**
     * <p>The difference field names or paths saved during detection. The original text of dynamic keys in new detections is preserved without masking.</p>
     */
    @NameInMap("differenceFields")
    public java.util.List<String> differenceFields;

    /**
     * <p>The field rows for this details page. Field values and paths in new detections are not masked, preserving original values and types. The page size and cursor are located at the top level of the response as MaxResults and NextToken. TotalCount is the total number of field rows for the selected comparison pair and view.</p>
     */
    @NameInMap("fieldRows")
    public java.util.List<AlertTargetConflictFieldRow> fieldRows;

    /**
     * <p>The stable and opaque target identity key in the current successful result.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-example-contact-key</p>
     */
    @NameInMap("objectKey")
    public String objectKey;

    /**
     * <p>The object type. Valid values: CONTACT, CONTACT_GROUP, ALERT_ROBOT, and WEBHOOK.</p>
     * 
     * <strong>example:</strong>
     * <p>CONTACT</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>The last complete observation time for this identity in ISO 8601 format with time zone. This is not the current configuration time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>The saved comparison pairs selected by Pair or left and right CandidateRef. References from other objects or versions cannot be selected.</p>
     */
    @NameInMap("pairs")
    public java.util.List<AlertTargetConflictPair> pairs;

    /**
     * <p>The prediction saved during the detection phase. It is not recalculated during details queries.</p>
     */
    @NameInMap("prediction")
    public AlertTargetConflictPrediction prediction;

    /**
     * <p>The field view. Valid values: DIFFERENCES for difference fields only, and COMPARED_FIELDS for all compared whitelist fields. Business values in these fields are not masked in new detections. The RAW view is not added or supported.</p>
     * 
     * <strong>example:</strong>
     * <p>DIFFERENCES</p>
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
