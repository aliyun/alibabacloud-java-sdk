// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsSubmitFeedbackRequest extends TeaModel {
    /**
     * <p>The feedback information. This parameter is required when NoIntentionReason is set to other.</p>
     * 
     * <strong>example:</strong>
     * <p>Interested. The customer has placed an order</p>
     */
    @NameInMap("FeedbackInfo")
    public String feedbackInfo;

    /**
     * <p>The structured feedback JSON.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;wechatcontact&quot;:&quot;No&quot;,&quot;employee_count&quot;:&quot;1&quot;,&quot;OVMaaS&quot;:&quot;1&quot;,&quot;rd_staff_count&quot;:&quot;1&quot;,&quot;OVCloud&quot;:&quot;1&quot;}</p>
     */
    @NameInMap("FeedbackJson")
    public String feedbackJson;

    /**
     * <p>The lead ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12321</p>
     */
    @NameInMap("LeadsId")
    public Long leadsId;

    /**
     * <p>The target lead status. Valid values: 2: Following up. 3: No interest. 4: Interested.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("LeadsStatus")
    public Integer leadsStatus;

    /**
     * <p>The reason for no interest. This parameter is required when LeadsStatus is set to 3. Valid values:</p>
     * <ul>
     * <li>refuse: The customer explicitly refuses contact.</li>
     * <li>competitor: The customer already uses a competitor.</li>
     * <li>closed: The customer&quot;s business is closed.</li>
     * <li>unreachable: The customer cannot be reached.</li>
     * <li>other: Other reasons.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>efuse</p>
     */
    @NameInMap("NoIntentionReason")
    public String noIntentionReason;

    public static LeadsSubmitFeedbackRequest build(java.util.Map<String, ?> map) throws Exception {
        LeadsSubmitFeedbackRequest self = new LeadsSubmitFeedbackRequest();
        return TeaModel.build(map, self);
    }

    public LeadsSubmitFeedbackRequest setFeedbackInfo(String feedbackInfo) {
        this.feedbackInfo = feedbackInfo;
        return this;
    }
    public String getFeedbackInfo() {
        return this.feedbackInfo;
    }

    public LeadsSubmitFeedbackRequest setFeedbackJson(String feedbackJson) {
        this.feedbackJson = feedbackJson;
        return this;
    }
    public String getFeedbackJson() {
        return this.feedbackJson;
    }

    public LeadsSubmitFeedbackRequest setLeadsId(Long leadsId) {
        this.leadsId = leadsId;
        return this;
    }
    public Long getLeadsId() {
        return this.leadsId;
    }

    public LeadsSubmitFeedbackRequest setLeadsStatus(Integer leadsStatus) {
        this.leadsStatus = leadsStatus;
        return this;
    }
    public Integer getLeadsStatus() {
        return this.leadsStatus;
    }

    public LeadsSubmitFeedbackRequest setNoIntentionReason(String noIntentionReason) {
        this.noIntentionReason = noIntentionReason;
        return this;
    }
    public String getNoIntentionReason() {
        return this.noIntentionReason;
    }

}
