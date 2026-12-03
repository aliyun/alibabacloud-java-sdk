// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class RbacPolicy extends TeaModel {
    /**
     * <p>The policy description.</p>
     * 
     * <strong>example:</strong>
     * <p>Allows viewing the list of custom roles</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The policy ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
     */
    @NameInMap("policyId")
    public String policyId;

    /**
     * <p>The policy name, which is a globally unique identifier, such as SECURITY__LIST_CUSTOM_ROLES.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SECURITY__LIST_CUSTOM_ROLES</p>
     */
    @NameInMap("policyName")
    public String policyName;

    /**
     * <p>The policy status. Valid values: ENABLE: Enabled. DISABLE: Disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>ENABLE</p>
     */
    @NameInMap("state")
    public String state;

    /**
     * <p>The set of sub-policy names contained in this policy. Having this policy implicitly grants these sub-policies.</p>
     */
    @NameInMap("subPolicies")
    public java.util.List<String> subPolicies;

    public static RbacPolicy build(java.util.Map<String, ?> map) throws Exception {
        RbacPolicy self = new RbacPolicy();
        return TeaModel.build(map, self);
    }

    public RbacPolicy setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public RbacPolicy setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public RbacPolicy setPolicyName(String policyName) {
        this.policyName = policyName;
        return this;
    }
    public String getPolicyName() {
        return this.policyName;
    }

    public RbacPolicy setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public RbacPolicy setSubPolicies(java.util.List<String> subPolicies) {
        this.subPolicies = subPolicies;
        return this;
    }
    public java.util.List<String> getSubPolicies() {
        return this.subPolicies;
    }

}
