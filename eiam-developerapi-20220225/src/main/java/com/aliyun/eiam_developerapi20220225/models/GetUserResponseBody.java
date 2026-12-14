// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class GetUserResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the account. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1652085686179</p>
     */
    @NameInMap("accountExpireTime")
    public Long accountExpireTime;

    /**
     * <p>The creation time of the account. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1652085686179</p>
     */
    @NameInMap("createTime")
    public Long createTime;

    /**
     * <p>The list of extended fields of the account.</p>
     */
    @NameInMap("customFields")
    public java.util.List<GetUserResponseBodyCustomFields> customFields;

    /**
     * <p>The description of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>Test account</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>display_name001</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The email address.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:example@example.com">example@example.com</a></p>
     */
    @NameInMap("email")
    public String email;

    /**
     * <p>Indicates whether the email address is verified. A value of true indicates that the email address has been verified by the user or set as verified by the administrator. A value of false indicates that the email address is not verified.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("emailVerified")
    public Boolean emailVerified;

    /**
     * <p>The list of groups to which the account belongs.</p>
     */
    @NameInMap("groups")
    public java.util.List<GetUserResponseBodyGroups> groups;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The expiration time of the account lock. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1652085686179</p>
     */
    @NameInMap("lockExpireTime")
    public Long lockExpireTime;

    /**
     * <p>The list of organizations to which the account belongs.</p>
     */
    @NameInMap("organizationalUnits")
    public java.util.List<GetUserResponseBodyOrganizationalUnits> organizationalUnits;

    /**
     * <p>Indicates whether the password is set.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("passwordSet")
    public Boolean passwordSet;

    /**
     * <p>The phone number of the account.</p>
     * 
     * <strong>example:</strong>
     * <p>156xxxxxxx</p>
     */
    @NameInMap("phoneNumber")
    public String phoneNumber;

    /**
     * <p>Indicates whether the phone number is verified. A value of true indicates that the phone number has been verified by the user or set as verified by the administrator. A value of false indicates that the phone number is not verified.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("phoneNumberVerified")
    public Boolean phoneNumberVerified;

    /**
     * <p>The phone region code. For example, the region code for the Chinese mainland is 86, without 00 or +.</p>
     * 
     * <strong>example:</strong>
     * <p>86</p>
     */
    @NameInMap("phoneRegion")
    public String phoneRegion;

    /**
     * <p>The ID of the primary organization to which the account belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>ou_wovwffm62xifdziem7an7xxxxx</p>
     */
    @NameInMap("primaryOrganizationalUnitId")
    public String primaryOrganizationalUnitId;

    /**
     * <p>The registration time of the account. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1652085686179</p>
     */
    @NameInMap("registerTime")
    public Long registerTime;

    /**
     * <p>The status of the account. Valid values:</p>
     * <ul>
     * <li>enabled: Enabled.</li>
     * <li>disabled: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The last update time of the account. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1652085686179</p>
     */
    @NameInMap("updateTime")
    public Long updateTime;

    /**
     * <p>The external ID of the account. It is used to map external data to the IDaaS account. The default value is the IDaaS account ID.</p>
     * <p>Note: The external ID is unique within the same source type and source ID.</p>
     * 
     * <strong>example:</strong>
     * <p>user_d6sbsuumeta4h66ec3il7yxxxx</p>
     */
    @NameInMap("userExternalId")
    public String userExternalId;

    /**
     * <p>The account ID.</p>
     * 
     * <strong>example:</strong>
     * <p>user_d6sbsuumeta4h66ec3il7yxxxx</p>
     */
    @NameInMap("userId")
    public String userId;

    /**
     * <p>The source ID of the account.</p>
     * <p>For self-managed accounts, the default value is the instance ID. For other types, the value corresponds to the enterprise ID of the respective source. For example, for accounts imported from DingTalk, the value is the corpId of the DingTalk enterprise.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("userSourceId")
    public String userSourceId;

    /**
     * <p>The source type of the account. Valid values:</p>
     * <ul>
     * <li>build_in: self-managed.</li>
     * <li>ding_talk: imported from DingTalk.</li>
     * <li>ad: imported from AD.</li>
     * <li>ldap: imported from LDAP.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>build_in</p>
     */
    @NameInMap("userSourceType")
    public String userSourceType;

    /**
     * <p>The username.</p>
     * 
     * <strong>example:</strong>
     * <p>name001</p>
     */
    @NameInMap("username")
    public String username;

    public static GetUserResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetUserResponseBody self = new GetUserResponseBody();
        return TeaModel.build(map, self);
    }

    public GetUserResponseBody setAccountExpireTime(Long accountExpireTime) {
        this.accountExpireTime = accountExpireTime;
        return this;
    }
    public Long getAccountExpireTime() {
        return this.accountExpireTime;
    }

    public GetUserResponseBody setCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }
    public Long getCreateTime() {
        return this.createTime;
    }

    public GetUserResponseBody setCustomFields(java.util.List<GetUserResponseBodyCustomFields> customFields) {
        this.customFields = customFields;
        return this;
    }
    public java.util.List<GetUserResponseBodyCustomFields> getCustomFields() {
        return this.customFields;
    }

    public GetUserResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetUserResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetUserResponseBody setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public GetUserResponseBody setEmailVerified(Boolean emailVerified) {
        this.emailVerified = emailVerified;
        return this;
    }
    public Boolean getEmailVerified() {
        return this.emailVerified;
    }

    public GetUserResponseBody setGroups(java.util.List<GetUserResponseBodyGroups> groups) {
        this.groups = groups;
        return this;
    }
    public java.util.List<GetUserResponseBodyGroups> getGroups() {
        return this.groups;
    }

    public GetUserResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetUserResponseBody setLockExpireTime(Long lockExpireTime) {
        this.lockExpireTime = lockExpireTime;
        return this;
    }
    public Long getLockExpireTime() {
        return this.lockExpireTime;
    }

    public GetUserResponseBody setOrganizationalUnits(java.util.List<GetUserResponseBodyOrganizationalUnits> organizationalUnits) {
        this.organizationalUnits = organizationalUnits;
        return this;
    }
    public java.util.List<GetUserResponseBodyOrganizationalUnits> getOrganizationalUnits() {
        return this.organizationalUnits;
    }

    public GetUserResponseBody setPasswordSet(Boolean passwordSet) {
        this.passwordSet = passwordSet;
        return this;
    }
    public Boolean getPasswordSet() {
        return this.passwordSet;
    }

    public GetUserResponseBody setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public GetUserResponseBody setPhoneNumberVerified(Boolean phoneNumberVerified) {
        this.phoneNumberVerified = phoneNumberVerified;
        return this;
    }
    public Boolean getPhoneNumberVerified() {
        return this.phoneNumberVerified;
    }

    public GetUserResponseBody setPhoneRegion(String phoneRegion) {
        this.phoneRegion = phoneRegion;
        return this;
    }
    public String getPhoneRegion() {
        return this.phoneRegion;
    }

    public GetUserResponseBody setPrimaryOrganizationalUnitId(String primaryOrganizationalUnitId) {
        this.primaryOrganizationalUnitId = primaryOrganizationalUnitId;
        return this;
    }
    public String getPrimaryOrganizationalUnitId() {
        return this.primaryOrganizationalUnitId;
    }

    public GetUserResponseBody setRegisterTime(Long registerTime) {
        this.registerTime = registerTime;
        return this;
    }
    public Long getRegisterTime() {
        return this.registerTime;
    }

    public GetUserResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetUserResponseBody setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public Long getUpdateTime() {
        return this.updateTime;
    }

    public GetUserResponseBody setUserExternalId(String userExternalId) {
        this.userExternalId = userExternalId;
        return this;
    }
    public String getUserExternalId() {
        return this.userExternalId;
    }

    public GetUserResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public GetUserResponseBody setUserSourceId(String userSourceId) {
        this.userSourceId = userSourceId;
        return this;
    }
    public String getUserSourceId() {
        return this.userSourceId;
    }

    public GetUserResponseBody setUserSourceType(String userSourceType) {
        this.userSourceType = userSourceType;
        return this;
    }
    public String getUserSourceType() {
        return this.userSourceType;
    }

    public GetUserResponseBody setUsername(String username) {
        this.username = username;
        return this;
    }
    public String getUsername() {
        return this.username;
    }

    public static class GetUserResponseBodyCustomFields extends TeaModel {
        /**
         * <p>The identifier of the extended field.</p>
         * 
         * <strong>example:</strong>
         * <p>age</p>
         */
        @NameInMap("fieldName")
        public String fieldName;

        /**
         * <p>The field value.
         * Field values of any data type are returned as strings. For example, a Boolean value is returned as &quot;true&quot; or &quot;false&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>Field value</p>
         */
        @NameInMap("fieldValue")
        public String fieldValue;

        public static GetUserResponseBodyCustomFields build(java.util.Map<String, ?> map) throws Exception {
            GetUserResponseBodyCustomFields self = new GetUserResponseBodyCustomFields();
            return TeaModel.build(map, self);
        }

        public GetUserResponseBodyCustomFields setFieldName(String fieldName) {
            this.fieldName = fieldName;
            return this;
        }
        public String getFieldName() {
            return this.fieldName;
        }

        public GetUserResponseBodyCustomFields setFieldValue(String fieldValue) {
            this.fieldValue = fieldValue;
            return this;
        }
        public String getFieldValue() {
            return this.fieldValue;
        }

    }

    public static class GetUserResponseBodyGroups extends TeaModel {
        /**
         * <p>The group description.</p>
         * 
         * <strong>example:</strong>
         * <p>description_demo</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>group_ufdsasn35ea5lmthk267xxxxx</p>
         */
        @NameInMap("groupId")
        public String groupId;

        /**
         * <p>The group name.</p>
         * 
         * <strong>example:</strong>
         * <p>name_test</p>
         */
        @NameInMap("groupName")
        public String groupName;

        public static GetUserResponseBodyGroups build(java.util.Map<String, ?> map) throws Exception {
            GetUserResponseBodyGroups self = new GetUserResponseBodyGroups();
            return TeaModel.build(map, self);
        }

        public GetUserResponseBodyGroups setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetUserResponseBodyGroups setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public GetUserResponseBodyGroups setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

    }

    public static class GetUserResponseBodyOrganizationalUnits extends TeaModel {
        /**
         * <p>The organization ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ou_wovwffm62xifdziem7an7xxxxx</p>
         */
        @NameInMap("organizationalUnitId")
        public String organizationalUnitId;

        /**
         * <p>The organization name.</p>
         * 
         * <strong>example:</strong>
         * <p>name001</p>
         */
        @NameInMap("organizationalUnitName")
        public String organizationalUnitName;

        /**
         * <p>Indicates whether the organization is the primary organization.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("primary")
        public Boolean primary;

        public static GetUserResponseBodyOrganizationalUnits build(java.util.Map<String, ?> map) throws Exception {
            GetUserResponseBodyOrganizationalUnits self = new GetUserResponseBodyOrganizationalUnits();
            return TeaModel.build(map, self);
        }

        public GetUserResponseBodyOrganizationalUnits setOrganizationalUnitId(String organizationalUnitId) {
            this.organizationalUnitId = organizationalUnitId;
            return this;
        }
        public String getOrganizationalUnitId() {
            return this.organizationalUnitId;
        }

        public GetUserResponseBodyOrganizationalUnits setOrganizationalUnitName(String organizationalUnitName) {
            this.organizationalUnitName = organizationalUnitName;
            return this;
        }
        public String getOrganizationalUnitName() {
            return this.organizationalUnitName;
        }

        public GetUserResponseBodyOrganizationalUnits setPrimary(Boolean primary) {
            this.primary = primary;
            return this;
        }
        public Boolean getPrimary() {
            return this.primary;
        }

    }

}
