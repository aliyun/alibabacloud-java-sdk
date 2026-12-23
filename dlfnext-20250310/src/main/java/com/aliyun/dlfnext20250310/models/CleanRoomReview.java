// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomReview extends TeaModel {
    /**
     * <p>审批方填写的审批意见或拒绝原因，最长 1024 个字符。</p>
     * 
     * <strong>example:</strong>
     * <p>SQL 聚合粒度与行数上限校验通过</p>
     */
    @NameInMap("comment")
    public String comment;

    /**
     * <p>提交该审批记录的时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>参与方给出的审批决定，取值：APPROVE（同意）、REJECT（拒绝）。</p>
     * 
     * <strong>example:</strong>
     * <p>APPROVE</p>
     */
    @NameInMap("decision")
    public String decision;

    /**
     * <p>提交该审批记录的参与方别名。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_b</p>
     */
    @NameInMap("reviewerAlias")
    public String reviewerAlias;

    /**
     * <p>该审批记录对应的分析修订版本号。</p>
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
