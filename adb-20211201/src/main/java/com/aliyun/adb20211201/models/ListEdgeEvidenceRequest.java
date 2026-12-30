// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class ListEdgeEvidenceRequest extends TeaModel {
    /**
     * <p>The pagination cursor. Do not specify this parameter for the first query. For subsequent queries, specify the NextProcessId returned from the previous page. The result does not include the evidence corresponding to the cursor.</p>
     * 
     * <strong>example:</strong>
     * <p>202608061300000000</p>
     */
    @NameInMap("AfterProcessId")
    public String afterProcessId;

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
     * <p>The maximum number of evidence records to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the region where the target cluster resides. You can call DescribeRegions to query supported regions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The canonical physical identifier of the source object. Use the SourceObjectName and TargetObjectName of the same relationship returned by GetLineageEdges.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE.adb.123456</p>
     */
    @NameInMap("SourceObjectName")
    public String sourceObjectName;

    /**
     * <p>The canonical physical identifier of the target object. The source object points to the target object. Keep the direction consistent when you query the lineage.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE.adb.654321</p>
     */
    @NameInMap("TargetObjectName")
    public String targetObjectName;

    public static ListEdgeEvidenceRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEdgeEvidenceRequest self = new ListEdgeEvidenceRequest();
        return TeaModel.build(map, self);
    }

    public ListEdgeEvidenceRequest setAfterProcessId(String afterProcessId) {
        this.afterProcessId = afterProcessId;
        return this;
    }
    public String getAfterProcessId() {
        return this.afterProcessId;
    }

    public ListEdgeEvidenceRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public ListEdgeEvidenceRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListEdgeEvidenceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListEdgeEvidenceRequest setSourceObjectName(String sourceObjectName) {
        this.sourceObjectName = sourceObjectName;
        return this;
    }
    public String getSourceObjectName() {
        return this.sourceObjectName;
    }

    public ListEdgeEvidenceRequest setTargetObjectName(String targetObjectName) {
        this.targetObjectName = targetObjectName;
        return this;
    }
    public String getTargetObjectName() {
        return this.targetObjectName;
    }

}
