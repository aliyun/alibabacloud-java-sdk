// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class TableResult extends TeaModel {
    /**
     * <p>The ID of the collect sink operator corresponding to the result table.</p>
     * 
     * <strong>example:</strong>
     * <p>7b9d2965-0716-46d3-b0c2-673e245943a2</p>
     */
    @NameInMap("collectSinkOperatorId")
    public String collectSinkOperatorId;

    /**
     * <p>The change information for each row in the result table.</p>
     */
    @NameInMap("rowUpdates")
    public java.util.List<RowUpdate> rowUpdates;

    /**
     * <p>The name of the result table.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("tableName")
    public String tableName;

    public static TableResult build(java.util.Map<String, ?> map) throws Exception {
        TableResult self = new TableResult();
        return TeaModel.build(map, self);
    }

    public TableResult setCollectSinkOperatorId(String collectSinkOperatorId) {
        this.collectSinkOperatorId = collectSinkOperatorId;
        return this;
    }
    public String getCollectSinkOperatorId() {
        return this.collectSinkOperatorId;
    }

    public TableResult setRowUpdates(java.util.List<RowUpdate> rowUpdates) {
        this.rowUpdates = rowUpdates;
        return this;
    }
    public java.util.List<RowUpdate> getRowUpdates() {
        return this.rowUpdates;
    }

    public TableResult setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
