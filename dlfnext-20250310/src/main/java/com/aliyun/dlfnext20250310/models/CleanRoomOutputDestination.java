// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomOutputDestination extends TeaModel {
    /**
     * <p>The ID of the managed Paimon catalog under the creator&quot;s account.</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>The name of the destination Paimon catalog under the creator&quot;s account.</p>
     * 
     * <strong>example:</strong>
     * <p>prod_paimon_catalog</p>
     */
    @NameInMap("catalogName")
    public String catalogName;

    /**
     * <p>The ID of the destination Paimon database.</p>
     * 
     * <strong>example:</strong>
     * <p>db-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("databaseId")
    public String databaseId;

    /**
     * <p>The name of the destination Paimon database, which is located in the creator&quot;s account and is not the system database.</p>
     * 
     * <strong>example:</strong>
     * <p>cleanroom_outputs</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>The output destination type. Valid values: TABLE.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("destinationType")
    public String destinationType;

    /**
     * <p>The result table format. The value is fixed to PAIMON.</p>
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
