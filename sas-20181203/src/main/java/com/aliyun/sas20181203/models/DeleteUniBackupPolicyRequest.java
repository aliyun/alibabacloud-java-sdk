// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteUniBackupPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the database anti-ransomware backup policy. You can call the <a href="~~DescribeUniBackupPolicies~~">DescribeUniBackupPolicies</a> operation to query the value of this parameter. This parameter and the <strong>PolicyIds</strong> parameter cannot both be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("PolicyId")
    public Long policyId;

    /**
     * <p>The IDs of the database anti-ransomware backup policies. You can call the <a href="~~DescribeUniBackupPolicies~~">DescribeUniBackupPolicies</a> operation to query the value of this parameter. This parameter and the <strong>PolicyId</strong> parameter cannot both be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>123,124</p>
     */
    @NameInMap("PolicyIds")
    public String policyIds;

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

    public static DeleteUniBackupPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteUniBackupPolicyRequest self = new DeleteUniBackupPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteUniBackupPolicyRequest setPolicyId(Long policyId) {
        this.policyId = policyId;
        return this;
    }
    public Long getPolicyId() {
        return this.policyId;
    }

    public DeleteUniBackupPolicyRequest setPolicyIds(String policyIds) {
        this.policyIds = policyIds;
        return this;
    }
    public String getPolicyIds() {
        return this.policyIds;
    }

    public DeleteUniBackupPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
