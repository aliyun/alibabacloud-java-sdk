// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.modelstudio20260210.models;

import com.aliyun.tea.*;

public class SetPayAsYouGoQuotaRuleRequest extends TeaModel {
    /**
     * <p>The budget object type. Valid values:</p>
     * <ul>
     * <li><p>uid</p>
     * </li>
     * <li><p>workSpaceId</p>
     * </li>
     * <li><p>apiKeyId</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workSpaceId</p>
     */
    @NameInMap("accSubObjType")
    public String accSubObjType;

    /**
     * <p>The list of budget objects.</p>
     * <ul>
     * <li><p>If accSubObjType is set to uid, specify the UID of the Alibaba Cloud account that initiates the request.</p>
     * </li>
     * <li><p>If accSubObjType is set to workSpaceId, specify the workspace ID.</p>
     * </li>
     * <li><p>If accSubObjType is set to apiKeyId, specify the API key ID.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ws-123abc&quot;]</p>
     */
    @NameInMap("accSubObjValues")
    public java.util.List<String> accSubObjValues;

    /**
     * <p>The status of the alert rule. Valid values:</p>
     * <ul>
     * <li><p>active: Valid.</p>
     * </li>
     * <li><p>disabled: Disabled.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("alertStatus")
    public String alertStatus;

    /**
     * <p>The budget alert threshold. Specify a percentage value. For example, to set the alert threshold to 80%, enter 80.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("alertThresholdAmount")
    public Double alertThresholdAmount;

    /**
     * <p>Specifies whether to immediately stop services when the budget is reached. Valid values:</p>
     * <ul>
     * <li><p>active: Enabled.</p>
     * </li>
     * <li><p>disabled: Disabled.</p>
     * <blockquote>
     * <p>Notice: If AlertStatus is set to disabled, the server forcibly sets this parameter to disabled. If alerting is disabled, the start and stop feature is also disabled.</p>
     * </blockquote>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The upper limit threshold of the budget. Unit: CNY or USD, depending on the currency of the customer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("thresholdAmount")
    public Double thresholdAmount;

    public static SetPayAsYouGoQuotaRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        SetPayAsYouGoQuotaRuleRequest self = new SetPayAsYouGoQuotaRuleRequest();
        return TeaModel.build(map, self);
    }

    public SetPayAsYouGoQuotaRuleRequest setAccSubObjType(String accSubObjType) {
        this.accSubObjType = accSubObjType;
        return this;
    }
    public String getAccSubObjType() {
        return this.accSubObjType;
    }

    public SetPayAsYouGoQuotaRuleRequest setAccSubObjValues(java.util.List<String> accSubObjValues) {
        this.accSubObjValues = accSubObjValues;
        return this;
    }
    public java.util.List<String> getAccSubObjValues() {
        return this.accSubObjValues;
    }

    public SetPayAsYouGoQuotaRuleRequest setAlertStatus(String alertStatus) {
        this.alertStatus = alertStatus;
        return this;
    }
    public String getAlertStatus() {
        return this.alertStatus;
    }

    public SetPayAsYouGoQuotaRuleRequest setAlertThresholdAmount(Double alertThresholdAmount) {
        this.alertThresholdAmount = alertThresholdAmount;
        return this;
    }
    public Double getAlertThresholdAmount() {
        return this.alertThresholdAmount;
    }

    public SetPayAsYouGoQuotaRuleRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public SetPayAsYouGoQuotaRuleRequest setThresholdAmount(Double thresholdAmount) {
        this.thresholdAmount = thresholdAmount;
        return this;
    }
    public Double getThresholdAmount() {
        return this.thresholdAmount;
    }

}
