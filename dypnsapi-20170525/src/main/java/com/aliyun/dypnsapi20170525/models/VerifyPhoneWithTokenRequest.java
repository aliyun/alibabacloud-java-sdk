// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class VerifyPhoneWithTokenRequest extends TeaModel {
    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The phone number to be verified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1380000****</p>
     */
    @NameInMap("PhoneNumber")
    public String phoneNumber;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The phone number verification token obtained from JSSDK. The validity period and usage limits of the token are as follows:</p>
     * <ul>
     * <li>China Telecom: 10 minutes, can be used only once.</li>
     * <li>China Unicom: 30 minutes, can be used only once.</li>
     * <li>China Mobile: 2 minutes, can be used only once.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Dfafdafad542****</p>
     */
    @NameInMap("SpToken")
    public String spToken;

    public static VerifyPhoneWithTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifyPhoneWithTokenRequest self = new VerifyPhoneWithTokenRequest();
        return TeaModel.build(map, self);
    }

    public VerifyPhoneWithTokenRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public VerifyPhoneWithTokenRequest setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public VerifyPhoneWithTokenRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public VerifyPhoneWithTokenRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public VerifyPhoneWithTokenRequest setSpToken(String spToken) {
        this.spToken = spToken;
        return this;
    }
    public String getSpToken() {
        return this.spToken;
    }

}
