// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class DescribeApsProgressRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>amv-******</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The data link task ID. Before calling this operation, create and start an ADB cluster by calling CreateDBCluster, and configure the RAM service-linked role required for APS. Then, create a data source by calling CreateApsDatasoure and create a workload by calling CreateApsHiveJob or CreateApsSlsADBJob. The ID returned in the Data field of the response is the value of this parameter, in the format of aps-aa11111aa1aa1a1a.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>aps-******</p>
     */
    @NameInMap("WorkloadId")
    public String workloadId;

    public static DescribeApsProgressRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeApsProgressRequest self = new DescribeApsProgressRequest();
        return TeaModel.build(map, self);
    }

    public DescribeApsProgressRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public DescribeApsProgressRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeApsProgressRequest setWorkloadId(String workloadId) {
        this.workloadId = workloadId;
        return this;
    }
    public String getWorkloadId() {
        return this.workloadId;
    }

}
