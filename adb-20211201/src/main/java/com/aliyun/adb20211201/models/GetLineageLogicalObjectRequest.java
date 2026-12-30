// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageLogicalObjectRequest extends TeaModel {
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
     * <p>The canonical physical identifier of the lineage object. You can call the GetLineageObjectName operation to obtain this identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE_COLUMN.adb.123456.col_1</p>
     */
    @NameInMap("ObjectName")
    public String objectName;

    /**
     * <p>The ID of the region where the cluster is deployed. You can call the DescribeRegions operation to query supported regions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetLineageLogicalObjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLineageLogicalObjectRequest self = new GetLineageLogicalObjectRequest();
        return TeaModel.build(map, self);
    }

    public GetLineageLogicalObjectRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public GetLineageLogicalObjectRequest setObjectName(String objectName) {
        this.objectName = objectName;
        return this;
    }
    public String getObjectName() {
        return this.objectName;
    }

    public GetLineageLogicalObjectRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
