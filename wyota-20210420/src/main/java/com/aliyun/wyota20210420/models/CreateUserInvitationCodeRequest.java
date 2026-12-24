// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class CreateUserInvitationCodeRequest extends TeaModel {
    /**
     * <p>Required when UserType is set to AD. Specifies the enterprise AD domain name to which the account belongs. Do not specify this parameter for SIMPLE users.</p>
     * 
     * <strong>example:</strong>
     * <p>corp.example.com</p>
     */
    @NameInMap("AdDomain")
    public String adDomain;

    /**
     * <p>The logon identifier (EndUserId) of a single user, used for single-user creation compatibility. You must specify either this parameter or EndUserIds, but not both. If neither is specified, PARAMETER_MISSING is returned. If both are specified, PARAM_ERROR is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("EndUserId")
    public String endUserId;

    /**
     * <p>The array of user logon identifiers (EndUserIds). You must specify either this parameter or EndUserId. You can specify 1 to 100 unique, non-empty strings at a time, and one code is generated for each user. If any user does not exist, USER_NOT_FOUND is returned. If the array is empty, or contains duplicate items, empty items, or non-string items, PARAM_ERROR is returned.</p>
     */
    @NameInMap("EndUserIds")
    public java.util.List<String> endUserIds;

    /**
     * <p>The ID of the terminal group. The group must belong to the current account and must not be deleted. After the corresponding terminal uses the management code to complete management, it is added to this group. If the group does not exist, is deleted, or does not belong to the current account, TERMINAL_GROUP_NOT_FOUND is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tg-example</p>
     */
    @NameInMap("TerminalGroupId")
    public String terminalGroupId;

    /**
     * <p>The user type. Valid values: SIMPLE (convenience account, default) and AD (enterprise AD domain account).</p>
     * 
     * <strong>example:</strong>
     * <p>AD</p>
     */
    @NameInMap("UserType")
    public String userType;

    /**
     * <p>The validity period of the management code, in minutes. A value of -1 indicates that the code is permanently valid. For values between 60 and 1440, only integer multiples of 60 (1 to 24 hours) are allowed. For values greater than 1440, only integer multiples of 1440 are allowed, up to a maximum of 12960 (2 to 9 days). Other values return PARAM_ERROR. The server calculates the validity period based on this duration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1440</p>
     */
    @NameInMap("ValidityMinutes")
    public Integer validityMinutes;

    public static CreateUserInvitationCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUserInvitationCodeRequest self = new CreateUserInvitationCodeRequest();
        return TeaModel.build(map, self);
    }

    public CreateUserInvitationCodeRequest setAdDomain(String adDomain) {
        this.adDomain = adDomain;
        return this;
    }
    public String getAdDomain() {
        return this.adDomain;
    }

    public CreateUserInvitationCodeRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public CreateUserInvitationCodeRequest setEndUserIds(java.util.List<String> endUserIds) {
        this.endUserIds = endUserIds;
        return this;
    }
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    public CreateUserInvitationCodeRequest setTerminalGroupId(String terminalGroupId) {
        this.terminalGroupId = terminalGroupId;
        return this;
    }
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    public CreateUserInvitationCodeRequest setUserType(String userType) {
        this.userType = userType;
        return this;
    }
    public String getUserType() {
        return this.userType;
    }

    public CreateUserInvitationCodeRequest setValidityMinutes(Integer validityMinutes) {
        this.validityMinutes = validityMinutes;
        return this;
    }
    public Integer getValidityMinutes() {
        return this.validityMinutes;
    }

}
