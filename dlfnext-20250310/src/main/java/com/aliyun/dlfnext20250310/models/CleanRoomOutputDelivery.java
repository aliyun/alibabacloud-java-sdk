// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomOutputDelivery extends TeaModel {
    /**
     * <p>结果表所在的创建者 DLF Paimon catalog ID。</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>结果表所在的数据库名称。</p>
     * 
     * <strong>example:</strong>
     * <p>cleanroom_outputs</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>结果交付目标类型，当前取值：TABLE。</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("destinationType")
    public String destinationType;

    /**
     * <p>交付结果表的表格式，当前固定为 PAIMON。</p>
     * 
     * <strong>example:</strong>
     * <p>PAIMON</p>
     */
    @NameInMap("tableFormat")
    public String tableFormat;

    /**
     * <p>DLF 中已发布结果表的 tableId。</p>
     * 
     * <strong>example:</strong>
     * <p>tbl-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("tableId")
    public String tableId;

    /**
     * <p>实际创建的结果表名称（由逻辑输出表名附加本次运行 ID 后缀生成）。</p>
     * 
     * <strong>example:</strong>
     * <p>overlap_summary_crr_123e4567e89b12d3a456426614174000</p>
     */
    @NameInMap("tableName")
    public String tableName;

    public static CleanRoomOutputDelivery build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomOutputDelivery self = new CleanRoomOutputDelivery();
        return TeaModel.build(map, self);
    }

    public CleanRoomOutputDelivery setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public CleanRoomOutputDelivery setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CleanRoomOutputDelivery setDestinationType(String destinationType) {
        this.destinationType = destinationType;
        return this;
    }
    public String getDestinationType() {
        return this.destinationType;
    }

    public CleanRoomOutputDelivery setTableFormat(String tableFormat) {
        this.tableFormat = tableFormat;
        return this;
    }
    public String getTableFormat() {
        return this.tableFormat;
    }

    public CleanRoomOutputDelivery setTableId(String tableId) {
        this.tableId = tableId;
        return this;
    }
    public String getTableId() {
        return this.tableId;
    }

    public CleanRoomOutputDelivery setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
