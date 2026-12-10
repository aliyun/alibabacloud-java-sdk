// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bssopenapi20171214.models;

import com.aliyun.tea.*;

public class AddAccountRelationRequest extends TeaModel {
    /**
     * <p>The display name. It is displayed on the page to help identify the scenarios of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>Project xxx</p>
     */
    @NameInMap("ChildNick")
    public String childNick;

    /**
     * <p>The Alibaba Cloud account UID of the linked account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1512996702208737</p>
     */
    @NameInMap("ChildUserId")
    public Long childUserId;

    /**
     * <p>The Alibaba Cloud UID of the main account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1738376485192612</p>
     */
    @NameInMap("ParentUserId")
    public Long parentUserId;

    /**
     * <p>The permissions granted to the linked account. Valid values:</p>
     * <ul>
     * <li>SYNCHRONIZE_FINANCE_IDENTITY: Allows the synchronization of the credit-based payment identity to the associated account.</li>
     * <li>SYNCHRONIZE_FINANCE_DISCOUNT_POLICY_TO_TARGET: Allows the synchronization of discounts to the associated account.</li>
     * <li>FORBID_WITHDRAW_CASH: Prohibits the associated account from withdrawing cash from the account balance.</li>
     * <li>FORBID_MANAGE_INVOICE: Prohibits the associated account from managing invoices.</li>
     * <li>CHECK_FINANCE_INFO: Allows viewing the account linking information.</li>
     * <li>MANAGE_TARGET_INVOICE: Allows managing invoices of the associated account.</li>
     * <li>CHECK_TARGET_CONSUMPTION: Allows viewing the consumption information of the associated account.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;SYNCHRONIZE_FINANCE_IDENTITY&quot;]</p>
     */
    @NameInMap("PermissionCodes")
    public java.util.List<String> permissionCodes;

    /**
     * <p>The relationship type. Valid values: enterprise_group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>enterprise_group</p>
     */
    @NameInMap("RelationType")
    public String relationType;

    /**
     * <p>The unique identifier of the request. It is used to mark a request and facilitate troubleshooting.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>32324242444</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The role granted to the linked account. Currently, only the finance trusteeship role (trusteeship) is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;trusteeship&quot;]</p>
     */
    @NameInMap("RoleCodes")
    public java.util.List<String> roleCodes;

    public static AddAccountRelationRequest build(java.util.Map<String, ?> map) throws Exception {
        AddAccountRelationRequest self = new AddAccountRelationRequest();
        return TeaModel.build(map, self);
    }

    public AddAccountRelationRequest setChildNick(String childNick) {
        this.childNick = childNick;
        return this;
    }
    public String getChildNick() {
        return this.childNick;
    }

    public AddAccountRelationRequest setChildUserId(Long childUserId) {
        this.childUserId = childUserId;
        return this;
    }
    public Long getChildUserId() {
        return this.childUserId;
    }

    public AddAccountRelationRequest setParentUserId(Long parentUserId) {
        this.parentUserId = parentUserId;
        return this;
    }
    public Long getParentUserId() {
        return this.parentUserId;
    }

    public AddAccountRelationRequest setPermissionCodes(java.util.List<String> permissionCodes) {
        this.permissionCodes = permissionCodes;
        return this;
    }
    public java.util.List<String> getPermissionCodes() {
        return this.permissionCodes;
    }

    public AddAccountRelationRequest setRelationType(String relationType) {
        this.relationType = relationType;
        return this;
    }
    public String getRelationType() {
        return this.relationType;
    }

    public AddAccountRelationRequest setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public AddAccountRelationRequest setRoleCodes(java.util.List<String> roleCodes) {
        this.roleCodes = roleCodes;
        return this;
    }
    public java.util.List<String> getRoleCodes() {
        return this.roleCodes;
    }

}
