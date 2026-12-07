// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListCrossRegionRepTablesRequest extends TeaModel {
    /**
     * <p>The ID of the backup region for the replication task. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shenzhen</p>
     */
    @NameInMap("backupRegion")
    public String backupRegion;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Long pageNumber;

    /**
     * <p>The maximum number of tables to return per page. Default value: 10. The value must be greater than 0. If the value exceeds 50, it is processed as 50.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The name of the schema to which the table belongs. The match is performed based on the full name. If this parameter is omitted or an empty string is passed, tables are not filtered by schema.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    /**
     * <p>The name of the table. The match is performed based on the full name. If this parameter is omitted or an empty string is passed, tables are not filtered by table name.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_detail</p>
     */
    @NameInMap("tableName")
    public String tableName;

    /**
     * <p>The ID of the tenant to which the replication task belongs. If this parameter is omitted or an empty string is passed, the tenant ID corresponding to the current request identity is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1000000000000000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static ListCrossRegionRepTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCrossRegionRepTablesRequest self = new ListCrossRegionRepTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListCrossRegionRepTablesRequest setBackupRegion(String backupRegion) {
        this.backupRegion = backupRegion;
        return this;
    }
    public String getBackupRegion() {
        return this.backupRegion;
    }

    public ListCrossRegionRepTablesRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListCrossRegionRepTablesRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListCrossRegionRepTablesRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

    public ListCrossRegionRepTablesRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public ListCrossRegionRepTablesRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
