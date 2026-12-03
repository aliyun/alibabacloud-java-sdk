// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class GetMobileRequest extends TeaModel {
    /**
     * <p>The logon token obtained by the client SDK. The validity period and usage limits of the token are as follows:</p>
     * <ul>
     * <li>China Telecom: 10 minutes, can be used only once.</li>
     * <li>China Unicom: 30 minutes, can be used only once.</li>
     * <li>China Mobile: 2 minutes, can be used only once.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Dfafdafad5422****</p>
     */
    @NameInMap("AccessToken")
    public String accessToken;

    /**
     * <p>The external serial number.</p>
     * 
     * <strong>example:</strong>
     * <p>22345****</p>
     */
    @NameInMap("OutId")
    public String outId;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static GetMobileRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMobileRequest self = new GetMobileRequest();
        return TeaModel.build(map, self);
    }

    public GetMobileRequest setAccessToken(String accessToken) {
        this.accessToken = accessToken;
        return this;
    }
    public String getAccessToken() {
        return this.accessToken;
    }

    public GetMobileRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public GetMobileRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public GetMobileRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public GetMobileRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
