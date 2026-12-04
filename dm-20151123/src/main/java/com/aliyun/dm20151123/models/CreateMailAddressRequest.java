// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class CreateMailAddressRequest extends TeaModel {
    /**
     * <p>The sender address.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>account@domain</p>
     */
    @NameInMap("AccountName")
    public String accountName;

    /**
     * <p>The type of the address to create. Valid values:
     * EXTERNAL: The domain name to which the address belongs is not created in the system.
     * INTERNAL: The domain name to which the address belongs is already created in the system.</p>
     * 
     * <strong>example:</strong>
     * <p>EXTERNAL</p>
     */
    @NameInMap("AddressType")
    public String addressType;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The reply address.</p>
     * 
     * <strong>example:</strong>
     * <p>test1***@example.net</p>
     */
    @NameInMap("ReplyAddress")
    public String replyAddress;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The sending type. Valid values:</p>
     * <ul>
     * <li><p>batch: Batch emails.</p>
     * </li>
     * <li><p>trigger: Triggered emails.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>batch</p>
     */
    @NameInMap("Sendtype")
    public String sendtype;

    public static CreateMailAddressRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMailAddressRequest self = new CreateMailAddressRequest();
        return TeaModel.build(map, self);
    }

    public CreateMailAddressRequest setAccountName(String accountName) {
        this.accountName = accountName;
        return this;
    }
    public String getAccountName() {
        return this.accountName;
    }

    public CreateMailAddressRequest setAddressType(String addressType) {
        this.addressType = addressType;
        return this;
    }
    public String getAddressType() {
        return this.addressType;
    }

    public CreateMailAddressRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateMailAddressRequest setReplyAddress(String replyAddress) {
        this.replyAddress = replyAddress;
        return this;
    }
    public String getReplyAddress() {
        return this.replyAddress;
    }

    public CreateMailAddressRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateMailAddressRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateMailAddressRequest setSendtype(String sendtype) {
        this.sendtype = sendtype;
        return this;
    }
    public String getSendtype() {
        return this.sendtype;
    }

}
