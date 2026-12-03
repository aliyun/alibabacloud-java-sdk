// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CustomRole extends TeaModel {
    /**
     * <p>The creation time, represented as a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1714058507</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The directly assigned denied permissions, excluding expanded sub-policies.</p>
     */
    @NameInMap("deniedPolicies")
    public java.util.List<CustomRoleDeniedPolicies> deniedPolicies;

    /**
     * <p>The role description.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom development role</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The last modified time, represented as a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1714058843</p>
     */
    @NameInMap("modifiedAt")
    public Long modifiedAt;

    /**
     * <p>The project name.</p>
     * 
     * <strong>example:</strong>
     * <p>default-namespace</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The directly assigned accepted permissions, excluding expanded sub-policies.</p>
     */
    @NameInMap("policies")
    public java.util.List<CustomRolePolicies> policies;

    /**
     * <p>Specifies whether the role is predefined.</p>
     */
    @NameInMap("preDefined")
    public Boolean preDefined;

    /**
     * <p>The role ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5f2d9a8c-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
     */
    @NameInMap("roleId")
    public String roleId;

    /**
     * <p>The role name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>developer-role</p>
     */
    @NameInMap("roleName")
    public String roleName;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>a14bd5d90a****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CustomRole build(java.util.Map<String, ?> map) throws Exception {
        CustomRole self = new CustomRole();
        return TeaModel.build(map, self);
    }

    public CustomRole setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CustomRole setDeniedPolicies(java.util.List<CustomRoleDeniedPolicies> deniedPolicies) {
        this.deniedPolicies = deniedPolicies;
        return this;
    }
    public java.util.List<CustomRoleDeniedPolicies> getDeniedPolicies() {
        return this.deniedPolicies;
    }

    public CustomRole setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CustomRole setModifiedAt(Long modifiedAt) {
        this.modifiedAt = modifiedAt;
        return this;
    }
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    public CustomRole setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CustomRole setPolicies(java.util.List<CustomRolePolicies> policies) {
        this.policies = policies;
        return this;
    }
    public java.util.List<CustomRolePolicies> getPolicies() {
        return this.policies;
    }

    public CustomRole setPreDefined(Boolean preDefined) {
        this.preDefined = preDefined;
        return this;
    }
    public Boolean getPreDefined() {
        return this.preDefined;
    }

    public CustomRole setRoleId(String roleId) {
        this.roleId = roleId;
        return this;
    }
    public String getRoleId() {
        return this.roleId;
    }

    public CustomRole setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }
    public String getRoleName() {
        return this.roleName;
    }

    public CustomRole setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class CustomRoleDeniedPolicies extends TeaModel {
        /**
         * <p>The policy ID.</p>
         * 
         * <strong>example:</strong>
         * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        @NameInMap("policyId")
        public String policyId;

        /**
         * <p>The policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>SECURITY__LIST_CUSTOM_ROLES</p>
         */
        @NameInMap("policyName")
        public String policyName;

        public static CustomRoleDeniedPolicies build(java.util.Map<String, ?> map) throws Exception {
            CustomRoleDeniedPolicies self = new CustomRoleDeniedPolicies();
            return TeaModel.build(map, self);
        }

        public CustomRoleDeniedPolicies setPolicyId(String policyId) {
            this.policyId = policyId;
            return this;
        }
        public String getPolicyId() {
            return this.policyId;
        }

        public CustomRoleDeniedPolicies setPolicyName(String policyName) {
            this.policyName = policyName;
            return this;
        }
        public String getPolicyName() {
            return this.policyName;
        }

    }

    public static class CustomRolePolicies extends TeaModel {
        /**
         * <p>The policy ID.</p>
         * 
         * <strong>example:</strong>
         * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        @NameInMap("policyId")
        public String policyId;

        /**
         * <p>The policy name.</p>
         * 
         * <strong>example:</strong>
         * <p>SECURITY__LIST_CUSTOM_ROLES</p>
         */
        @NameInMap("policyName")
        public String policyName;

        public static CustomRolePolicies build(java.util.Map<String, ?> map) throws Exception {
            CustomRolePolicies self = new CustomRolePolicies();
            return TeaModel.build(map, self);
        }

        public CustomRolePolicies setPolicyId(String policyId) {
            this.policyId = policyId;
            return this;
        }
        public String getPolicyId() {
            return this.policyId;
        }

        public CustomRolePolicies setPolicyName(String policyName) {
            this.policyName = policyName;
            return this;
        }
        public String getPolicyName() {
            return this.policyName;
        }

    }

}
