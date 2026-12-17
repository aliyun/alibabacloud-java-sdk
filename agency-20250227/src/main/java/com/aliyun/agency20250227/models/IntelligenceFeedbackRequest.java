// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class IntelligenceFeedbackRequest extends TeaModel {
    /**
     * <p>The feedback information. This parameter is required when TargetStatus is set to 3 or 4.</p>
     * 
     * <strong>example:</strong>
     * <p>Contacted the customer. The customer has placed an order</p>
     */
    @NameInMap("FeedbackInfo")
    public String feedbackInfo;

    /**
     * <p>The structured feedback in JSON format.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;wechatcontact&quot;:&quot;No&quot;,&quot;employee_count&quot;:&quot;1&quot;,&quot;OVMaaS&quot;:&quot;1&quot;,&quot;rd_staff_count&quot;:&quot;1&quot;,&quot;OVCloud&quot;:&quot;1&quot;}</p>
     */
    @NameInMap("FeedbackJson")
    public String feedbackJson;

    /**
     * <p>The ID of the intelligence group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12331</p>
     */
    @NameInMap("GroupId")
    public Long groupId;

    /**
     * <p>The ID of the associated opportunity.</p>
     * 
     * <strong>example:</strong>
     * <p>202610121123</p>
     */
    @NameInMap("OpportunityId")
    public String opportunityId;

    /**
     * <p>The name of the associated opportunity.</p>
     * 
     * <strong>example:</strong>
     * <p>Cloud migration opportunity</p>
     */
    @NameInMap("OpportunityName")
    public String opportunityName;

    /**
     * <p>The target status. Valid values: 2: following up, 3: no intention, 4: intention.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TargetStatus")
    public Integer targetStatus;

    public static IntelligenceFeedbackRequest build(java.util.Map<String, ?> map) throws Exception {
        IntelligenceFeedbackRequest self = new IntelligenceFeedbackRequest();
        return TeaModel.build(map, self);
    }

    public IntelligenceFeedbackRequest setFeedbackInfo(String feedbackInfo) {
        this.feedbackInfo = feedbackInfo;
        return this;
    }
    public String getFeedbackInfo() {
        return this.feedbackInfo;
    }

    public IntelligenceFeedbackRequest setFeedbackJson(String feedbackJson) {
        this.feedbackJson = feedbackJson;
        return this;
    }
    public String getFeedbackJson() {
        return this.feedbackJson;
    }

    public IntelligenceFeedbackRequest setGroupId(Long groupId) {
        this.groupId = groupId;
        return this;
    }
    public Long getGroupId() {
        return this.groupId;
    }

    public IntelligenceFeedbackRequest setOpportunityId(String opportunityId) {
        this.opportunityId = opportunityId;
        return this;
    }
    public String getOpportunityId() {
        return this.opportunityId;
    }

    public IntelligenceFeedbackRequest setOpportunityName(String opportunityName) {
        this.opportunityName = opportunityName;
        return this;
    }
    public String getOpportunityName() {
        return this.opportunityName;
    }

    public IntelligenceFeedbackRequest setTargetStatus(Integer targetStatus) {
        this.targetStatus = targetStatus;
        return this;
    }
    public Integer getTargetStatus() {
        return this.targetStatus;
    }

}
