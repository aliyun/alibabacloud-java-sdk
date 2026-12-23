// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomAsset extends TeaModel {
    /**
     * <p>资产在 Clean Room 内的别名，在同一参与方内唯一，匹配 [a-z][a-z0-9_]{0,63}。</p>
     * 
     * <strong>example:</strong>
     * <p>users</p>
     */
    @NameInMap("alias")
    public String alias;

    /**
     * <p>是否授权源表全部列（true 表示全部列，false 表示仅授权指定列子集）。</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("allColumns")
    public Boolean allColumns;

    /**
     * <p>资产唯一标识，由服务端生成，格式为 crd- 加 UUID。</p>
     * 
     * <strong>example:</strong>
     * <p>crd-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("assetId")
    public String assetId;

    /**
     * <p>资产对象类型，当前取值：TABLE。</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("assetType")
    public String assetType;

    /**
     * <p>资产可见范围版本号，从 1 开始，每次变更可见列或源表 schema 后递增；修改资产可见列时需传入该值作为乐观锁。</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("assetVersion")
    public Integer assetVersion;

    /**
     * <p>资产所属 Clean Room 的 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>cr-123e4567-e89b-12d3-a456-426614174000</p>
     */
    @NameInMap("cleanRoomId")
    public String cleanRoomId;

    /**
     * <p>授权给 Clean Room 可见的列名称与数据类型列表。</p>
     */
    @NameInMap("columns")
    public java.util.List<CleanRoomAssetColumn> columns;

    /**
     * <p>资产注册时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>注册该资产的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("createdBy")
    public String createdBy;

    /**
     * <p>资产的数据等级，当前取值：L1。</p>
     * 
     * <strong>example:</strong>
     * <p>L1</p>
     */
    @NameInMap("dataLevel")
    public String dataLevel;

    /**
     * <p>注册该资产的参与方别名。</p>
     * 
     * <strong>example:</strong>
     * <p>partner_a</p>
     */
    @NameInMap("ownerAlias")
    public String ownerAlias;

    /**
     * <p>源表所属 DLF Paimon catalog ID，仅对资产所有方返回，对其他参与方隐藏。</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("sourceCatalogId")
    public String sourceCatalogId;

    /**
     * <p>源表所属数据库名称，仅对资产所有方返回，对其他参与方隐藏。</p>
     * 
     * <strong>example:</strong>
     * <p>analytics_db</p>
     */
    @NameInMap("sourceDatabaseName")
    public String sourceDatabaseName;

    /**
     * <p>源表名称，仅对资产所有方返回，对其他参与方隐藏。</p>
     * 
     * <strong>example:</strong>
     * <p>user_profiles</p>
     */
    @NameInMap("sourceTableName")
    public String sourceTableName;

    /**
     * <p>资产当前状态，取值：ACTIVE。</p>
     * 
     * <strong>example:</strong>
     * <p>ACTIVE</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>资产最近一次更新时间，Unix 毫秒时间戳。</p>
     * 
     * <strong>example:</strong>
     * <p>1735693200000</p>
     */
    @NameInMap("updatedAt")
    public Long updatedAt;

    /**
     * <p>最近一次更新该资产的调用方主体 ARN。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:root</p>
     */
    @NameInMap("updatedBy")
    public String updatedBy;

    public static CleanRoomAsset build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomAsset self = new CleanRoomAsset();
        return TeaModel.build(map, self);
    }

    public CleanRoomAsset setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public CleanRoomAsset setAllColumns(Boolean allColumns) {
        this.allColumns = allColumns;
        return this;
    }
    public Boolean getAllColumns() {
        return this.allColumns;
    }

    public CleanRoomAsset setAssetId(String assetId) {
        this.assetId = assetId;
        return this;
    }
    public String getAssetId() {
        return this.assetId;
    }

    public CleanRoomAsset setAssetType(String assetType) {
        this.assetType = assetType;
        return this;
    }
    public String getAssetType() {
        return this.assetType;
    }

    public CleanRoomAsset setAssetVersion(Integer assetVersion) {
        this.assetVersion = assetVersion;
        return this;
    }
    public Integer getAssetVersion() {
        return this.assetVersion;
    }

    public CleanRoomAsset setCleanRoomId(String cleanRoomId) {
        this.cleanRoomId = cleanRoomId;
        return this;
    }
    public String getCleanRoomId() {
        return this.cleanRoomId;
    }

    public CleanRoomAsset setColumns(java.util.List<CleanRoomAssetColumn> columns) {
        this.columns = columns;
        return this;
    }
    public java.util.List<CleanRoomAssetColumn> getColumns() {
        return this.columns;
    }

    public CleanRoomAsset setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CleanRoomAsset setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }
    public String getCreatedBy() {
        return this.createdBy;
    }

    public CleanRoomAsset setDataLevel(String dataLevel) {
        this.dataLevel = dataLevel;
        return this;
    }
    public String getDataLevel() {
        return this.dataLevel;
    }

    public CleanRoomAsset setOwnerAlias(String ownerAlias) {
        this.ownerAlias = ownerAlias;
        return this;
    }
    public String getOwnerAlias() {
        return this.ownerAlias;
    }

    public CleanRoomAsset setSourceCatalogId(String sourceCatalogId) {
        this.sourceCatalogId = sourceCatalogId;
        return this;
    }
    public String getSourceCatalogId() {
        return this.sourceCatalogId;
    }

    public CleanRoomAsset setSourceDatabaseName(String sourceDatabaseName) {
        this.sourceDatabaseName = sourceDatabaseName;
        return this;
    }
    public String getSourceDatabaseName() {
        return this.sourceDatabaseName;
    }

    public CleanRoomAsset setSourceTableName(String sourceTableName) {
        this.sourceTableName = sourceTableName;
        return this;
    }
    public String getSourceTableName() {
        return this.sourceTableName;
    }

    public CleanRoomAsset setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CleanRoomAsset setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public CleanRoomAsset setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }
    public String getUpdatedBy() {
        return this.updatedBy;
    }

}
