// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictQualityIssue extends TeaModel {
    /**
     * <p>The security candidate reference where the configuration quality issue occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-obs-1</p>
     */
    @NameInMap("candidateRef")
    public String candidateRef;

    /**
     * <p>The secure opaque reference to the associated field, which can be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>name</p>
     */
    @NameInMap("fieldRef")
    public String fieldRef;

    /**
     * <p>The business identifier saved and returned as-is by the new detection without masking.</p>
     * 
     * <strong>example:</strong>
     * <p>obs-contact-2002</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>The security configuration quality rule code, which does not include the original configuration or parsing exceptions.</p>
     * 
     * <strong>example:</strong>
     * <p>MISSING_NAME</p>
     */
    @NameInMap("issueCode")
    public String issueCode;

    /**
     * <p>The opaque quality prompt key bound to the current version.</p>
     * 
     * <strong>example:</strong>
     * <p>qi-0001</p>
     */
    @NameInMap("issueKey")
    public String issueKey;

    /**
     * <p>The general security description, which does not include URLs, dynamic sensitive keys, credentials, or original configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>The candidate is missing a name, which may affect O&amp;M identification if retained</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The object name saved and returned as-is by the new detection without masking and displayed in plain text.</p>
     * 
     * <strong>example:</strong>
     * <p>oncall-backup</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The opaque key associated with the target identity, which does not prove that this object simultaneously has content conflicts.</p>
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
     * <p>The complete observation time when this prompt is generated, in ISO 8601 format including the time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>The security origin type that distinguishes independent objects from contact derivatives.</p>
     * 
     * <strong>example:</strong>
     * <p>OBS_CONTACT</p>
     */
    @NameInMap("originKind")
    public String originKind;

    /**
     * <p>The CMS or ARMS source read in the current round or its derivatives, which does not drive OBS-only quality scans.</p>
     * 
     * <strong>example:</strong>
     * <p>OBS</p>
     */
    @NameInMap("source")
    public String source;

    public static AlertTargetConflictQualityIssue build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictQualityIssue self = new AlertTargetConflictQualityIssue();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictQualityIssue setCandidateRef(String candidateRef) {
        this.candidateRef = candidateRef;
        return this;
    }
    public String getCandidateRef() {
        return this.candidateRef;
    }

    public AlertTargetConflictQualityIssue setFieldRef(String fieldRef) {
        this.fieldRef = fieldRef;
        return this;
    }
    public String getFieldRef() {
        return this.fieldRef;
    }

    public AlertTargetConflictQualityIssue setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public AlertTargetConflictQualityIssue setIssueCode(String issueCode) {
        this.issueCode = issueCode;
        return this;
    }
    public String getIssueCode() {
        return this.issueCode;
    }

    public AlertTargetConflictQualityIssue setIssueKey(String issueKey) {
        this.issueKey = issueKey;
        return this;
    }
    public String getIssueKey() {
        return this.issueKey;
    }

    public AlertTargetConflictQualityIssue setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AlertTargetConflictQualityIssue setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AlertTargetConflictQualityIssue setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public AlertTargetConflictQualityIssue setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public AlertTargetConflictQualityIssue setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictQualityIssue setOriginKind(String originKind) {
        this.originKind = originKind;
        return this;
    }
    public String getOriginKind() {
        return this.originKind;
    }

    public AlertTargetConflictQualityIssue setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
