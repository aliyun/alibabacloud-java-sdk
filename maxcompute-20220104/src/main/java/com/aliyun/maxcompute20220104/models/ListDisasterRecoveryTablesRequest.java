// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListDisasterRecoveryTablesRequest extends TeaModel {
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
     * <p>The region ID. If you do not specify this parameter, the region of the current request is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The schema name for exact filtering. If this parameter is omitted or left empty, tables are not filtered by schema.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    /**
     * <p>The table name for exact filtering. If this parameter is omitted or left empty, tables are not filtered by table name.</p>
     * 
     * <strong>example:</strong>
     * <p>sales_detail</p>
     */
    @NameInMap("tableName")
    public String tableName;

    public static ListDisasterRecoveryTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDisasterRecoveryTablesRequest self = new ListDisasterRecoveryTablesRequest();
        return TeaModel.build(map, self);
    }

    public ListDisasterRecoveryTablesRequest setPageNumber(Long pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Long getPageNumber() {
        return this.pageNumber;
    }

    public ListDisasterRecoveryTablesRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public ListDisasterRecoveryTablesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListDisasterRecoveryTablesRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

    public ListDisasterRecoveryTablesRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
