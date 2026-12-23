// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomOutputDestination extends TeaModel {
    /**
     * <p>创建者账号下托管 Paimon catalog 的 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>创建者账号下目标 Paimon catalog 的名称。</p>
     * 
     * <strong>example:</strong>
     * <p>prod_paimon_catalog</p>
     */
    @NameInMap("catalogName")
    public String catalogName;

    /**
     * <p>目标 Paimon 数据库的 databaseId。</p>
     * 
     * <strong>example:</strong>
     * <p>db-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("databaseId")
    public String databaseId;

    /**
     * <p>目标 Paimon 数据库名称（位于创建者账号内且非 system 库）。</p>
     * 
     * <strong>example:</strong>
     * <p>cleanroom_outputs</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>输出目标类型，当前取值：TABLE。</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("destinationType")
    public String destinationType;

    /**
     * <p>结果表格式，当前固定为 PAIMON。</p>
     * 
     * <strong>example:</strong>
     * <p>PAIMON</p>
     */
    @NameInMap("tableFormat")
    public String tableFormat;

    public static CleanRoomOutputDestination build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomOutputDestination self = new CleanRoomOutputDestination();
        return TeaModel.build(map, self);
    }

    public CleanRoomOutputDestination setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public CleanRoomOutputDestination setCatalogName(String catalogName) {
        this.catalogName = catalogName;
        return this;
    }
    public String getCatalogName() {
        return this.catalogName;
    }

    public CleanRoomOutputDestination setDatabaseId(String databaseId) {
        this.databaseId = databaseId;
        return this;
    }
    public String getDatabaseId() {
        return this.databaseId;
    }

    public CleanRoomOutputDestination setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CleanRoomOutputDestination setDestinationType(String destinationType) {
        this.destinationType = destinationType;
        return this;
    }
    public String getDestinationType() {
        return this.destinationType;
    }

    public CleanRoomOutputDestination setTableFormat(String tableFormat) {
        this.tableFormat = tableFormat;
        return this;
    }
    public String getTableFormat() {
        return this.tableFormat;
    }

}
