// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdatePipelineIncrementallyByAsyncRequest extends TeaModel {
    /**
     * <p>The request context information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Context")
    public UpdatePipelineIncrementallyByAsyncRequestContext context;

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
    public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand updateCommand;

    public static UpdatePipelineIncrementallyByAsyncRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePipelineIncrementallyByAsyncRequest self = new UpdatePipelineIncrementallyByAsyncRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePipelineIncrementallyByAsyncRequest setContext(UpdatePipelineIncrementallyByAsyncRequestContext context) {
        this.context = context;
        return this;
    }
    public UpdatePipelineIncrementallyByAsyncRequestContext getContext() {
        return this.context;
    }

    public UpdatePipelineIncrementallyByAsyncRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public UpdatePipelineIncrementallyByAsyncRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public UpdatePipelineIncrementallyByAsyncRequest setUpdateCommand(UpdatePipelineIncrementallyByAsyncRequestUpdateCommand updateCommand) {
        this.updateCommand = updateCommand;
        return this;
    }
    public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand getUpdateCommand() {
        return this.updateCommand;
    }

    public static class UpdatePipelineIncrementallyByAsyncRequestContext extends TeaModel {
        /**
         * <p>The current operation environment. Valid values: DEV for the development environment, and PROD for the production environment.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DEV</p>
         */
        @NameInMap("Env")
        public String env;

        /**
         * <p>The ID of the project to which the task to be operated belongs. Workflows only support BASIC projects.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static UpdatePipelineIncrementallyByAsyncRequestContext build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyByAsyncRequestContext self = new UpdatePipelineIncrementallyByAsyncRequestContext();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyByAsyncRequestContext setEnv(String env) {
            this.env = env;
            return this;
        }
        public String getEnv() {
            return this.env;
        }

        public UpdatePipelineIncrementallyByAsyncRequestContext setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

    public static class UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo extends TeaModel {
        /**
         * <p>The existing directory path to which the task is to be moved, such as /orders. If this parameter is not passed, the original directory is retained. You cannot pass an empty string. When you only move the task, specify one task identifier and Directory in NodeInfo. You can rename the task, modify the configuration, or submit the task at the same time. The system saves or submits the changes first, and then moves the task after success. If the move fails, the saved or submitted changes are not rolled back.</p>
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

        public static UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo self = new UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo setDirectory(String directory) {
            this.directory = directory;
            return this;
        }
        public String getDirectory() {
            return this.directory;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo setFileId(Long fileId) {
            this.fileId = fileId;
            return this;
        }
        public Long getFileId() {
            return this.fileId;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo setNodeId(String nodeId) {
            this.nodeId = nodeId;
            return this;
        }
        public String getNodeId() {
            return this.nodeId;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo setNodeName(String nodeName) {
            this.nodeName = nodeName;
            return this;
        }
        public String getNodeName() {
            return this.nodeName;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo setPipelineId(Long pipelineId) {
            this.pipelineId = pipelineId;
            return this;
        }
        public Long getPipelineId() {
            return this.pipelineId;
        }

    }

    public static class UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops extends TeaModel {
        /**
         * <p>Used only for conditional distribution components. Fill in true for the hop taken when the condition is met, and false for the hop taken when the condition is not met. This parameter can be omitted for workflows.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SendTo")
        public Boolean sendTo;

        /**
         * <p>The start point of the hop. Fill in the StepName of the upstream step.</p>
         * 
         * <strong>example:</strong>
         * <p>read_orders</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The end point of the hop. Fill in the StepName of the downstream step.</p>
         * 
         * <strong>example:</strong>
         * <p>write_orders</p>
         */
        @NameInMap("Target")
        public String target;

        public static UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops self = new UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops setSendTo(Boolean sendTo) {
            this.sendTo = sendTo;
            return this;
        }
        public Boolean getSendTo() {
            return this.sendTo;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops setTarget(String target) {
            this.target = target;
            return this;
        }
        public String getTarget() {
            return this.target;
        }

    }

    public static class UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps extends TeaModel {
        /**
         * <p>The data distribution method when there are multiple downstream nodes. A value of true indicates round-robin distribution, and false indicates sending all data to each downstream node. For example, if 100 data records are distributed to two downstream nodes, the former receives 50 records each, and the latter receives 100 records each. Default value: true. This parameter can be omitted for workflows.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsDistribute")
        public Boolean isDistribute;

        /**
         * <p>The plugin identifier of the component or operator, which is obtained from com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig#stepKey(). For example, fill in mysqlinput for MySQL input and input for StepType. Fill in chinese_conversion for traditional and simplified Chinese conversion and text for StepType.</p>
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
         * <p>The name of the step, which must be unique in the current task regardless of case. The Source and Target of hops both reference the name here.</p>
         * 
         * <strong>example:</strong>
         * <p>read_orders</p>
         */
        @NameInMap("StepName")
        public String stepName;

        /**
         * <p>The type of the step, which is obtained from com.alibaba.dataphin.pipeline.common.facade.openapi.model.plugin.OABasePluginConfig#stepType(). input indicates input, output indicates output, transform indicates transformation, and process indicates flow control. For workflows, fill in the operator type, such as text for text and image for images. For optional types, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAStepConfig.OAStepType.</p>
         * 
         * <strong>example:</strong>
         * <p>input</p>
         */
        @NameInMap("StepType")
        public String stepType;

        public static UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps self = new UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps setIsDistribute(Boolean isDistribute) {
            this.isDistribute = isDistribute;
            return this;
        }
        public Boolean getIsDistribute() {
            return this.isDistribute;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps setPluginConfig(String pluginConfig) {
            this.pluginConfig = pluginConfig;
            return this;
        }
        public String getPluginConfig() {
            return this.pluginConfig;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps setStepName(String stepName) {
            this.stepName = stepName;
            return this;
        }
        public String getStepName() {
            return this.stepName;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps setStepType(String stepType) {
            this.stepType = stepType;
            return this;
        }
        public String getStepType() {
            return this.stepType;
        }

    }

    public static class UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig extends TeaModel {
        /**
         * <p>The complete list of directed hops. For the structure, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAHopConfig. Pass an empty array when there are no hops. Each hop must reference two different steps in the current Steps. Hops in the same direction cannot be duplicated.</p>
         */
        @NameInMap("Hops")
        public java.util.List<UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops> hops;

        /**
         * <p>The complete list of steps, which must contain at least one step. Provide StepName, StepType, Key, and PluginConfig for each item. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAStepConfig. Call the pluginConfig(OABasePluginConfig) method of its constructor to generate the last three items from the same configuration object.</p>
         */
        @NameInMap("Steps")
        public java.util.List<UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps> steps;

        public static UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig self = new UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig setHops(java.util.List<UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops> hops) {
            this.hops = hops;
            return this;
        }
        public java.util.List<UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigHops> getHops() {
            return this.hops;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig setSteps(java.util.List<UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps> steps) {
            this.steps = steps;
            return this;
        }
        public java.util.List<UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfigSteps> getSteps() {
            return this.steps;
        }

    }

    public static class UpdatePipelineIncrementallyByAsyncRequestUpdateCommand extends TeaModel {
        /**
         * <p>The description for this submission. Fill in this parameter when you submit the task.</p>
         * 
         * <strong>example:</strong>
         * <p>Adjust the daily scheduling time to 04:00</p>
         */
        @NameInMap("Comment")
        public String comment;

        /**
         * <p>The current configuration mode of the task. PIPELINE indicates graph mode, and JSON indicates script mode. This parameter is used only for verification. You cannot switch modes.</p>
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
        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo nodeInfo;

        /**
         * <p>The complete configuration in graph mode. If this parameter is not passed or both steps and hops are empty, the original graph is retained. As long as steps or hops are provided, the entire graph is replaced. Provide all the steps and hops to be retained at the same time. The Java model is com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAPipelineConfig.</p>
         */
        @NameInMap("PipelineConfig")
        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig pipelineConfig;

        /**
         * <p>Applicable only to integration pipelines in script mode. For workflows, use PipelineConfig. The complete JSON script string in script mode. It must contain the steps and order.hops arrays. After it is passed, the original script is replaced. You cannot pass a non-empty PipelineConfig at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;steps&quot;:[{&quot;name&quot;:&quot;read_orders&quot;,&quot;category&quot;:&quot;reader&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders&quot;,&quot;column&quot;:[&quot;id&quot;]}},{&quot;name&quot;:&quot;write_orders&quot;,&quot;category&quot;:&quot;writer&quot;,&quot;stepType&quot;:&quot;mysql&quot;,&quot;parameter&quot;:{&quot;table&quot;:&quot;orders_copy&quot;,&quot;column&quot;:[&quot;id&quot;]}}],&quot;order&quot;:{&quot;hops&quot;:[{&quot;from&quot;:&quot;read_orders&quot;,&quot;to&quot;:&quot;write_orders&quot;}]}}</p>
         */
        @NameInMap("PipelineJson")
        public String pipelineJson;

        /**
         * <p>Used only to verify the task type. The value must be the same as that of the original task. If this parameter is not passed, the original type is used. A value of 0 indicates offline integration. Values of 14, 15, and 16 indicate offline, real-time, and online workflows, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("PipelineType")
        public Integer pipelineType;

        /**
         * <p>The JSON object string for scheduling configuration, where internal key names use lower camel case. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAScheduleConfig. Use incrementalBuilder() to set only the items to be changed, and then call build().toJsonString(). The regular builder() may bring in default values. Nested objects are merged by key, arrays are replaced as a whole, and null does not clear the original values. Omit this parameter when scheduling does not need to be modified. An empty object or an object containing only null will cause an error. You can modify only cronExpression within the same cycle. When switching cycles, you must specify both scheduleIntervalType and the matching cronExpression. For field combinations, see the operation description.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cronExpression&quot;:&quot;0 0 4 * * ?&quot;}</p>
         */
        @NameInMap("ScheduleConfig")
        public String scheduleConfig;

        /**
         * <p>The JSON object string for runtime settings. For Java, refer to com.alibaba.dataphin.pipeline.common.facade.openapi.model.OAPipelineSetting. speed.concurrent is the concurrency. requiredResource.cpus and requiredResource.memoryInMb are the number of CPU cores and the memory size in MB, respectively. errorLimit.record is the threshold for the number of error records. sqlTimeout and noFlowTimeout are the SQL timeout and no-flow timeout in minutes, respectively. timeZone is the runtime zone. Objects are recursively merged by key, arrays are replaced as a whole, and null is ignored. Serialize only the keys to be modified, because the complete model may bring in default values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;speed&quot;:{&quot;concurrent&quot;:5}}</p>
         */
        @NameInMap("Settings")
        public String settings;

        /**
         * <p>Specifies whether to submit the task. If this parameter is omitted or set to false, configuration changes only save the draft, and pure directory changes only move the task. If this parameter is set to true, the system verifies and submits the draft first, and then performs the directory move in this request. For dual-environment projects, you must still publish the task separately.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Submit")
        public Boolean submit;

        public static UpdatePipelineIncrementallyByAsyncRequestUpdateCommand build(java.util.Map<String, ?> map) throws Exception {
            UpdatePipelineIncrementallyByAsyncRequestUpdateCommand self = new UpdatePipelineIncrementallyByAsyncRequestUpdateCommand();
            return TeaModel.build(map, self);
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setComment(String comment) {
            this.comment = comment;
            return this;
        }
        public String getComment() {
            return this.comment;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setNodeInfo(UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo nodeInfo) {
            this.nodeInfo = nodeInfo;
            return this;
        }
        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandNodeInfo getNodeInfo() {
            return this.nodeInfo;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setPipelineConfig(UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig pipelineConfig) {
            this.pipelineConfig = pipelineConfig;
            return this;
        }
        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommandPipelineConfig getPipelineConfig() {
            return this.pipelineConfig;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setPipelineJson(String pipelineJson) {
            this.pipelineJson = pipelineJson;
            return this;
        }
        public String getPipelineJson() {
            return this.pipelineJson;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setPipelineType(Integer pipelineType) {
            this.pipelineType = pipelineType;
            return this;
        }
        public Integer getPipelineType() {
            return this.pipelineType;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setScheduleConfig(String scheduleConfig) {
            this.scheduleConfig = scheduleConfig;
            return this;
        }
        public String getScheduleConfig() {
            return this.scheduleConfig;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setSettings(String settings) {
            this.settings = settings;
            return this;
        }
        public String getSettings() {
            return this.settings;
        }

        public UpdatePipelineIncrementallyByAsyncRequestUpdateCommand setSubmit(Boolean submit) {
            this.submit = submit;
            return this;
        }
        public Boolean getSubmit() {
            return this.submit;
        }

    }

}
