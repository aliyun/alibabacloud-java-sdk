// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAssetSpec extends TeaModel {
    /**
     * <p>资产在 Clean Room 内的别名，在同一参与方内唯一，匹配 [a-z][a-z0-9_]{0,63}。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>users</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>显式指定是否授权源表全部列（true 表示全部列且 columns 必须为空；false 表示仅授权 columns 指定的列）。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("allColumns")
    public Boolean allColumns;

    /**
     * <p>要注册的资产对象类型，当前仅支持 TABLE。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("assetType")
    public String assetType;

    /**
     * <p>源表所在的 DLF Paimon catalog ID，必须属于调用方账号且处于 RUNNING 状态的非共享 Paimon catalog。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>授权给 Clean Room 可见的列名子集。传入 allColumns=true 时必须省略或为空；传入 allColumns=false 时必须非空；省略 allColumns 且省略 columns 时默认授权全部列。</p>
     */
    @NameInMap("columns")
    public java.util.List<String> columns;

    /**
     * <p>资产的数据等级，当前仅支持 L1。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>L1</p>
     */
    @NameInMap("dataLevel")
    public String dataLevel;

    /**
     * <p>源表所在的数据库名称。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analytics_db</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>源托管 Paimon 表名称（不支持外表、分支表、SSE-KMS 加密表及含 BLOB 列的表；调用方须具备该表的 SELECT 权限）。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>user_profiles</p>
     */
    @NameInMap("tableName")
    public String tableName;

    public static CleanRoomAssetSpec build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomAssetSpec self = new CleanRoomAssetSpec();
        return TeaModel.build(map, self);
    }

    public CleanRoomAssetSpec setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public CleanRoomAssetSpec setAllColumns(Boolean allColumns) {
        this.allColumns = allColumns;
        return this;
    }
    public Boolean getAllColumns() {
        return this.allColumns;
    }

    public CleanRoomAssetSpec setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }
    public String getAssetType() {
        return this.assetType;
    }

    public CleanRoomAssetSpec setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public CleanRoomAssetSpec setColumns(java.util.List<String> columns) {
        this.columns = columns;
        return this;
    }
    public java.util.List<String> getColumns() {
        return this.columns;
    }

    public CleanRoomAssetSpec setDataLevel(String dataLevel) {
        this.dataLevel = dataLevel;
        return this;
    }
    public String getDataLevel() {
        return this.dataLevel;
    }

    public CleanRoomAssetSpec setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CleanRoomAssetSpec setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

}
