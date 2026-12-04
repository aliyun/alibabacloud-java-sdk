// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteCheckPolicyRequest extends TeaModel {
    /**
     * <p>The array of policies to delete.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PolicyIds")
    public java.util.List<Long> policyIds;

    /**
     * <p>The policy type of the custom check item rule. Valid values:</p>
     * <ul>
     * <li><strong>STANDARD</strong>: standard policy</li>
     * <li><strong>REQUIREMENT</strong>: requirement policy</li>
     * <li><strong>SECTION</strong>: section policy</li>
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

    public static DeleteCheckPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteCheckPolicyRequest self = new DeleteCheckPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteCheckPolicyRequest setPolicyIds(java.util.List<Long> policyIds) {
        this.policyIds = policyIds;
        return this;
    }
    public java.util.List<Long> getPolicyIds() {
        return this.policyIds;
    }

    public DeleteCheckPolicyRequest setPolicyType(String policyType) {
        this.policyType = policyType;
        return this;
    }
    public String getPolicyType() {
        return this.policyType;
    }

    public DeleteCheckPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
