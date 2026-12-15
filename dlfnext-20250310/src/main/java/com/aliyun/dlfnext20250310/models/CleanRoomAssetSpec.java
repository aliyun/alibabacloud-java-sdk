// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAssetSpec extends TeaModel {
    /**
     * <p>The alias of the asset in the Clean Room. The alias must be unique within the same participant and match the regular expression [a-z][a-z0-9_]{0,63}.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>users</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>Specifies whether to authorize all columns of the source table. Valid values:</p>
     * <ul>
     * <li>true: Authorizes all columns. The columns parameter must be empty.</li>
     * <li>false: Authorizes only the columns specified by the columns parameter.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("allColumns")
    public Boolean allColumns;

    /**
     * <p>The object type of the asset to register. Currently, only TABLE is supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("assetType")
    public String assetType;

    /**
     * <p>The ID of the DLF Paimon catalog where the source table resides. The catalog must belong to the caller&quot;s account, be in the RUNNING state, and be a non-shared Paimon catalog.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>The subset of column names authorized to be visible in the Clean Room. This parameter must be omitted or left empty when allColumns is set to true, and must not be empty when allColumns is set to false. If both allColumns and columns are omitted, all columns are authorized by default.</p>
     */
    @NameInMap("columns")
    public java.util.List<String> columns;

    /**
     * <p>The data security level of the asset. Currently, only L1 is supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>L1</p>
     */
    @NameInMap("dataLevel")
    public String dataLevel;

    /**
     * <p>The name of the database where the source table resides.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analytics_db</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>The name of the source managed Paimon table. External tables, branch tables, SSE-KMS encrypted tables, and tables containing BLOB columns are not supported. The caller must have the SELECT permission on the table.</p>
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
