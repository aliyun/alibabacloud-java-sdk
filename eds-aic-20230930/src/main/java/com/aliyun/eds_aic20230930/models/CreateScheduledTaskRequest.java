// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class CreateScheduledTaskRequest extends TeaModel {
    /**
     * <p>The cron expression.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0 0 * * *</p>
     */
    @NameInMap("CronExpression")
    public String cronExpression;

    /**
     * <p>The list of instance IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ai-instance-001&quot;]</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The maximum number of executions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MaxExecutions")
    public Integer maxExecutions;

    /**
     * <p>The run configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;maxSteps&quot;:10,&quot;timeoutSeconds&quot;:3600}</p>
     */
    @NameInMap("RunConfig")
    public CreateScheduledTaskRequestRunConfig runConfig;

    /**
     * <p>The name of the task.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Auto-reply to DingTalk messages</p>
     */
    @NameInMap("TaskName")
    public String taskName;

    /**
     * <p>The user prompt.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Open DingTalk and reply to the first 5 unread messages</p>
     */
    @NameInMap("UserPrompt")
    public String userPrompt;

    public static CreateScheduledTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateScheduledTaskRequest self = new CreateScheduledTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateScheduledTaskRequest setCronExpression(String cronExpression) {
        this.cronExpression = cronExpression;
        return this;
    }
    public String getCronExpression() {
        return this.cronExpression;
    }

    public CreateScheduledTaskRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public CreateScheduledTaskRequest setMaxExecutions(Integer maxExecutions) {
        this.maxExecutions = maxExecutions;
        return this;
    }
    public Integer getMaxExecutions() {
        return this.maxExecutions;
    }

    public CreateScheduledTaskRequest setRunConfig(CreateScheduledTaskRequestRunConfig runConfig) {
        this.runConfig = runConfig;
        return this;
    }
    public CreateScheduledTaskRequestRunConfig getRunConfig() {
        return this.runConfig;
    }

    public CreateScheduledTaskRequest setTaskName(String taskName) {
        this.taskName = taskName;
        return this;
    }
    public String getTaskName() {
        return this.taskName;
    }

    public CreateScheduledTaskRequest setUserPrompt(String userPrompt) {
        this.userPrompt = userPrompt;
        return this;
    }
    public String getUserPrompt() {
        return this.userPrompt;
    }

    public static class CreateScheduledTaskRequestRunConfig extends TeaModel {
        /**
         * <p>The custom agent ID. This parameter specifies the agent to use for each trigger. If you do not specify this parameter, the official mobile_use_agent is used by default.</p>
         * 
         * <strong>example:</strong>
         * <p>agt-0muk99r30hc7*****</p>
         */
        @NameInMap("AgentId")
        public String agentId;

        /**
         * <p>The JSON string of extended parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;batchSize&quot;:&quot;1000&quot;}</p>
         */
        @NameInMap("ExtraParams")
        public String extraParams;

        /**
         * <p>The maximum number of execution steps.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("MaxSteps")
        public Integer maxSteps;

        /**
         * <p>The list of skill IDs. You can specify up to 1 skill ID. The value is written to aim_task_config.run_config when the scheduled task is created and read when the callback is delivered.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sk-abc&quot;]</p>
         */
        @NameInMap("Skills")
        public java.util.List<String> skills;

        /**
         * <p>The timeout period in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("TimeoutSeconds")
        public Integer timeoutSeconds;

        public static CreateScheduledTaskRequestRunConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateScheduledTaskRequestRunConfig self = new CreateScheduledTaskRequestRunConfig();
            return TeaModel.build(map, self);
        }

        public CreateScheduledTaskRequestRunConfig setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public CreateScheduledTaskRequestRunConfig setExtraParams(String extraParams) {
            this.extraParams = extraParams;
            return this;
        }
        public String getExtraParams() {
            return this.extraParams;
        }

        public CreateScheduledTaskRequestRunConfig setMaxSteps(Integer maxSteps) {
            this.maxSteps = maxSteps;
            return this;
        }
        public Integer getMaxSteps() {
            return this.maxSteps;
        }

        public CreateScheduledTaskRequestRunConfig setSkills(java.util.List<String> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<String> getSkills() {
            return this.skills;
        }

        public CreateScheduledTaskRequestRunConfig setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

    }

}
