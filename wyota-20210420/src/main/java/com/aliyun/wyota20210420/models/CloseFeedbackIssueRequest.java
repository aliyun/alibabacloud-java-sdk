// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CloseFeedbackIssueRequest extends TeaModel {
    /**
     * <p>The reason for closing the feedback issue.</p>
     * 
     * <strong>example:</strong>
     * <p>Issue resolved</p>
     */
    @NameInMap("CloseReason")
    public String closeReason;

    /**
     * <p>The ID of the feedback issue to close.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("IssueId")
    public Long issueId;

    public static CloseFeedbackIssueRequest build(java.util.Map<String, ?> map) throws Exception {
        CloseFeedbackIssueRequest self = new CloseFeedbackIssueRequest();
        return TeaModel.build(map, self);
    }

    public CloseFeedbackIssueRequest setCloseReason(String closeReason) {
        this.closeReason = closeReason;
        return this;
    }
    public String getCloseReason() {
        return this.closeReason;
    }

    public CloseFeedbackIssueRequest setIssueId(Long issueId) {
        this.issueId = issueId;
        return this;
    }
    public Long getIssueId() {
        return this.issueId;
    }

}
