// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateMissionRequest extends TeaModel {
    /**
     * <p>The execution blueprint for long-running tasks. You can configure cron-based scheduled triggers and event triggers. When this parameter is specified, the blueprints are updated based on the submitted list, and existing blueprints retain their original trigger types.</p>
     */
    @NameInMap("blueprint")
    public UpdateMissionRequestBlueprint blueprint;

    /**
     * <p>The runtime configuration of the mission, including the execution plan, model configuration, and custom configuration. Omitted configuration sub-fields retain their original values.</p>
     */
    @NameInMap("configuration")
    public UpdateMissionRequestConfiguration configuration;

    /**
     * <p>The description of the mission, which can summarize the mission objectives and inspection content.</p>
     * 
     * <strong>example:</strong>
     * <p>Check the error rate and response latency of core services every hour, and summarize exceptions</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the digital employee currently bound to the mission. Enter the original bound name to retain the binding during the update.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-employee</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The display name of the mission.</p>
     * 
     * <strong>example:</strong>
     * <p>Hourly service inspection</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The enabled status of the long-term task. Set to <code>true</code> to enable or <code>false</code> to disable. The settings are synchronized to the subordinate blueprints. If omitted, the existing enabled status is retained.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The notification settings for long-term nodes. You can specify CloudMonitor Notification Recipient IDs and the accept targets of instant messaging connectors.</p>
     */
    @NameInMap("notification")
    public UpdateMissionRequestNotification notification;

    /**
     * <p>The notification policy for long-term nodes, including the routing region, workspace, and instant messaging notification channels for human-in-the-loop (HIL) interventions.</p>
     */
    @NameInMap("notificationPolicy")
    public UpdateMissionRequestNotificationPolicy notificationPolicy;

    /**
     * <p>The custom variables at the long-term task level. Represented as a JSON object, where variable values are strings. The original variables of the task are retained during updates.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:&quot;ws&quot;}</p>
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
         * <p>Reserved. The concurrent execution policy of the calendar-triggered blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>Reserved. The trigger delay for the calendar schedule, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>Reserved. The description of the calendar-triggered blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the error rate of core services every day</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Reserved. The display name of the calendar-triggered blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Calendar inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Reserved. The unique identifier of the calendar-triggered blueprint in the mission.</p>
         * 
         * <strong>example:</strong>
         * <p>calendar-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>Reserved. The scheduling priority of the calendar-triggered blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>Reserved. The execution instruction passed to the digital employee when the calendar trigger fires.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs of core services and summarize exceptions</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>Reserved. The iCalendar recurrence rule expression for the calendar trigger.</p>
         * 
         * <strong>example:</strong>
         * <p>FREQ=DAILY</p>
         */
        @NameInMap("rrule")
        public String rrule;

        /**
         * <p>Reserved. The switch for immediate triggering of the calendar schedule.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>Reserved. The time zone offset for the calendar schedule, in the <code>±HHMM</code> format.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>Reserved. The execution timeout setting for a single calendar schedule, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>Reserved. The custom variables passed to the calendar blueprint. Use a JSON object to represent the variables, where the values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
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
         * <p>The concurrent execution policy when cron triggers overlap. <code>skip</code> indicates skipping the current trigger, and <code>queue</code> indicates queuing.</p>
         * 
         * <strong>example:</strong>
         * <p>queue</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The cron expression used to specify the trigger time of the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>0 * * * *</p>
         */
        @NameInMap("cronExpression")
        public String cronExpression;

        /**
         * <p>The trigger delay for the cron schedule, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>The description of the cron-based blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the error logs of core services every hour</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the cron-based blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Hourly service inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The identifier of the cron-based blueprint. The blueprint identifier must be unique within the same mission.</p>
         * 
         * <strong>example:</strong>
         * <p>cron-hourly-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The scheduling priority of the cron-triggered task.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The execution instruction passed to the digital employee when the cron trigger fires.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the service error logs from the last hour and output an exception summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The reserved switch for immediate triggering. Omit this field in the current call.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The time zone offset used for the cron expression, in the <code>±HHMM</code> format.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>The execution timeout duration for a single cron task, in seconds. Valid values: 60 to 7200.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom variables passed to the cron task. Use a JSON object to represent the variables, where the values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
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
         * <p>The concurrency policy for event triggers. <code>skip</code> skips the current trigger when the concurrency limit is reached. <code>queue</code> directly attempts to trigger in the current implementation.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The aggregation debounce window for events, in seconds. Events within the window are aggregated before triggering a task.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("debounceSeconds")
        public Integer debounceSeconds;

        /**
         * <p>The description of the event-triggered blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Generate an analysis summary when an error event occurs in core services</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the event-triggered blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Service error event analysis</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The identifier of the event-triggered blueprint. The blueprint identifier must be unique within the same mission.</p>
         * 
         * <strong>example:</strong>
         * <p>event-error-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the SLS Logstore for the custom event source, provided in pairs with <code>project</code>. The original Logstore is retained when updating an existing event blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The maximum number of concurrent tasks allowed for the event blueprint under the <code>skip</code> policy. New triggers are skipped when this concurrency limit is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxConcurrency")
        public Integer maxConcurrency;

        /**
         * <p>The scheduling priority of the event-triggered task.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The name of the Simple Log Service (SLS) project for the custom event source, provided in pairs with <code>logstore</code>. The original project is retained when updating an existing event blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The execution instruction passed to the digital employee when the event trigger fires.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyze the matched error events, and summarize the impact scope and recommended handling steps</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The Search Processing Language (SPL) filter statement for the event source, executed before triggering the digital employee. Use <code>*</code> as the input, followed by pipeline filter conditions. If left empty, all events are forwarded.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where stage = &quot;ResponseStarted&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <p>The timeout setting for the event blueprint, in seconds. Valid values: 60 to 7200. It is used to check unfinished tasks during manual triggering.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom variables passed to the event task. Use a JSON object to represent the variables, where the values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        /**
         * <p>The name of the CloudMonitor workspace where the default event source is located. This can be omitted when using a custom <code>project</code> and <code>logstore</code>. The original workspace is retained when updating an existing default event source.</p>
         * 
         * <strong>example:</strong>
         * <p>test-workspace</p>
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
         * <p>The reserved list of calendar scheduling blueprints. Passing a non-empty list returns <code>400 NotSupported</code>. Omit this field when updating through this operation.</p>
         */
        @NameInMap("calendar")
        public java.util.List<UpdateMissionRequestBlueprintCalendar> calendar;

        /**
         * <p>The list of blueprints executed on a schedule based on cron expressions. Each blueprint configures the execution content and scheduling parameters for the scheduled trigger.</p>
         */
        @NameInMap("cron")
        public java.util.List<UpdateMissionRequestBlueprintCron> cron;

        /**
         * <p>The list of blueprints triggered by logs or workspace events. Each blueprint can specify the event source, filter conditions, and execution content.</p>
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
         * <p>The reserved credit limit for the mission. Currently, this configuration is only saved and echoed back.</p>
         * 
         * <strong>example:</strong>
         * <p>99</p>
         */
        @NameInMap("credits")
        public Integer credits;

        /**
         * <p>The custom configuration of the mission. Use a JSON object to represent the configuration, where the values are strings. The service saves and returns the submitted configuration content.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportLanguage&quot;:&quot;zh-CN&quot;}</p>
         */
        @NameInMap("customConfig")
        public java.util.Map<String, ?> customConfig;

        /**
         * <p>Specifies whether to enable the login-free sharing link for task report artifacts. Set to <code>true</code> to enable, or <code>false</code> to disable.</p>
         */
        @NameInMap("enableShareToken")
        public Boolean enableShareToken;

        /**
         * <p>The model configuration, passed as a serialized JSON object string. When setting the model, both <code>provider</code> and <code>modelId</code> must be provided. You can also set only supported inference parameters such as <code>temperature</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <p>The Markdown plan that guides the execution of the mission. When not empty, the length must be 256 to 40,960 bytes.</p>
         * 
         * <strong>example:</strong>
         * <h1>Hourly service inspection</h1>
         * <ol>
         * <li>Check the error rate, request volume, and response latency of core services in the current workspace every hour. Compare the results with the previous hour, and record the service names with significant changes and the time of occurrence.</li>
         * <li>View the error logs during the abnormal period, and summarize the error types and counts by service. Compare with the alerts during the same period, explain which alerts correspond to the exceptions in the logs, and highlight phenomena that require further verification.</li>
         * <li>Output the inspection report for this session, specifying the observation time range, main findings, and follow-up items. Send the report to the notification recipients bound to the node. If the core metrics remain stable, record the inspection scope and check time in the report.</li>
         * <li>Specify the data source and observation time window in the report, and attach log search conditions for easy review. Sort by impact scope, prioritizing exceptions that require confirmation by on-duty personnel</li>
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
         * <p>The reserved list of Notification Recipient IDs for voice call notifications. Omit this channel when you invoke the operation.</p>
         */
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>The IM connector notification targets.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C0DEMO12345&quot;,&quot;targetType&quot;:&quot;group&quot;,&quot;displayName&quot;:&quot;Inspection Notification Group&quot;}]}</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        /**
         * <p>The reserved list of Notification Recipient IDs for alert contact group notifications. Omit this channel when you invoke the operation.</p>
         */
        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        /**
         * <p>The list of object IDs for CloudMonitor DingTalk chatbots.</p>
         */
        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        /**
         * <p>The list of CloudMonitor contact IDs for email notifications. You must configure a valid email address for the contacts.</p>
         */
        @NameInMap("email")
        public java.util.List<String> email;

        /**
         * <p>The list of object IDs for CloudMonitor Lark chatbots.</p>
         */
        @NameInMap("feishu")
        public java.util.List<String> feishu;

        /**
         * <p>The list of object IDs for CloudMonitor Slack chatbots.</p>
         */
        @NameInMap("slack")
        public java.util.List<String> slack;

        /**
         * <p>The list of CloudMonitor contact IDs for text message notifications. You must configure a valid mobile phone number for the contacts.</p>
         */
        @NameInMap("sms")
        public java.util.List<String> sms;

        /**
         * <p>The list of object IDs for CloudMonitor custom alert webhooks.</p>
         */
        @NameInMap("webhook")
        public java.util.List<String> webhook;

        /**
         * <p>The list of object IDs for CloudMonitor WeCom chatbots.</p>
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
         * <p>The HIL IM notification channels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C0DEMO12345&quot;,&quot;targetType&quot;:&quot;group&quot;,&quot;displayName&quot;:&quot;Inspection Notification Group&quot;}]}</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The region ID associated with the notification policy. Provide this parameter in pairs with <code>workspace</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the CloudMonitor workspace associated with the notification policy. Provide this parameter in pairs with <code>region</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>test_workspace</p>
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
