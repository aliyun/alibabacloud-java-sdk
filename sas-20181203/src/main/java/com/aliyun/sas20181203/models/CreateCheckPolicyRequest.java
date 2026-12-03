// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateCheckPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the associated parent policy.</p>
     * <p>(The dependency hierarchy from lowest to highest is section &gt; requirement &gt; standard.)</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("DependentPolicyId")
    public Long dependentPolicyId;

    /**
     * <p>The name of the custom policy.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestPolicyName</p>
     */
    @NameInMap("PolicyShowName")
    public String policyShowName;

    /**
     * <p>The policy classification type of the custom check item rule. Valid values:</p>
     * <ul>
     * <li><strong>STANDARD</strong>: Adds a standard.</li>
     * <li><strong>REQUIREMENT</strong>: Adds a requirement.</li>
     * <li><strong>SECTION</strong>: Adds a section.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>STANDARD</p>
     */
    @NameInMap("PolicyType")
    public String policyType;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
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
     * <li><strong>IDENTITY_PERMISSION</strong>: Identity and permission management (CIEM).</li>
     * <li><strong>RISK</strong>: Security risk.</li>
     * <li><strong>COMPLIANCE</strong>: Compliance risk.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>AISPM</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateCheckPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCheckPolicyRequest self = new CreateCheckPolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateCheckPolicyRequest setDependentPolicyId(Long dependentPolicyId) {
        this.dependentPolicyId = dependentPolicyId;
        return this;
    }
    public Long getDependentPolicyId() {
        return this.dependentPolicyId;
    }

    public CreateCheckPolicyRequest setPolicyShowName(String policyShowName) {
        this.policyShowName = policyShowName;
        return this;
    }
    public String getPolicyShowName() {
        return this.policyShowName;
    }

    public CreateCheckPolicyRequest setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public CreateCheckPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateCheckPolicyRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
