// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyBinarySecurityPolicyRequest extends TeaModel {
    /**
     * <p>The cluster information.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Namespaces&quot;:[&quot;default&quot;],&quot;ClusterId&quot;:&quot;c9f5b93a8da8f4341b77***********&quot;},{&quot;Namespaces&quot;:[&quot;default&quot;],&quot;ClusterId&quot;:&quot;cc12429dbb8f644f690b0***********&quot;}]</p>
     */
    @NameInMap("Clusters")
    public String clusters;

    /**
     * <p>The policy name.</p>
     * <p>This parameter is required. If this parameter is not specified, the service returns InvalidParam (HTTP 400).</p>
     * 
     * <strong>example:</strong>
     * <p>test-policy-04-11</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The policy content in JSON format. Valid keys:</p>
     * <ul>
     * <li><strong>policyMode</strong>: the policy type. Default value: requireAttestor.</li>
     * <li><strong>requiredAttestors</strong>: the required attestors.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;PolicyMode&quot;:&quot;requireAttestor&quot;,&quot;RequiredAttestors&quot;:[&quot;test-xcs-04-11-****&quot;]}</p>
     */
    @NameInMap("Policy")
    public String policy;

    /**
     * <p>The remark.</p>
     * <p>This parameter is required. If this parameter is not specified, the service returns InvalidParam (HTTP 400).</p>
     * 
     * <strong>example:</strong>
     * <p>Remark</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The source IP address.</p>
     * 
     * <strong>example:</strong>
     * <p>115.213.XX.XX</p>
     */
    @NameInMap("SourceIp")
    public String sourceIp;

    /**
     * <p>Settings to enable or disable the policy. Valid values:</p>
     * <ul>
     * <li><strong>enabled</strong>: enables the mitigation policies.</li>
     * <li><strong>disabled</strong>: disables the mitigation policies.</li>
     * </ul>
     * <p>This parameter is required. If this parameter is not specified, the service returns InvalidParam (HTTP 400).</p>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("Status")
    public String status;

    public static ModifyBinarySecurityPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyBinarySecurityPolicyRequest self = new ModifyBinarySecurityPolicyRequest();
        return TeaModel.build(map, self);
    }

    public ModifyBinarySecurityPolicyRequest setClusters(String clusters) {
        this.clusters = clusters;
        return this;
    }
    public String getClusters() {
        return this.clusters;
    }

    public ModifyBinarySecurityPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyBinarySecurityPolicyRequest setPolicy(String policy) {
        this.policy = policy;
        return this;
    }
    public String getPolicy() {
        return this.policy;
    }

    public ModifyBinarySecurityPolicyRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public ModifyBinarySecurityPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ModifyBinarySecurityPolicyRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifyBinarySecurityPolicyRequest setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
        return this;
    }
    public String getSourceIp() {
        return this.sourceIp;
    }

    public ModifyBinarySecurityPolicyRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
