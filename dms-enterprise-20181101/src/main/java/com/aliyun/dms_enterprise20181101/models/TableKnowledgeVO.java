// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class TableKnowledgeVO extends TeaModel {
    /**
     * <p>The creation time of the business knowledge. The format is yyyy-MM-dd HH:mm:ss.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-10-22 10:00:00</p>
     */
    @NameInMap("AssetCreatedGmt")
    public String assetCreatedGmt;

    /**
     * <p>The business knowledge content of the table.</p>
     * 
     * <strong>example:</strong>
     * <p>Stores orders and their associated business information</p>
     */
    @NameInMap("AssetDescription")
    public String assetDescription;

    /**
     * <p>The last modification time of the business knowledge. The format is yyyy-MM-dd HH:mm:ss.</p>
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
     * <p>The database name.</p>
     * 
     * <strong>example:</strong>
     * <p>business_db</p>
     */
    @NameInMap("DbName")
    public String dbName;

    /**
     * <p>The database type. For example, mysql indicates MySQL.</p>
     * 
     * <strong>example:</strong>
     * <p>mysql</p>
     */
    @NameInMap("DbType")
    public String dbType;

    /**
     * <p>The table comment in the CREATE TABLE statement.</p>
     * 
     * <strong>example:</strong>
     * <p>Order table</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The environment type of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>product</p>
     */
    @NameInMap("EnvType")
    public String envType;

    /**
     * <p>The knowledge popularity level. A value of 0 indicates that no popularity score is available. Values from 1 to 5 indicate popularity levels from low to high.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("HotLevel")
    public Integer hotLevel;

    /**
     * <p>The instance ID in DMS.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("InstanceId")
    public Integer instanceId;

    /**
     * <p>The instance name.</p>
     * 
     * <strong>example:</strong>
     * <p>Business database instance</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The knowledge level. This parameter is used to distinguish the generation, confirmation, and lock statuses of the knowledge. A value greater than 3 indicates the locked status.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Level")
    public Integer level;

    /**
     * <p>The knowledge status. Valid values:</p>
     * <ul>
     * <li>to_completed: To be supplemented.</li>
     * <li>to_verify: To be verified.</li>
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
     * <p>Specifies whether the table is a logical table. Valid values:</p>
     * <ul>
     * <li>true: The table is a logical table.</li>
     * <li>false: The table is a physical table.</li>
     * </ul>
     */
    @NameInMap("Logic")
    public Boolean logic;

    /**
     * <p>The number of rows in the table.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("NumRows")
    public Long numRows;

    /**
     * <p>The schema name of the database.</p>
     * 
     * <strong>example:</strong>
     * <p>business_db</p>
     */
    @NameInMap("SchemaName")
    public String schemaName;

    /**
     * <p>The storage capacity of the table. Unit: MB.</p>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("Size")
    public Long size;

    /**
     * <p>The summary of the business knowledge for the table.</p>
     * 
     * <strong>example:</strong>
     * <p>Order business data</p>
     */
    @NameInMap("Summary")
    public String summary;

    /**
     * <p>The table ID in DMS.</p>
     * 
     * <strong>example:</strong>
     * <p>1001</p>
     */
    @NameInMap("TableId")
    public Long tableId;

    /**
     * <p>The table name.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("TableName")
    public String tableName;

    /**
     * <p>The business title of the table.</p>
     * 
     * <strong>example:</strong>
     * <p>Order information</p>
     */
    @NameInMap("Title")
    public String title;

    public static TableKnowledgeVO build(java.util.Map<String, ?> map) throws Exception {
        TableKnowledgeVO self = new TableKnowledgeVO();
        return TeaModel.build(map, self);
    }

    public TableKnowledgeVO setAssetCreatedGmt(String assetCreatedGmt) {
        this.assetCreatedGmt = assetCreatedGmt;
        return this;
    }
    public String getAssetCreatedGmt() {
        return this.assetCreatedGmt;
    }

    public TableKnowledgeVO setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
        return this;
    }
    public String getAssetDescription() {
        return this.assetDescription;
    }

    public TableKnowledgeVO setAssetModifiedGmt(String assetModifiedGmt) {
        this.assetModifiedGmt = assetModifiedGmt;
        return this;
    }
    public String getAssetModifiedGmt() {
        return this.assetModifiedGmt;
    }

    public TableKnowledgeVO setDbId(Integer dbId) {
        this.dbId = dbId;
        return this;
    }
    public Integer getDbId() {
        return this.dbId;
    }

    public TableKnowledgeVO setDbName(String dbName) {
        this.dbName = dbName;
        return this;
    }
    public String getDbName() {
        return this.dbName;
    }

    public TableKnowledgeVO setDbType(String dbType) {
        this.dbType = dbType;
        return this;
    }
    public String getDbType() {
        return this.dbType;
    }

    public TableKnowledgeVO setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public TableKnowledgeVO setEnvType(String envType) {
        this.envType = envType;
        return this;
    }
    public String getEnvType() {
        return this.envType;
    }

    public TableKnowledgeVO setHotLevel(Integer hotLevel) {
        this.hotLevel = hotLevel;
        return this;
    }
    public Integer getHotLevel() {
        return this.hotLevel;
    }

    public TableKnowledgeVO setInstanceId(Integer instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public Integer getInstanceId() {
        return this.instanceId;
    }

    public TableKnowledgeVO setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public TableKnowledgeVO setLevel(Integer level) {
        this.level = level;
        return this;
    }
    public Integer getLevel() {
        return this.level;
    }

    public TableKnowledgeVO setLevelType(String levelType) {
        this.levelType = levelType;
        return this;
    }
    public String getLevelType() {
        return this.levelType;
    }

    public TableKnowledgeVO setLogic(Boolean logic) {
        this.logic = logic;
        return this;
    }
    public Boolean getLogic() {
        return this.logic;
    }

    public TableKnowledgeVO setNumRows(Long numRows) {
        this.numRows = numRows;
        return this;
    }
    public Long getNumRows() {
        return this.numRows;
    }

    public TableKnowledgeVO setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

    public TableKnowledgeVO setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

    public TableKnowledgeVO setSummary(String summary) {
        this.summary = summary;
        return this;
    }
    public String getSummary() {
        return this.summary;
    }

    public TableKnowledgeVO setTableId(Long tableId) {
        this.tableId = tableId;
        return this;
    }
    public Long getTableId() {
        return this.tableId;
    }

    public TableKnowledgeVO setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public TableKnowledgeVO setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
