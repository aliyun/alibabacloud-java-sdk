// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class DescribeOpenSearchTopologyRequest extends TeaModel {
    /**
     * <p>The ID of the Search instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pxs-bjr1a2b3c4d5e6</p>
     */
    @NameInMap("DBInstanceName")
    public String DBInstanceName;

    /**
     * <p>The end time for the historical topology query. Specify this parameter together with StartTime, and ensure it is later than StartTime. Use UTC time in the yyyy-MM-ddTHH:mm:ssZ format. Seconds can be omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-26T02:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The region ID of the Search instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time for the historical topology query. Specify this parameter together with EndTime, and ensure it is earlier than EndTime. Use UTC time in the yyyy-MM-ddTHH:mm:ssZ format. Seconds can be omitted.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-26T01:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static DescribeOpenSearchTopologyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeOpenSearchTopologyRequest self = new DescribeOpenSearchTopologyRequest();
        return TeaModel.build(map, self);
    }

    public DescribeOpenSearchTopologyRequest setDBInstanceName(String DBInstanceName) {
        this.DBInstanceName = DBInstanceName;
        return this;
    }
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    public DescribeOpenSearchTopologyRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public DescribeOpenSearchTopologyRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeOpenSearchTopologyRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
