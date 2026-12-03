// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class AddAddressRecoverSuspendShrinkRequest extends TeaModel {
    /**
     * <p>The audit record.</p>
     */
    @NameInMap("AuditRecord")
    public String auditRecordShrink;

    /**
     * <p>The customer space ID.</p>
     * 
     * <strong>example:</strong>
     * <p>Example value example value example value</p>
     */
    @NameInMap("CustSpaceId")
    public String custSpaceId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The request type.</p>
     * 
     * <strong>example:</strong>
     * <p>Example value</p>
     */
    @NameInMap("RequestType")
    public String requestType;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static AddAddressRecoverSuspendShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        AddAddressRecoverSuspendShrinkRequest self = new AddAddressRecoverSuspendShrinkRequest();
        return TeaModel.build(map, self);
    }

    public AddAddressRecoverSuspendShrinkRequest setAuditRecordShrink(String auditRecordShrink) {
        this.auditRecordShrink = auditRecordShrink;
        return this;
    }
    public String getAuditRecordShrink() {
        return this.auditRecordShrink;
    }

    public AddAddressRecoverSuspendShrinkRequest setCustSpaceId(String custSpaceId) {
        this.custSpaceId = custSpaceId;
        return this;
    }
    public String getCustSpaceId() {
        return this.custSpaceId;
    }

    public AddAddressRecoverSuspendShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddAddressRecoverSuspendShrinkRequest setRequestType(String requestType) {
        this.requestType = requestType;
        return this;
    }
    public String getRequestType() {
        return this.requestType;
    }

    public AddAddressRecoverSuspendShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddAddressRecoverSuspendShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
