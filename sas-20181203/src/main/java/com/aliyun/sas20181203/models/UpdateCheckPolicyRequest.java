// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UpdateCheckPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the associated parent policy.</p>
     * <p>(The dependency hierarchy from lowest to highest is section, requirement, and standard.)</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000002</p>
     */
    @NameInMap("DependentPolicyId")
    public Long dependentPolicyId;

    /**
     * <p>The ID of the custom policy.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListCheckPolicies~~">ListCheckPolicies</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000001</p>
     */
    @NameInMap("PolicyId")
    public Long policyId;

    /**
     * <p>The name of the custom classification.</p>
     * 
     * <strong>example:</strong>
     * <p>testPolicyName</p>
     */
    @NameInMap("PolicyShowName")
    public String policyShowName;

    /**
     * <p>The policy classification type of the custom check item rule. Valid values:</p>
     * <ul>
     * <li><strong>STANDARD</strong>: Standard.</li>
     * <li><strong>REQUIREMENT</strong>: Requirement.</li>
     * <li><strong>SECTION</strong>: Section.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("PolicyType")
    public String policyType;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The name of the associated policy category. This parameter is required when PolicyType is set to STANDARD. Valid values:</p>
     * <ul>
     * <li><strong>AISPM</strong>: AI configuration management (AISPM).</li>
     * <li><strong>RISK</strong>: Security risk.</li>
     * <li><strong>COMPLIANCE</strong>: Compliance risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AISPM</p>
     */
    @NameInMap("Type")
    public String type;

    public static UpdateCheckPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateCheckPolicyRequest self = new UpdateCheckPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateCheckPolicyRequest setDependentPolicyId(Long dependentPolicyId) {
        this.dependentPolicyId = dependentPolicyId;
        return this;
    }
    public Long getDependentPolicyId() {
        return this.dependentPolicyId;
    }

    public UpdateCheckPolicyRequest setPolicyId(Long policyId) {
        this.policyId = policyId;
        return this;
    }
    public Long getPolicyId() {
        return this.policyId;
    }

    public UpdateCheckPolicyRequest setPolicyShowName(String policyShowName) {
        this.policyShowName = policyShowName;
        return this;
    }
    public String getPolicyShowName() {
        return this.policyShowName;
    }

    public UpdateCheckPolicyRequest setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public UpdateCheckPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public UpdateCheckPolicyRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
