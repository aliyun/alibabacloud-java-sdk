// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetSummaryTableResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. If the request fails, use this code together with Message to troubleshoot parameter, permission, or business validation errors.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The basic information, granularity, and field structure of the specified aggregate table.</p>
     */
    @NameInMap("Data")
    public GetSummaryTableResponseBodyData data;

    /**
     * <p>The HTTP status code of the current request. The success of the business operation is determined by the Success field and the specific operation result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request result. If the request fails, use this message together with Code and RequestId to locate the issue.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The trace ID of the current request. Provide this value when troubleshooting API errors. Do not use it as a model ID or an asynchronous query credential.</p>
     * 
     * <strong>example:</strong>
     * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the current request is successful. If the value is false, check Code and Message. If the value is true, read Data.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetSummaryTableResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSummaryTableResponseBody self = new GetSummaryTableResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSummaryTableResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSummaryTableResponseBody setData(GetSummaryTableResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetSummaryTableResponseBodyData getData() {
        return this.data;
    }

    public GetSummaryTableResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetSummaryTableResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSummaryTableResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSummaryTableResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetSummaryTableResponseBodyDataPartitions extends TeaModel {
        /**
         * <p>The ID of the logical field, which is used to identify a primary key or partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>223554</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The data type of the field. The specific type depends on the computing engine and field definition.</p>
         * 
         * <strong>example:</strong>
         * <p>STRING</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The Chinese name of the partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>时间分区</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The English name of the partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>ds</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the associated dimension table. This field can be empty if no dimension table is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimensionId")
        public Long refDimensionId;

        /**
         * <p>The English name of the role of the same dimension table in the current association.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("RefDimensionRole")
        public String refDimensionRole;

        /**
         * <p>The Chinese name of the associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>关联普通维度</p>
         */
        @NameInMap("RefDimensionRoleDisplayName")
        public String refDimensionRoleDisplayName;

        /**
         * <p>The sequence of the field within its field group.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Sequence")
        public Integer sequence;

        /**
         * <p>The time partition type. Valid values: 1 (day), 2 (hour), and 3 (minute). This field can be empty for non-time partition fields.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TimePartitionType")
        public Integer timePartitionType;

        public static GetSummaryTableResponseBodyDataPartitions build(java.util.Map<String, ?> map) throws Exception {
            GetSummaryTableResponseBodyDataPartitions self = new GetSummaryTableResponseBodyDataPartitions();
            return TeaModel.build(map, self);
        }

        public GetSummaryTableResponseBodyDataPartitions setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetSummaryTableResponseBodyDataPartitions setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetSummaryTableResponseBodyDataPartitions setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetSummaryTableResponseBodyDataPartitions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSummaryTableResponseBodyDataPartitions setRefDimensionId(Long refDimensionId) {
            this.refDimensionId = refDimensionId;
            return this;
        }
        public Long getRefDimensionId() {
            return this.refDimensionId;
        }

        public GetSummaryTableResponseBodyDataPartitions setRefDimensionRole(String refDimensionRole) {
            this.refDimensionRole = refDimensionRole;
            return this;
        }
        public String getRefDimensionRole() {
            return this.refDimensionRole;
        }

        public GetSummaryTableResponseBodyDataPartitions setRefDimensionRoleDisplayName(String refDimensionRoleDisplayName) {
            this.refDimensionRoleDisplayName = refDimensionRoleDisplayName;
            return this;
        }
        public String getRefDimensionRoleDisplayName() {
            return this.refDimensionRoleDisplayName;
        }

        public GetSummaryTableResponseBodyDataPartitions setSequence(Integer sequence) {
            this.sequence = sequence;
            return this;
        }
        public Integer getSequence() {
            return this.sequence;
        }

        public GetSummaryTableResponseBodyDataPartitions setTimePartitionType(Integer timePartitionType) {
            this.timePartitionType = timePartitionType;
            return this;
        }
        public Integer getTimePartitionType() {
            return this.timePartitionType;
        }

    }

    public static class GetSummaryTableResponseBodyDataPhysicalColumns extends TeaModel {
        /**
         * <p>The data type of the field. The specific type depends on the computing engine and field definition.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The Chinese name of the physical column.</p>
         * 
         * <strong>example:</strong>
         * <p>联调金额</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The ID of the physical column, used to identify the physical field.</p>
         * 
         * <strong>example:</strong>
         * <p>223522</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The ID of the dimension table associated with the physical column. This field is empty if no association exists.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("JoinDimId")
        public Long joinDimId;

        /**
         * <p>The English name of the physical column.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_amount</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The name of the corresponding partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>ds</p>
         */
        @NameInMap("PartitionName")
        public String partitionName;

        /**
         * <p>The name of the source column for the physical column.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_amount</p>
         */
        @NameInMap("SourceColumnName")
        public String sourceColumnName;

        /**
         * <p>The name of the source table for the physical column.</p>
         * 
         * <strong>example:</strong>
         * <p>fct_c21c3ac0af</p>
         */
        @NameInMap("SourceTableName")
        public String sourceTableName;

        public static GetSummaryTableResponseBodyDataPhysicalColumns build(java.util.Map<String, ?> map) throws Exception {
            GetSummaryTableResponseBodyDataPhysicalColumns self = new GetSummaryTableResponseBodyDataPhysicalColumns();
            return TeaModel.build(map, self);
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setJoinDimId(Long joinDimId) {
            this.joinDimId = joinDimId;
            return this;
        }
        public Long getJoinDimId() {
            return this.joinDimId;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setPartitionName(String partitionName) {
            this.partitionName = partitionName;
            return this;
        }
        public String getPartitionName() {
            return this.partitionName;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setSourceColumnName(String sourceColumnName) {
            this.sourceColumnName = sourceColumnName;
            return this;
        }
        public String getSourceColumnName() {
            return this.sourceColumnName;
        }

        public GetSummaryTableResponseBodyDataPhysicalColumns setSourceTableName(String sourceTableName) {
            this.sourceTableName = sourceTableName;
            return this;
        }
        public String getSourceTableName() {
            return this.sourceTableName;
        }

    }

    public static class GetSummaryTableResponseBodyDataPrimaryKeys extends TeaModel {
        /**
         * <p>The ID of the logical field, which is used to identify a primary key or partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>223555</p>
         */
        @NameInMap("AttributeId")
        public Long attributeId;

        /**
         * <p>The data type of the field. The specific type depends on the computing engine and field definition.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The Chinese name of the primary key field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_主键</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The English name of the primary key field.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the associated dimension table. This field can be empty if no dimension table is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimensionId")
        public Long refDimensionId;

        /**
         * <p>The English name of the role of the same dimension table in the current association.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("RefDimensionRole")
        public String refDimensionRole;

        /**
         * <p>The Chinese name of the associated dimension role.</p>
         * 
         * <strong>example:</strong>
         * <p>关联普通维度</p>
         */
        @NameInMap("RefDimensionRoleDisplayName")
        public String refDimensionRoleDisplayName;

        /**
         * <p>The sequence of the field within its field group.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Sequence")
        public Integer sequence;

        /**
         * <p>The time partition type. Valid values: 1 (day), 2 (hour), and 3 (minute). This field can be empty for non-time partition fields.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TimePartitionType")
        public Integer timePartitionType;

        public static GetSummaryTableResponseBodyDataPrimaryKeys build(java.util.Map<String, ?> map) throws Exception {
            GetSummaryTableResponseBodyDataPrimaryKeys self = new GetSummaryTableResponseBodyDataPrimaryKeys();
            return TeaModel.build(map, self);
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setAttributeId(Long attributeId) {
            this.attributeId = attributeId;
            return this;
        }
        public Long getAttributeId() {
            return this.attributeId;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setRefDimensionId(Long refDimensionId) {
            this.refDimensionId = refDimensionId;
            return this;
        }
        public Long getRefDimensionId() {
            return this.refDimensionId;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setRefDimensionRole(String refDimensionRole) {
            this.refDimensionRole = refDimensionRole;
            return this;
        }
        public String getRefDimensionRole() {
            return this.refDimensionRole;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setRefDimensionRoleDisplayName(String refDimensionRoleDisplayName) {
            this.refDimensionRoleDisplayName = refDimensionRoleDisplayName;
            return this;
        }
        public String getRefDimensionRoleDisplayName() {
            return this.refDimensionRoleDisplayName;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setSequence(Integer sequence) {
            this.sequence = sequence;
            return this;
        }
        public Integer getSequence() {
            return this.sequence;
        }

        public GetSummaryTableResponseBodyDataPrimaryKeys setTimePartitionType(Integer timePartitionType) {
            this.timePartitionType = timePartitionType;
            return this;
        }
        public Integer getTimePartitionType() {
            return this.timePartitionType;
        }

    }

    public static class GetSummaryTableResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the business unit to which the aggregate table belongs. Use this value when calling GetSummaryTable.</p>
         * 
         * <strong>example:</strong>
         * <p>7306990012783552</p>
         */
        @NameInMap("BizUnitId")
        public Long bizUnitId;

        /**
         * <p>The business description of the aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily aggregation of derived metrics for the joint debugging object</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The development status of the aggregate table. Valid values: DRAFT (draft), DEVELOPING (developing), and SUBMITTED (submitted).</p>
         * 
         * <strong>example:</strong>
         * <p>SUBMITTED</p>
         */
        @NameInMap("DevStatus")
        public String devStatus;

        /**
         * <p>The array of dimension table IDs that make up the statistical granularity.</p>
         */
        @NameInMap("DimIds")
        public java.util.List<Long> dimIds;

        /**
         * <p>The Chinese name of the aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>联调对象c21c3ac0an_天_汇总表_天</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The Chinese name of the statistical granularity.</p>
         * 
         * <strong>example:</strong>
         * <p>联调对象c21c3ac0an_天</p>
         */
        @NameInMap("GranularityDisplayName")
        public String granularityDisplayName;

        /**
         * <p>The ID of the statistical granularity. You can use this ID to identify aggregate tables of the same granularity. Do not use it as a ModelId.</p>
         * 
         * <strong>example:</strong>
         * <p>223551</p>
         */
        @NameInMap("GranularityId")
        public Long granularityId;

        /**
         * <p>The English name of the statistical granularity.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_df</p>
         */
        @NameInMap("GranularityName")
        public String granularityName;

        /**
         * <p>The ID of the aggregate table. You can use this ID together with BizUnitId and Env to query details, or use it with ProjectId when taking the table offline or deleting it.</p>
         * 
         * <strong>example:</strong>
         * <p>223553</p>
         */
        @NameInMap("ModelId")
        public Long modelId;

        /**
         * <p>The lifecycle settings of the aggregate table. This field is empty if not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>36000</p>
         */
        @NameInMap("ModelLifecycle")
        public Integer modelLifecycle;

        /**
         * <p>The English name of the aggregate table.</p>
         * 
         * <strong>example:</strong>
         * <p>dws_c21c3ac0aon</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The list of partition fields. For the time partition type, see TimePartitionType.</p>
         */
        @NameInMap("Partitions")
        public java.util.List<GetSummaryTableResponseBodyDataPartitions> partitions;

        /**
         * <p>The period type of the aggregate table. Valid values: DAY (day), HOUR (hour), and MINUTE (minute).</p>
         * 
         * <strong>example:</strong>
         * <p>DAY</p>
         */
        @NameInMap("PeriodType")
        public String periodType;

        /**
         * <p>The physical columns and source mappings of the current aggregate table.</p>
         */
        @NameInMap("PhysicalColumns")
        public java.util.List<GetSummaryTableResponseBodyDataPhysicalColumns> physicalColumns;

        /**
         * <p>The list of primary key fields of the aggregate table. The field order is identified by Sequence.</p>
         */
        @NameInMap("PrimaryKeys")
        public java.util.List<GetSummaryTableResponseBodyDataPrimaryKeys> primaryKeys;

        /**
         * <p>The ID of the project to which the aggregate table belongs. Use this value when calling OfflineSummaryTable, DeleteSummaryTable, and the subsequent GetModelAsyncResult.</p>
         * 
         * <strong>example:</strong>
         * <p>7308813864180736</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static GetSummaryTableResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetSummaryTableResponseBodyData self = new GetSummaryTableResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetSummaryTableResponseBodyData setBizUnitId(Long bizUnitId) {
            this.bizUnitId = bizUnitId;
            return this;
        }
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        public GetSummaryTableResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetSummaryTableResponseBodyData setDevStatus(String devStatus) {
            this.devStatus = devStatus;
            return this;
        }
        public String getDevStatus() {
            return this.devStatus;
        }

        public GetSummaryTableResponseBodyData setDimIds(java.util.List<Long> dimIds) {
            this.dimIds = dimIds;
            return this;
        }
        public java.util.List<Long> getDimIds() {
            return this.dimIds;
        }

        public GetSummaryTableResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetSummaryTableResponseBodyData setGranularityDisplayName(String granularityDisplayName) {
            this.granularityDisplayName = granularityDisplayName;
            return this;
        }
        public String getGranularityDisplayName() {
            return this.granularityDisplayName;
        }

        public GetSummaryTableResponseBodyData setGranularityId(Long granularityId) {
            this.granularityId = granularityId;
            return this;
        }
        public Long getGranularityId() {
            return this.granularityId;
        }

        public GetSummaryTableResponseBodyData setGranularityName(String granularityName) {
            this.granularityName = granularityName;
            return this;
        }
        public String getGranularityName() {
            return this.granularityName;
        }

        public GetSummaryTableResponseBodyData setModelId(Long modelId) {
            this.modelId = modelId;
            return this;
        }
        public Long getModelId() {
            return this.modelId;
        }

        public GetSummaryTableResponseBodyData setModelLifecycle(Integer modelLifecycle) {
            this.modelLifecycle = modelLifecycle;
            return this;
        }
        public Integer getModelLifecycle() {
            return this.modelLifecycle;
        }

        public GetSummaryTableResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSummaryTableResponseBodyData setPartitions(java.util.List<GetSummaryTableResponseBodyDataPartitions> partitions) {
            this.partitions = partitions;
            return this;
        }
        public java.util.List<GetSummaryTableResponseBodyDataPartitions> getPartitions() {
            return this.partitions;
        }

        public GetSummaryTableResponseBodyData setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public GetSummaryTableResponseBodyData setPhysicalColumns(java.util.List<GetSummaryTableResponseBodyDataPhysicalColumns> physicalColumns) {
            this.physicalColumns = physicalColumns;
            return this;
        }
        public java.util.List<GetSummaryTableResponseBodyDataPhysicalColumns> getPhysicalColumns() {
            return this.physicalColumns;
        }

        public GetSummaryTableResponseBodyData setPrimaryKeys(java.util.List<GetSummaryTableResponseBodyDataPrimaryKeys> primaryKeys) {
            this.primaryKeys = primaryKeys;
            return this;
        }
        public java.util.List<GetSummaryTableResponseBodyDataPrimaryKeys> getPrimaryKeys() {
            return this.primaryKeys;
        }

        public GetSummaryTableResponseBodyData setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

}
