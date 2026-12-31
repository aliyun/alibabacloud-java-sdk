// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class RefreshTableMetadataRequest extends TeaModel {
    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator user.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Refreshes a single table at a time, which can be used for source tables that are not yet recorded. Specify only one of ProjectName, CatalogName, or BizUnitName based on the table type. If the source table has been deleted, residual records in the asset inventory may be cleared and a response indicating that the table does not exist may be returned.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RefreshCommand")
    public RefreshTableMetadataRequestRefreshCommand refreshCommand;

    public static RefreshTableMetadataRequest build(java.util.Map<String, ?> map) throws Exception {
        RefreshTableMetadataRequest self = new RefreshTableMetadataRequest();
        return TeaModel.build(map, self);
    }

    public RefreshTableMetadataRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public RefreshTableMetadataRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public RefreshTableMetadataRequest setRefreshCommand(RefreshTableMetadataRequestRefreshCommand refreshCommand) {
        this.refreshCommand = refreshCommand;
        return this;
    }
    public RefreshTableMetadataRequestRefreshCommand getRefreshCommand() {
        return this.refreshCommand;
    }

    public static class RefreshTableMetadataRequestRefreshCommand extends TeaModel {
        /**
         * <p>Required only for the three types of logical tables. Specify the business unit name.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("BizUnitName")
        public String bizUnitName;

        /**
         * <p>Required only for CATALOG_TABLE. Specify the catalog name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_catalog</p>
         */
        @NameInMap("CatalogName")
        public String catalogName;

        /**
         * <p>Required only for PHYSICAL_TABLE. Specify the project name.</p>
         * 
         * <strong>example:</strong>
         * <p>demo_dev</p>
         */
        @NameInMap("ProjectName")
        public String projectName;

        /**
         * <p>The table name. For Catalog tables, specify the value in the schema.table format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>orders</p>
         */
        @NameInMap("TableName")
        public String tableName;

        /**
         * <p>The table type is case-sensitive. Use PHYSICAL_TABLE for physical tables and views in regular projects, and CATALOG_TABLE for OneCatalog tables. If logical table synchronization is supported, you can select DIM_NORMAL, FACT_PROCESS, or SUM_BIZ_UNIT.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PHYSICAL_TABLE</p>
         */
        @NameInMap("TableType")
        public String tableType;

        public static RefreshTableMetadataRequestRefreshCommand build(java.util.Map<String, ?> map) throws Exception {
            RefreshTableMetadataRequestRefreshCommand self = new RefreshTableMetadataRequestRefreshCommand();
            return TeaModel.build(map, self);
        }

        public RefreshTableMetadataRequestRefreshCommand setBizUnitName(String bizUnitName) {
            this.bizUnitName = bizUnitName;
            return this;
        }
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        public RefreshTableMetadataRequestRefreshCommand setCatalogName(String catalogName) {
            this.catalogName = catalogName;
            return this;
        }
        public String getCatalogName() {
            return this.catalogName;
        }

        public RefreshTableMetadataRequestRefreshCommand setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public RefreshTableMetadataRequestRefreshCommand setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

        public RefreshTableMetadataRequestRefreshCommand setTableType(String tableType) {
            this.tableType = tableType;
            return this;
        }
        public String getTableType() {
            return this.tableType;
        }

    }

}
