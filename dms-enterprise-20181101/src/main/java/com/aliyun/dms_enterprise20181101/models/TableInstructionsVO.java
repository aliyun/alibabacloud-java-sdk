// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TableInstructionsVO extends TeaModel {
    /**
     * <p>The creation time of the business knowledge, in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-22 10:00:00</p>
     */
    @NameInMap("AssetCreatedGmt")
    public String assetCreatedGmt;

    /**
     * <p>The usage instructions for the table, derived from the instructions content in the table knowledge parsing result.</p>
     * 
     * <strong>example:</strong>
     * <p>Use order_id to locate orders when querying orders</p>
     */
    @NameInMap("AssetDescription")
    public String assetDescription;

    /**
     * <p>The last modification time of the business knowledge, in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-22 10:30:00</p>
     */
    @NameInMap("AssetModifiedGmt")
    public String assetModifiedGmt;

    /**
     * <p>The database ID in DMS.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("DbId")
    public Integer dbId;

    /**
     * <p>The database type, such as mysql for MySQL.</p>
     * 
     * <strong>example:</strong>
     * <p>mysql</p>
     */
    @NameInMap("DbType")
    public String dbType;

    /**
     * <p>The summary of the business knowledge for the table.</p>
     * 
     * <strong>example:</strong>
     * <p>Order business data</p>
     */
    @NameInMap("Summary")
    public String summary;

    /**
     * <p>The table name.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("TableName")
    public String tableName;

    public static TableInstructionsVO build(java.util.Map<String, ?> map) throws Exception {
        TableInstructionsVO self = new TableInstructionsVO();
        return TeaModel.build(map, self);
    }

    public TableInstructionsVO setAssetCreatedGmt(String assetCreatedGmt) {
        this.assetCreatedGmt = assetCreatedGmt;
        return this;
    }
    public String getAssetCreatedGmt() {
        return this.assetCreatedGmt;
    }

    public TableInstructionsVO setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
        return this;
    }
    public String getAssetDescription() {
        return this.assetDescription;
    }

    public TableInstructionsVO setAssetModifiedGmt(String assetModifiedGmt) {
        this.assetModifiedGmt = assetModifiedGmt;
        return this;
    }
    public String getAssetModifiedGmt() {
        return this.assetModifiedGmt;
    }

    public TableInstructionsVO setDbId(Integer dbId) {
        this.dbId = dbId;
        return this;
    }
    public Integer getDbId() {
        return this.dbId;
    }

    public TableInstructionsVO setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }
    public String getDbType() {
        return this.dbType;
    }

    public TableInstructionsVO setSummary(String summary) {
        this.summary = summary;
        return this;
    }
    public String getSummary() {
        return this.summary;
    }

    public TableInstructionsVO setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
