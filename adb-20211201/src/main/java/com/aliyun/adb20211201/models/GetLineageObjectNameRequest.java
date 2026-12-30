// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class GetLineageObjectNameRequest extends TeaModel {
    /**
     * <p>The name of the catalog to which the object belongs. Default value: adb.</p>
     * 
     * <strong>example:</strong>
     * <p>adb</p>
     */
    @NameInMap("Catalog")
    public String catalog;

    /**
     * <p>The name of the column. If specified, the physical identifier of the column is queried. If omitted, the physical identifier of the table or view is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>order_id</p>
     */
    @NameInMap("Column")
    public String column;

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
     * <p>The ID of the region where the target cluster is deployed. You can call the DescribeRegions operation to query supported regions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The name of the database where the table or view resides.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("Schema")
    public String schema;

    /**
     * <p>The name of the table or view.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("Table")
    public String table;

    public static GetLineageObjectNameRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLineageObjectNameRequest self = new GetLineageObjectNameRequest();
        return TeaModel.build(map, self);
    }

    public GetLineageObjectNameRequest setCatalog(String catalog) {
        this.catalog = catalog;
        return this;
    }
    public String getCatalog() {
        return this.catalog;
    }

    public GetLineageObjectNameRequest setColumn(String column) {
        this.column = column;
        return this;
    }
    public String getColumn() {
        return this.column;
    }

    public GetLineageObjectNameRequest setDBClusterId(String DBClusterId) {
        this.DBClusterId = DBClusterId;
        return this;
    }
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    public GetLineageObjectNameRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetLineageObjectNameRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public GetLineageObjectNameRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
