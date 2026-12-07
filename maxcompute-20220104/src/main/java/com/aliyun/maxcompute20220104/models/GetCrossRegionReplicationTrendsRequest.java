// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetCrossRegionReplicationTrendsRequest extends TeaModel {
    /**
     * <p>The ID of the backup region for the replication task. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("backupRegion")
    public String backupRegion;

    /**
     * <p>The end date of the query. This parameter is required. The format is yyyy-MM-dd. The value must be a valid date. If the end date is the same as the start date, the trend records for that day are queried.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-03</p>
     */
    @NameInMap("endDate")
    public String endDate;

    /**
     * <p>The start date of the query. This parameter is required. The format is yyyy-MM-dd. The value must be a valid date and cannot be later than the end date.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01</p>
     */
    @NameInMap("startDate")
    public String startDate;

    /**
     * <p>The ID of the tenant to which the replication task belongs. If this parameter is omitted or an empty string is passed, the tenant ID corresponding to the current request identity is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000000000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static GetCrossRegionReplicationTrendsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCrossRegionReplicationTrendsRequest self = new GetCrossRegionReplicationTrendsRequest();
        return TeaModel.build(map, self);
    }

    public GetCrossRegionReplicationTrendsRequest setBackupRegion(String backupRegion) {
        this.backupRegion = backupRegion;
        return this;
    }
    public String getBackupRegion() {
        return this.backupRegion;
    }

    public GetCrossRegionReplicationTrendsRequest setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public GetCrossRegionReplicationTrendsRequest setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public GetCrossRegionReplicationTrendsRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
