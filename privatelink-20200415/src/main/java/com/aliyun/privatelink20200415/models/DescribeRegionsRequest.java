// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.privatelink20200415.models;

import com.aliyun.tea.*;

public class DescribeRegionsRequest extends TeaModel {
    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The EPS resource type. The regions supported by PrivateLink vary based on the EPS resource type. You can specify an EPS resource type when you query the regions supported by PrivateLink. Valid values:</p>
     * <ul>
     * <li><p><strong>slb</strong> (default): Classic Load Balancer (CLB) for load balancing.</p>
     * </li>
     * <li><p><strong>alb</strong>: Application Load Balancer (ALB) for load balancing.</p>
     * </li>
     * <li><p><strong>nlb</strong>: Network Load Balancer (NLB) for load balancing.</p>
     * </li>
     * <li><p><strong>gwlb</strong>: Gateway Load Balancer (GWLB) for load balancing.</p>
     * </li>
     * <li><p><strong>ALL</strong>: All the preceding EPS resource types.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>slb</p>
     */
    @NameInMap("ServiceResourceType")
    public String serviceResourceType;

    public static DescribeRegionsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeRegionsRequest self = new DescribeRegionsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeRegionsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeRegionsRequest setServiceResourceType(String serviceResourceType) {
        this.serviceResourceType = serviceResourceType;
        return this;
    }
    public String getServiceResourceType() {
        return this.serviceResourceType;
    }

}
