// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class RechargeGatewayQuotaRuleSubjectPackageRequest extends TeaModel {
    /**
     * <p>The number of credits added to the supplemental package. Use a string representing a positive decimal integer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("amount")
    public String amount;

    /**
     * <p>The idempotency token that is unique within the tenant. The token is case-sensitive, cannot be empty or contain only whitespace, and can be up to 128 UTF-8 bytes in length. Use a new token for different recharges. Retain the original token and parameters for timeout retries.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>recharge-uuid-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    /**
     * <p>The optional validation value for the recharge target. You can obtain this value by querying the usage details under the quota rule. If this value is provided, the system verifies whether the binding relationship and the associated quota period have changed. If they have changed, the recharge is rejected. If this value is not provided, the system performs the recharge based on the valid binding relationship and the current quota period at the time the request is first accepted. This parameter does not support empty strings or null values.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-window-context</p>
     */
    @NameInMap("rechargeContext")
    public String rechargeContext;

    /**
     * <p>The remark for this recharge. The remark can be up to 100 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Temporarily increase test quota</p>
     */
    @NameInMap("remark")
    public String remark;

    public static RechargeGatewayQuotaRuleSubjectPackageRequest build(java.util.Map<String, ?> map) throws Exception {
        RechargeGatewayQuotaRuleSubjectPackageRequest self = new RechargeGatewayQuotaRuleSubjectPackageRequest();
        return TeaModel.build(map, self);
    }

    public RechargeGatewayQuotaRuleSubjectPackageRequest setAmount(String amount) {
        this.amount = amount;
        return this;
    }
    public String getAmount() {
        return this.amount;
    }

    public RechargeGatewayQuotaRuleSubjectPackageRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public RechargeGatewayQuotaRuleSubjectPackageRequest setRechargeContext(String rechargeContext) {
        this.rechargeContext = rechargeContext;
        return this;
    }
    public String getRechargeContext() {
        return this.rechargeContext;
    }

    public RechargeGatewayQuotaRuleSubjectPackageRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

}
