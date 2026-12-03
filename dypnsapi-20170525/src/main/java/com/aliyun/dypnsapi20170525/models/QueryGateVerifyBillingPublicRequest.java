// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class QueryGateVerifyBillingPublicRequest extends TeaModel {
    /**
     * <p>The authentication method. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: Local phone number verification.</p>
     * </li>
     * <li><p><strong>1</strong>: One-click logon.</p>
     * </li>
     * <li><p><strong>2</strong>: All.</p>
     * </li>
     * <li><p><strong>3</strong>: Liveness verification.</p>
     * </li>
     * <li><p><strong>4</strong>: SMS verification.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AuthenticationType")
    public Integer authenticationType;

    /**
     * <p>The billing month. The format is YYYYMM. Example: 202111.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>202111</p>
     */
    @NameInMap("Month")
    public String month;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    public static QueryGateVerifyBillingPublicRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryGateVerifyBillingPublicRequest self = new QueryGateVerifyBillingPublicRequest();
        return TeaModel.build(map, self);
    }

    public QueryGateVerifyBillingPublicRequest setAuthenticationType(Integer authenticationType) {
        this.authenticationType = authenticationType;
        return this;
    }
    public Integer getAuthenticationType() {
        return this.authenticationType;
    }

    public QueryGateVerifyBillingPublicRequest setMonth(String month) {
        this.month = month;
        return this;
    }
    public String getMonth() {
        return this.month;
    }

    public QueryGateVerifyBillingPublicRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public QueryGateVerifyBillingPublicRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

}
