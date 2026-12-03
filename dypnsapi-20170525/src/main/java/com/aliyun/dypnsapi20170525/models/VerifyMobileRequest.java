// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class VerifyMobileRequest extends TeaModel {
    /**
     * <p>The value of the AccessCode parameter obtained by the client SDK, which is the token for local mobile phone number verification.
     * Token validity period and usage limits:</p>
     * <ul>
     * <li>China Telecom: 10 minutes. The token can be used only once.</li>
     * <li>China Unicom: 30 minutes. The token can be used only once.</li>
     * <li>China Mobile: 2 minutes. The token can be used only once.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Dfafdafad542****</p>
     */
    @NameInMap("AccessCode")
    public String accessCode;

    /**
     * <p>The external serial number.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("OutId")
    public String outId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The mobile phone number to be verified.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>13800****00</p>
     */
    @NameInMap("PhoneNumber")
    public String phoneNumber;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static VerifyMobileRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifyMobileRequest self = new VerifyMobileRequest();
        return TeaModel.build(map, self);
    }

    public VerifyMobileRequest setAccessCode(String accessCode) {
        this.accessCode = accessCode;
        return this;
    }
    public String getAccessCode() {
        return this.accessCode;
    }

    public VerifyMobileRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public VerifyMobileRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public VerifyMobileRequest setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public VerifyMobileRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public VerifyMobileRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
