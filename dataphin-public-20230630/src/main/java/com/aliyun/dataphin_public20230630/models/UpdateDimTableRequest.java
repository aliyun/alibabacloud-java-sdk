// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateDimTableRequest extends TeaModel {
    /**
     * <p>Required. Pass as a JSON object. Specify at least one item to be modified. Unpassed fields retain their original values. Example: {&quot;Description&quot;:&quot;Basic customer information&quot;}. Replace the IDs, names, and expressions in the example with actual values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateDimTableRequestCommand command;

    /**
     * <p>Required. The ModelId of the dimension table. You can obtain it from the DIM row in the response of CreateDimTable or ListLogicalTables.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223396</p>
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
     * <p>Required. The positive integer ID of the target project. In basic mode, operations are performed in the production environment. In standard mode, operations are performed in the development environment. You do not need to pass Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static UpdateDimTableRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDimTableRequest self = new UpdateDimTableRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDimTableRequest setCommand(UpdateDimTableRequestCommand command) {
        this.command = command;
        return this;
    }
    public UpdateDimTableRequestCommand getCommand() {
        return this.command;
    }

    public UpdateDimTableRequest setModelId(Long modelId) {
        this.modelId = modelId;
        return this;
    }
    public Long getModelId() {
        return this.modelId;
    }

    public UpdateDimTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdateDimTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdateDimTableRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class UpdateDimTableRequestCommandAttributesDependencies extends TeaModel {
        /**
         * <p>Required for each Dependencies element. The AliasName defined in Sources, such as src. Case-insensitive when matching.</p>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>Required for each Dependencies element. A non-empty array of source field names, such as [&quot;order_id&quot;,&quot;amount&quot;]. Specify the source field names without the alias prefix. Empty items are not accepted.</p>
         */
        @NameInMap("FieldNames")
        public java.util.List<String> fieldNames;

        public static UpdateDimTableRequestCommandAttributesDependencies build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandAttributesDependencies self = new UpdateDimTableRequestCommandAttributesDependencies();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandAttributesDependencies setAliasName(String aliasName) {
            this.aliasName = aliasName;
            return this;
        }
        public String getAliasName() {
            return this.aliasName;
        }

        public UpdateDimTableRequestCommandAttributesDependencies setFieldNames(java.util.List<String> fieldNames) {
            this.fieldNames = fieldNames;
            return this;
        }
        public java.util.List<String> getFieldNames() {
            return this.fieldNames;
        }

    }

    public static class UpdateDimTableRequestCommandAttributesRelations extends TeaModel {
        /**
         * <p>Required and cannot be empty when RelationType is USE_DEFAULT. Used for unmatched dimension values. Can be omitted when RelationType is KEEP_ORIGINAL.</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("DefaultValue")
        public String defaultValue;

        /**
         * <p>Optional. TIME_ALIGN aligns by time and is the default. MAXPT_ALIGN uses the latest partition. When referencing an hourly dimension, only hourly or minute tables can be aligned by time. When referencing a minute dimension, only minute tables can be aligned by time.</p>
         * 
         * <strong>example:</strong>
         * <p>TIME_ALIGN</p>
         */
        @NameInMap("PartitionMappingType")
        public String partitionMappingType;

        /**
         * <p>Required for each relation. The ModelId of the referenced dimension table that you have view permissions for. You can select it from the DIM results of ListLogicalTables.</p>
         * 
         * <strong>example:</strong>
         * <p>223501</p>
         */
        @NameInMap("RefDimId")
        public Long refDimId;

        /**
         * <p>Optional. The processing method when a dimension value is not matched. KEEP_ORIGINAL retains the original value and is the default. USE_DEFAULT uses the specified default value, and DefaultValue must be passed at the same time.</p>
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
         * <p>dim_c21c3ac0ae</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>Optional. The Chinese name of the role, such as buyer. Used for display purposes and cannot replace Role.</p>
         * 
         * <strong>example:</strong>
         * <p>Update c21c3ac0ae</p>
         */
        @NameInMap("RoleDisplayName")
        public String roleDisplayName;

        public static UpdateDimTableRequestCommandAttributesRelations build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandAttributesRelations self = new UpdateDimTableRequestCommandAttributesRelations();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandAttributesRelations setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public UpdateDimTableRequestCommandAttributesRelations setPartitionMappingType(String partitionMappingType) {
            this.partitionMappingType = partitionMappingType;
            return this;
        }
        public String getPartitionMappingType() {
            return this.partitionMappingType;
        }

        public UpdateDimTableRequestCommandAttributesRelations setRefDimId(Long refDimId) {
            this.refDimId = refDimId;
            return this;
        }
        public Long getRefDimId() {
            return this.refDimId;
        }

        public UpdateDimTableRequestCommandAttributesRelations setRelationType(String relationType) {
            this.relationType = relationType;
            return this;
        }
        public String getRelationType() {
            return this.relationType;
        }

        public UpdateDimTableRequestCommandAttributesRelations setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public UpdateDimTableRequestCommandAttributesRelations setRoleDisplayName(String roleDisplayName) {
            this.roleDisplayName = roleDisplayName;
            return this;
        }
        public String getRoleDisplayName() {
            return this.roleDisplayName;
        }

    }

    public static class UpdateDimTableRequestCommandAttributes extends TeaModel {
        /**
         * <p>Required for new fields. The data type supported by the computing engine, such as BIGINT or STRING. Can be omitted when modifying an existing field. You cannot change the data type of a system partition field.</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The list of source fields read by this field. Each item corresponds to a source alias. If passed, it fully replaces the existing list. Pass [] to clear it. If omitted, the existing list is retained. When modifying a source alias, synchronously update the references here.</p>
         */
        @NameInMap("Dependencies")
        public java.util.List<UpdateDimTableRequestCommandAttributesDependencies> dependencies;

        /**
         * <p>Optional. The meaning or usage instructions of the field, which applies only to the current field. If omitted, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Common dimension primary key</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The Chinese name of the field. If omitted when updating an existing field, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_primary key</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The calculation or value retrieval expression of the target field, such as src.order_id. When referencing source fields, the alias must correspond to Sources, and the used fields must be listed in Dependencies. If omitted, the original expression is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>src.rpc_id</p>
         */
        @NameInMap("FieldLogicFragment")
        public String fieldLogicFragment;

        /**
         * <p>Required when modifying an existing field. The field ID in the draft details. Each ID can appear only once. Omit Id for new fields. You cannot use array indexes or field names instead of IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>223397</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>Required for new fields. Omit for existing fields to keep the original name. Field names in the table are case-insensitive and must be unique. You cannot rename system partition fields.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0aon_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Specifies whether the field is a partition field. The original ID of a system partition must be retained and cannot be changed to a common field. Partition fields cannot be set as primary keys or associated dimensions.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Partition")
        public Boolean partition;

        /**
         * <p>Non-partition fields can be associated with dimensions. If passed, it fully replaces the existing associations. If omitted, the existing associations are retained. Pass [] to remove all associations. Non-empty associations cannot be passed for partition fields.</p>
         */
        @NameInMap("Relations")
        public java.util.List<UpdateDimTableRequestCommandAttributesRelations> relations;

        public static UpdateDimTableRequestCommandAttributes build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandAttributes self = new UpdateDimTableRequestCommandAttributes();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandAttributes setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public UpdateDimTableRequestCommandAttributes setDependencies(java.util.List<UpdateDimTableRequestCommandAttributesDependencies> dependencies) {
            this.dependencies = dependencies;
            return this;
        }
        public java.util.List<UpdateDimTableRequestCommandAttributesDependencies> getDependencies() {
            return this.dependencies;
        }

        public UpdateDimTableRequestCommandAttributes setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateDimTableRequestCommandAttributes setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateDimTableRequestCommandAttributes setFieldLogicFragment(String fieldLogicFragment) {
            this.fieldLogicFragment = fieldLogicFragment;
            return this;
        }
        public String getFieldLogicFragment() {
            return this.fieldLogicFragment;
        }

        public UpdateDimTableRequestCommandAttributes setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public UpdateDimTableRequestCommandAttributes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateDimTableRequestCommandAttributes setPartition(Boolean partition) {
            this.partition = partition;
            return this;
        }
        public Boolean getPartition() {
            return this.partition;
        }

        public UpdateDimTableRequestCommandAttributes setRelations(java.util.List<UpdateDimTableRequestCommandAttributesRelations> relations) {
            this.relations = relations;
            return this;
        }
        public java.util.List<UpdateDimTableRequestCommandAttributesRelations> getRelations() {
            return this.relations;
        }

    }

    public static class UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod extends TeaModel {
        /**
         * <p>Required when DependencyPeriod is provided. Valid values: CURRENT_PERIOD for the current day, LAST_PERIOD for the previous day, LAST_N_PERIOD for the previous N days, and LAST_24_HOUR for the 24 hours before the current scheduled run time. CURRENT_PERIOD cannot be selected for self-dependencies. The project root node uses CURRENT_PERIOD.</p>
         * 
         * <strong>example:</strong>
         * <p>CURRENT_PERIOD</p>
         */
        @NameInMap("DependencyPeriodType")
        public String dependencyPeriodType;

        /**
         * <p>Required when DependencyPeriodType is LAST_N_PERIOD. Specify the offset in days. For example, 3 indicates an offset of 3 days backward. To align with the product console, specify an integer from 1 to 15. Omit this parameter for other types.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PeriodOffset")
        public Integer periodOffset;

        public static UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod self = new UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod setDependencyPeriodType(String dependencyPeriodType) {
            this.dependencyPeriodType = dependencyPeriodType;
            return this;
        }
        public String getDependencyPeriodType() {
            return this.dependencyPeriodType;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod setPeriodOffset(Integer periodOffset) {
            this.periodOffset = periodOffset;
            return this;
        }
        public Integer getPeriodOffset() {
            return this.periodOffset;
        }

    }

    public static class UpdateDimTableRequestCommandScheduleUpstreamNodes extends TeaModel {
        /**
         * <p>Specifies whether to manually supplement the output task. When set to true and NodeId is missing, the source table name is retained and the upstream node must be verified. This can be omitted when manually associating with a known NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AddManually")
        public Boolean addManually;

        /**
         * <p>Specifies whether the dependency is obtained through automatic parsing. Retain the original value when reusing results. This can be omitted when manually specifying NodeId, and defaults to false. If NodeId is not provided, it defaults to true.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoParse")
        public Boolean autoParse;

        /**
         * <p>The business type of the node. Valid values: SCRIPT for script nodes and LOGICAL_TABLE for logical table nodes. This can be omitted when manually specifying NodeId. If specified, it must match the actual type of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>SCRIPT</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>The array of dependent upstream field names. This can be an empty array if the dependency is only on the table. When specified, field names cannot be blank.</p>
         */
        @NameInMap("DependFields")
        public java.util.List<String> dependFields;

        /**
         * <p>The scheduling period of the dependent upstream instance. If omitted, it is populated based on the schedule configuration. When specified, DependencyPeriodType must be provided. Manual self-dependencies cannot point to the current period.</p>
         */
        @NameInMap("DependencyPeriod")
        public UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod dependencyPeriod;

        /**
         * <p>The selection policy for upstream instances. Valid values: ALL, FIRST, LAST, NEAR, and NEAR_LAST. ALL selects all instances. FIRST selects the first instance. LAST selects the last instance. NEAR selects the nearest instance not earlier than the downstream node. NEAR_LAST selects the nearest instance not later than the downstream node. Use LAST for the root node. For other upstream nodes, this can be omitted to use the default configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>LAST</p>
         */
        @NameInMap("DependencyStrategy")
        public String dependencyStrategy;

        /**
         * <p>The trigger condition. Use ALL_SUCCESS for logical table upstream nodes, which means all instances are successful. For script upstream nodes that allow modifying the conditional trigger, the available options also include ALL_FAILED, which means all instances ultimately failed, or ALL_COMPLETED, which means all instances reached the desired state. If omitted, the default configuration is used.</p>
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
         * <p>The string ID of the scheduling node. Specify this when manually configuring upstream nodes. You can use the parsing result or RootNode.NodeId. This can be empty if the output task cannot be parsed. In this case, you must retain AddManually as true and provide a non-empty NodeOutputTableName.</p>
         * 
         * <strong>example:</strong>
         * <p>n_8189818084404887553</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The name of the scheduling node, used for display and dependency troubleshooting. This can be omitted for manual entry. You cannot use the node name to replace NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The scheduling output name of the node. Retain this when reusing parsing results. It can be omitted when manually associating by NodeId.</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeOutputName")
        public String nodeOutputName;

        /**
         * <p>The name of the table produced by the node. For logical table nodes, a single table must be identified in the format of database_name.table_name. Do not concatenate multiple tables with commas. This is required when the node ID is not parsed.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_vvp_dev.ods_payment</p>
         */
        @NameInMap("NodeOutputTableName")
        public String nodeOutputTableName;

        /**
         * <p>The node type identifier provided by the scheduling system, which varies with the specific task type. When manually associating nodes, you only need to pass NodeId and do not need to specify the type.</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_PROCESS</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>Specifies whether to depend on the current table itself. When manually set to true, NodeId must be the output node of the current table, and CURRENT_PERIOD cannot be used. This can be omitted for regular external dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SelfDepend")
        public Boolean selfDepend;

        /**
         * <p>Specifies whether the dependency is valid. If omitted during saving, it defaults to true. If the parsing result is false, check the node first. You cannot fix missing upstream nodes by merely modifying this flag.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Valid")
        public Boolean valid;

        public static UpdateDimTableRequestCommandScheduleUpstreamNodes build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandScheduleUpstreamNodes self = new UpdateDimTableRequestCommandScheduleUpstreamNodes();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setAddManually(Boolean addManually) {
            this.addManually = addManually;
            return this;
        }
        public Boolean getAddManually() {
            return this.addManually;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setAutoParse(Boolean autoParse) {
            this.autoParse = autoParse;
            return this;
        }
        public Boolean getAutoParse() {
            return this.autoParse;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setBizType(String bizType) {
            this.bizType = bizType;
            return this;
        }
        public String getBizType() {
            return this.bizType;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setDependFields(java.util.List<String> dependFields) {
            this.dependFields = dependFields;
            return this;
        }
        public java.util.List<String> getDependFields() {
            return this.dependFields;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setDependencyPeriod(UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod dependencyPeriod) {
            this.dependencyPeriod = dependencyPeriod;
            return this;
        }
        public UpdateDimTableRequestCommandScheduleUpstreamNodesDependencyPeriod getDependencyPeriod() {
            return this.dependencyPeriod;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setDependencyStrategy(String dependencyStrategy) {
            this.dependencyStrategy = dependencyStrategy;
            return this;
        }
        public String getDependencyStrategy() {
            return this.dependencyStrategy;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setEdgeDependencyStrategy(String edgeDependencyStrategy) {
            this.edgeDependencyStrategy = edgeDependencyStrategy;
            return this;
        }
        public String getEdgeDependencyStrategy() {
            return this.edgeDependencyStrategy;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setEffectFields(java.util.List<String> effectFields) {
            this.effectFields = effectFields;
            return this;
        }
        public java.util.List<String> getEffectFields() {
            return this.effectFields;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setNodeOutputName(String nodeOutputName) {
            this.nodeOutputName = nodeOutputName;
            return this;
        }
        public String getNodeOutputName() {
            return this.nodeOutputName;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setNodeOutputTableName(String nodeOutputTableName) {
            this.nodeOutputTableName = nodeOutputTableName;
            return this;
        }
        public String getNodeOutputTableName() {
            return this.nodeOutputTableName;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setNodeType(String nodeType) {
            this.nodeType = nodeType;
            return this;
        }
        public String getNodeType() {
            return this.nodeType;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setSelfDepend(Boolean selfDepend) {
            this.selfDepend = selfDepend;
            return this;
        }
        public Boolean getSelfDepend() {
            return this.selfDepend;
        }

        public UpdateDimTableRequestCommandScheduleUpstreamNodes setValid(Boolean valid) {
            this.valid = valid;
            return this;
        }
        public Boolean getValid() {
            return this.valid;
        }

    }

    public static class UpdateDimTableRequestCommandSchedule extends TeaModel {
        /**
         * <p>Optional. The Cron expression used when adjusting the run time. It must be consistent with the existing data timeliness and project scheduling rules of the logical table. For example, to run a daily table at 2:00 AM every day, specify 0 0 2 * * ?. Omit this parameter when only adjusting the resource group or upstream dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 0 * * ?</p>
         */
        @NameInMap("CronExpression")
        public String cronExpression;

        /**
         * <p>Optional. The ID string of the scheduling resource group. Use the ID of a resource group that the current project has permission to use. If omitted, the existing configuration is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>Optional. When saving a draft, omit or pass null to retain existing dependencies, pass an empty array to clear all dependencies, or pass a non-empty array to replace all dependencies. You can use the Data.UpstreamNodes returned by ParseLogicalTableDependency, manually configure by NodeId, or merge with the parsing results. When submitting, at least one valid current-period upstream node is required, where DependencyPeriod.DependencyPeriodType is CURRENT_PERIOD. Configuring only cross-period dependencies may cause submission to fail with the error code NONE_DEPENDENCY. If there is no current-period business upstream and Data.RootNode is available, you can add it to the array as a current-period dependency and retain the required cross-period nodes. The project root node can only use CURRENT_PERIOD.</p>
         */
        @NameInMap("UpstreamNodes")
        public java.util.List<UpdateDimTableRequestCommandScheduleUpstreamNodes> upstreamNodes;

        public static UpdateDimTableRequestCommandSchedule build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandSchedule self = new UpdateDimTableRequestCommandSchedule();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandSchedule setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public UpdateDimTableRequestCommandSchedule setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public UpdateDimTableRequestCommandSchedule setUpstreamNodes(java.util.List<UpdateDimTableRequestCommandScheduleUpstreamNodes> upstreamNodes) {
            this.upstreamNodes = upstreamNodes;
            return this;
        }
        public java.util.List<UpdateDimTableRequestCommandScheduleUpstreamNodes> getUpstreamNodes() {
            return this.upstreamNodes;
        }

    }

    public static class UpdateDimTableRequestCommandSourcesSourceTableFields extends TeaModel {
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
         * <p>rpc_id</p>
         */
        @NameInMap("FieldName")
        public String fieldName;

        /**
         * <p>Optional. Specifies whether the field is a source partition field. A value of true indicates a partition field. If omitted, the field is treated as a regular field. This flag applies only to source columns.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsPartition")
        public Boolean isPartition;

        public static UpdateDimTableRequestCommandSourcesSourceTableFields build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandSourcesSourceTableFields self = new UpdateDimTableRequestCommandSourcesSourceTableFields();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandSourcesSourceTableFields setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public UpdateDimTableRequestCommandSourcesSourceTableFields setFieldName(String fieldName) {
            this.fieldName = fieldName;
            return this;
        }
        public String getFieldName() {
            return this.fieldName;
        }

        public UpdateDimTableRequestCommandSourcesSourceTableFields setIsPartition(Boolean isPartition) {
            this.isPartition = isPartition;
            return this;
        }
        public Boolean getIsPartition() {
            return this.isPartition;
        }

    }

    public static class UpdateDimTableRequestCommandSources extends TeaModel {
        /**
         * <p>Required for each source. The alias is case-insensitive and must be unique within the table, such as src. It is used for source references in FieldLogicFragment and Dependencies.</p>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>Required when SourceTableType is CUSTOM_SQL. Provide an executable source query SQL statement. The output columns must match the field mappings. Omit this parameter when directly referencing a table.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT CAST(1 AS BIGINT) AS rpc_id</p>
         */
        @NameInMap("CustomSql")
        public String customSql;

        /**
         * <p>Optional. The filter conditions for the source. If the source is a partitioned table, configure the necessary partition filters according to the project submission rules. This applies only to the current source.</p>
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
         * <p>Required for each source. Explicitly set to true or false. In a non-empty Sources array, exactly one source must be the primary source, and the rest must be set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Primary")
        public Boolean primary;

        /**
         * <p>The name of the referenced primary source field when a secondary source needs to reference a field from the primary source. This can be omitted for the primary source.</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_id</p>
         */
        @NameInMap("RefMainSourceFieldName")
        public String refMainSourceFieldName;

        /**
         * <p>Optional. The field metadata for the current source. If specified, the fields are saved in the order of the array. Partition fields are numbered separately starting from 1 based on their order of appearance. You must specify FieldName and DataType for each item.</p>
         */
        @NameInMap("SourceTableFields")
        public java.util.List<UpdateDimTableRequestCommandSourcesSourceTableFields> sourceTableFields;

        /**
         * <p>Required for each source. Valid values: PHYSICAL_TABLE for physical tables, LOGICAL_TABLE for logical tables, and CUSTOM_SQL for custom SQL statements. For the first two types, specify FullTableName. For the last type, specify CustomSql.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_SQL</p>
         */
        @NameInMap("SourceTableType")
        public String sourceTableType;

        public static UpdateDimTableRequestCommandSources build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommandSources self = new UpdateDimTableRequestCommandSources();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommandSources setAliasName(String aliasName) {
            this.aliasName = aliasName;
            return this;
        }
        public String getAliasName() {
            return this.aliasName;
        }

        public UpdateDimTableRequestCommandSources setCustomSql(String customSql) {
            this.customSql = customSql;
            return this;
        }
        public String getCustomSql() {
            return this.customSql;
        }

        public UpdateDimTableRequestCommandSources setFilterClauses(String filterClauses) {
            this.filterClauses = filterClauses;
            return this;
        }
        public String getFilterClauses() {
            return this.filterClauses;
        }

        public UpdateDimTableRequestCommandSources setFullTableName(String fullTableName) {
            this.fullTableName = fullTableName;
            return this;
        }
        public String getFullTableName() {
            return this.fullTableName;
        }

        public UpdateDimTableRequestCommandSources setPrimary(Boolean primary) {
            this.primary = primary;
            return this;
        }
        public Boolean getPrimary() {
            return this.primary;
        }

        public UpdateDimTableRequestCommandSources setRefMainSourceFieldName(String refMainSourceFieldName) {
            this.refMainSourceFieldName = refMainSourceFieldName;
            return this;
        }
        public String getRefMainSourceFieldName() {
            return this.refMainSourceFieldName;
        }

        public UpdateDimTableRequestCommandSources setSourceTableFields(java.util.List<UpdateDimTableRequestCommandSourcesSourceTableFields> sourceTableFields) {
            this.sourceTableFields = sourceTableFields;
            return this;
        }
        public java.util.List<UpdateDimTableRequestCommandSourcesSourceTableFields> getSourceTableFields() {
            return this.sourceTableFields;
        }

        public UpdateDimTableRequestCommandSources setSourceTableType(String sourceTableType) {
            this.sourceTableType = sourceTableType;
            return this;
        }
        public String getSourceTableType() {
            return this.sourceTableType;
        }

    }

    public static class UpdateDimTableRequestCommand extends TeaModel {
        /**
         * <p>Optional. If omitted, the fields are retained. If passed, it must be a complete non-empty list, and omitted common fields will be deleted. Retain the ID, name, and type of the system partition. Non-partition and partition fields are numbered starting from 1 according to their relative order in the array. For common dimensions, you must pass the Id of the original primary key field. The system retains the primary key based on the Id, and you cannot change or add primary keys. Cannot be passed for virtual dimensions.</p>
         */
        @NameInMap("Attributes")
        public java.util.List<UpdateDimTableRequestCommandAttributes> attributes;

        /**
         * <p>Optional. The business meaning. If omitted, the current description is retained. You can pass an empty string to clear it. Maximum length: 1,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a edit n</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>Optional. The new Chinese name. If you only modify the Chinese name, you must still retain other required parameters. Maximum length: 128 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Integration testing c21c3ac0an</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>Optional. Updates the existing schedule configuration as needed. Omitted sub-fields retain their original values. Do not specify this parameter for virtual dimensions.</p>
         */
        @NameInMap("Schedule")
        public UpdateDimTableRequestCommandSchedule schedule;

        /**
         * <p>Optional. Omit to retain the existing value, or provide an array to replace all sources. An empty array clears all sources, and you must also clear source references in fields. If the array is not empty, specify the Primary property for each item and ensure exactly one is set to true. Do not specify this parameter for virtual dimensions.</p>
         */
        @NameInMap("Sources")
        public java.util.List<UpdateDimTableRequestCommandSources> sources;

        public static UpdateDimTableRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdateDimTableRequestCommand self = new UpdateDimTableRequestCommand();
            return TeaModel.build(map, self);
        }

        public UpdateDimTableRequestCommand setAttributes(java.util.List<UpdateDimTableRequestCommandAttributes> attributes) {
            this.attributes = attributes;
            return this;
        }
        public java.util.List<UpdateDimTableRequestCommandAttributes> getAttributes() {
            return this.attributes;
        }

        public UpdateDimTableRequestCommand setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateDimTableRequestCommand setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateDimTableRequestCommand setSchedule(UpdateDimTableRequestCommandSchedule schedule) {
            this.schedule = schedule;
            return this;
        }
        public UpdateDimTableRequestCommandSchedule getSchedule() {
            return this.schedule;
        }

        public UpdateDimTableRequestCommand setSources(java.util.List<UpdateDimTableRequestCommandSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<UpdateDimTableRequestCommandSources> getSources() {
            return this.sources;
        }

    }

}
