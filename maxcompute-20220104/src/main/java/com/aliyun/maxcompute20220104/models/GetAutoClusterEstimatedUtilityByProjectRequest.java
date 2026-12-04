// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterEstimatedUtilityByProjectRequest extends TeaModel {
    /**
     * <p>The date of the analysis batch, in the yyyyMMdd format. If this parameter is not specified, the latest batch of the corresponding dataset is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20251123</p>
     */
    @NameInMap("date")
    public String date;

    /**
     * <p>The name of the schema to which the table belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("schema")
    public String schema;

    /**
     * <p>The name of the MaxCompute table.</p>
     * 
     * <strong>example:</strong>
     * <p>order_detail</p>
     */
    @NameInMap("table")
    public String table;

    public static GetAutoClusterEstimatedUtilityByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterEstimatedUtilityByProjectRequest self = new GetAutoClusterEstimatedUtilityByProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterEstimatedUtilityByProjectRequest setDate(String date) {
        this.date = date;
        return this;
    }
    public String getDate() {
        return this.date;
    }

    public GetAutoClusterEstimatedUtilityByProjectRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public GetAutoClusterEstimatedUtilityByProjectRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
