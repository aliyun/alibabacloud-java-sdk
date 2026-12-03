// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CustomRoleDetail extends TeaModel {
    /**
     * <p>The creation time. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1714058507</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The directly assigned denied permissions, without expanding sub-policies.</p>
     */
    @NameInMap("deniedPolicies")
    public java.util.List<CustomRoleDetailDeniedPolicies> deniedPolicies;

    /**
     * <p>The role description.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom development role</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The last modified time. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1714058843</p>
     */
    @NameInMap("modifiedAt")
    public Long modifiedAt;

    /**
     * <p>The namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>default-namespace</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The complete set of effective (accepted) permissions, including directly assigned items (source is DIRECT) and items introduced by expanding sub-policies (source is SUB_POLICY).</p>
     */
    @NameInMap("policies")
    public java.util.List<CustomRoleDetailPolicies> policies;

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

    public static CustomRoleDetail build(java.util.Map<String, ?> map) throws Exception {
        CustomRoleDetail self = new CustomRoleDetail();
        return TeaModel.build(map, self);
    }

    public CustomRoleDetail setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CustomRoleDetail setDeniedPolicies(java.util.List<CustomRoleDetailDeniedPolicies> deniedPolicies) {
        this.deniedPolicies = deniedPolicies;
        return this;
    }
    public java.util.List<CustomRoleDetailDeniedPolicies> getDeniedPolicies() {
        return this.deniedPolicies;
    }

    public CustomRoleDetail setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CustomRoleDetail setModifiedAt(Long modifiedAt) {
        this.modifiedAt = modifiedAt;
        return this;
    }
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    public CustomRoleDetail setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CustomRoleDetail setPolicies(java.util.List<CustomRoleDetailPolicies> policies) {
        this.policies = policies;
        return this;
    }
    public java.util.List<CustomRoleDetailPolicies> getPolicies() {
        return this.policies;
    }

    public CustomRoleDetail setPreDefined(Boolean preDefined) {
        this.preDefined = preDefined;
        return this;
    }
    public Boolean getPreDefined() {
        return this.preDefined;
    }

    public CustomRoleDetail setRoleId(String roleId) {
        this.roleId = roleId;
        return this;
    }
    public String getRoleId() {
        return this.roleId;
    }

    public CustomRoleDetail setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }
    public String getRoleName() {
        return this.roleName;
    }

    public CustomRoleDetail setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

    public static class CustomRoleDetailDeniedPolicies extends TeaModel {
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

        public static CustomRoleDetailDeniedPolicies build(java.util.Map<String, ?> map) throws Exception {
            CustomRoleDetailDeniedPolicies self = new CustomRoleDetailDeniedPolicies();
            return TeaModel.build(map, self);
        }

        public CustomRoleDetailDeniedPolicies setPolicyId(String policyId) {
            this.policyId = policyId;
            return this;
        }
        public String getPolicyId() {
            return this.policyId;
        }

        public CustomRoleDetailDeniedPolicies setPolicyName(String policyName) {
            this.policyName = policyName;
            return this;
        }
        public String getPolicyName() {
            return this.policyName;
        }

    }

    public static class CustomRoleDetailPolicies extends TeaModel {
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

        /**
         * <p>The permission source. Valid values:</p>
         * <ul>
         * <li>DIRECT: directly assigned</li>
         * <li>SUB_POLICY: introduced by recursively expanding sub-policies of directly assigned policies</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DIRECT</p>
         */
        @NameInMap("source")
        public String source;

        public static CustomRoleDetailPolicies build(java.util.Map<String, ?> map) throws Exception {
            CustomRoleDetailPolicies self = new CustomRoleDetailPolicies();
            return TeaModel.build(map, self);
        }

        public CustomRoleDetailPolicies setPolicyId(String policyId) {
            this.policyId = policyId;
            return this;
        }
        public String getPolicyId() {
            return this.policyId;
        }

        public CustomRoleDetailPolicies setPolicyName(String policyName) {
            this.policyName = policyName;
            return this;
        }
        public String getPolicyName() {
            return this.policyName;
        }

        public CustomRoleDetailPolicies setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

}
