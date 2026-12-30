// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GrantResourcePermissionRequest extends TeaModel {
    /**
     * <p>The grant request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("GrantCommand")
    public GrantResourcePermissionRequestGrantCommand grantCommand;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The operator ID.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    public static GrantResourcePermissionRequest build(java.util.Map<String, ?> map) throws Exception {
        GrantResourcePermissionRequest self = new GrantResourcePermissionRequest();
        return TeaModel.build(map, self);
    }

    public GrantResourcePermissionRequest setGrantCommand(GrantResourcePermissionRequestGrantCommand grantCommand) {
        this.grantCommand = grantCommand;
        return this;
    }
    public GrantResourcePermissionRequestGrantCommand getGrantCommand() {
        return this.grantCommand;
    }

    public GrantResourcePermissionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public GrantResourcePermissionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public static class GrantResourcePermissionRequestGrantCommandResourceList extends TeaModel {
        /**
         * <p>The authorization environment for the current project or data block. Valid values: DEV and PROD. This field takes precedence over GrantCommand.ResourceEnv. For example, if DEV is specified at the request level and PROD is specified for a specific resource item, the item is authorized in the PROD environment. To grant both DEV and PROD permissions for the same project or block, include two identical ResourceIds in ResourceList and specify DEV and PROD for each. Example: <code>{&quot;ResourceId&quot;:&quot;20001&quot;,&quot;ResourceEnv&quot;:&quot;PROD&quot;}</code> authorizes the item in the PROD environment.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("ResourceEnv")
        public String resourceEnv;

        /**
         * <p>The resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>hadoop.300000806.data_distill.behavior_gameinfor_01</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        public static GrantResourcePermissionRequestGrantCommandResourceList build(java.util.Map<String, ?> map) throws Exception {
            GrantResourcePermissionRequestGrantCommandResourceList self = new GrantResourcePermissionRequestGrantCommandResourceList();
            return TeaModel.build(map, self);
        }

        public GrantResourcePermissionRequestGrantCommandResourceList setResourceEnv(String resourceEnv) {
            this.resourceEnv = resourceEnv;
            return this;
        }
        public String getResourceEnv() {
            return this.resourceEnv;
        }

        public GrantResourcePermissionRequestGrantCommandResourceList setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

    }

    public static class GrantResourcePermissionRequestGrantCommand extends TeaModel {
        /**
         * <p>Specifies the account type for the entire UserIdList. Valid values: PERSONAL for individual accounts, USER_GROUP for user groups, and PRODUCE for production accounts. If omitted, the server identifies individual and production accounts one by one. When granting permissions to a user group, you must explicitly pass USER_GROUP. For full-scope authorization, you can omit this field or pass PRODUCE, and the server will still verify the actual account type for each ID. Example: <code>&quot;PRODUCE&quot;</code> corresponds to a production account, <code>&quot;USER_GROUP&quot;</code> corresponds to a user group, and <code>&quot;PERSONAL&quot;</code> corresponds to an individual account.</p>
         * 
         * <strong>example:</strong>
         * <p>PRODUCE</p>
         */
        @NameInMap("AccountType")
        public String accountType;

        /**
         * <p>If omitted, permissions are granted based on the specific resources listed in ResourceList. For single-engine tenants, you can pass projectAllTable to grant permissions on all tables in the selected environment of the project, or pass bizUnitAllLogicTable to grant permissions on all logical tables in the selected environment of the data block. Both full-scope authorizations require that every ID in UserIdList corresponds to a real production account. If any account does not meet this requirement, the entire batch is rejected. Example: <code>&quot;projectAllTable&quot;</code> grants full-scope permissions for the project, <code>&quot;bizUnitAllLogicTable&quot;</code> grants full-scope permissions for the block, and this field can be omitted when authorizing only a single table.</p>
         * 
         * <strong>example:</strong>
         * <p>projectAllTable</p>
         */
        @NameInMap("AuthScope")
        public String authScope;

        /**
         * <p>The expiration timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1717343597000</p>
         */
        @NameInMap("EffectiveEnd")
        public String effectiveEnd;

        /**
         * <p>The operation type.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("OperateList")
        public java.util.List<String> operateList;

        /**
         * <p>The reason for authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>Required for business data analytics</p>
         */
        @NameInMap("Reason")
        public String reason;

        /**
         * <p>The request-level default environment for full-scope authorization of a project or block. Valid values: DEV for the development environment and PROD for the production environment. Each resource item prioritizes its own ResourceEnv. If omitted at the item level, this field is used. If omitted in both places, PROD is used. Example: <code>&quot;DEV&quot;</code> authorizes resources without item-specific environments to the development environment, and <code>&quot;PROD&quot;</code> authorizes them to the production environment.</p>
         * 
         * <strong>example:</strong>
         * <p>PROD</p>
         */
        @NameInMap("ResourceEnv")
        public String resourceEnv;

        /**
         * <p>The resources.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ResourceList")
        public java.util.List<GrantResourcePermissionRequestGrantCommandResourceList> resourceList;

        /**
         * <p>The resource type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PHYSICAL_TABLE</p>
         */
        @NameInMap("ResourceType")
        public String resourceType;

        /**
         * <p>The users pending authorization.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("UserIdList")
        public java.util.List<String> userIdList;

        public static GrantResourcePermissionRequestGrantCommand build(java.util.Map<String, ?> map) throws Exception {
            GrantResourcePermissionRequestGrantCommand self = new GrantResourcePermissionRequestGrantCommand();
            return TeaModel.build(map, self);
        }

        public GrantResourcePermissionRequestGrantCommand setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public GrantResourcePermissionRequestGrantCommand setAuthScope(String authScope) {
            this.authScope = authScope;
            return this;
        }
        public String getAuthScope() {
            return this.authScope;
        }

        public GrantResourcePermissionRequestGrantCommand setEffectiveEnd(String effectiveEnd) {
            this.effectiveEnd = effectiveEnd;
            return this;
        }
        public String getEffectiveEnd() {
            return this.effectiveEnd;
        }

        public GrantResourcePermissionRequestGrantCommand setOperateList(java.util.List<String> operateList) {
            this.operateList = operateList;
            return this;
        }
        public java.util.List<String> getOperateList() {
            return this.operateList;
        }

        public GrantResourcePermissionRequestGrantCommand setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public GrantResourcePermissionRequestGrantCommand setResourceEnv(String resourceEnv) {
            this.resourceEnv = resourceEnv;
            return this;
        }
        public String getResourceEnv() {
            return this.resourceEnv;
        }

        public GrantResourcePermissionRequestGrantCommand setResourceList(java.util.List<GrantResourcePermissionRequestGrantCommandResourceList> resourceList) {
            this.resourceList = resourceList;
            return this;
        }
        public java.util.List<GrantResourcePermissionRequestGrantCommandResourceList> getResourceList() {
            return this.resourceList;
        }

        public GrantResourcePermissionRequestGrantCommand setResourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }
        public String getResourceType() {
            return this.resourceType;
        }

        public GrantResourcePermissionRequestGrantCommand setUserIdList(java.util.List<String> userIdList) {
            this.userIdList = userIdList;
            return this;
        }
        public java.util.List<String> getUserIdList() {
            return this.userIdList;
        }

    }

}
