// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateFactTableRequest extends TeaModel {
    /**
     * <p>Required. The command passed as a JSON object. Specify at least one item to be modified. Unspecified fields retain their original values. The following example replaces all upstream dependencies. Example: {&quot;Schedule&quot;:{&quot;UpstreamNodes&quot;:[{&quot;NodeId&quot;:&quot;node_123&quot;}]}}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateFactTableRequestCommand command;

    /**
     * <p>Required. The model ID of the fact table. You can obtain this value from the CreateFactTable operation or the FACT row in the response of the ListLogicalTables operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223390</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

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
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. In Basic mode, operations are performed in the production environment. In Standard mode, operations are performed in the development environment. You do not need to specify the Env parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateFactTableRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateFactTableRequest self = new UpdateFactTableRequest();
        return TeaModel.build(map, self);
    }

    public UpdateFactTableRequest setCommand(UpdateFactTableRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateFactTableRequestCommand getCommand() {
        return this.command;
    }

    public UpdateFactTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public UpdateFactTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateFactTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateFactTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateFactTableRequestCommandAttributesDependencies extends TeaModel {
        /**
         * <p>Required for each Dependencies element. The AliasName defined in Sources, such as src. Matching is case-insensitive.</p>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>Required for each Dependencies element. A non-empty array of source field names, such as [&quot;order_id&quot;,&quot;amount&quot;]. Specify the source field names without alias prefixes. Empty items are not accepted.</p>
         */
        @NameInMap("FieldNames")
        public java.util.List<String> fieldNames;

        public static UpdateFactTableRequestCommandAttributesDependencies build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandAttributesDependencies self = new UpdateFactTableRequestCommandAttributesDependencies();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandAttributesDependencies setAliasName(String aliasName) {
            this.aliasName = aliasName;
            return this;
        }
        public String getAliasName() {
            return this.aliasName;
        }

        public UpdateFactTableRequestCommandAttributesDependencies setFieldNames(java.util.List<String> fieldNames) {
            this.fieldNames = fieldNames;
            return this;
        }
        public java.util.List<String> getFieldNames() {
            return this.fieldNames;
        }

    }

    public static class UpdateFactTableRequestCommandAttributesRelations extends TeaModel {
        /**
         * <p>Required and cannot be empty when RelationType is set to USE_DEFAULT. Used for unmatched dimension values. Can be omitted when RelationType is set to KEEP_ORIGINAL.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("DefaultValue")
        public String defaultValue;

        /**
         * <p>Optional. The partition mapping type. Valid values:</p>
         * <ul>
         * <li>TIME_ALIGN: Aligns by time. This is the default value.</li>
         * <li>MAXPT_ALIGN: Uses the latest partition.
         * When referencing an hourly dimension, only hourly or minute tables can be aligned by time. When referencing a minute dimension, only minute tables can be aligned by time.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TIME_ALIGN</p>
         */
        @NameInMap("PartitionMappingType")
        public String partitionMappingType;

        /**
         * <p>Required for each relation. The model ID of the referenced dimension table that you have view permissions for. You can select it from the DIM results of the ListLogicalTables operation.</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimId")
        public Long refDimId;

        /**
         * <p>Optional. The processing method when a dimension value is not matched. Valid values:</p>
         * <ul>
         * <li>KEEP_ORIGINAL: Retains the original value. This is the default value.</li>
         * <li>USE_DEFAULT: Uses the specified default value. You must also specify DefaultValue.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>USE_DEFAULT</p>
         */
        @NameInMap("RelationType")
        public String relationType;

        /**
         * <p>Required for each relation. A non-empty dimension role identifier, such as buyer. Different business roles referencing the same dimension should be named separately.</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>Optional. The Chinese name of the role, such as 买家. Used for display purposes only and cannot replace Role.</p>
         * 
         * <strong>example:</strong>
         * <p>关联普通维度</p>
         */
        @NameInMap("RoleDisplayName")
        public String roleDisplayName;

        public static UpdateFactTableRequestCommandAttributesRelations build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandAttributesRelations self = new UpdateFactTableRequestCommandAttributesRelations();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandAttributesRelations setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public UpdateFactTableRequestCommandAttributesRelations setPartitionMappingType(String partitionMappingType) {
            this.partitionMappingType = partitionMappingType;
            return this;
        }
        public String getPartitionMappingType() {
            return this.partitionMappingType;
        }

        public UpdateFactTableRequestCommandAttributesRelations setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public UpdateFactTableRequestCommandAttributesRelations setRelationType(String relationType) {
            this.relationType = relationType;
            return this;
        }
        public String getRelationType() {
            return this.relationType;
        }

        public UpdateFactTableRequestCommandAttributesRelations setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public UpdateFactTableRequestCommandAttributesRelations setRoleDisplayName(String roleDisplayName) {
            this.roleDisplayName = roleDisplayName;
            return this;
        }
        public String getRoleDisplayName() {
            return this.roleDisplayName;
        }

    }

    public static class UpdateFactTableRequestCommandAttributes extends TeaModel {
        /**
         * <p>The attribute type for common fields. Valid values:</p>
         * <ul>
         * <li>REF: Common attribute. This is the default value for new fields.</li>
         * <li>MEASURE: Measure.</li>
         * <li>EVENT_TIME: Event time. Supported by event and process tables.</li>
         * <li>BIZ_PROCESS_BEGIN_TIME: Start time. Supported only by process tables.</li>
         * <li>BIZ_PROCESS_END_TIME: End time. Supported only by process tables.</li>
         * <li>SNAP_TIME: Snapshot time. Supported only by snapshot tables.
         * Omit this parameter when retaining system partitions. Primary keys are identified by the PrimaryKey parameter.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>REF</p>
         */
        @NameInMap("AttributeType")
        public String attributeType;

        /**
         * <p>Used only for the EVENT_TIME field of process fact tables. Required when adding such a field. For existing fields, you can retain the original value. Pass the ID of an online event business process. Do not pass this parameter for other fields.</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizProcessId")
        public Long bizProcessId;

        /**
         * <p>Required for new fields. The data type supported by the computing engine, such as BIGINT or STRING. Can be omitted when modifying existing fields. You cannot change the data type of system partition fields.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The list of source fields read by this field. Each item corresponds to a source alias. If specified, the list is fully replaced. Pass [] to clear it. If omitted, the original list is retained. When modifying a source alias, update the references here accordingly.</p>
         */
        @NameInMap("Dependencies")
        public java.util.List<UpdateFactTableRequestCommandAttributesDependencies> dependencies;

        /**
         * <p>Optional. The meaning or usage instructions of the field, applicable only to the current field. If omitted, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Primary key of the associated common dimension</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The Chinese name of the field. If omitted when updating an existing field, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>关联普通维度</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The calculation or value retrieval expression for the target field, such as src.order_id. When referencing source fields, the alias must correspond to Sources, and the referenced fields must be listed in Dependencies. If omitted, the original expression is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>src.rpc_dim_id</p>
         */
        @NameInMap("FieldLogicFragment")
        public String fieldLogicFragment;

        /**
         * <p>Required when modifying an existing field. The field ID from the draft details. Each ID can appear only once. Omit Id for new fields. You cannot use array subscripts or field names instead of IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>223521</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Required for new fields. Omit for existing fields to retain the original name. Field names in the table are case-insensitive and must be unique. You cannot rename system partition fields.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_dim_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Specifies whether the field is a partition field. System partitions must retain their original IDs and cannot be changed to common fields. Partition fields cannot be set as primary keys or associated with dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Partition")
        public Boolean partition;

        /**
         * <p>Specifies whether the field is a primary key. Partition fields cannot be set as primary keys. If omitted for new fields, the default value is false. If omitted for existing fields, the original value is retained. A fact table can have at most one primary key.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("PrimaryKey")
        public Boolean primaryKey;

        /**
         * <p>Non-partition fields can be associated with dimensions. If specified, the list is fully replaced. If omitted, the original list is retained. Pass [] to remove all associations. Partition fields cannot have non-empty associations.</p>
         */
        @NameInMap("Relations")
        public java.util.List<UpdateFactTableRequestCommandAttributesRelations> relations;

        public static UpdateFactTableRequestCommandAttributes build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandAttributes self = new UpdateFactTableRequestCommandAttributes();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandAttributes setAttributeType(String attributeType) {
            this.attributeType = attributeType;
            return this;
        }
        public String getAttributeType() {
            return this.attributeType;
        }

        public UpdateFactTableRequestCommandAttributes setBizProcessId(Long bizProcessId) {
            this.bizProcessId = bizProcessId;
            return this;
        }
        public Long getBizProcessId() {
            return this.bizProcessId;
        }

        public UpdateFactTableRequestCommandAttributes setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public UpdateFactTableRequestCommandAttributes setDependencies(java.util.List<UpdateFactTableRequestCommandAttributesDependencies> dependencies) {
            this.dependencies = dependencies;
            return this;
        }
        public java.util.List<UpdateFactTableRequestCommandAttributesDependencies> getDependencies() {
            return this.dependencies;
        }

        public UpdateFactTableRequestCommandAttributes setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateFactTableRequestCommandAttributes setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateFactTableRequestCommandAttributes setFieldLogicFragment(String fieldLogicFragment) {
            this.fieldLogicFragment = fieldLogicFragment;
            return this;
        }
        public String getFieldLogicFragment() {
            return this.fieldLogicFragment;
        }

        public UpdateFactTableRequestCommandAttributes setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public UpdateFactTableRequestCommandAttributes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateFactTableRequestCommandAttributes setPartition(Boolean partition) {
            this.partition = partition;
            return this;
        }
        public Boolean getPartition() {
            return this.partition;
        }

        public UpdateFactTableRequestCommandAttributes setPrimaryKey(Boolean primaryKey) {
            this.primaryKey = primaryKey;
            return this;
        }
        public Boolean getPrimaryKey() {
            return this.primaryKey;
        }

        public UpdateFactTableRequestCommandAttributes setRelations(java.util.List<UpdateFactTableRequestCommandAttributesRelations> relations) {
            this.relations = relations;
            return this;
        }
        public java.util.List<UpdateFactTableRequestCommandAttributesRelations> getRelations() {
            return this.relations;
        }

    }

    public static class UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod extends TeaModel {
        /**
         * <p>Required when DependencyPeriod is provided. CURRENT_PERIOD indicates the current day. LAST_PERIOD indicates the previous day. LAST_N_PERIOD indicates the previous N days. LAST_24_HOUR indicates the 24 hours before the current scheduled run time. CURRENT_PERIOD cannot be selected for self-dependencies. The project root node uses CURRENT_PERIOD.</p>
         * 
         * <strong>example:</strong>
         * <p>CURRENT_PERIOD</p>
         */
        @NameInMap("DependencyPeriodType")
        public String dependencyPeriodType;

        /**
         * <p>Required when DependencyPeriodType is LAST_N_PERIOD. Pass the offset in days. For example, 3 indicates an offset of 3 days backward. To align with the product console, we recommend passing an integer from 1 to 15. This parameter can be omitted for other types.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodOffset")
        public Integer periodOffset;

        public static UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod self = new UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod setDependencyPeriodType(String dependencyPeriodType) {
            this.dependencyPeriodType = dependencyPeriodType;
            return this;
        }
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod setPeriodOffset(Integer periodOffset) {
            this.periodOffset = periodOffset;
            return this;
        }
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

    }

    public static class UpdateFactTableRequestCommandScheduleUpstreamNodes extends TeaModel {
        /**
         * <p>Specifies whether to manually supplement the output task. When this parameter is set to true and NodeId is missing, the source table name is retained and the upstream node must be verified. This parameter can be omitted when manually associating a node by a known NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AddManually")
        public Boolean addManually;

        /**
         * <p>Specifies whether the dependency is obtained through automatic parsing. Retain the original value when reusing results. This parameter can be omitted when manually specifying NodeId, and the default value is false. If NodeId is not provided, the default value is true.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoParse")
        public Boolean autoParse;

        /**
         * <p>The business type of the node. SCRIPT indicates a script node, and LOGICAL_TABLE indicates a logical table node. This parameter can be omitted when manually specifying NodeId. If specified, it must match the actual type of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>SCRIPT</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>The array of upstream field names that the node depends on. This can be an empty array if the dependency is only on the table. When specified, field names cannot be blank.</p>
         */
        @NameInMap("DependFields")
        public java.util.List<String> dependFields;

        /**
         * <p>The scheduling period of the upstream instance that the node depends on. If omitted, it is populated based on the scheduling configuration. If specified, DependencyPeriodType must be provided. A manual self-dependency cannot point to the current period.</p>
         */
        @NameInMap("DependencyPeriod")
        public UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod dependencyPeriod;

        /**
         * <p>The selection policy for upstream instances. ALL selects all instances. FIRST selects the first instance. LAST selects the last instance. NEAR selects the nearest instance that is not earlier than the downstream instance. NEAR_LAST selects the nearest instance that is not later than the downstream instance. Use LAST for the root node. This parameter can be omitted for other upstream nodes to use the default configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>LAST</p>
         */
        @NameInMap("DependencyStrategy")
        public String dependencyStrategy;

        /**
         * <p>The trigger condition. Use ALL_SUCCESS (all successful) for logical table upstream nodes. For script upstream nodes that allow modifying the trigger condition, ALL_FAILED (all ultimately failed) or ALL_COMPLETED (all reached the desired state) are also available. If omitted, the default configurations are used.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL_SUCCESS</p>
         */
        @NameInMap("EdgeDependencyStrategy")
        public String edgeDependencyStrategy;

        /**
         * <p>The array of current table field names affected by this dependency. When manually adding a dependency, omitting this parameter indicates that all non-partition fields of the current table are affected. Array elements cannot be blank strings.</p>
         */
        @NameInMap("EffectFields")
        public java.util.List<String> effectFields;

        /**
         * <p>The string ID of the scheduling node. Specify this parameter when manually configuring an upstream node. You can use the parsed result or RootNode.NodeId. This parameter can be empty if the output task cannot be parsed. In this case, you must retain AddManually=true and a non-empty NodeOutputTableName.</p>
         * 
         * <strong>example:</strong>
         * <p>n_8189818084404887553</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The name of the scheduling node, used for display and dependency troubleshooting. This parameter can be omitted for manual entry. You cannot use the node name to replace NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The scheduling output name of the node. Retain this parameter when reusing parsed results. It can be omitted when manually associating a node by NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeOutputName")
        public String nodeOutputName;

        /**
         * <p>The name of the table generated by the node. For a logical table node, a single table must be identified in the format of database_name.table_name. Do not concatenate multiple tables with commas. This parameter is required when the node ID is not parsed.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_vvp_dev.ods_payment</p>
         */
        @NameInMap("NodeOutputTableName")
        public String nodeOutputTableName;

        /**
         * <p>The node type identifier provided by the scheduling system, which varies with the specific task type. When manually associating a node, you only need to pass NodeId. You do not need to specify the type.</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_PROCESS</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>Specifies whether the node depends on the current table itself. When manually passing true, NodeId must be the output node of the current table, and CURRENT_PERIOD cannot be used. This parameter can be omitted for regular external dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SelfDepend")
        public Boolean selfDepend;

        /**
         * <p>Specifies whether the dependency is valid. If omitted during saving, the default value is true. If the parsing result is false, check the node first. You cannot fix a missing upstream node by simply modifying this flag.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Valid")
        public Boolean valid;

        public static UpdateFactTableRequestCommandScheduleUpstreamNodes build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandScheduleUpstreamNodes self = new UpdateFactTableRequestCommandScheduleUpstreamNodes();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setAddManually(Boolean addManually) {
            this.addManually = addManually;
            return this;
        }
        public Boolean getAddManually() {
            return this.addManually;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setAutoParse(Boolean autoParse) {
            this.autoParse = autoParse;
            return this;
        }
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setBizType(String bizType) {
            this.bizType = bizType;
            return this;
        }
        public String getBizType() {
            return this.bizType;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setDependFields(java.util.List<String> dependFields) {
            this.dependFields = dependFields;
            return this;
        }
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setDependencyPeriod(UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod dependencyPeriod) {
            this.dependencyPeriod = dependencyPeriod;
            return this;
        }
        public UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setDependencyStrategy(String dependencyStrategy) {
            this.dependencyStrategy = dependencyStrategy;
            return this;
        }
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setEdgeDependencyStrategy(String edgeDependencyStrategy) {
            this.edgeDependencyStrategy = edgeDependencyStrategy;
            return this;
        }
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setEffectFields(java.util.List<String> effectFields) {
            this.effectFields = effectFields;
            return this;
        }
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setNodeOutputName(String nodeOutputName) {
            this.nodeOutputName = nodeOutputName;
            return this;
        }
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setNodeOutputTableName(String nodeOutputTableName) {
            this.nodeOutputTableName = nodeOutputTableName;
            return this;
        }
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setSelfDepend(Boolean selfDepend) {
            this.selfDepend = selfDepend;
            return this;
        }
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        public UpdateFactTableRequestCommandScheduleUpstreamNodes setValid(Boolean valid) {
            this.valid = valid;
            return this;
        }
        public Boolean getValid() {
            return this.valid;
        }

    }

    public static class UpdateFactTableRequestCommandSchedule extends TeaModel {
        /**
         * <p>Optional. The cron expression used to adjust the run time. It must be consistent with the existing data timeliness and project scheduling rules of the logical table. For example, to run a daily table at 02:00 every day, pass 0 0 2 * * ?. This parameter can be omitted when only adjusting the resource group or upstream dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 0 * * ?</p>
         */
        @NameInMap("CronExpression")
        public String cronExpression;

        /**
         * <p>Optional. The character string ID of the scheduling resource group. Use the ID of a resource group that the current project has permissions to use. If omitted, the existing configuration is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>Optional. When saving a draft, omitting this parameter or passing null retains the existing dependencies. Passing an empty array clears all dependencies. Passing a non-empty array fully replaces the dependencies. You can use the Data.UpstreamNodes returned by ParseLogicalTableDependency, manually configure dependencies by NodeId, or merge manual configurations with parsed results. When submitting, at least one valid upstream node for the current period (DependencyPeriod.DependencyPeriodType=CURRENT_PERIOD) is required. Configuring only cross-period dependencies may cause submission to fail with the error code NONE_DEPENDENCY. If there is no business upstream node for the current period and Data.RootNode is available, you can add it to the array as a current-period dependency while retaining the required cross-period nodes. The project root node can only use CURRENT_PERIOD.</p>
         */
        @NameInMap("UpstreamNodes")
        public java.util.List<UpdateFactTableRequestCommandScheduleUpstreamNodes> upstreamNodes;

        public static UpdateFactTableRequestCommandSchedule build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandSchedule self = new UpdateFactTableRequestCommandSchedule();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandSchedule setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public UpdateFactTableRequestCommandSchedule setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public UpdateFactTableRequestCommandSchedule setUpstreamNodes(java.util.List<UpdateFactTableRequestCommandScheduleUpstreamNodes> upstreamNodes) {
            this.upstreamNodes = upstreamNodes;
            return this;
        }
        public java.util.List<UpdateFactTableRequestCommandScheduleUpstreamNodes> getUpstreamNodes() {
            return this.upstreamNodes;
        }

    }

    public static class UpdateFactTableRequestCommandSourcesSourceTableFields extends TeaModel {
        /**
         * <p>Required when passing source fields. Specify the actual column type, such as BIGINT. This describes the source column. For the target field type, specify Attributes[].DataType.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>Required when passing source fields. Use the actual column name returned by the table or SQL statement, excluding the source alias.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_dim_id</p>
         */
        @NameInMap("FieldName")
        public String fieldName;

        /**
         * <p>Optional. Specifies whether the field is a source partition field. A value of true indicates a partition field. If omitted, the field is processed as a regular field. This flag applies only to source columns.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsPartition")
        public Boolean isPartition;

        public static UpdateFactTableRequestCommandSourcesSourceTableFields build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandSourcesSourceTableFields self = new UpdateFactTableRequestCommandSourcesSourceTableFields();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandSourcesSourceTableFields setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public UpdateFactTableRequestCommandSourcesSourceTableFields setFieldName(String fieldName) {
            this.fieldName = fieldName;
            return this;
        }
        public String getFieldName() {
            return this.fieldName;
        }

        public UpdateFactTableRequestCommandSourcesSourceTableFields setIsPartition(Boolean isPartition) {
            this.isPartition = isPartition;
            return this;
        }
        public Boolean getIsPartition() {
            return this.isPartition;
        }

    }

    public static class UpdateFactTableRequestCommandSources extends TeaModel {
        /**
         * <p>Required for each source. The alias is case-insensitive and must be unique within the table, such as src. It is used for source references in FieldLogicFragment and Dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>Required when SourceTableType is CUSTOM_SQL. Pass an executable source query SQL statement. The output columns must match the field mapping. This parameter can be omitted when a table is directly referenced.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT CAST(1 AS BIGINT) AS rpc_id, CAST(1 AS BIGINT) AS rpc_dim_id, CAST(&quot;2026-12-19 00:00:00&quot; AS TIMESTAMP) AS rpc_time, CAST(10 AS BIGINT) AS rpc_amount</p>
         */
        @NameInMap("CustomSql")
        public String customSql;

        /**
         * <p>Optional. The filter conditions for the source. If the source is a partitioned table, configure the necessary partition filters according to the project submission rules. This applies only to this specific source.</p>
         * 
         * <strong>example:</strong>
         * <p>ds = &quot;${bizdate}&quot;</p>
         */
        @NameInMap("FilterClauses")
        public String filterClauses;

        /**
         * <p>Required when SourceTableType is PHYSICAL_TABLE or LOGICAL_TABLE. Specify the full name of the source table, such as database_name.table_name. This parameter can be omitted when SourceTableType is CUSTOM_SQL.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_vvp_dev.ods_payment</p>
         */
        @NameInMap("FullTableName")
        public String fullTableName;

        /**
         * <p>Required for each source. Explicitly pass true or false. In a non-empty Sources array, exactly one primary source must exist, and the rest must be set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Primary")
        public Boolean primary;

        /**
         * <p>When a secondary source needs to reference a field from the primary source, specify the name of the referenced primary source field. This parameter can be omitted for the primary source.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_id</p>
         */
        @NameInMap("RefMainSourceFieldName")
        public String refMainSourceFieldName;

        /**
         * <p>Optional. The field metadata of the current source. If specified, the fields are saved in the array order. Partition fields are numbered separately starting from 1 based on their order of appearance. Each item must include FieldName and DataType.</p>
         */
        @NameInMap("SourceTableFields")
        public java.util.List<UpdateFactTableRequestCommandSourcesSourceTableFields> sourceTableFields;

        /**
         * <p>Required for each source. PHYSICAL_TABLE indicates a physical table, LOGICAL_TABLE indicates a logical table, and CUSTOM_SQL indicates custom SQL. For the first two types, specify FullTableName. For the last type, specify CustomSql.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_SQL</p>
         */
        @NameInMap("SourceTableType")
        public String sourceTableType;

        public static UpdateFactTableRequestCommandSources build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommandSources self = new UpdateFactTableRequestCommandSources();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommandSources setAliasName(String aliasName) {
            this.aliasName = aliasName;
            return this;
        }
        public String getAliasName() {
            return this.aliasName;
        }

        public UpdateFactTableRequestCommandSources setCustomSql(String customSql) {
            this.customSql = customSql;
            return this;
        }
        public String getCustomSql() {
            return this.customSql;
        }

        public UpdateFactTableRequestCommandSources setFilterClauses(String filterClauses) {
            this.filterClauses = filterClauses;
            return this;
        }
        public String getFilterClauses() {
            return this.filterClauses;
        }

        public UpdateFactTableRequestCommandSources setFullTableName(String fullTableName) {
            this.fullTableName = fullTableName;
            return this;
        }
        public String getFullTableName() {
            return this.fullTableName;
        }

        public UpdateFactTableRequestCommandSources setPrimary(Boolean primary) {
            this.primary = primary;
            return this;
        }
        public Boolean getPrimary() {
            return this.primary;
        }

        public UpdateFactTableRequestCommandSources setRefMainSourceFieldName(String refMainSourceFieldName) {
            this.refMainSourceFieldName = refMainSourceFieldName;
            return this;
        }
        public String getRefMainSourceFieldName() {
            return this.refMainSourceFieldName;
        }

        public UpdateFactTableRequestCommandSources setSourceTableFields(java.util.List<UpdateFactTableRequestCommandSourcesSourceTableFields> sourceTableFields) {
            this.sourceTableFields = sourceTableFields;
            return this;
        }
        public java.util.List<UpdateFactTableRequestCommandSourcesSourceTableFields> getSourceTableFields() {
            return this.sourceTableFields;
        }

        public UpdateFactTableRequestCommandSources setSourceTableType(String sourceTableType) {
            this.sourceTableType = sourceTableType;
            return this;
        }
        public String getSourceTableType() {
            return this.sourceTableType;
        }

    }

    public static class UpdateFactTableRequestCommand extends TeaModel {
        /**
         * <p>Optional. If omitted, the fields are retained. If specified, it must be a complete and non-empty list. Omitted common fields will be deleted. Retain the ID, name, and type of system partitions. Non-partition and partition fields are numbered starting from 1 based on their relative order in the array. A fact table can have at most one primary key.</p>
         */
        @NameInMap("Attributes")
        public java.util.List<UpdateFactTableRequestCommandAttributes> attributes;

        /**
         * <p>Optional. The business meaning. If omitted, the current description is retained. You can pass an empty string to clear it. Maximum length: 1,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a edit f</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters. Maximum length: 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0af</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. Updates the existing scheduling configuration as needed. Omitted sub-fields retain their original values.</p>
         */
        @NameInMap("Schedule")
        public UpdateFactTableRequestCommandSchedule schedule;

        /**
         * <p>Optional. If omitted, the existing value is retained. If provided, it fully replaces the existing value. An empty array clears all sources, and you must also clear source references in fields. If the array is not empty, each item must specify Primary, and exactly one item must be set to true.</p>
         */
        @NameInMap("Sources")
        public java.util.List<UpdateFactTableRequestCommandSources> sources;

        public static UpdateFactTableRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateFactTableRequestCommand self = new UpdateFactTableRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateFactTableRequestCommand setAttributes(java.util.List<UpdateFactTableRequestCommandAttributes> attributes) {
            this.attributes = attributes;
            return this;
        }
        public java.util.List<UpdateFactTableRequestCommandAttributes> getAttributes() {
            return this.attributes;
        }

        public UpdateFactTableRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateFactTableRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateFactTableRequestCommand setSchedule(UpdateFactTableRequestCommandSchedule schedule) {
            this.schedule = schedule;
            return this;
        }
        public UpdateFactTableRequestCommandSchedule getSchedule() {
            return this.schedule;
        }

        public UpdateFactTableRequestCommand setSources(java.util.List<UpdateFactTableRequestCommandSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<UpdateFactTableRequestCommandSources> getSources() {
            return this.sources;
        }

    }

}
