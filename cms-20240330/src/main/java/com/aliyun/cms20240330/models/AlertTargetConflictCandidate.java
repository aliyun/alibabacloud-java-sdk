// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictCandidate extends TeaModel {
    /**
     * <p>The opaque reference that binds the current result version and ObjectKey. It is not a long-term business ID or authorization credential.</p>
     * 
     * <strong>example:</strong>
     * <p>BBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBA</p>
     */
    @NameInMap("candidateRef")
    public String candidateRef;

    /**
     * <p>The replica modification time in ISO 8601 format, including the time zone. It is interpreted based on the actual database time zone and precision, is not the DTS catch-up time, and can be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T09:00:02Z</p>
     */
    @NameInMap("gmtModified")
    public String gmtModified;

    /**
     * <p>The original identifier variant of this candidate saved and returned as-is by the new detection. It is not masked and is not used to replace the opaque ObjectKey.</p>
     * 
     * <strong>example:</strong>
     * <p>cms-contact-1001</p>
     */
    @NameInMap("identifier")
    public String identifier;

    /**
     * <p>The candidate name saved and returned as-is by the new detection. It is not masked, is displayed as plain text, and does not execute any embedded HTML.</p>
     * 
     * <strong>example:</strong>
     * <p>On-call contact</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The observation time in ISO 8601 format, including the time zone. It indicates the time when this candidate was last fully observed during the current detection.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T09:00:02Z</p>
     */
    @NameInMap("observedAt")
    public String observedAt;

    /**
     * <p>The origin type, such as DIRECT_WEBHOOK or CONTACT_CALLBACK. It distinguishes independent objects from contact-derived artifacts.</p>
     * 
     * <strong>example:</strong>
     * <p>DIRECT_CONTACT</p>
     */
    @NameInMap("originKind")
    public String originKind;

    /**
     * <p>The origin summary. Equivalent candidates can retain multiple origins. The business identifiers and names of the origins from the new detection are saved and returned as-is without data masking, and physical row IDs are not returned.</p>
     */
    @NameInMap("origins")
    public java.util.List<AlertTargetConflictOrigin> origins;

    /**
     * <p>The source of the candidate, such as CMS, ARMS, or OBS. This is result metadata, not a customer input parameter for selecting the detection scope.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS</p>
     */
    @NameInMap("source")
    public String source;

    public static AlertTargetConflictCandidate build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictCandidate self = new AlertTargetConflictCandidate();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictCandidate setCandidateRef(String candidateRef) {
        this.candidateRef = candidateRef;
        return this;
    }
    public String getCandidateRef() {
        return this.candidateRef;
    }

    public AlertTargetConflictCandidate setGmtModified(String gmtModified) {
        this.gmtModified = gmtModified;
        return this;
    }
    public String getGmtModified() {
        return this.gmtModified;
    }

    public AlertTargetConflictCandidate setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public AlertTargetConflictCandidate setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AlertTargetConflictCandidate setObservedAt(String observedAt) {
        this.observedAt = observedAt;
        return this;
    }
    public String getObservedAt() {
        return this.observedAt;
    }

    public AlertTargetConflictCandidate setOriginKind(String originKind) {
        this.originKind = originKind;
        return this;
    }
    public String getOriginKind() {
        return this.originKind;
    }

    public AlertTargetConflictCandidate setOrigins(java.util.List<AlertTargetConflictOrigin> origins) {
        this.origins = origins;
        return this;
    }
    public java.util.List<AlertTargetConflictOrigin> getOrigins() {
        return this.origins;
    }

    public AlertTargetConflictCandidate setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
