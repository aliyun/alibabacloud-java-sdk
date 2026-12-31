// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdatePipelineIncrementallyRequest extends TeaModel {
    /**
     * <p>The request context information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Context")
    public UpdatePipelineIncrementallyRequestContext context;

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
     * <p>The ID of the user who performs the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Specifies the existing task and the content to be updated. Provide at least one actual change. Configurations that are not passed retain their original values.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("UpdateCommand")
    public UpdatePipelineIncrementallyRequestUpdateCommand updateCommand;

    public static UpdatePipelineIncrementallyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePipelineIncrementallyRequest self = new UpdatePipelineIncrementallyRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePipelineIncrementallyRequest setContext(UpdatePipelineIncrementallyRequestContext context) {
        this.context = context;
        return this;
    }
    public UpdatePipelineIncrementallyRequestContext getContext() {
        return this.context;
    }

    public UpdatePipelineIncrementallyRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdatePipelineIncrementallyRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdatePipelineIncrementallyRequest setUpdateCommand(UpdatePipelineIncrementallyRequestUpdateCommand updateCommand) {
        this.updateCommand = updateCommand;
        return this;
    }
    public UpdatePipelineIncrementallyRequestUpdateCommand getUpdateCommand() {
        return this.updateCommand;
    }

    public static class UpdatePipelineIncrementallyRequestContext extends TeaModel {
        /**
         * <p>The current operation environment. Valid values: DEV: the development environment. PROD: the production environment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("Env")
        public String env;

        /**
         * <p>The ID of the project to which the task to be operated belongs. Workflows are supported only in BASIC projects.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static UpdatePipelineIncrementallyRequestContext build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyRequestContext self = new UpdatePipelineIncrementallyRequestContext();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyRequestContext setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public UpdatePipelineIncrementallyRequestContext setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

    public static class UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo extends TeaModel {
        /**
         * <p>The existing directory path to which the task is to be moved, such as /orders. If this parameter is not passed, the original directory is retained. You cannot pass an empty string. When you only move the task, specify a task identifier and Directory in NodeInfo. You can rename the task, modify the configuration, or submit the task at the same time. The system saves or submits the changes first, and then moves the task after the save or submission succeeds. If the move fails, the saved or submitted changes are not rolled back.</p>
         * 
         * <strong>example:</strong>
         * <p>/orders</p>
         */
        @NameInMap("Directory")
        public String directory;

        /**
         * <p>The file ID corresponding to the task. This parameter is mutually exclusive with the other two task identifiers. Pass only one of the three.</p>
         * 
         * <strong>example:</strong>
         * <p>23456</p>
         */
        @NameInMap("FileId")
        public Long fileId;

        /**
         * <p>The scheduling node ID corresponding to the task. This parameter is mutually exclusive with the other two task identifiers. Pass only one of the three.</p>
         * 
         * <strong>example:</strong>
         * <p>n_12345</p>
         */
        @NameInMap("NodeId")
        public String nodeId;

        /**
         * <p>The new name of the task. Omit this parameter if you do not change the name. You cannot pass an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>orders_daily</p>
         */
        @NameInMap("NodeName")
        public String nodeName;

        /**
         * <p>The pipeline ID of the task. This parameter is mutually exclusive with the other two task identifiers. Pass only one of the three.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("PipelineId")
        public Long pipelineId;

        public static UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo self = new UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo setDirectory(String directory) {
            this.directory = directory;
            return this;
        }
        public String getDirectory() {
            return this.directory;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo setFileId(Long fileId) {
            this.fileId = fileId;
            return this;
        }
        public Long getFileId() {
            return this.fileId;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo setPipelineId(Long pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }
        public Long getPipelineId() {
            return this.pipelineId;
        }

    }

    public static class UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops extends TeaModel {
        /**
         * <p>Used only for conditional distribution components. Enter true for the hop taken when the condition is met, and false for the hop taken when the condition is not met. This parameter can be omitted for workflows.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SendTo")
        public Boolean sendTo;

        /**
         * <p>The start point of the hop. Enter the StepName of the upstream step.</p>
         * 
         * <strong>example:</strong>
         * <p>read_orders</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The end point of the hop. Enter the StepName of the downstream step.</p>
         * 
         * <strong>example:</strong>
         * <p>write_orders</p>
         */
        @NameInMap("Target")
        public String target;

        public static UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops self = new UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops setSendTo(Boolean sendTo) {
            this.sendTo = sendTo;
            return this;
        }
        public Boolean getSendTo() {
            return this.sendTo;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops setTarget(String target) {
            this.target = target;
            return this;
        }
        public String getTarget() {
            return this.target;
        }

    }

    public static class UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps extends TeaModel {
        /**
         * <p>The data distribution method when there are multiple downstream nodes. Valid values: true: distributes data in turn. false: sends all data to each downstream node. For example, if 100 data records are distributed to two downstream nodes, the former method sends 50 records to each node, and the latter method sends 100 records to each node. Default value: true. This parameter can be omitted for workflows.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsDistribute")
        public Boolean isDistribute;

        /**
         * <p>The plugin identifier of the component or operator, which is obtained from com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig#stepKey(). For example, for MySQL input, enter mysqlinput and set StepType to input. For traditional and simplified Chinese conversion, enter chinese_conversion and set StepType to text.</p>
         * 
         * <strong>example:</strong>
         * <p>mysqlinput</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The complete configuration corresponding to Key, in the format of a JSON object string. For Java, refer to the specific subclass of com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig, and call toJsonString() after filling in the configuration. For MySQL input, use com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.input.OAMysqlInputConfig, and fill in fields such as dsId, tables, and column based on the actual data source. For workflow operators, refer to the corresponding subclass of com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.unstructured.BaseOAUnstructuredNeuronConfig.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;column&quot;:[{&quot;name&quot;:&quot;id&quot;,&quot;type&quot;:&quot;BIGINT&quot;}],&quot;dataSourceCategory&quot;:&quot;DATA_SOURCE&quot;,&quot;dsId&quot;:&quot;123&quot;,&quot;multiTable&quot;:false,&quot;prefix&quot;:&quot;orders&quot;,&quot;tables&quot;:[&quot;orders&quot;],&quot;timeZoneFrom&quot;:&quot;datasource&quot;}</p>
         */
        @NameInMap("PluginConfig")
        public String pluginConfig;

        /**
         * <p>The name of the step. The name must be unique in the current task regardless of case. The Source and Target of hops both reference the name here.</p>
         * 
         * <strong>example:</strong>
         * <p>read_orders</p>
         */
        @NameInMap("StepName")
        public String stepName;

        /**
         * <p>The type of the step, which is obtained from com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig#stepType(). Valid values: input: input. output: output. transform: transformation. process: flow control. For workflows, fill in the value based on the operator type. For example, text indicates text and image indicates image. For optional types, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAStepConfig.OAStepType.</p>
         * 
         * <strong>example:</strong>
         * <p>input</p>
         */
        @NameInMap("StepType")
        public String stepType;

        public static UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps self = new UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps setIsDistribute(Boolean isDistribute) {
            this.isDistribute = isDistribute;
            return this;
        }
        public Boolean getIsDistribute() {
            return this.isDistribute;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps setPluginConfig(String pluginConfig) {
            this.pluginConfig = pluginConfig;
            return this;
        }
        public String getPluginConfig() {
            return this.pluginConfig;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps setStepName(String stepName) {
            this.stepName = stepName;
            return this;
        }
        public String getStepName() {
            return this.stepName;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps setStepType(String stepType) {
            this.stepType = stepType;
            return this;
        }
        public String getStepType() {
            return this.stepType;
        }

    }

    public static class UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig extends TeaModel {
        /**
         * <p>The complete list of directed hops. For the structure, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAHopConfig. Pass an empty array if there are no hops. Each hop must reference two different steps in the current Steps. Hops in the same direction cannot be duplicated.</p>
         */
        @NameInMap("Hops")
        public java.util.List<UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops> hops;

        /**
         * <p>The complete list of steps, which must contain at least one step. Provide StepName, StepType, Key, and PluginConfig for each step. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAStepConfig. Call the pluginConfig(OABasePluginConfig) method of its constructor to generate the last three items from the same configuration object.</p>
         */
        @NameInMap("Steps")
        public java.util.List<UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps> steps;

        public static UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig self = new UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig setHops(java.util.List<UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops> hops) {
            this.hops = hops;
            return this;
        }
        public java.util.List<UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigHops> getHops() {
            return this.hops;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig setSteps(java.util.List<UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps> steps) {
            this.steps = steps;
            return this;
        }
        public java.util.List<UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfigSteps> getSteps() {
            return this.steps;
        }

    }

    public static class UpdatePipelineIncrementallyRequestUpdateCommand extends TeaModel {
        /**
         * <p>The description of the current submission. Fill in this parameter when you submit the task.</p>
         * 
         * <strong>example:</strong>
         * <p>Adjust the daily scheduling time to 04:00</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>The current configuration mode of the task. Valid values: PIPELINE: graph mode. JSON: script mode. This parameter is used only for validation and cannot be used to switch modes.</p>
         * 
         * <strong>example:</strong>
         * <p>PIPELINE</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>Used to locate the task and modify basic information. You must and can only specify one of PipelineId, FileId, and NodeId. You can specify NodeName and Directory at the same time. The Java parameter model is com.alibaba.dataphin.pipeline.common.facade.openapi.model.OANodeIncrementallyInfo.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("NodeInfo")
        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo nodeInfo;

        /**
         * <p>The complete configuration in graph mode. If this parameter is not passed or both steps and hops are empty, the original graph is retained. As long as steps or hops are provided, the entire graph is replaced. Provide all the steps and hops that you want to retain. The Java model is com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAPipelineConfig.</p>
         */
        @NameInMap("PipelineConfig")
        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig pipelineConfig;

        /**
         * <p>Applies only to integration pipelines in script mode. For workflows, use PipelineConfig. The complete JSON script string in script mode. It must contain the steps and order.hops arrays. After it is passed, it replaces the original script. You cannot pass a non-empty PipelineConfig at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
         */
        @NameInMap("PipelineJson")
        public String pipelineJson;

        /**
         * <p>Used only to validate the task type. The value must be the same as that of the original task. If this parameter is not passed, the original type is used. Valid values: 0: offline integration. 14, 15, and 16: offline, real-time, and online workflows, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PipelineType")
        public Integer pipelineType;

        /**
         * <p>The JSON object string of the scheduling configuration. Internal key names use lower camel case. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAScheduleConfig. Use incrementalBuilder() to set only the items to be changed, and then call build().toJsonString(). A regular builder() may bring in default values. Nested objects are merged by key, arrays are replaced as a whole, and null does not clear the original values. Omit this parameter if you do not need to modify the scheduling. An empty object or an object containing only null causes an error. Within the same cycle, you can modify only the cronExpression. When switching cycles, you must specify both scheduleIntervalType and the matching cronExpression. For field combinations, see the operation description.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cronExpression&quot;:&quot;0 0 4 * * ?&quot;}</p>
         */
        @NameInMap("ScheduleConfig")
        public String scheduleConfig;

        /**
         * <p>The JSON object string of the runtime settings. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAPipelineSetting. speed.concurrent is the concurrency. requiredResource.cpus and requiredResource.memoryInMb are the number of CPU cores and the memory size in MB, respectively. errorLimit.record is the threshold for the number of error records. sqlTimeout and noFlowTimeout are the SQL timeout and no-flow timeout in minutes, respectively. timeZone is the runtime time zone. Objects are recursively merged by key, arrays are replaced as a whole, and null is ignored. Serialize only the keys to be modified. The complete model may bring in default values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;speed&quot;:{&quot;concurrent&quot;:5}}</p>
         */
        @NameInMap("Settings")
        public String settings;

        /**
         * <p>Specifies whether to submit the task. If this parameter is omitted or set to false, configuration changes only save the draft, and pure directory changes only move the task. If this parameter is set to true, the system validates and submits the draft first, and then performs the directory move in the current request. For dual-environment projects, you must still publish the task separately.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Submit")
        public Boolean submit;

        public static UpdatePipelineIncrementallyRequestUpdateCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyRequestUpdateCommand self = new UpdatePipelineIncrementallyRequestUpdateCommand();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setNodeInfo(UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo nodeInfo) {
            this.nodeInfo = nodeInfo;
            return this;
        }
        public UpdatePipelineIncrementallyRequestUpdateCommandNodeInfo getNodeInfo() {
            return this.nodeInfo;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setPipelineConfig(UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig pipelineConfig) {
            this.pipelineConfig = pipelineConfig;
            return this;
        }
        public UpdatePipelineIncrementallyRequestUpdateCommandPipelineConfig getPipelineConfig() {
            return this.pipelineConfig;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setPipelineJson(String pipelineJson) {
            this.pipelineJson = pipelineJson;
            return this;
        }
        public String getPipelineJson() {
            return this.pipelineJson;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setPipelineType(Integer pipelineType) {
            this.pipelineType = pipelineType;
            return this;
        }
        public Integer getPipelineType() {
            return this.pipelineType;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setScheduleConfig(String scheduleConfig) {
            this.scheduleConfig = scheduleConfig;
            return this;
        }
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setSettings(String settings) {
            this.settings = settings;
            return this;
        }
        public String getSettings() {
            return this.settings;
        }

        public UpdatePipelineIncrementallyRequestUpdateCommand setSubmit(Boolean submit) {
            this.submit = submit;
            return this;
        }
        public Boolean getSubmit() {
            return this.submit;
        }

    }

}
