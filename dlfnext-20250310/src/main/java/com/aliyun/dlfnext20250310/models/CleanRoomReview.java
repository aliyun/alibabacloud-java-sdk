// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomReview extends TeaModel {
    /**
     * <p>The approval comments or rejection reasons provided by the reviewer, up to 1,024 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>SQL aggregation granularity and row limit validation passed</p>
     */
    @NameInMap("comment")
    public String comment;

    /**
     * <p>The time when the approval record was submitted. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The approval decision made by the participant. Valid values: APPROVE (approved) and REJECT (rejected).</p>
     * 
     * <strong>example:</strong>
     * <p>APPROVE</p>
     */
    @NameInMap("decision")
    public String decision;

    /**
     * <p>The alias of the participant who submitted the approval record.</p>
     * 
     * <strong>example:</strong>
     * <p>partner_b</p>
     */
    @NameInMap("reviewerAlias")
    public String reviewerAlias;

    /**
     * <p>The revision number of the analysis corresponding to this approval record.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Integer revision;

    public static CleanRoomReview build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomReview self = new CleanRoomReview();
        return TeaModel.build(map, self);
    }

    public CleanRoomReview setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public CleanRoomReview setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CleanRoomReview setDecision(String decision) {
        this.decision = decision;
        return this;
    }
    public String getDecision() {
        return this.decision;
    }

    public CleanRoomReview setReviewerAlias(String reviewerAlias) {
        this.reviewerAlias = reviewerAlias;
        return this;
    }
    public String getReviewerAlias() {
        return this.reviewerAlias;
    }

    public CleanRoomReview setRevision(Integer revision) {
        this.revision = revision;
        return this;
    }
    public Integer getRevision() {
        return this.revision;
    }

}
