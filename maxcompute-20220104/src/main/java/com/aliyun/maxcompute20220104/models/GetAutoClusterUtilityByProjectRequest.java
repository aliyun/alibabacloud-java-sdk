// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAutoClusterUtilityByProjectRequest extends TeaModel {
    /**
     * <p>The name of the schema to which the table belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("schema")
    public String schema;

    /**
     * <p>Specifies the scope of benefit statistics. A value of false specifies that the daily benefits from the latest batch of data are retrieved. A value of true specifies that the cumulative benefits after auto-clustering is applied are calculated. Default value: false.</p>
     */
    @NameInMap("sinceCreated")
    public Boolean sinceCreated;

    /**
     * <p>The name of the MaxCompute table.</p>
     * 
     * <strong>example:</strong>
     * <p>order_detail</p>
     */
    @NameInMap("table")
    public String table;

    public static GetAutoClusterUtilityByProjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAutoClusterUtilityByProjectRequest self = new GetAutoClusterUtilityByProjectRequest();
        return TeaModel.build(map, self);
    }

    public GetAutoClusterUtilityByProjectRequest setSchema(String schema) {
        this.schema = schema;
        return this;
    }
    public String getSchema() {
        return this.schema;
    }

    public GetAutoClusterUtilityByProjectRequest setSinceCreated(Boolean sinceCreated) {
        this.sinceCreated = sinceCreated;
        return this;
    }
    public Boolean getSinceCreated() {
        return this.sinceCreated;
    }

    public GetAutoClusterUtilityByProjectRequest setTable(String table) {
        this.table = table;
        return this;
    }
    public String getTable() {
        return this.table;
    }

}
