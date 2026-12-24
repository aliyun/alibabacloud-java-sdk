// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeHybridProxyPolicyRequest extends TeaModel {
    /**
     * <p>The name of the proxy cluster. You can view the cluster name in the console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-idc</p>
     */
    @NameInMap("ClusterName")
    public String clusterName;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeHybridProxyPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeHybridProxyPolicyRequest self = new DescribeHybridProxyPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DescribeHybridProxyPolicyRequest setClusterName(String clusterName) {
        this.clusterName = clusterName;
        return this;
    }
    public String getClusterName() {
        return this.clusterName;
    }

    public DescribeHybridProxyPolicyRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
