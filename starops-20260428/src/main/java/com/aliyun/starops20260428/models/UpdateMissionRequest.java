// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UpdateMissionRequest extends TeaModel {
    /**
     * <p>The scheduling blueprint configuration of the mission. Currently, cron (scheduled) and event (event-triggered) types are supported. The calendar type is not supported. A single mission can have up to 10 blueprints. When updating, the type of an existing blueprint cannot be changed. For the event type, the workspace, project, and logstore fields cannot be modified.</p>
     */
    @NameInMap("blueprint")
    public UpdateMissionRequestBlueprint blueprint;

    /**
     * <p>The runtime configuration of the mission. Subfields that are not provided retain their original values.</p>
     */
    @NameInMap("configuration")
    public UpdateMissionRequestConfiguration configuration;

    /**
     * <p>The description of the mission. The description can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Automatically checks the health status of core services daily and summarizes alerts</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the associated digital employee. You must pass the original digital employee name when calling this operation. This field cannot be modified through the update operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ops-bot</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The display name of the mission. The name can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Daily inspection task</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>Specifies the overall enablement status of the mission. Setting this parameter to true or false synchronously starts or stops the subordinate blueprints. If this parameter is not specified, the original status is retained.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The mission notification configuration, including a list of CloudMonitor notification recipient IDs (the total number of recipients, excluding connectors, must not exceed 10) and IM connector receiving targets.</p>
     */
    @NameInMap("notification")
    public UpdateMissionRequestNotification notification;

    /**
     * <p>The mission notification policy configuration, which includes the event routing region, workspace, and human-in-the-loop (HIL) notification channels.</p>
     */
    @NameInMap("notificationPolicy")
    public UpdateMissionRequestNotificationPolicy notificationPolicy;

    /**
     * <p>The mission-level custom variable key-value pairs (JSON object, where values are strings). These variables cannot be modified after creation. If this field is passed during an update, it is ignored and the original values are retained.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("variables")
    public java.util.Map<String, ?> variables;

    public static UpdateMissionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMissionRequest self = new UpdateMissionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMissionRequest setBlueprint(UpdateMissionRequestBlueprint blueprint) {
        this.blueprint = blueprint;
        return this;
    }
    public UpdateMissionRequestBlueprint getBlueprint() {
        return this.blueprint;
    }

    public UpdateMissionRequest setConfiguration(UpdateMissionRequestConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
    public UpdateMissionRequestConfiguration getConfiguration() {
        return this.configuration;
    }

    public UpdateMissionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateMissionRequest setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public UpdateMissionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateMissionRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateMissionRequest setNotification(UpdateMissionRequestNotification notification) {
        this.notification = notification;
        return this;
    }
    public UpdateMissionRequestNotification getNotification() {
        return this.notification;
    }

    public UpdateMissionRequest setNotificationPolicy(UpdateMissionRequestNotificationPolicy notificationPolicy) {
        this.notificationPolicy = notificationPolicy;
        return this;
    }
    public UpdateMissionRequestNotificationPolicy getNotificationPolicy() {
        return this.notificationPolicy;
    }

    public UpdateMissionRequest setVariables(java.util.Map<String, ?> variables) {
        this.variables = variables;
        return this;
    }
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static class UpdateMissionRequestBlueprintCalendar extends TeaModel {
        /**
         * <p>(Reserved field. Not currently supported.) The concurrent execution policy. Valid values:</p>
         * <ul>
         * <li>skip: Skips the current trigger if the previous task is not completed.</li>
         * <li>queue: Queues the task for execution.
         * Default value: skip.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>(Reserved field. Not currently supported.) The trigger delay time in seconds. Valid values: 0 to 86400. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>(Reserved field. Not currently supported.) The description of the blueprint. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>(Reserved field. Not currently supported.) The display name of the blueprint. The name can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>(Reserved field. Not currently supported.) The unique identifier of the blueprint. The identifier must be unique within the current mission and can be 1 to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>calendar-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>(Reserved field. Not currently supported.) The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>(Reserved field. Not currently supported.) The execution instruction (prompt) passed to the digital employee when the task is triggered. The prompt can be up to 65,536 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>(Reserved field. Not currently supported.) The iCalendar RRULE recurrence rule expression that complies with RFC 5545. The expression can be up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>FREQ=WEEKLY;BYDAY=MO,WE,FR;BYHOUR=9;BYMINUTE=0</p>
         */
        @NameInMap("rrule")
        public String rrule;

        /**
         * <p>(Reserved field. Not currently supported.) Specifies whether to trigger an execution immediately after creation or enablement. Do not use this field.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>(Reserved field. Not currently supported.) The scheduling time zone. The format is ±HHMM. Default value: +0800.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>(Reserved field. Not currently supported.) The timeout period for a single task execution in seconds. Valid values: 60 to 7200. Default value: 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>(Reserved field. Not currently supported.) The custom variable key-value pairs passed to the blueprint task. The variables are specified as a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static UpdateMissionRequestBlueprintCalendar build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestBlueprintCalendar self = new UpdateMissionRequestBlueprintCalendar();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestBlueprintCalendar setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public UpdateMissionRequestBlueprintCalendar setDelay(Integer delay) {
            this.delay = delay;
            return this;
        }
        public Integer getDelay() {
            return this.delay;
        }

        public UpdateMissionRequestBlueprintCalendar setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateMissionRequestBlueprintCalendar setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateMissionRequestBlueprintCalendar setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public UpdateMissionRequestBlueprintCalendar setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public UpdateMissionRequestBlueprintCalendar setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public UpdateMissionRequestBlueprintCalendar setRrule(String rrule) {
            this.rrule = rrule;
            return this;
        }
        public String getRrule() {
            return this.rrule;
        }

        public UpdateMissionRequestBlueprintCalendar setRunImmediately(Boolean runImmediately) {
            this.runImmediately = runImmediately;
            return this;
        }
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        public UpdateMissionRequestBlueprintCalendar setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public UpdateMissionRequestBlueprintCalendar setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public UpdateMissionRequestBlueprintCalendar setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

    public static class UpdateMissionRequestBlueprintCron extends TeaModel {
        /**
         * <p>The concurrent execution policy. Valid values:</p>
         * <ul>
         * <li>skip: Skips the current trigger if the previous task is not completed.</li>
         * <li>queue: Queues the task for execution.
         * Default value: skip.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The standard cron expression. The minimum trigger interval is 5 minutes. The expression can be up to 256 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>0 9 * * *</p>
         */
        @NameInMap("cronExpression")
        public String cronExpression;

        /**
         * <p>The trigger delay time in seconds. Valid values: 0 to 86400. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>The description of the blueprint. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the blueprint. The name can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The unique identifier of the blueprint. The identifier must be unique within the current mission and can be 1 to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>cron-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The execution instruction (prompt) passed to the digital employee when the task is triggered. The prompt can be up to 65,536 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>Reserved field. Not currently supported. Specifies whether to trigger an execution immediately after creation or enablement. Do not use this field.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The scheduling time zone. The format is ±HHMM. Default value: +0800.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>The timeout period for a single task execution in seconds. Valid values: 60 to 7200. Default value: 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom variable key-value pairs passed to the blueprint task. The variables are specified as a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static UpdateMissionRequestBlueprintCron build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestBlueprintCron self = new UpdateMissionRequestBlueprintCron();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestBlueprintCron setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public UpdateMissionRequestBlueprintCron setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public UpdateMissionRequestBlueprintCron setDelay(Integer delay) {
            this.delay = delay;
            return this;
        }
        public Integer getDelay() {
            return this.delay;
        }

        public UpdateMissionRequestBlueprintCron setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateMissionRequestBlueprintCron setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateMissionRequestBlueprintCron setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public UpdateMissionRequestBlueprintCron setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public UpdateMissionRequestBlueprintCron setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public UpdateMissionRequestBlueprintCron setRunImmediately(Boolean runImmediately) {
            this.runImmediately = runImmediately;
            return this;
        }
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        public UpdateMissionRequestBlueprintCron setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public UpdateMissionRequestBlueprintCron setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public UpdateMissionRequestBlueprintCron setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

    public static class UpdateMissionRequestBlueprintEvent extends TeaModel {
        /**
         * <p>The concurrent control policy for event triggers. Valid values:</p>
         * <ul>
         * <li>skip: If set to skip, the current trigger is skipped when the number of tasks that execute concurrently reaches maxConcurrency.</li>
         * <li>queue: If set to queue, tasks are not currently queued and are processed as direct triggers.
         * Default value: skip.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The event aggregation debounce time window in seconds. Valid values: 60 to 3600. Default value: 300.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("debounceSeconds")
        public Integer debounceSeconds;

        /**
         * <p>The description of the blueprint. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the blueprint. The name can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The unique identifier of the blueprint. The identifier must be unique within the current mission and can be 1 to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>event-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the Simple Log Service (SLS) Logstore to which the event source belongs. This field must be specified together with project.</p>
         * 
         * <strong>example:</strong>
         * <p>service-error-logstore</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The maximum number of concurrent event-triggered tasks. Valid values: 1 to 100. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("maxConcurrency")
        public Integer maxConcurrency;

        /**
         * <p>The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The name of the Simple Log Service (SLS) project to which the event source belongs. This field must be specified together with logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-log-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The execution instruction (prompt) passed to the digital employee when the task is triggered. The prompt can be up to 65,536 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The Search Processing Language (SPL) statement for event filtering. The statement must start with an asterisk (*) and use pipe filtering (for example, * | where level = &quot;ERROR&quot;). If left empty, all events are forwarded.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where level = &quot;ERROR&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <p>The task timeout period in seconds. Valid values: 60 to 7200. Default value: 3600. Automatic event triggers currently do not cancel tasks based on this timeout value. This value is only used to check the time window for incomplete tasks when manually triggered through RunMissionTask.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom variable key-value pairs passed to the blueprint task. The variables are specified as a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        /**
         * <p>The name of the observability workspace to which the monitored events belong. Specify either this field or project/logstore, or use them in combination.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static UpdateMissionRequestBlueprintEvent build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestBlueprintEvent self = new UpdateMissionRequestBlueprintEvent();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestBlueprintEvent setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public UpdateMissionRequestBlueprintEvent setDebounceSeconds(Integer debounceSeconds) {
            this.debounceSeconds = debounceSeconds;
            return this;
        }
        public Integer getDebounceSeconds() {
            return this.debounceSeconds;
        }

        public UpdateMissionRequestBlueprintEvent setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateMissionRequestBlueprintEvent setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public UpdateMissionRequestBlueprintEvent setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public UpdateMissionRequestBlueprintEvent setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public UpdateMissionRequestBlueprintEvent setMaxConcurrency(Integer maxConcurrency) {
            this.maxConcurrency = maxConcurrency;
            return this;
        }
        public Integer getMaxConcurrency() {
            return this.maxConcurrency;
        }

        public UpdateMissionRequestBlueprintEvent setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public UpdateMissionRequestBlueprintEvent setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public UpdateMissionRequestBlueprintEvent setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public UpdateMissionRequestBlueprintEvent setSpl(String spl) {
            this.spl = spl;
            return this;
        }
        public String getSpl() {
            return this.spl;
        }

        public UpdateMissionRequestBlueprintEvent setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public UpdateMissionRequestBlueprintEvent setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        public UpdateMissionRequestBlueprintEvent setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class UpdateMissionRequestBlueprint extends TeaModel {
        /**
         * <p>Reserved field. Not currently supported. The list of calendar-based scheduled blueprints. Do not use this field.</p>
         */
        @NameInMap("calendar")
        public java.util.List<UpdateMissionRequestBlueprintCalendar> calendar;

        /**
         * <p>The list of cron timed scheduling blueprints.</p>
         */
        @NameInMap("cron")
        public java.util.List<UpdateMissionRequestBlueprintCron> cron;

        /**
         * <p>The list of event-triggered blueprints based on log or workspace events.</p>
         */
        @NameInMap("event")
        public java.util.List<UpdateMissionRequestBlueprintEvent> event;

        public static UpdateMissionRequestBlueprint build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestBlueprint self = new UpdateMissionRequestBlueprint();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestBlueprint setCalendar(java.util.List<UpdateMissionRequestBlueprintCalendar> calendar) {
            this.calendar = calendar;
            return this;
        }
        public java.util.List<UpdateMissionRequestBlueprintCalendar> getCalendar() {
            return this.calendar;
        }

        public UpdateMissionRequestBlueprint setCron(java.util.List<UpdateMissionRequestBlueprintCron> cron) {
            this.cron = cron;
            return this;
        }
        public java.util.List<UpdateMissionRequestBlueprintCron> getCron() {
            return this.cron;
        }

        public UpdateMissionRequestBlueprint setEvent(java.util.List<UpdateMissionRequestBlueprintEvent> event) {
            this.event = event;
            return this;
        }
        public java.util.List<UpdateMissionRequestBlueprintEvent> getEvent() {
            return this.event;
        }

    }

    public static class UpdateMissionRequestConfiguration extends TeaModel {
        /**
         * <p>Reserved field. Not currently supported. The maximum credit quota for the mission. Currently, this value is only saved and displayed, and does not trigger quota interception. Do not rely on this field.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("credits")
        public Integer credits;

        /**
         * <p>The user-defined extended configuration key-value pairs. The configuration is specified as a JSON object where values must be strings. The platform only persistently saves and displays the configuration without parsing the specific content.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportLanguage&quot;:&quot;zh-CN&quot;}</p>
         */
        @NameInMap("customConfig")
        public java.util.Map<String, ?> customConfig;

        /**
         * <p>Specifies whether to enable a login-free sharing link for task report artifacts.</p>
         */
        @NameInMap("enableShareToken")
        public Boolean enableShareToken;

        /**
         * <p>The JSON string for model configuration. Supports specifying provider and modelId (which must be provided in pairs), as well as inference parameters such as temperature, maxTokens, contextWindow, enableThinking, thinkingBudget, preserveThinking, and reasoningEffort.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;provider&quot;:&quot;qwen&quot;,&quot;modelId&quot;:&quot;qwen3-max&quot;,&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <p>The execution plan description of the mission in Markdown text. This field is optional. If configured, it is used to guide task execution. If not empty, the length must be 256 to 40,960 bytes.</p>
         * 
         * <strong>example:</strong>
         * <h1>Daily inspection plan</h1>
         * <ol>
         * <li>Check the error rate and latency changes of core services in the target workspace over the past 24 hours.</li>
         * <li>Summarize anomaly alerting and locate the root cause, generate an inspection report, and send it to the notification channel.</li>
         * </ol>
         */
        @NameInMap("plan")
        public String plan;

        public static UpdateMissionRequestConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestConfiguration self = new UpdateMissionRequestConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestConfiguration setCredits(Integer credits) {
            this.credits = credits;
            return this;
        }
        public Integer getCredits() {
            return this.credits;
        }

        public UpdateMissionRequestConfiguration setCustomConfig(java.util.Map<String, ?> customConfig) {
            this.customConfig = customConfig;
            return this;
        }
        public java.util.Map<String, ?> getCustomConfig() {
            return this.customConfig;
        }

        public UpdateMissionRequestConfiguration setEnableShareToken(Boolean enableShareToken) {
            this.enableShareToken = enableShareToken;
            return this;
        }
        public Boolean getEnableShareToken() {
            return this.enableShareToken;
        }

        public UpdateMissionRequestConfiguration setModelConfig(String modelConfig) {
            this.modelConfig = modelConfig;
            return this;
        }
        public String getModelConfig() {
            return this.modelConfig;
        }

        public UpdateMissionRequestConfiguration setPlan(String plan) {
            this.plan = plan;
            return this;
        }
        public String getPlan() {
            return this.plan;
        }

    }

    public static class UpdateMissionRequestNotification extends TeaModel {
        /**
         * <p>Reserved field. This field is not currently supported. The voice notification channel is currently disabled. Do not use this field.</p>
         */
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>The notification recipient mapping grouped by IM platform identifier (lowercase; supported values: dingtalk, feishu, lark, wecom, slack, and msteams).</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        /**
         * <p>Reserved field. This field is not currently supported. The contact group notification channel is not currently active. Do not use this field.</p>
         */
        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        /**
         * <p>The list of CloudMonitor DingTalk chatbot IDs.</p>
         */
        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        /**
         * <p>The list of CloudMonitor contact IDs (the contacts must have email addresses configured).</p>
         */
        @NameInMap("email")
        public java.util.List<String> email;

        /**
         * <p>The list of CloudMonitor Lark bot IDs.</p>
         */
        @NameInMap("feishu")
        public java.util.List<String> feishu;

        /**
         * <p>The list of CloudMonitor Slack bot IDs.</p>
         */
        @NameInMap("slack")
        public java.util.List<String> slack;

        /**
         * <p>The list of CloudMonitor contact IDs (the contacts must have phone numbers configured).</p>
         */
        @NameInMap("sms")
        public java.util.List<String> sms;

        /**
         * <p>The list of CloudMonitor custom alert webhook IDs.</p>
         */
        @NameInMap("webhook")
        public java.util.List<String> webhook;

        /**
         * <p>The list of CloudMonitor WeCom bot IDs.</p>
         */
        @NameInMap("wechat")
        public java.util.List<String> wechat;

        public static UpdateMissionRequestNotification build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestNotification self = new UpdateMissionRequestNotification();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestNotification setCall(java.util.List<String> call) {
            this.call = call;
            return this;
        }
        public java.util.List<String> getCall() {
            return this.call;
        }

        public UpdateMissionRequestNotification setConnector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
            this.connector = connector;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getConnector() {
            return this.connector;
        }

        public UpdateMissionRequestNotification setContactGroup(java.util.List<String> contactGroup) {
            this.contactGroup = contactGroup;
            return this;
        }
        public java.util.List<String> getContactGroup() {
            return this.contactGroup;
        }

        public UpdateMissionRequestNotification setDingtalk(java.util.List<String> dingtalk) {
            this.dingtalk = dingtalk;
            return this;
        }
        public java.util.List<String> getDingtalk() {
            return this.dingtalk;
        }

        public UpdateMissionRequestNotification setEmail(java.util.List<String> email) {
            this.email = email;
            return this;
        }
        public java.util.List<String> getEmail() {
            return this.email;
        }

        public UpdateMissionRequestNotification setFeishu(java.util.List<String> feishu) {
            this.feishu = feishu;
            return this;
        }
        public java.util.List<String> getFeishu() {
            return this.feishu;
        }

        public UpdateMissionRequestNotification setSlack(java.util.List<String> slack) {
            this.slack = slack;
            return this;
        }
        public java.util.List<String> getSlack() {
            return this.slack;
        }

        public UpdateMissionRequestNotification setSms(java.util.List<String> sms) {
            this.sms = sms;
            return this;
        }
        public java.util.List<String> getSms() {
            return this.sms;
        }

        public UpdateMissionRequestNotification setWebhook(java.util.List<String> webhook) {
            this.webhook = webhook;
            return this;
        }
        public java.util.List<String> getWebhook() {
            return this.webhook;
        }

        public UpdateMissionRequestNotification setWechat(java.util.List<String> wechat) {
            this.wechat = wechat;
            return this;
        }
        public java.util.List<String> getWechat() {
            return this.wechat;
        }

    }

    public static class UpdateMissionRequestNotificationPolicy extends TeaModel {
        /**
         * <p>The human-in-the-loop (HIL) interactive card recipient mapping grouped by IM platform identifier (lowercase; supported values: dingtalk, feishu, lark, wecom, slack, and msteams).</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The ID of the region associated with the notification policy. This parameter must be specified together with the workspace parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the observability workspace associated with the notification policy. This parameter must be specified together with the region parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static UpdateMissionRequestNotificationPolicy build(java.util.Map<String, ?> map) throws Exception {
            UpdateMissionRequestNotificationPolicy self = new UpdateMissionRequestNotificationPolicy();
            return TeaModel.build(map, self);
        }

        public UpdateMissionRequestNotificationPolicy setHilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
            this.hilChannels = hilChannels;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getHilChannels() {
            return this.hilChannels;
        }

        public UpdateMissionRequestNotificationPolicy setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public UpdateMissionRequestNotificationPolicy setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
