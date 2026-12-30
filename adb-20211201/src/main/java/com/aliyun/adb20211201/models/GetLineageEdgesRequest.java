// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageEdgesRequest extends TeaModel {
    /**
     * <p>The ID of the AnalyticDB for MySQL Data Lakehouse Edition cluster for which you want to query lineage information.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>amv-bp1d8lbdj22rx****</p>
     */
    @NameInMap("DBClusterId")
    public String DBClusterId;

    /**
     * <p>The query direction. Default value: BOTH. This value queries both direct upstream and downstream relationships.</p>
     * 
     * <strong>example:</strong>
     * <p>BOTH</p>
     */
    @NameInMap("Direction")
    public String direction;

    /**
     * <p>The canonical physical identifier of the lineage object. You can call the GetLineageObjectName operation to obtain this identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE.adb.123456</p>
     */
    @NameInMap("ObjectName")
    public String objectName;

    /**
     * <p>The time range in seconds within which lineage events occurred. The value must be a positive integer, including the start time. If this parameter is not specified, all recorded direct relationships are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>604800</p>
     */
    @NameInMap("RecentSeconds")
    public Long recentSeconds;

    /**
     * <p>The ID of the region where the target cluster is deployed. You can call the DescribeRegions operation to query supported regions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetLineageEdgesRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLineageEdgesRequest self = new GetLineageEdgesRequest();
        return TeaModel.build(map, self);
    }

    public GetLineageEdgesRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public GetLineageEdgesRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public GetLineageEdgesRequest setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }
    public String getObjectName() {
        return this.objectName;
    }

    public GetLineageEdgesRequest setRecentSeconds(Long recentSeconds) {
        this.recentSeconds = recentSeconds;
        return this;
    }
    public Long getRecentSeconds() {
        return this.recentSeconds;
    }

    public GetLineageEdgesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
