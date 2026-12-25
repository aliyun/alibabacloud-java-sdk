// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TableKnowledgeInfo extends TeaModel {
    /**
     * <p>The usage instructions for the table.</p>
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
     * <p>The column list information.</p>
     */
    @NameInMap("ColumnList")
    public java.util.List<ColumnKnowledgeInfo> columnList;

    /**
     * <p>The table description in the table creation statement.</p>
     * 
     * <strong>example:</strong>
     * <p>Order table</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The knowledge level. It is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Level")
    public Integer level;

    /**
     * <p>The business description of the table, which can be edited by calling EditMetaKnowledgeAsset.</p>
     * 
     * <strong>example:</strong>
     * <p>Stores order business data</p>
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

    public static TableKnowledgeInfo build(java.util.Map<String, ?> map) throws Exception {
        TableKnowledgeInfo self = new TableKnowledgeInfo();
        return TeaModel.build(map, self);
    }

    public TableKnowledgeInfo setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
        return this;
    }
    public String getAssetDescription() {
        return this.assetDescription;
    }

    public TableKnowledgeInfo setAssetModifiedGmt(String assetModifiedGmt) {
        this.assetModifiedGmt = assetModifiedGmt;
        return this;
    }
    public String getAssetModifiedGmt() {
        return this.assetModifiedGmt;
    }

    public TableKnowledgeInfo setColumnList(java.util.List<ColumnKnowledgeInfo> columnList) {
        this.columnList = columnList;
        return this;
    }
    public java.util.List<ColumnKnowledgeInfo> getColumnList() {
        return this.columnList;
    }

    public TableKnowledgeInfo setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public TableKnowledgeInfo setLevel(Integer level) {
        this.level = level;
        return this;
    }
    public Integer getLevel() {
        return this.level;
    }

    public TableKnowledgeInfo setSummary(String summary) {
        this.summary = summary;
        return this;
    }
    public String getSummary() {
        return this.summary;
    }

    public TableKnowledgeInfo setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
