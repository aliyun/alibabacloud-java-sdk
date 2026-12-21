// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateRevisionsRequest extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong></p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to synchronize the changes to associated read-only instances. Default value: false.</p>
     */
    @NameInMap("IsSyncReadOnlyResult")
    public Boolean isSyncReadOnlyResult;

    /**
     * <p>The list of detection results to be corrected. Each item corresponds to a column to be corrected. If the list is empty, no correction records are created.</p>
     */
    @NameInMap("RevisionList")
    public java.util.List<CreateRevisionsRequestRevisionList> revisionList;

    public static CreateRevisionsRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRevisionsRequest self = new CreateRevisionsRequest();
        return TeaModel.build(map, self);
    }

    public CreateRevisionsRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateRevisionsRequest setIsSyncReadOnlyResult(Boolean isSyncReadOnlyResult) {
        this.isSyncReadOnlyResult = isSyncReadOnlyResult;
        return this;
    }
    public Boolean getIsSyncReadOnlyResult() {
        return this.isSyncReadOnlyResult;
    }

    public CreateRevisionsRequest setRevisionList(java.util.List<CreateRevisionsRequestRevisionList> revisionList) {
        this.revisionList = revisionList;
        return this;
    }
    public java.util.List<CreateRevisionsRequestRevisionList> getRevisionList() {
        return this.revisionList;
    }

    public static class CreateRevisionsRequestRevisionList extends TeaModel {
        /**
         * <p>The name of the column.</p>
         * 
         * <strong>example:</strong>
         * <p>example_column</p>
         */
        @NameInMap("ColumnName")
        public String columnName;

        /**
         * <p>The data source ID of the asset to be corrected. Specify the DataAssetSourceId from the detection results.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DataAssetSourceId")
        public String dataAssetSourceId;

        /**
         * <p>The name of the database.</p>
         * 
         * <strong>example:</strong>
         * <p>SampleName</p>
         */
        @NameInMap("DataSourceName")
        public String dataSourceName;

        /**
         * <p>The ID of the data asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>rm-example001</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The product name.</p>
         * 
         * <strong>example:</strong>
         * <p>RDS</p>
         */
        @NameInMap("ProductCode")
        public String productCode;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-zhangjiakou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The ID of the risk level after correction. If not specified, the system determines the risk level based on the correction rule.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RevisionRiskLevelId")
        public Long revisionRiskLevelId;

        /**
         * <p>The ID of the detection rule to be used after correction.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RevisionRuleId")
        public Long revisionRuleId;

        /**
         * <p>The name of the table.</p>
         * 
         * <strong>example:</strong>
         * <p>example_table</p>
         */
        @NameInMap("TableName")
        public String tableName;

        /**
         * <p>The ID of the task that generated the detection results to be corrected.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TaskId")
        public Long taskId;

        /**
         * <p>The ID of the detection template used for correction. If not specified, the primary detection template of the current account is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TemplateId")
        public Long templateId;

        public static CreateRevisionsRequestRevisionList build(java.util.Map<String, ?> map) throws Exception {
            CreateRevisionsRequestRevisionList self = new CreateRevisionsRequestRevisionList();
            return TeaModel.build(map, self);
        }

        public CreateRevisionsRequestRevisionList setColumnName(String columnName) {
            this.columnName = columnName;
            return this;
        }
        public String getColumnName() {
            return this.columnName;
        }

        public CreateRevisionsRequestRevisionList setDataAssetSourceId(String dataAssetSourceId) {
            this.dataAssetSourceId = dataAssetSourceId;
            return this;
        }
        public String getDataAssetSourceId() {
            return this.dataAssetSourceId;
        }

        public CreateRevisionsRequestRevisionList setDataSourceName(String dataSourceName) {
            this.dataSourceName = dataSourceName;
            return this;
        }
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        public CreateRevisionsRequestRevisionList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateRevisionsRequestRevisionList setProductCode(String productCode) {
            this.productCode = productCode;
            return this;
        }
        public String getProductCode() {
            return this.productCode;
        }

        public CreateRevisionsRequestRevisionList setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public CreateRevisionsRequestRevisionList setRevisionRiskLevelId(Long revisionRiskLevelId) {
            this.revisionRiskLevelId = revisionRiskLevelId;
            return this;
        }
        public Long getRevisionRiskLevelId() {
            return this.revisionRiskLevelId;
        }

        public CreateRevisionsRequestRevisionList setRevisionRuleId(Long revisionRuleId) {
            this.revisionRuleId = revisionRuleId;
            return this;
        }
        public Long getRevisionRuleId() {
            return this.revisionRuleId;
        }

        public CreateRevisionsRequestRevisionList setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

        public CreateRevisionsRequestRevisionList setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

        public CreateRevisionsRequestRevisionList setTemplateId(Long templateId) {
            this.templateId = templateId;
            return this;
        }
        public Long getTemplateId() {
            return this.templateId;
        }

    }

}
