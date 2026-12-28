// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class AgenticResourceOwner extends TeaModel {
    /**
     * <p>实例别名，来自资源所属 Catalog 的展示属性，仅用于前端展示，与数据权限列表对齐。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
     * 
     * <strong>example:</strong>
     * <p>生产库</p>
     */
    @NameInMap("CatalogAlias")
    public String catalogAlias;

    /**
     * <p>实例数据源类型，仅用于前端展示。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
     * 
     * <strong>example:</strong>
     * <p>MYSQL</p>
     */
    @NameInMap("CatalogDataSourceType")
    public String catalogDataSourceType;

    /**
     * <p>实例环境类型，仅用于前端展示。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
     * 
     * <strong>example:</strong>
     * <p>prod</p>
     */
    @NameInMap("CatalogEnvType")
    public String catalogEnvType;

    /**
     * <p>实例 host，仅用于前端展示；内置示例数据源会脱敏为 ******。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
     * 
     * <strong>example:</strong>
     * <p>rm-xxxxxxxx.mysql.rds.aliyuncs.com</p>
     */
    @NameInMap("CatalogHost")
    public String catalogHost;

    /**
     * <p>实例 port，仅用于前端展示；内置示例数据源会脱敏为 ******。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
     * 
     * <strong>example:</strong>
     * <p>3306</p>
     */
    @NameInMap("CatalogPort")
    public String catalogPort;

    /**
     * <p>资源所属 Catalog 的 uuid</p>
     * 
     * <strong>example:</strong>
     * <p>mc-HZ-5d9fbt8wW4AnGZNddXg4f</p>
     */
    @NameInMap("CatalogUuid")
    public String catalogUuid;

    /**
     * <p>资源所属实例数据源 uuid，仅用于前端展示与实例定位，非敏感连接信息不脱敏。仅「我的资产 / 负责的资源」查询场景回填，其余场景为 null</p>
     * 
     * <strong>example:</strong>
     * <p>dsc-HZ-3f2b9a7c1d</p>
     */
    @NameInMap("DataSourceUuid")
    public String dataSourceUuid;

    /**
     * <p>库限定名，仅 ResourceType=DATABASE 且下游回填时有值，便于前端直接展示。MySQL 系为库名本身，PostgreSQL / SQL Server 系为 库名.Schema 名</p>
     * 
     * <strong>example:</strong>
     * <p>finance.public</p>
     */
    @NameInMap("DatabaseQualifiedName")
    public String databaseQualifiedName;

    /**
     * <p>库 uuid，仅 ResourceType=DATABASE 时有值</p>
     * 
     * <strong>example:</strong>
     * <p>md-HZ-vXR1ezNGjiDjiV13Gos1N</p>
     */
    @NameInMap("DatabaseUuid")
    public String databaseUuid;

    /**
     * <p>登记该归属关系的操作人主体 id。查「我的资产」场景下游不返回该字段，为 null</p>
     * 
     * <strong>example:</strong>
     * <p>usr_6ieggks7zuy6gpfdmgzsjdso</p>
     */
    @NameInMap("GrantBy")
    public String grantBy;

    /**
     * <p>归属来源渠道。CONSOLE=控制台人工登记；其余值由系统内建归属写入。查「我的资产」场景下游不返回该字段，为 null</p>
     * 
     * <strong>example:</strong>
     * <p>CONSOLE</p>
     */
    @NameInMap("GrantFrom")
    public String grantFrom;

    /**
     * <p>Owner 主体 id（usr_ / agt_ 前缀的网关内部主体 id，非阿里云 uid）</p>
     * 
     * <strong>example:</strong>
     * <p>usr_wlwp5a7uruanebg5bbdqqf5n</p>
     */
    @NameInMap("OwnerPrincipalId")
    public String ownerPrincipalId;

    /**
     * <p>Owner 主体类型。USER=人类用户；AGENT=托管 Agent</p>
     * 
     * <strong>example:</strong>
     * <p>USER</p>
     */
    @NameInMap("OwnerPrincipalType")
    public String ownerPrincipalType;

    /**
     * <p>归属层级。INSTANCE=实例级归属（坐标只有 CatalogUuid）；DATABASE=库级归属（坐标为 CatalogUuid + DatabaseUuid）</p>
     * 
     * <strong>example:</strong>
     * <p>DATABASE</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    public static AgenticResourceOwner build(java.util.Map<String, ?> map) throws Exception {
        AgenticResourceOwner self = new AgenticResourceOwner();
        return TeaModel.build(map, self);
    }

    public AgenticResourceOwner setCatalogAlias(String catalogAlias) {
        this.catalogAlias = catalogAlias;
        return this;
    }
    public String getCatalogAlias() {
        return this.catalogAlias;
    }

    public AgenticResourceOwner setCatalogDataSourceType(String catalogDataSourceType) {
        this.catalogDataSourceType = catalogDataSourceType;
        return this;
    }
    public String getCatalogDataSourceType() {
        return this.catalogDataSourceType;
    }

    public AgenticResourceOwner setCatalogEnvType(String catalogEnvType) {
        this.catalogEnvType = catalogEnvType;
        return this;
    }
    public String getCatalogEnvType() {
        return this.catalogEnvType;
    }

    public AgenticResourceOwner setCatalogHost(String catalogHost) {
        this.catalogHost = catalogHost;
        return this;
    }
    public String getCatalogHost() {
        return this.catalogHost;
    }

    public AgenticResourceOwner setCatalogPort(String catalogPort) {
        this.catalogPort = catalogPort;
        return this;
    }
    public String getCatalogPort() {
        return this.catalogPort;
    }

    public AgenticResourceOwner setCatalogUuid(String catalogUuid) {
        this.catalogUuid = catalogUuid;
        return this;
    }
    public String getCatalogUuid() {
        return this.catalogUuid;
    }

    public AgenticResourceOwner setDataSourceUuid(String dataSourceUuid) {
        this.dataSourceUuid = dataSourceUuid;
        return this;
    }
    public String getDataSourceUuid() {
        return this.dataSourceUuid;
    }

    public AgenticResourceOwner setDatabaseQualifiedName(String databaseQualifiedName) {
        this.databaseQualifiedName = databaseQualifiedName;
        return this;
    }
    public String getDatabaseQualifiedName() {
        return this.databaseQualifiedName;
    }

    public AgenticResourceOwner setDatabaseUuid(String databaseUuid) {
        this.databaseUuid = databaseUuid;
        return this;
    }
    public String getDatabaseUuid() {
        return this.databaseUuid;
    }

    public AgenticResourceOwner setGrantBy(String grantBy) {
        this.grantBy = grantBy;
        return this;
    }
    public String getGrantBy() {
        return this.grantBy;
    }

    public AgenticResourceOwner setGrantFrom(String grantFrom) {
        this.grantFrom = grantFrom;
        return this;
    }
    public String getGrantFrom() {
        return this.grantFrom;
    }

    public AgenticResourceOwner setOwnerPrincipalId(String ownerPrincipalId) {
        this.ownerPrincipalId = ownerPrincipalId;
        return this;
    }
    public String getOwnerPrincipalId() {
        return this.ownerPrincipalId;
    }

    public AgenticResourceOwner setOwnerPrincipalType(String ownerPrincipalType) {
        this.ownerPrincipalType = ownerPrincipalType;
        return this;
    }
    public String getOwnerPrincipalType() {
        return this.ownerPrincipalType;
    }

    public AgenticResourceOwner setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

}
