// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CreateCustomRoleRequest extends TeaModel {
    /**
     * <p>The list of policy IDs denied to the role.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("deniedPolicyIds")
    public java.util.List<String> deniedPolicyIds;

    /**
     * <p>The description of the role.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom development role</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The list of policy IDs granted to the role.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx&quot;]</p>
     */
    @NameInMap("policyIds")
    public java.util.List<String> policyIds;

    /**
     * <p>The name of the role.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>developer-role</p>
     */
    @NameInMap("roleName")
    public String roleName;

    public static CreateCustomRoleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCustomRoleRequest self = new CreateCustomRoleRequest();
        return TeaModel.build(map, self);
    }

    public CreateCustomRoleRequest setDeniedPolicyIds(java.util.List<String> deniedPolicyIds) {
        this.deniedPolicyIds = deniedPolicyIds;
        return this;
    }
    public java.util.List<String> getDeniedPolicyIds() {
        return this.deniedPolicyIds;
    }

    public CreateCustomRoleRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateCustomRoleRequest setPolicyIds(java.util.List<String> policyIds) {
        this.policyIds = policyIds;
        return this;
    }
    public java.util.List<String> getPolicyIds() {
        return this.policyIds;
    }

    public CreateCustomRoleRequest setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }
    public String getRoleName() {
        return this.roleName;
    }

}
