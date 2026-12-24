// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeClusterResourcesRequest extends TeaModel {
    /**
     * <p>Specifies whether to query the resources created by cluster components. Valid values:</p>
     * <ul>
     * <li><p>true: Queries the resources.</p>
     * </li>
     * <li><p>false: Does not query the resources.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("with_addon_resources")
    public Boolean withAddonResources;

    public static DescribeClusterResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeClusterResourcesRequest self = new DescribeClusterResourcesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeClusterResourcesRequest setWithAddonResources(Boolean withAddonResources) {
        this.withAddonResources = withAddonResources;
        return this;
    }
    public Boolean getWithAddonResources() {
        return this.withAddonResources;
    }

}
