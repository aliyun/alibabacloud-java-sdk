// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListUpstreamTasksResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PagingInfo")
    public ListUpstreamTasksResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID. You can use this ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>22C97E95-F023-56B5-8852-B1A77A17XXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListUpstreamTasksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUpstreamTasksResponseBody self = new ListUpstreamTasksResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUpstreamTasksResponseBody setPagingInfo(ListUpstreamTasksResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListUpstreamTasksResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListUpstreamTasksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListUpstreamTasksResponseBodyPagingInfoTasksDataSource extends TeaModel {
        /**
         * <p>The name of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql_test</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListUpstreamTasksResponseBodyPagingInfoTasksDataSource build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoTasksDataSource self = new ListUpstreamTasksResponseBodyPagingInfoTasksDataSource();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksDataSource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource extends TeaModel {
        /**
         * <p>The compute unit (CU) consumption configured for node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("Cu")
        public String cu;

        /**
         * <p>The ID of the image configured for node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>i-xxxxxx</p>
         */
        @NameInMap("Image")
        public String image;

        /**
         * <p>The identifier of the scheduling resource group configured for node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>S_res_group_524258031846018_1684XXXXXXXXX</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        public static ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource self = new ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource setCu(String cu) {
            this.cu = cu;
            return this;
        }
        public String getCu() {
            return this.cu;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoTasksTrigger extends TeaModel {
        /**
         * <p>The cron expression. This parameter takes effect only when Type is set to Scheduler.</p>
         * 
         * <strong>example:</strong>
         * <p>00 00 00 * * ?</p>
         */
        @NameInMap("Cron")
        public String cron;

        /**
         * <p>The expiration time of periodic triggering. This parameter takes effect only when Type is set to Scheduler.</p>
         * <p>The format is <code>yyyy-MM-dd HH:mm:ss</code>, such as <code>9999-01-01 00:00:00</code>. This example does not include a time zone identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>9999-01-01 00:00:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The running mode upon triggering. This parameter takes effect only when Type is set to Scheduler.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("Recurrence")
        public String recurrence;

        /**
         * <p>The start time of the periodic trigger. This field applies when <code>Type</code> is set to <code>Scheduler</code>.</p>
         * <p>The format is <code>yyyy-MM-dd HH:mm:ss</code>, for example, <code>1970-01-01 00:00:00</code>. The example does not include a time zone identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>1970-01-01 00:00:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("Timezone")
        public String timezone;

        /**
         * <p>The trigger type.</p>
         * 
         * <strong>example:</strong>
         * <p>Scheduler</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListUpstreamTasksResponseBodyPagingInfoTasksTrigger build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoTasksTrigger self = new ListUpstreamTasksResponseBodyPagingInfoTasksTrigger();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger setCron(String cron) {
            this.cron = cron;
            return this;
        }
        public String getCron() {
            return this.cron;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger setRecurrence(String recurrence) {
            this.recurrence = recurrence;
            return this;
        }
        public String getRecurrence() {
            return this.recurrence;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoTasks extends TeaModel {
        /**
         * <p>The baseline ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("BaselineId")
        public Long baselineId;

        /**
         * <p>The creation time.</p>
         * <p>The value is a 13-digit number, such as <code>1710239005403</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1710239005403</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The account ID of the user who created the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The associated data source information.</p>
         */
        @NameInMap("DataSource")
        public ListUpstreamTasksResponseBodyPagingInfoTasksDataSource dataSource;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The project environment.</p>
         * <ul>
         * <li>Prod: Production.</li>
         * <li>Dev: Development.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Prod</p>
         */
        @NameInMap("EnvType")
        public String envType;

        /**
         * <p>The unique identifier of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The instance generation mode.</p>
         * <ul>
         * <li>T+1: Generated on the next day.</li>
         * <li>Immediately: Generated immediately.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>T+1</p>
         */
        @NameInMap("InstanceMode")
        public String instanceMode;

        /**
         * <p>The modification time.</p>
         * <p>The value is a 13-digit number, such as <code>1710239005403</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1710239005403</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The account ID of the user who modified the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL node</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The account ID of the node owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The node priority. Valid values: 1 to 8. A larger value indicates a higher priority. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p><strong>[Deprecated]</strong> The project environment. Use EnvType instead.</p>
         * 
         * <strong>example:</strong>
         * <p>Prod</p>
         */
        @NameInMap("ProjectEnv")
        @Deprecated
        public String projectEnv;

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The retry time interval, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("RerunInterval")
        public Integer rerunInterval;

        /**
         * <p>The rerun configuration for the node.</p>
         * 
         * <strong>example:</strong>
         * <p>AllAllowed</p>
         */
        @NameInMap("RerunMode")
        public String rerunMode;

        /**
         * <p>The number of retries. This parameter takes effect only when the node is configured to be rerunnable.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RerunTimes")
        public Integer rerunTimes;

        /**
         * <p>The runtime environment configuration, such as the resource group information.</p>
         */
        @NameInMap("RuntimeResource")
        public ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource runtimeResource;

        /**
         * <p>The dependency type.</p>
         * <ul>
         * <li>Normal: Same-cycle dependency.</li>
         * <li>CrossCycle: Cross-cycle dependency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("StepType")
        public String stepType;

        /**
         * <p>The node execution timeout period, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("Timeout")
        public Integer timeout;

        /**
         * <p>The trigger type of the node.</p>
         */
        @NameInMap("Trigger")
        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger trigger;

        /**
         * <p>The node type.</p>
         * 
         * <strong>example:</strong>
         * <p>ODPS_SQL</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The ID of the workflow to which the node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("WorkflowId")
        public Long workflowId;

        public static ListUpstreamTasksResponseBodyPagingInfoTasks build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoTasks self = new ListUpstreamTasksResponseBodyPagingInfoTasks();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setBaselineId(Long baselineId) {
            this.baselineId = baselineId;
            return this;
        }
        public Long getBaselineId() {
            return this.baselineId;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setDataSource(ListUpstreamTasksResponseBodyPagingInfoTasksDataSource dataSource) {
            this.dataSource = dataSource;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoTasksDataSource getDataSource() {
            return this.dataSource;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setInstanceMode(String instanceMode) {
            this.instanceMode = instanceMode;
            return this;
        }
        public String getInstanceMode() {
            return this.instanceMode;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        @Deprecated
        public ListUpstreamTasksResponseBodyPagingInfoTasks setProjectEnv(String projectEnv) {
            this.projectEnv = projectEnv;
            return this;
        }
        public String getProjectEnv() {
            return this.projectEnv;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setRerunInterval(Integer rerunInterval) {
            this.rerunInterval = rerunInterval;
            return this;
        }
        public Integer getRerunInterval() {
            return this.rerunInterval;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setRerunMode(String rerunMode) {
            this.rerunMode = rerunMode;
            return this;
        }
        public String getRerunMode() {
            return this.rerunMode;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setRerunTimes(Integer rerunTimes) {
            this.rerunTimes = rerunTimes;
            return this;
        }
        public Integer getRerunTimes() {
            return this.rerunTimes;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setRuntimeResource(ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource runtimeResource) {
            this.runtimeResource = runtimeResource;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoTasksRuntimeResource getRuntimeResource() {
            return this.runtimeResource;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setStepType(String stepType) {
            this.stepType = stepType;
            return this;
        }
        public String getStepType() {
            return this.stepType;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setTimeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }
        public Integer getTimeout() {
            return this.timeout;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setTrigger(ListUpstreamTasksResponseBodyPagingInfoTasksTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoTasksTrigger getTrigger() {
            return this.trigger;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListUpstreamTasksResponseBodyPagingInfoTasks setWorkflowId(Long workflowId) {
            this.workflowId = workflowId;
            return this;
        }
        public Long getWorkflowId() {
            return this.workflowId;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource extends TeaModel {
        /**
         * <p>The name of the data source.</p>
         * 
         * <strong>example:</strong>
         * <p>mysql_test</p>
         */
        @NameInMap("Name")
        public String name;

        public static ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource self = new ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource extends TeaModel {
        /**
         * <p>The compute unit (CU) consumption configured for node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("Cu")
        public String cu;

        /**
         * <p>The ID of the image configured for node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>i-xxxxxx</p>
         */
        @NameInMap("Image")
        public String image;

        /**
         * <p>The identifier of the scheduling resource group configured for node execution.</p>
         * 
         * <strong>example:</strong>
         * <p>S_res_group_524258031846018_1684XXXXXXXXX</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        public static ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource self = new ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource setCu(String cu) {
            this.cu = cu;
            return this;
        }
        public String getCu() {
            return this.cu;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger extends TeaModel {
        /**
         * <p>The cron expression. This parameter takes effect only when Type is set to Scheduler.</p>
         * 
         * <strong>example:</strong>
         * <p>00 00 00 * * ?</p>
         */
        @NameInMap("Cron")
        public String cron;

        /**
         * <p>The expiration time of periodic triggering. This parameter takes effect only when Type is set to Scheduler.</p>
         * <p>The format is <code>yyyy-MM-dd HH:mm:ss</code>, such as <code>9999-01-01 00:00:00</code>. This example does not include a time zone identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>9999-01-01 00:00:00</p>
         */
        @NameInMap("EndTime")
        public String endTime;

        /**
         * <p>The execution mode when the task is triggered. This parameter takes effect only when Type is set to Scheduler. Valid values:</p>
         * <ul>
         * <li>Pause: The task is paused.</li>
         * <li>Skip: The task performs a dry run.</li>
         * <li>Normal: The task runs normally.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("Recurrence")
        public String recurrence;

        /**
         * <p>The start time of the periodic trigger. This field applies when <code>Type</code> is set to <code>Scheduler</code>.</p>
         * <p>The format is <code>yyyy-MM-dd HH:mm:ss</code>, for example, <code>1970-01-01 00:00:00</code>. The example does not include a time zone identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>1970-01-01 00:00:00</p>
         */
        @NameInMap("StartTime")
        public String startTime;

        /**
         * <p>The time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("Timezone")
        public String timezone;

        /**
         * <p>The trigger type. Valid values:</p>
         * <ul>
         * <li>Scheduler: The task is triggered by a scheduling cycle.</li>
         * <li>Manual: The task is triggered manually.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Scheduler</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger self = new ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger setCron(String cron) {
            this.cron = cron;
            return this;
        }
        public String getCron() {
            return this.cron;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger setRecurrence(String recurrence) {
            this.recurrence = recurrence;
            return this;
        }
        public String getRecurrence() {
            return this.recurrence;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask extends TeaModel {
        /**
         * <p>The baseline ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("BaselineId")
        public Long baselineId;

        /**
         * <p>The creation time.</p>
         * <p>The value is a 13-digit number, such as <code>1710239005403</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1710239005403</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The account ID of the user who created the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("CreateUser")
        public String createUser;

        /**
         * <p>The associated data source information.</p>
         */
        @NameInMap("DataSource")
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource dataSource;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The project environment.</p>
         * <ul>
         * <li>Prod: Production.</li>
         * <li>Dev: Development.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Prod</p>
         */
        @NameInMap("EnvType")
        public String envType;

        /**
         * <p>The unique identifier of the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The instance generation mode.</p>
         * <ul>
         * <li>T+1</li>
         * <li>Immediately</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>T+1</p>
         */
        @NameInMap("InstanceMode")
        public String instanceMode;

        /**
         * <p>The modification time.</p>
         * <p>The format is a 13-digit number, such as <code>1710239005403</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1710239005403</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The account ID of the user who modified the node.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("ModifyUser")
        public String modifyUser;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL node</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The account ID of the node owner.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The node priority. Valid values: 1 to 8.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>The project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The retry time interval, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("RerunInterval")
        public Integer rerunInterval;

        /**
         * <p>The rerun configuration for the node.</p>
         * <ul>
         * <li>AllDenied: The node cannot be rerun regardless of whether it succeeds or fails.</li>
         * <li>FailureAllowed: The node can be rerun only when it fails.</li>
         * <li>AllAllowed: The node can be rerun regardless of whether it succeeds or fails.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AllAllowed</p>
         */
        @NameInMap("RerunMode")
        public String rerunMode;

        /**
         * <p>The number of retries. This parameter takes effect only when the node is configured to be rerunnable.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("RerunTimes")
        public Integer rerunTimes;

        /**
         * <p>The runtime environment configuration, such as the resource group information.</p>
         */
        @NameInMap("RuntimeResource")
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource runtimeResource;

        /**
         * <p>The node execution timeout period, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("Timeout")
        public Integer timeout;

        /**
         * <p>The trigger type of the node.</p>
         */
        @NameInMap("Trigger")
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger trigger;

        /**
         * <p>The node type.</p>
         * 
         * <strong>example:</strong>
         * <p>ODPS_SQL</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The ID of the workflow to which the node belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("WorkflowId")
        public Long workflowId;

        public static ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask self = new ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setBaselineId(Long baselineId) {
            this.baselineId = baselineId;
            return this;
        }
        public Long getBaselineId() {
            return this.baselineId;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setCreateUser(String createUser) {
            this.createUser = createUser;
            return this;
        }
        public String getCreateUser() {
            return this.createUser;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setDataSource(ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource dataSource) {
            this.dataSource = dataSource;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskDataSource getDataSource() {
            return this.dataSource;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setEnvType(String envType) {
            this.envType = envType;
            return this;
        }
        public String getEnvType() {
            return this.envType;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setInstanceMode(String instanceMode) {
            this.instanceMode = instanceMode;
            return this;
        }
        public String getInstanceMode() {
            return this.instanceMode;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setModifyUser(String modifyUser) {
            this.modifyUser = modifyUser;
            return this;
        }
        public String getModifyUser() {
            return this.modifyUser;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setRerunInterval(Integer rerunInterval) {
            this.rerunInterval = rerunInterval;
            return this;
        }
        public Integer getRerunInterval() {
            return this.rerunInterval;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setRerunMode(String rerunMode) {
            this.rerunMode = rerunMode;
            return this;
        }
        public String getRerunMode() {
            return this.rerunMode;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setRerunTimes(Integer rerunTimes) {
            this.rerunTimes = rerunTimes;
            return this;
        }
        public Integer getRerunTimes() {
            return this.rerunTimes;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setRuntimeResource(ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource runtimeResource) {
            this.runtimeResource = runtimeResource;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskRuntimeResource getRuntimeResource() {
            return this.runtimeResource;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setTimeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }
        public Integer getTimeout() {
            return this.timeout;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setTrigger(ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTaskTrigger getTrigger() {
            return this.trigger;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask setWorkflowId(Long workflowId) {
            this.workflowId = workflowId;
            return this;
        }
        public Long getWorkflowId() {
            return this.workflowId;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks extends TeaModel {
        /**
         * <p>The dependency type.</p>
         * <ul>
         * <li>Normal: Same-cycle dependency.</li>
         * <li>CrossCycle: Cross-cycle dependency.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("DependencyType")
        public String dependencyType;

        /**
         * <p>The detailed information of the node.</p>
         */
        @NameInMap("Task")
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask task;

        public static ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks self = new ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks setDependencyType(String dependencyType) {
            this.dependencyType = dependencyType;
            return this;
        }
        public String getDependencyType() {
            return this.dependencyType;
        }

        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks setTask(ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask task) {
            this.task = task;
            return this;
        }
        public ListUpstreamTasksResponseBodyPagingInfoUpstreamTasksTask getTask() {
            return this.task;
        }

    }

    public static class ListUpstreamTasksResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p><strong>[Deprecated]</strong> The list of nodes. Use UpstreamTasks instead.</p>
         */
        @NameInMap("Tasks")
        @Deprecated
        public java.util.List<ListUpstreamTasksResponseBodyPagingInfoTasks> tasks;

        /**
         * <p>The total number of upstream nodes for this node.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        /**
         * <p>The list of upstream nodes. Each item contains the node information and dependency type.</p>
         */
        @NameInMap("UpstreamTasks")
        public java.util.List<ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks> upstreamTasks;

        public static ListUpstreamTasksResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListUpstreamTasksResponseBodyPagingInfo self = new ListUpstreamTasksResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListUpstreamTasksResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListUpstreamTasksResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        @Deprecated
        public ListUpstreamTasksResponseBodyPagingInfo setTasks(java.util.List<ListUpstreamTasksResponseBodyPagingInfoTasks> tasks) {
            this.tasks = tasks;
            return this;
        }
        public java.util.List<ListUpstreamTasksResponseBodyPagingInfoTasks> getTasks() {
            return this.tasks;
        }

        public ListUpstreamTasksResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public ListUpstreamTasksResponseBodyPagingInfo setUpstreamTasks(java.util.List<ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks> upstreamTasks) {
            this.upstreamTasks = upstreamTasks;
            return this;
        }
        public java.util.List<ListUpstreamTasksResponseBodyPagingInfoUpstreamTasks> getUpstreamTasks() {
            return this.upstreamTasks;
        }

    }

}
