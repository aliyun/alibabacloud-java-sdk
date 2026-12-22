// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateFactTableRequest extends TeaModel {
    /**
     * <p>必填，以 JSON 对象传入。至少填写一项要修改的内容，未传的字段保留原值。以下示例会替换全部上游依赖。示例 {&quot;Schedule&quot;:{&quot;UpstreamNodes&quot;:[{&quot;NodeId&quot;:&quot;node_123&quot;}]}}。示例中的 ID、名称和表达式请替换为实际值。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public UpdateFactTableRequestCommand command;

    /**
     * <p>必填，传事实表的 ModelId，可取自 CreateFactTable 或 ListLogicalTables 的 FACT 行。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223390</p>
     */
    @NameInMap("ModelId")
    public Long modelId;

    /**
     * <p>必填，操作所在的租户 ID。项目、业务板块及引用的模型必须属于该租户。后续查询和提交使用同一租户。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>选填，实际操作用户的 ID 字符串。操作后查询异步结果时，须保持操作用户一致。</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>必填，传目标项目的正整数 ID。基础模式操作生产环境，标准模式操作开发环境，无需另传 Env。</p>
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
         * <p>每个 Dependencies 元素必填，填写 Sources 中已定义的 AliasName，如 src。匹配时忽略大小写。</p>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>每个 Dependencies 元素必填，非空的来源字段名数组，如 [&quot;order_id&quot;,&quot;amount&quot;]。填写源字段名，不含别名前缀，不接受空白项。</p>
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
         * <p>RelationType=USE_DEFAULT 时必填且不可为空白，用于未匹配的维度值。KEEP_ORIGINAL 时可省略。</p>
         * 
         * <strong>example:</strong>
         * <p>-1</p>
         */
        @NameInMap("DefaultValue")
        public String defaultValue;

        /**
         * <p>选填。TIME_ALIGN 按时间对齐，默认使用此项。MAXPT_ALIGN 使用最新分区。引用小时维度时只允许小时或分钟表按时间对齐，引用分钟维度时只允许分钟表按时间对齐。</p>
         * 
         * <strong>example:</strong>
         * <p>TIME_ALIGN</p>
         */
        @NameInMap("PartitionMappingType")
        public String partitionMappingType;

        /**
         * <p>每条关联必填，传有查看权限的被引用维度表 ModelId。可从 ListLogicalTables 的 DIM 结果中选取。</p>
         * 
         * <strong>example:</strong>
         * <p>223396</p>
         */
        @NameInMap("RefDimId")
        public Long refDimId;

        /**
         * <p>选填，未匹配到维度值时的处理方式。KEEP_ORIGINAL 保留原值，默认使用此项。USE_DEFAULT 使用指定默认值，须同时传 DefaultValue。</p>
         * 
         * <strong>example:</strong>
         * <p>USE_DEFAULT</p>
         */
        @NameInMap("RelationType")
        public String relationType;

        /**
         * <p>每条关联必填，传非空维度角色标识，如 buyer。引用同一维度的不同业务角色应分别命名。</p>
         * 
         * <strong>example:</strong>
         * <p>dim_c21c3ac0an</p>
         */
        @NameInMap("Role")
        public String role;

        /**
         * <p>选填，角色中文名，如买家。用于展示，不能代替 Role。</p>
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
         * <p>普通字段可选 REF（普通属性，新增默认值）、MEASURE（度量）。事件表和流程表另支持 EVENT_TIME（事件时间）。仅流程表支持 BIZ_PROCESS_BEGIN_TIME（开始时间）和 BIZ_PROCESS_END_TIME（结束时间）。仅快照表支持 SNAP_TIME（快照时间）。保留系统分区时省略此项。主键用 PrimaryKey 标识。</p>
         * 
         * <strong>example:</strong>
         * <p>REF</p>
         */
        @NameInMap("AttributeType")
        public String attributeType;

        /**
         * <p>仅流程事实表的 EVENT_TIME 字段使用。新增该类字段时必填，已有字段可沿用原值，传已上线的事件业务活动 ID。其他字段不要传。</p>
         * 
         * <strong>example:</strong>
         * <p>223386</p>
         */
        @NameInMap("BizProcessId")
        public Long bizProcessId;

        /**
         * <p>新增字段必填，传计算引擎支持的数据类型，例如 BIGINT 或 STRING。修改已有字段时可省略，不可更改系统分区字段类型。</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>本字段读取的来源字段清单。每项对应一个来源别名。传入时全量替换，[] 清空，省略保留。修改来源别名时同步更新这里的引用。</p>
         */
        @NameInMap("Dependencies")
        public java.util.List<UpdateFactTableRequestCommandAttributesDependencies> dependencies;

        /**
         * <p>选填，字段含义或使用说明，仅作用于当前字段。省略保留原值。</p>
         * 
         * <strong>example:</strong>
         * <p>关联普通维度的主键</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>选填，字段中文名。更新已有字段时省略保留原值。</p>
         * 
         * <strong>example:</strong>
         * <p>关联普通维度</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>目标字段的计算或取值表达式，如 src.order_id。引用来源字段时，别名须与 Sources 对应，并在 Dependencies 中列出用到的字段。省略保留原表达式。</p>
         * 
         * <strong>example:</strong>
         * <p>src.rpc_dim_id</p>
         */
        @NameInMap("FieldLogicFragment")
        public String fieldLogicFragment;

        /**
         * <p>修改已有字段时必填，传草稿详情中的字段 ID，每个 ID 只能出现一次。新增字段省略 Id。不能用数组下标或字段名称代替 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>223521</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>新增字段必填，已有字段省略沿用原名。表内字段名不区分大小写且必须唯一，不可重命名系统分区字段。</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_dim_id</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>是否分区字段。系统分区必须保留原 ID，不可改为普通字段。分区字段不能设为主键或关联维度。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Partition")
        public Boolean partition;

        /**
         * <p>是否主键。分区字段不可设为主键。新增时省略为 false，已有字段省略时保留原值。事实表最多一个主键。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("PrimaryKey")
        public Boolean primaryKey;

        /**
         * <p>非分区字段可关联维度。传入时完整替换，省略保留，[] 移除所有关联。分区字段不可传非空关联。</p>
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
         * <p>提供 DependencyPeriod 时必填。CURRENT_PERIOD 表示当日，LAST_PERIOD 表示前一日，LAST_N_PERIOD 表示前 N 日，LAST_24_HOUR 表示本次定时运行时间之前的 24 小时。自依赖不可选 CURRENT_PERIOD。项目根节点沿用 CURRENT_PERIOD。</p>
         * 
         * <strong>example:</strong>
         * <p>CURRENT_PERIOD</p>
         */
        @NameInMap("DependencyPeriodType")
        public String dependencyPeriodType;

        /**
         * <p>DependencyPeriodType=LAST_N_PERIOD 时必填，按天传偏移量，例如 3 表示向前偏移 3 天。与产品界面一致，建议传 1 至 15 的整数。其他类型省略。</p>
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
         * <p>是否需要手动补充产出任务。为 true 且缺少 NodeId 时，保留来源表名并核实上游。按已知 NodeId 手动关联时可省略。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AddManually")
        public Boolean addManually;

        /**
         * <p>是否为自动解析所得的依赖。复用结果时保留原值。手工指定 NodeId 时可直接省略，默认为 false。没有 NodeId 时默认 true。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoParse")
        public Boolean autoParse;

        /**
         * <p>节点业务类型。SCRIPT 表示脚本节点，LOGICAL_TABLE 表示逻辑表节点。手动指定 NodeId 时可省略，若填写必须与节点实际类型相符。</p>
         * 
         * <strong>example:</strong>
         * <p>SCRIPT</p>
         */
        @NameInMap("BizType")
        public String bizType;

        /**
         * <p>依赖的上游字段名数组。只依赖表时可以是空数组。填写时各字段名不可为空白。</p>
         */
        @NameInMap("DependFields")
        public java.util.List<String> dependFields;

        /**
         * <p>依赖哪个调度周期的上游实例。省略时按调度配置补齐。指定时必须填写 DependencyPeriodType，手动自依赖不能指向本周期。</p>
         */
        @NameInMap("DependencyPeriod")
        public UpdateFactTableRequestCommandScheduleUpstreamNodesDependencyPeriod dependencyPeriod;

        /**
         * <p>上游实例选择策略。ALL 选全部，FIRST 选第一个，LAST 选最后一个，NEAR 选不早于下游的最近一个，NEAR_LAST 选不晚于下游的最近一个。根节点用 LAST，其他上游可省略以使用默认配置。</p>
         * 
         * <strong>example:</strong>
         * <p>LAST</p>
         */
        @NameInMap("DependencyStrategy")
        public String dependencyStrategy;

        /**
         * <p>触发条件。逻辑表上游使用 ALL_SUCCESS（全部成功）。对允许修改触发条件的脚本上游，还可用 ALL_FAILED（全部最终失败）或 ALL_COMPLETED（全部到达终态）。省略时使用默认配置。</p>
         * 
         * <strong>example:</strong>
         * <p>ALL_SUCCESS</p>
         */
        @NameInMap("EdgeDependencyStrategy")
        public String edgeDependencyStrategy;

        /**
         * <p>受该依赖影响的当前表字段名数组。手动添加依赖时省略表示影响当前表所有非分区字段，数组元素不能是空白字符串。</p>
         */
        @NameInMap("EffectFields")
        public java.util.List<String> effectFields;

        /**
         * <p>调度节点的字符串 ID。手动指定上游时填写，可取解析结果或 RootNode.NodeId。解析不到产出任务时可为空，此时须保留 AddManually=true 和非空的 NodeOutputTableName。</p>
         * 
         * <strong>example:</strong>
         * <p>n_8189818084404887553</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>调度节点名称，用于展示和排查依赖。手工录入可省略，不能用节点名称代替 NodeId。</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>节点的调度输出名称。复用解析结果时保留，手动按 NodeId 关联时可省略。</p>
         * 
         * <strong>example:</strong>
         * <p>virtual_root_node_8189818084404887552</p>
         */
        @NameInMap("NodeOutputName")
        public String nodeOutputName;

        /**
         * <p>节点产出的表名。逻辑表节点须能确定单张表，格式为 库名.表名，不要用逗号拼接多张表。未解析出节点 ID 时必填。</p>
         * 
         * <strong>example:</strong>
         * <p>odps_vvp_dev.ods_payment</p>
         */
        @NameInMap("NodeOutputTableName")
        public String nodeOutputTableName;

        /**
         * <p>调度系统提供的节点类型标识，随具体任务类型变化。手动关联时只需传 NodeId，无需自行填写类型。</p>
         * 
         * <strong>example:</strong>
         * <p>DATA_PROCESS</p>
         */
        @NameInMap("NodeType")
        public String nodeType;

        /**
         * <p>是否依赖当前表自身。手动传 true 时 NodeId 必须是本表输出节点，且不可使用 CURRENT_PERIOD。普通外部依赖可省略。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SelfDepend")
        public Boolean selfDepend;

        /**
         * <p>是否为有效依赖。保存时省略默认为 true。解析结果为 false 时先检查节点，不能仅修改标记来修复缺失的上游。</p>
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
         * <p>选填。调整运行时间时填写 Cron 表达式，须与逻辑表已有的数据时效和项目调度规则一致。例如日表每天凌晨 2 点运行可传 0 0 2 * * ?。仅调整资源组或上游依赖时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 0 * * ?</p>
         */
        @NameInMap("CronExpression")
        public String cronExpression;

        /**
         * <p>选填，调度资源组 ID 字符串。使用当前项目有权使用的资源组 ID，省略保留现有配置。</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>选填。保存草稿时，省略或传 null 保留现有依赖，传 [] 清空全部依赖，传非空数组全量替换。可使用 ParseLogicalTableDependency 返回的 Data.UpstreamNodes，也可按 NodeId 手动配置或与解析结果合并。提交时至少需要一个有效的本周期上游节点（DependencyPeriod.DependencyPeriodType=CURRENT_PERIOD）。仅配置跨周期依赖可能导致提交失败，错误码为 NONE_DEPENDENCY。若没有本周期业务上游且 Data.RootNode 可用，可将其作为本周期依赖加入数组，并保留所需的跨周期节点。项目根节点只能使用 CURRENT_PERIOD。</p>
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
         * <p>传入来源字段时必填，填写实际列类型，例如 BIGINT。它描述来源列，目标字段的类型请填 Attributes[].DataType。</p>
         * 
         * <strong>example:</strong>
         * <p>BIGINT</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>传入来源字段时必填，使用表或 SQL 返回的实际列名，不含来源别名。</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_dim_id</p>
         */
        @NameInMap("FieldName")
        public String fieldName;

        /**
         * <p>选填，true 表示来源分区字段。省略按普通字段处理。此标记只作用于来源列。</p>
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
         * <p>每个来源必填，表内别名不区分大小写且必须唯一。例如 src。用于 FieldLogicFragment 和 Dependencies 中的来源引用。</p>
         * 
         * <strong>example:</strong>
         * <p>src</p>
         */
        @NameInMap("AliasName")
        public String aliasName;

        /**
         * <p>SourceTableType=CUSTOM_SQL 时必填，传可执行的来源查询 SQL，输出列需与字段映射一致。直接引用表时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT CAST(1 AS BIGINT) AS rpc_id, CAST(1 AS BIGINT) AS rpc_dim_id, CAST(&quot;2026-12-19 00:00:00&quot; AS TIMESTAMP) AS rpc_time, CAST(10 AS BIGINT) AS rpc_amount</p>
         */
        @NameInMap("CustomSql")
        public String customSql;

        /**
         * <p>选填，来源过滤条件。来源为分区表时，按项目提交规则配置必要的分区过滤。仅作用于这一项来源。</p>
         * 
         * <strong>example:</strong>
         * <p>ds = &quot;${bizdate}&quot;</p>
         */
        @NameInMap("FilterClauses")
        public String filterClauses;

        /**
         * <p>SourceTableType 为 PHYSICAL_TABLE 或 LOGICAL_TABLE 时必填，填写来源表全名，如库名.表名。CUSTOM_SQL 时可省略。</p>
         * 
         * <strong>example:</strong>
         * <p>odps_vvp_dev.ods_payment</p>
         */
        @NameInMap("FullTableName")
        public String fullTableName;

        /**
         * <p>每个来源必填，显式传 true 或 false。非空 Sources 中必须恰有一个主来源，其余为 false。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Primary")
        public Boolean primary;

        /**
         * <p>逻辑表有主键时，每个来源都要填写，包括唯一的主来源（Primary=true）。无主键时省略。填写当前来源中与逻辑表主键关联的字段名，不带别名，字段类型须与主键兼容。物理表和逻辑表填写来源列名，自定义 SQL 填写查询结果列名。例如主来源用 src.id、从来源用 ext.geo_id 关联时，分别填 id 和 geo_id。接口不会从 Attributes 中的 FieldLogicFragment 或 Dependencies 自动推导此值。</p>
         * 
         * <strong>example:</strong>
         * <p>rpc_id</p>
         */
        @NameInMap("RefMainSourceFieldName")
        public String refMainSourceFieldName;

        /**
         * <p>选填，当前来源的字段元数据。指定后按数组顺序保存，分区字段按出现顺序单独从 1 编号。每项都要填写 FieldName 和 DataType。</p>
         */
        @NameInMap("SourceTableFields")
        public java.util.List<UpdateFactTableRequestCommandSourcesSourceTableFields> sourceTableFields;

        /**
         * <p>每个来源必填。PHYSICAL_TABLE 为物理表，LOGICAL_TABLE 为逻辑表，CUSTOM_SQL 为自定义 SQL。前两种填 FullTableName，最后一种填 CustomSql。</p>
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
         * <p>选填。省略保留字段，传入时必须是完整非空列表，遗漏的普通字段会被删除。保留系统分区的 ID、名称和类型。非分区和分区字段分别按数组相对顺序从 1 编号。事实表最多一个主键。</p>
         */
        @NameInMap("Attributes")
        public java.util.List<UpdateFactTableRequestCommandAttributes> attributes;

        /**
         * <p>选填，填写业务含义。省略时保留当前描述。可传空字符串清空，最多 1000 个字符。</p>
         * 
         * <strong>example:</strong>
         * <p>c21c3ac0a编辑f</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>选填，新的中文名。只修改中文名时也须保留其他必填参数。最多 128 个字符。</p>
         * 
         * <strong>example:</strong>
         * <p>联调c21c3ac0af</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>选填，按需更新已有调度配置，省略的子字段保留原值。</p>
         */
        @NameInMap("Schedule")
        public UpdateFactTableRequestCommandSchedule schedule;

        /**
         * <p>选填，省略保留，传入时全量替换。[] 清空全部来源，须同时清理字段中的来源引用。非空时每项填写 Primary 且恰有一个 true。</p>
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
