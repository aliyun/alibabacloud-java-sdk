// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class TableSchema extends TeaModel {
    /**
     * <p>The ID of the collection operator corresponding to the result table.</p>
     * 
     * <strong>example:</strong>
     * <p>7b9d2965-0716-46d3-b0c2-673e245943a2</p>
     */
    @NameInMap("collectSinkOperatorId")
    public String collectSinkOperatorId;

    /**
     * <p>The structural information of the result table, such as columns and data types.</p>
     */
    @NameInMap("schema")
    public Schema schema;

    /**
     * <p>The name of the result table.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("tableName")
    public String tableName;

    public static TableSchema build(java.util.Map<String, ?> map) throws Exception {
        TableSchema self = new TableSchema();
        return TeaModel.build(map, self);
    }

    public TableSchema setCollectSinkOperatorId(String collectSinkOperatorId) {
        this.collectSinkOperatorId = collectSinkOperatorId;
        return this;
    }
    public String getCollectSinkOperatorId() {
        return this.collectSinkOperatorId;
    }

    public TableSchema setSchema(Schema schema) {
        this.schema = schema;
        return this;
    }
    public Schema getSchema() {
        return this.schema;
    }

    public TableSchema setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
