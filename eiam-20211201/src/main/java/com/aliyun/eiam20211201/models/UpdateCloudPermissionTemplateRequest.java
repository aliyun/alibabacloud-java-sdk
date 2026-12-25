// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam20211201.models;

import com.aliyun.tea.*;

public class UpdateCloudPermissionTemplateRequest extends TeaModel {
    /**
     * <p>Specifies whether users are allowed to apply for the permission template.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AllowRequest")
    public Boolean allowRequest;

    /**
     * <p>The applicable scope of the permission template, including the scope type and specified users, groups, or organizational units.</p>
     */
    @NameInMap("ApplicableScope")
    public UpdateCloudPermissionTemplateRequestApplicableScope applicableScope;

    /**
     * <p>Specifies whether to exempt the template from approval. Valid values: enabled and disabled. If this parameter is not specified, the original value is retained. Only templates created by administrators can be exempted from approval. Disabling this feature does not restrict the creator type. When you enable or maintain the approval exemption and replace policies, the target policies cannot contain confirmed high-risk policies.</p>
     * 
     * <strong>example:</strong>
     * <p>disabled</p>
     */
    @NameInMap("ApprovalExemptStatus")
    public String approvalExemptStatus;

    /**
     * <p>The client token that is used to ensure idempotence.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-example</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The cloud account ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ac_mkv7rgt4d7i4u7zqtzev2mxxxx</p>
     */
    @NameInMap("CloudAccountId")
    public String cloudAccountId;

    /**
     * <p>The list of cloud account resources.</p>
     */
    @NameInMap("CloudAccountResources")
    public java.util.List<UpdateCloudPermissionTemplateRequestCloudAccountResources> cloudAccountResources;

    /**
     * <p>The ID of the permission template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cpt_mkv7rgt4d7i4u7zqtzev2mxxxx</p>
     */
    @NameInMap("CloudPermissionTemplateId")
    public String cloudPermissionTemplateId;

    /**
     * <p>The name of the permission template. The name can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>dev-default</p>
     */
    @NameInMap("CloudPermissionTemplateName")
    public String cloudPermissionTemplateName;

    /**
     * <p>The description of the permission template. The description can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>instance_for_test</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the IDaaS EIAM instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The maximum session duration of the role, in seconds. For human users, this is the upper limit for role SSO session duration and cloud role session duration. For machine users, this is the upper limit for Security Token Service (STS) role session duration. Valid values: 3600 to 43200. The value must be a multiple of 60. If this parameter is not specified, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>43200</p>
     */
    @NameInMap("RoleMaxSessionDurationSeconds")
    public Integer roleMaxSessionDurationSeconds;

    /**
     * <p>The default validity period of STS tokens for machine users, in seconds. This parameter applies only to machine user templates and cannot be greater than the maximum role session duration. Valid values: 3600 to 43200. The value must be a multiple of 60. If this parameter is not specified, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>7200</p>
     */
    @NameInMap("StsTokenDefaultDurationSeconds")
    public Integer stsTokenDefaultDurationSeconds;

    public static UpdateCloudPermissionTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCloudPermissionTemplateRequest self = new UpdateCloudPermissionTemplateRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCloudPermissionTemplateRequest setAllowRequest(Boolean allowRequest) {
        this.allowRequest = allowRequest;
        return this;
    }
    public Boolean getAllowRequest() {
        return this.allowRequest;
    }

    public UpdateCloudPermissionTemplateRequest setApplicableScope(UpdateCloudPermissionTemplateRequestApplicableScope applicableScope) {
        this.applicableScope = applicableScope;
        return this;
    }
    public UpdateCloudPermissionTemplateRequestApplicableScope getApplicableScope() {
        return this.applicableScope;
    }

    public UpdateCloudPermissionTemplateRequest setApprovalExemptStatus(String approvalExemptStatus) {
        this.approvalExemptStatus = approvalExemptStatus;
        return this;
    }
    public String getApprovalExemptStatus() {
        return this.approvalExemptStatus;
    }

    public UpdateCloudPermissionTemplateRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UpdateCloudPermissionTemplateRequest setCloudAccountId(String cloudAccountId) {
        this.cloudAccountId = cloudAccountId;
        return this;
    }
    public String getCloudAccountId() {
        return this.cloudAccountId;
    }

    public UpdateCloudPermissionTemplateRequest setCloudAccountResources(java.util.List<UpdateCloudPermissionTemplateRequestCloudAccountResources> cloudAccountResources) {
        this.cloudAccountResources = cloudAccountResources;
        return this;
    }
    public java.util.List<UpdateCloudPermissionTemplateRequestCloudAccountResources> getCloudAccountResources() {
        return this.cloudAccountResources;
    }

    public UpdateCloudPermissionTemplateRequest setCloudPermissionTemplateId(String cloudPermissionTemplateId) {
        this.cloudPermissionTemplateId = cloudPermissionTemplateId;
        return this;
    }
    public String getCloudPermissionTemplateId() {
        return this.cloudPermissionTemplateId;
    }

    public UpdateCloudPermissionTemplateRequest setCloudPermissionTemplateName(String cloudPermissionTemplateName) {
        this.cloudPermissionTemplateName = cloudPermissionTemplateName;
        return this;
    }
    public String getCloudPermissionTemplateName() {
        return this.cloudPermissionTemplateName;
    }

    public UpdateCloudPermissionTemplateRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateCloudPermissionTemplateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UpdateCloudPermissionTemplateRequest setRoleMaxSessionDurationSeconds(Integer roleMaxSessionDurationSeconds) {
        this.roleMaxSessionDurationSeconds = roleMaxSessionDurationSeconds;
        return this;
    }
    public Integer getRoleMaxSessionDurationSeconds() {
        return this.roleMaxSessionDurationSeconds;
    }

    public UpdateCloudPermissionTemplateRequest setStsTokenDefaultDurationSeconds(Integer stsTokenDefaultDurationSeconds) {
        this.stsTokenDefaultDurationSeconds = stsTokenDefaultDurationSeconds;
        return this;
    }
    public Integer getStsTokenDefaultDurationSeconds() {
        return this.stsTokenDefaultDurationSeconds;
    }

    public static class UpdateCloudPermissionTemplateRequestApplicableScope extends TeaModel {
        /**
         * <p>The list of group IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;group_d6sbsusdfa4h66ec3il7yxxxx&quot;]</p>
         */
        @NameInMap("GroupIds")
        public java.util.List<String> groupIds;

        /**
         * <p>The list of organizational unit IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ou_d6sbsuudfgf4h66ec3il7yxxxx&quot;]</p>
         */
        @NameInMap("OrganizationalUnitIds")
        public java.util.List<String> organizationalUnitIds;

        /**
         * <p>The type of the application scope. Valid values: global and custom.</p>
         * 
         * <strong>example:</strong>
         * <p>global</p>
         */
        @NameInMap("ScopeType")
        public String scopeType;

        /**
         * <p>The list of user IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;user_d6sbsuumeta4h66ec3il7yxxxx&quot;]</p>
         */
        @NameInMap("UserIds")
        public java.util.List<String> userIds;

        public static UpdateCloudPermissionTemplateRequestApplicableScope build(java.util.Map<String, ?> map) throws Exception {
            UpdateCloudPermissionTemplateRequestApplicableScope self = new UpdateCloudPermissionTemplateRequestApplicableScope();
            return TeaModel.build(map, self);
        }

        public UpdateCloudPermissionTemplateRequestApplicableScope setGroupIds(java.util.List<String> groupIds) {
            this.groupIds = groupIds;
            return this;
        }
        public java.util.List<String> getGroupIds() {
            return this.groupIds;
        }

        public UpdateCloudPermissionTemplateRequestApplicableScope setOrganizationalUnitIds(java.util.List<String> organizationalUnitIds) {
            this.organizationalUnitIds = organizationalUnitIds;
            return this;
        }
        public java.util.List<String> getOrganizationalUnitIds() {
            return this.organizationalUnitIds;
        }

        public UpdateCloudPermissionTemplateRequestApplicableScope setScopeType(String scopeType) {
            this.scopeType = scopeType;
            return this;
        }
        public String getScopeType() {
            return this.scopeType;
        }

        public UpdateCloudPermissionTemplateRequestApplicableScope setUserIds(java.util.List<String> userIds) {
            this.userIds = userIds;
            return this;
        }
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

    }

    public static class UpdateCloudPermissionTemplateRequestCloudAccountResources extends TeaModel {
        /**
         * <p>The ID of the cloud account resource.</p>
         * 
         * <strong>example:</strong>
         * <p>car_01lap4os3aaerckla05vftnsl8edo</p>
         */
        @NameInMap("CloudAccountResourceId")
        public String cloudAccountResourceId;

        public static UpdateCloudPermissionTemplateRequestCloudAccountResources build(java.util.Map<String, ?> map) throws Exception {
            UpdateCloudPermissionTemplateRequestCloudAccountResources self = new UpdateCloudPermissionTemplateRequestCloudAccountResources();
            return TeaModel.build(map, self);
        }

        public UpdateCloudPermissionTemplateRequestCloudAccountResources setCloudAccountResourceId(String cloudAccountResourceId) {
            this.cloudAccountResourceId = cloudAccountResourceId;
            return this;
        }
        public String getCloudAccountResourceId() {
            return this.cloudAccountResourceId;
        }

    }

}
