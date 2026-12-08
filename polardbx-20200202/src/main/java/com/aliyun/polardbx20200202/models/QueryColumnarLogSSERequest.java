// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardbx20200202.models;

import com.aliyun.tea.*;

public class QueryColumnarLogSSERequest extends TeaModel {
    /**
     * <p>The ID of the PolarDB-X instance for which you want to query the column store audit logs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pxc-********</p>
     */
    @NameInMap("DBInstanceName")
    public String DBInstanceName;

    /**
     * <p>The maximum number of result rows to return for this request. Valid values: 1 to 10000. If this parameter is not specified, the SQL statement submitted by the caller is not additionally restricted, but it is still subject to the server-side Server-Sent Events (SSE) limit of 10,000 rows and the top-level LIMIT clause in the SQL statement.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("MaxResultRows")
    public Long maxResultRows;

    /**
     * <p>The region ID. It must be the same as the region where the SQLQuery service is deployed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The read-only query statement to be executed. Only a single MySQL SELECT statement is supported. The queried table must be fully qualified in the polardbx_sls.<table_name> format. Only the following tables are supported: polardbx_sls.polardbx_log (kernel logs), polardbx_sls.slow_detail_log (slow query logs), polardbx_sls.slow_trans_log (slow transaction logs), and polardbx_sls.sql_audit_log (audit logs). Multi-statements, write operations, locks, user variables, dynamic placeholders, and reserved hints are not supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SELECT * FROM polardbx_sls.sql_audit_log LIMIT 100</p>
     */
    @NameInMap("SQL")
    public String SQL;

    public static QueryColumnarLogSSERequest build(java.util.Map<String, ?> map) throws Exception {
        QueryColumnarLogSSERequest self = new QueryColumnarLogSSERequest();
        return TeaModel.build(map, self);
    }

    public QueryColumnarLogSSERequest setDBInstanceName(String DBInstanceName) {
        this.DBInstanceName = DBInstanceName;
        return this;
    }
    public String getDBInstanceName() {
        return this.DBInstanceName;
    }

    public QueryColumnarLogSSERequest setMaxResultRows(Long maxResultRows) {
        this.maxResultRows = maxResultRows;
        return this;
    }
    public Long getMaxResultRows() {
        return this.maxResultRows;
    }

    public QueryColumnarLogSSERequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public QueryColumnarLogSSERequest setSQL(String SQL) {
        this.SQL = SQL;
        return this;
    }
    public String getSQL() {
        return this.SQL;
    }

}
