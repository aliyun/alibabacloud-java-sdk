// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class UpdateCustomRoleRequest extends TeaModel {
    /**
     * <p>The list of policy IDs denied to the role.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("deniedPolicyIds")
    public java.util.List<String> deniedPolicyIds;

    /**
     * <p>The role description.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom development role</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The list of policy IDs granted to the role.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx&quot;]</p>
     */
    @NameInMap("policyIds")
    public java.util.List<String> policyIds;

    public static UpdateCustomRoleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCustomRoleRequest self = new UpdateCustomRoleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCustomRoleRequest setDeniedPolicyIds(java.util.List<String> deniedPolicyIds) {
        this.deniedPolicyIds = deniedPolicyIds;
        return this;
    }
    public java.util.List<String> getDeniedPolicyIds() {
        return this.deniedPolicyIds;
    }

    public UpdateCustomRoleRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateCustomRoleRequest setPolicyIds(java.util.List<String> policyIds) {
        this.policyIds = policyIds;
        return this;
    }
    public java.util.List<String> getPolicyIds() {
        return this.policyIds;
    }

}
