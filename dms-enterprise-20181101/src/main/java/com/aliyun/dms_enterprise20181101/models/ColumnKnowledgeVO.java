// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ColumnKnowledgeVO extends TeaModel {
    /**
     * <p>The business knowledge content of the column.</p>
     * 
     * <strong>example:</strong>
     * <p>Uniquely identifies an order</p>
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
     * <p>Specifies whether the column is auto-incremented. Valid values:</p>
     * <ul>
     * <li>true: The column is auto-incremented.</li>
     * <li>false: The column is not auto-incremented.</li>
     * </ul>
     */
    @NameInMap("AutoIncrement")
    public Boolean autoIncrement;

    /**
     * <p>The ID of the column in DMS.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("ColumnId")
    public Long columnId;

    /**
     * <p>The key type of the column. Valid values:</p>
     * <ul>
     * <li>PRIMARY: Primary key.</li>
     * <li>UNIQUE: Unique key.</li>
     * <li>INDEX: Index column.</li>
     * <li>FOREIGN: Foreign key.
     * If the column has multiple key attributes, the value is returned based on the preceding priority order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PRIMARY</p>
     */
    @NameInMap("ColumnKeyType")
    public String columnKeyType;

    /**
     * <p>The name of the column.</p>
     * 
     * <strong>example:</strong>
     * <p>order_id</p>
     */
    @NameInMap("ColumnName")
    public String columnName;

    /**
     * <p>The data type of the column, including the length or precision of the type.</p>
     * 
     * <strong>example:</strong>
     * <p>bigint</p>
     */
    @NameInMap("ColumnType")
    public String columnType;

    /**
     * <p>The column comment in the table creation statement.</p>
     * 
     * <strong>example:</strong>
     * <p>Order number</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The knowledge popularity level. A value of 0 indicates no popularity score. Values from 1 to 5 indicate popularity levels from low to high.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("HotLevel")
    public Integer hotLevel;

    /**
     * <p>The knowledge level. This level is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Level")
    public Integer level;

    /**
     * <p>The knowledge status. Valid values:</p>
     * <ul>
     * <li>to_completed: Pending completion.</li>
     * <li>to_verify: Pending verification.</li>
     * <li>verified: Verified.</li>
     * <li>verify_failed: Verification failed.</li>
     * <li>is_delete: Deleted.</li>
     * <li>unlocked: Unlocked.</li>
     * <li>locked: Locked.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>locked</p>
     */
    @NameInMap("LevelType")
    public String levelType;

    /**
     * <p>Specifies whether the column allows null values. Valid values:</p>
     * <ul>
     * <li>true: Null values are allowed.</li>
     * <li>false: Null values are not allowed.</li>
     * </ul>
     */
    @NameInMap("Nullable")
    public Boolean nullable;

    /**
     * <p>Specifies whether the current user has plaintext access permissions for the column. Valid values:</p>
     * <ul>
     * <li>true: Plaintext access is allowed.</li>
     * <li>false: Plaintext access is not allowed.</li>
     * </ul>
     */
    @NameInMap("Plain")
    public Boolean plain;

    /**
     * <p>The ordinal position of the column in the table definition.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Position")
    public Integer position;

    /**
     * <p>The security level of the column. Valid values:</p>
     * <ul>
     * <li>UNKNOWN: Unknown.</li>
     * <li>INNER: Internal.</li>
     * <li>SENSITIVE: Sensitive.</li>
     * <li>CONFIDENTIAL: Confidential.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>INNER</p>
     */
    @NameInMap("SecurityLevel")
    public String securityLevel;

    /**
     * <p>The ID of the table in DMS.</p>
     * 
     * <strong>example:</strong>
     * <p>1001</p>
     */
    @NameInMap("TableId")
    public Long tableId;

    /**
     * <p>The Chinese business name of the column.</p>
     * 
     * <strong>example:</strong>
     * <p>Order number</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>The sensitivity level identifier of the column configured by the tenant.</p>
     * 
     * <strong>example:</strong>
     * <p>S1</p>
     */
    @NameInMap("UserSensitivityLevel")
    public String userSensitivityLevel;

    public static ColumnKnowledgeVO build(java.util.Map<String, ?> map) throws Exception {
        ColumnKnowledgeVO self = new ColumnKnowledgeVO();
        return TeaModel.build(map, self);
    }

    public ColumnKnowledgeVO setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
        return this;
    }
    public String getAssetDescription() {
        return this.assetDescription;
    }

    public ColumnKnowledgeVO setAssetModifiedGmt(String assetModifiedGmt) {
        this.assetModifiedGmt = assetModifiedGmt;
        return this;
    }
    public String getAssetModifiedGmt() {
        return this.assetModifiedGmt;
    }

    public ColumnKnowledgeVO setAutoIncrement(Boolean autoIncrement) {
        this.autoIncrement = autoIncrement;
        return this;
    }
    public Boolean getAutoIncrement() {
        return this.autoIncrement;
    }

    public ColumnKnowledgeVO setColumnId(Long columnId) {
        this.columnId = columnId;
        return this;
    }
    public Long getColumnId() {
        return this.columnId;
    }

    public ColumnKnowledgeVO setColumnKeyType(String columnKeyType) {
        this.columnKeyType = columnKeyType;
        return this;
    }
    public String getColumnKeyType() {
        return this.columnKeyType;
    }

    public ColumnKnowledgeVO setColumnName(String columnName) {
        this.columnName = columnName;
        return this;
    }
    public String getColumnName() {
        return this.columnName;
    }

    public ColumnKnowledgeVO setColumnType(String columnType) {
        this.columnType = columnType;
        return this;
    }
    public String getColumnType() {
        return this.columnType;
    }

    public ColumnKnowledgeVO setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ColumnKnowledgeVO setHotLevel(Integer hotLevel) {
        this.hotLevel = hotLevel;
        return this;
    }
    public Integer getHotLevel() {
        return this.hotLevel;
    }

    public ColumnKnowledgeVO setLevel(Integer level) {
        this.level = level;
        return this;
    }
    public Integer getLevel() {
        return this.level;
    }

    public ColumnKnowledgeVO setLevelType(String levelType) {
        this.levelType = levelType;
        return this;
    }
    public String getLevelType() {
        return this.levelType;
    }

    public ColumnKnowledgeVO setNullable(Boolean nullable) {
        this.nullable = nullable;
        return this;
    }
    public Boolean getNullable() {
        return this.nullable;
    }

    public ColumnKnowledgeVO setPlain(Boolean plain) {
        this.plain = plain;
        return this;
    }
    public Boolean getPlain() {
        return this.plain;
    }

    public ColumnKnowledgeVO setPosition(Integer position) {
        this.position = position;
        return this;
    }
    public Integer getPosition() {
        return this.position;
    }

    public ColumnKnowledgeVO setSecurityLevel(String securityLevel) {
        this.securityLevel = securityLevel;
        return this;
    }
    public String getSecurityLevel() {
        return this.securityLevel;
    }

    public ColumnKnowledgeVO setTableId(Long tableId) {
        this.tableId = tableId;
        return this;
    }
    public Long getTableId() {
        return this.tableId;
    }

    public ColumnKnowledgeVO setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public ColumnKnowledgeVO setUserSensitivityLevel(String userSensitivityLevel) {
        this.userSensitivityLevel = userSensitivityLevel;
        return this;
    }
    public String getUserSensitivityLevel() {
        return this.userSensitivityLevel;
    }

}
