// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListCrossRegionReplicationsRequest extends TeaModel {
    /**
     * <p>The ID of the backup region. If this parameter is omitted or left empty, the query scope includes all backup regions that meet the other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("backupRegion")
    public String backupRegion;

    /**
     * <p>A legacy compatibility parameter. You can omit this parameter. Passing a value for this parameter does not change the query start point. Use pageNumber to specify the page number.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("marker")
    public Long marker;

    /**
     * <p>A legacy compatibility parameter. You can omit this parameter. Passing a value for this parameter does not change the number of entries per page. Use pageSize to specify the number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxItem")
    public Long maxItem;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The maximum number of tasks to return per page. Default value: 10. The value must be greater than 0. If the value exceeds 50, it is processed as 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The name of the source MaxCompute project. The name is matched exactly. If this parameter is omitted or left empty, the query scope includes all projects that meet the other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>example_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The tenant ID, which is used to filter the replication tasks of the tenant. If this parameter is omitted or left empty, the tenant ID corresponding to the current request identity is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000000000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static ListCrossRegionReplicationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCrossRegionReplicationsRequest self = new ListCrossRegionReplicationsRequest();
        return TeaModel.build(map, self);
    }

    public ListCrossRegionReplicationsRequest setBackupRegion(String backupRegion) {
        this.backupRegion = backupRegion;
        return this;
    }
    public String getBackupRegion() {
        return this.backupRegion;
    }

    public ListCrossRegionReplicationsRequest setMarker(Long marker) {
        this.marker = marker;
        return this;
    }
    public Long getMarker() {
        return this.marker;
    }

    public ListCrossRegionReplicationsRequest setMaxItem(Long maxItem) {
        this.maxItem = maxItem;
        return this;
    }
    public Long getMaxItem() {
        return this.maxItem;
    }

    public ListCrossRegionReplicationsRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListCrossRegionReplicationsRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListCrossRegionReplicationsRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ListCrossRegionReplicationsRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
