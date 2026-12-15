// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomOutputDestinationSpec extends TeaModel {
    /**
     * <p>The ID of the non-shared managed Paimon catalog under the creator account. The ID can be up to 64 characters in length. This parameter is required when destinationType is set to TABLE.</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>The name of the existing non-system database in the destination Paimon catalog. The name can be up to 128 characters in length. This parameter is required when destinationType is set to TABLE.</p>
     * 
     * <strong>example:</strong>
     * <p>cleanroom_outputs</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>The output destination type. Currently, only TABLE is supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("destinationType")
    public String destinationType;

    /**
     * <p>The destination table format. Only PAIMON is supported. Default value: PAIMON.</p>
     * 
     * <strong>example:</strong>
     * <p>PAIMON</p>
     */
    @NameInMap("tableFormat")
    public String tableFormat;

    public static CleanRoomOutputDestinationSpec build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomOutputDestinationSpec self = new CleanRoomOutputDestinationSpec();
        return TeaModel.build(map, self);
    }

    public CleanRoomOutputDestinationSpec setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public CleanRoomOutputDestinationSpec setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CleanRoomOutputDestinationSpec setDestinationType(String destinationType) {
        this.destinationType = destinationType;
        return this;
    }
    public String getDestinationType() {
        return this.destinationType;
    }

    public CleanRoomOutputDestinationSpec setTableFormat(String tableFormat) {
        this.tableFormat = tableFormat;
        return this;
    }
    public String getTableFormat() {
        return this.tableFormat;
    }

}
