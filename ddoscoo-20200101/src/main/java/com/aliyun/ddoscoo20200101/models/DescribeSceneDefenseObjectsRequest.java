// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ddoscoo20200101.models;

import com.aliyun.tea.*;

public class DescribeSceneDefenseObjectsRequest extends TeaModel {
    /**
     * <p>The ID of the policy to query.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/159382.html">DescribeSceneDefensePolicies</a> to query all policy IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>47e07ebd-0ba5-4afc-957b-59d15b90****</p>
     */
    @NameInMap("PolicyId")
    public String policyId;

    /**
     * <p>The ID of the resource group to which the Anti-DDoS Pro or Anti-DDoS Premium instance belongs in Resource Management.</p>
     * <p>If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeSceneDefenseObjectsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSceneDefenseObjectsRequest self = new DescribeSceneDefenseObjectsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSceneDefenseObjectsRequest setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public DescribeSceneDefenseObjectsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
