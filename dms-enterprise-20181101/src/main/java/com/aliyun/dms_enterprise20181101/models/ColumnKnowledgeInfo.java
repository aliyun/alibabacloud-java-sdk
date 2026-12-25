// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ColumnKnowledgeInfo extends TeaModel {
    /**
     * <p>The business knowledge content of the field, which can be edited by calling EditMetaKnowledgeAsset.</p>
     * 
     * <strong>example:</strong>
     * <p>Uniquely identifies an order</p>
     */
    @NameInMap("AssetDescription")
    public String assetDescription;

    /**
     * <p>The time when the business knowledge was last modified, in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-22 10:30:00</p>
     */
    @NameInMap("AssetModifiedGmt")
    public String assetModifiedGmt;

    /**
     * <p>The name of the field.</p>
     * 
     * <strong>example:</strong>
     * <p>order_id</p>
     */
    @NameInMap("ColumnName")
    public String columnName;

    /**
     * <p>The data type of the field, including its length or precision.</p>
     * 
     * <strong>example:</strong>
     * <p>bigint</p>
     */
    @NameInMap("ColumnType")
    public String columnType;

    /**
     * <p>The field description in the table creation statement.</p>
     * 
     * <strong>example:</strong>
     * <p>Order ID</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The knowledge level, which is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Level")
    public Integer level;

    /**
     * <p>The ordinal position of the field in the table definition.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Position")
    public Integer position;

    public static ColumnKnowledgeInfo build(java.util.Map<String, ?> map) throws Exception {
        ColumnKnowledgeInfo self = new ColumnKnowledgeInfo();
        return TeaModel.build(map, self);
    }

    public ColumnKnowledgeInfo setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
        return this;
    }
    public String getAssetDescription() {
        return this.assetDescription;
    }

    public ColumnKnowledgeInfo setAssetModifiedGmt(String assetModifiedGmt) {
        this.assetModifiedGmt = assetModifiedGmt;
        return this;
    }
    public String getAssetModifiedGmt() {
        return this.assetModifiedGmt;
    }

    public ColumnKnowledgeInfo setColumnName(String columnName) {
        this.columnName = columnName;
        return this;
    }
    public String getColumnName() {
        return this.columnName;
    }

    public ColumnKnowledgeInfo setColumnType(String columnType) {
        this.columnType = columnType;
        return this;
    }
    public String getColumnType() {
        return this.columnType;
    }

    public ColumnKnowledgeInfo setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ColumnKnowledgeInfo setLevel(Integer level) {
        this.level = level;
        return this;
    }
    public Integer getLevel() {
        return this.level;
    }

    public ColumnKnowledgeInfo setPosition(Integer position) {
        this.position = position;
        return this;
    }
    public Integer getPosition() {
        return this.position;
    }

}
