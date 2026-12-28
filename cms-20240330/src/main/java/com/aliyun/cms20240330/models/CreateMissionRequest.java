// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateMissionRequest extends TeaModel {
    /**
     * <p>The execution blueprint of the long-term mission. You can configure Cron schedules or event triggers. Omit the calendar schedule configuration or pass an empty list.</p>
     */
    @NameInMap("blueprint")
    public CreateMissionRequestBlueprint blueprint;

    /**
     * <p>The runtime configuration of the long-term mission, including the execution plan, model parameters, and custom configurations.</p>
     */
    @NameInMap("configuration")
    public CreateMissionRequestConfiguration configuration;

    /**
     * <p>The description of the long-term mission.</p>
     * 
     * <strong>example:</strong>
     * <p>Checks the service error rate daily and summarizes exceptions</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the digital employee responsible for executing the long-term mission. The system verifies that the digital employee is in an available state during creation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-employee</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The display name of the long-term mission in the user interface.</p>
     * 
     * <strong>example:</strong>
     * <p>Daily service inspection</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The enabled status of the long-term task. When using an event-triggered blueprint, the task in the creation request must be enabled.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The name of the long-term mission, used to identify the mission. It must start with a lowercase letter or a digit, and can contain lowercase letters, digits, hyphens, and underscores. Maximum length: 64 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>daily-check</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The notification target configuration for a long-term task, including target identifiers for each channel and IM Connector receiving targets.</p>
     */
    @NameInMap("notification")
    public CreateMissionRequestNotification notification;

    /**
     * <p>The notification policy for the long-term task. You can associate it with the region of a workspace and set the recipients for human-in-the-loop notifications.</p>
     */
    @NameInMap("notificationPolicy")
    public CreateMissionRequestNotificationPolicy notificationPolicy;

    /**
     * <p>The custom key-value pairs at the long-term task level. Use a JSON object with string values. You can configure workspace or project to specify the observability context.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;reportFormat&quot;:&quot;summary&quot;,&quot;Message&quot;:&quot;api success&quot;,&quot;source&quot;:&quot;console&quot;}</p>
     */
    @NameInMap("variables")
    public java.util.Map<String, ?> variables;

    public static CreateMissionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMissionRequest self = new CreateMissionRequest();
        return TeaModel.build(map, self);
    }

    public CreateMissionRequest setBlueprint(CreateMissionRequestBlueprint blueprint) {
        this.blueprint = blueprint;
        return this;
    }
    public CreateMissionRequestBlueprint getBlueprint() {
        return this.blueprint;
    }

    public CreateMissionRequest setConfiguration(CreateMissionRequestConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
    public CreateMissionRequestConfiguration getConfiguration() {
        return this.configuration;
    }

    public CreateMissionRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateMissionRequest setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public CreateMissionRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateMissionRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public CreateMissionRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateMissionRequest setNotification(CreateMissionRequestNotification notification) {
        this.notification = notification;
        return this;
    }
    public CreateMissionRequestNotification getNotification() {
        return this.notification;
    }

    public CreateMissionRequest setNotificationPolicy(CreateMissionRequestNotificationPolicy notificationPolicy) {
        this.notificationPolicy = notificationPolicy;
        return this;
    }
    public CreateMissionRequestNotificationPolicy getNotificationPolicy() {
        return this.notificationPolicy;
    }

    public CreateMissionRequest setVariables(java.util.Map<String, ?> variables) {
        this.variables = variables;
        return this;
    }
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static class CreateMissionRequestBlueprintCalendar extends TeaModel {
        /**
         * <p>The concurrent execution policy of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The trigger delay for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>The description of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarizes the error rate of core services daily</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>Calendar inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The identifier of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>calendar-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The scheduling priority of the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The execution instruction intended for the digital employee upon a calendar trigger. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs of core services and summarize exceptions</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The recurrence rule expression for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>FREQ=DAILY</p>
         */
        @NameInMap("rrule")
        public String rrule;

        /**
         * <p>The immediate trigger flag for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The time zone for the calendar schedule. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>The task timeout setting for the calendar blueprint, in seconds. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The task variables for the calendar blueprint. Reserved field. Omit calendar when creating a task.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static CreateMissionRequestBlueprintCalendar build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestBlueprintCalendar self = new CreateMissionRequestBlueprintCalendar();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestBlueprintCalendar setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public CreateMissionRequestBlueprintCalendar setDelay(Integer delay) {
            this.delay = delay;
            return this;
        }
        public Integer getDelay() {
            return this.delay;
        }

        public CreateMissionRequestBlueprintCalendar setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMissionRequestBlueprintCalendar setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateMissionRequestBlueprintCalendar setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public CreateMissionRequestBlueprintCalendar setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public CreateMissionRequestBlueprintCalendar setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public CreateMissionRequestBlueprintCalendar setRrule(String rrule) {
            this.rrule = rrule;
            return this;
        }
        public String getRrule() {
            return this.rrule;
        }

        public CreateMissionRequestBlueprintCalendar setRunImmediately(Boolean runImmediately) {
            this.runImmediately = runImmediately;
            return this;
        }
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        public CreateMissionRequestBlueprintCalendar setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public CreateMissionRequestBlueprintCalendar setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public CreateMissionRequestBlueprintCalendar setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

    public static class CreateMissionRequestBlueprintCron extends TeaModel {
        /**
         * <p>The processing policy when the previous run is still executing upon a Cron trigger. skip indicates skipping the current run, and queue indicates queuing the current run.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The Cron expression that controls the trigger time.</p>
         * 
         * <strong>example:</strong>
         * <p>0 9 * * *</p>
         */
        @NameInMap("cronExpression")
        public String cronExpression;

        /**
         * <p>The additional waiting time from the scheduled trigger time, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>The description of the Cron blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks the service error rate on a daily schedule</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the Cron blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily scheduled inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The unique identifier of the Cron blueprint in the current mission.</p>
         * 
         * <strong>example:</strong>
         * <p>daily-cron</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The scheduling priority of the Cron task.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The execution instruction passed to the digital employee after the scheduled trigger.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize service errors from the past day and highlight abnormal trends</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>Specifies whether the Cron schedule requests an immediate execution.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The UTC offset used to interpret the Cron expression, in the format of ±HHMM.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>The execution timeout setting for a single Cron task, in seconds. Valid values: 60 to 7200.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom key-value pairs passed to the Cron blueprint task. Use a JSON object with string values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static CreateMissionRequestBlueprintCron build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestBlueprintCron self = new CreateMissionRequestBlueprintCron();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestBlueprintCron setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public CreateMissionRequestBlueprintCron setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public CreateMissionRequestBlueprintCron setDelay(Integer delay) {
            this.delay = delay;
            return this;
        }
        public Integer getDelay() {
            return this.delay;
        }

        public CreateMissionRequestBlueprintCron setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMissionRequestBlueprintCron setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateMissionRequestBlueprintCron setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public CreateMissionRequestBlueprintCron setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public CreateMissionRequestBlueprintCron setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public CreateMissionRequestBlueprintCron setRunImmediately(Boolean runImmediately) {
            this.runImmediately = runImmediately;
            return this;
        }
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        public CreateMissionRequestBlueprintCron setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public CreateMissionRequestBlueprintCron setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public CreateMissionRequestBlueprintCron setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

    public static class CreateMissionRequestBlueprintEvent extends TeaModel {
        /**
         * <p>The concurrency control policy for event triggers. skip indicates skipping the current trigger when maxConcurrency is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The waiting time to aggregate subsequent events after the first event enters the pending state, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("debounceSeconds")
        public Integer debounceSeconds;

        /**
         * <p>The description of the event blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarizes service exceptions when error logs are received</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the event blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Error log analysis</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The unique identifier of the event blueprint in the current mission.</p>
         * 
         * <strong>example:</strong>
         * <p>error-event</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the Simple Log Service Logstore that serves as the event source. Specify this parameter together with project.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The maximum number of tasks allowed to execute concurrently for the same event blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxConcurrency")
        public Integer maxConcurrency;

        /**
         * <p>The scheduling priority of the event task.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The name of the Simple Log Service project to which the event source logstore belongs. Specify this parameter together with logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The execution instruction passed to the digital employee after the event is triggered.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyze the received error logs and provide an exception summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The SPL filter expression executed before event forwarding. It must start with an asterisk (*), and you can use pipes to add filter conditions. If left empty, all events are forwarded.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where level = &quot;ERROR&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <p>The task execution timeout setting, in seconds. Valid values: 60 to 7200. For manual triggers, this value is used to calculate the time window for checking incomplete tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom key-value pairs passed to the event blueprint task. Use a JSON object with string values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportFormat&quot;:&quot;summary&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        /**
         * <p>The name of the observability workspace for the event source. If project and logstore are not specified, provide workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>ws</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static CreateMissionRequestBlueprintEvent build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestBlueprintEvent self = new CreateMissionRequestBlueprintEvent();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestBlueprintEvent setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public CreateMissionRequestBlueprintEvent setDebounceSeconds(Integer debounceSeconds) {
            this.debounceSeconds = debounceSeconds;
            return this;
        }
        public Integer getDebounceSeconds() {
            return this.debounceSeconds;
        }

        public CreateMissionRequestBlueprintEvent setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMissionRequestBlueprintEvent setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public CreateMissionRequestBlueprintEvent setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public CreateMissionRequestBlueprintEvent setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public CreateMissionRequestBlueprintEvent setMaxConcurrency(Integer maxConcurrency) {
            this.maxConcurrency = maxConcurrency;
            return this;
        }
        public Integer getMaxConcurrency() {
            return this.maxConcurrency;
        }

        public CreateMissionRequestBlueprintEvent setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public CreateMissionRequestBlueprintEvent setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public CreateMissionRequestBlueprintEvent setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public CreateMissionRequestBlueprintEvent setSpl(String spl) {
            this.spl = spl;
            return this;
        }
        public String getSpl() {
            return this.spl;
        }

        public CreateMissionRequestBlueprintEvent setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public CreateMissionRequestBlueprintEvent setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        public CreateMissionRequestBlueprintEvent setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class CreateMissionRequestBlueprint extends TeaModel {
        /**
         * <p>The reserved list of calendar schedule blueprints. When creating a mission, omit this field or pass an empty list. Non-empty lists will be rejected. Sub-field examples are provided to demonstrate the format of the reserved model.</p>
         */
        @NameInMap("calendar")
        public java.util.List<CreateMissionRequestBlueprintCalendar> calendar;

        /**
         * <p>The list of execution blueprints triggered by Cron expressions.</p>
         */
        @NameInMap("cron")
        public java.util.List<CreateMissionRequestBlueprintCron> cron;

        /**
         * <p>The list of execution blueprints triggered by events from an observability workspace or logstore.</p>
         */
        @NameInMap("event")
        public java.util.List<CreateMissionRequestBlueprintEvent> event;

        public static CreateMissionRequestBlueprint build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestBlueprint self = new CreateMissionRequestBlueprint();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestBlueprint setCalendar(java.util.List<CreateMissionRequestBlueprintCalendar> calendar) {
            this.calendar = calendar;
            return this;
        }
        public java.util.List<CreateMissionRequestBlueprintCalendar> getCalendar() {
            return this.calendar;
        }

        public CreateMissionRequestBlueprint setCron(java.util.List<CreateMissionRequestBlueprintCron> cron) {
            this.cron = cron;
            return this;
        }
        public java.util.List<CreateMissionRequestBlueprintCron> getCron() {
            return this.cron;
        }

        public CreateMissionRequestBlueprint setEvent(java.util.List<CreateMissionRequestBlueprintEvent> event) {
            this.event = event;
            return this;
        }
        public java.util.List<CreateMissionRequestBlueprintEvent> getEvent() {
            return this.event;
        }

    }

    public static class CreateMissionRequestConfiguration extends TeaModel {
        /**
         * <p>The reserved credit quota configuration. The entered integer will be saved.</p>
         * 
         * <strong>example:</strong>
         * <p>99</p>
         */
        @NameInMap("credits")
        public Integer credits;

        /**
         * <p>The user-defined runtime configuration. Pass a JSON object with string values. The system saves the configuration content.</p>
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
         * <p>The JSON string for model configuration. When specifying a model, provide both provider and modelId. Alternatively, you can provide only inference parameters such as temperature.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <p>The plan description that guides task execution. Markdown is supported. If not empty, provide 256 to 40,960 bytes.</p>
         * 
         * <strong>example:</strong>
         * <h1>Daily inspection plan</h1>
         * <ol>
         * <li>Summarize the error rate, request latency, and availability of core services over the past day, and list the time periods when exceptions occurred by service.</li>
         * <li>Verify the impact scope of exceptions based on monitoring trends and corresponding logs, and record confirmed phenomena and information that requires further investigation.</li>
         * <li>Compile the inspection summary, write the findings, involved services, and subsequent investigation items into the report, and send the summary through the configured notification channels</li>
         * </ol>
         */
        @NameInMap("plan")
        public String plan;

        public static CreateMissionRequestConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestConfiguration self = new CreateMissionRequestConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestConfiguration setCredits(Integer credits) {
            this.credits = credits;
            return this;
        }
        public Integer getCredits() {
            return this.credits;
        }

        public CreateMissionRequestConfiguration setCustomConfig(java.util.Map<String, ?> customConfig) {
            this.customConfig = customConfig;
            return this;
        }
        public java.util.Map<String, ?> getCustomConfig() {
            return this.customConfig;
        }

        public CreateMissionRequestConfiguration setEnableShareToken(Boolean enableShareToken) {
            this.enableShareToken = enableShareToken;
            return this;
        }
        public Boolean getEnableShareToken() {
            return this.enableShareToken;
        }

        public CreateMissionRequestConfiguration setModelConfig(String modelConfig) {
            this.modelConfig = modelConfig;
            return this;
        }
        public String getModelConfig() {
            return this.modelConfig;
        }

        public CreateMissionRequestConfiguration setPlan(String plan) {
            this.plan = plan;
            return this;
        }
        public String getPlan() {
            return this.plan;
        }

    }

    public static class CreateMissionRequestNotification extends TeaModel {
        /**
         * <p>The list of voice notification targets. Omit this configuration when creating a task.</p>
         */
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>The IM Connector notification targets.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;U0DEMO001&quot;,&quot;targetType&quot;:&quot;user&quot;}]}</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        /**
         * <p>The list of contact group notification targets. Omit this configuration when creating a task.</p>
         */
        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        /**
         * <p>The list of notification targets for the DingTalk channel.</p>
         */
        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        /**
         * <p>The list of notification targets for the email channel.</p>
         */
        @NameInMap("email")
        public java.util.List<String> email;

        /**
         * <p>The list of notification targets for the Lark channel.</p>
         */
        @NameInMap("feishu")
        public java.util.List<String> feishu;

        /**
         * <p>The list of notification targets for the Slack channel.</p>
         */
        @NameInMap("slack")
        public java.util.List<String> slack;

        /**
         * <p>The list of notification targets for the text message channel.</p>
         */
        @NameInMap("sms")
        public java.util.List<String> sms;

        /**
         * <p>The list of notification targets for the webhook channel.</p>
         */
        @NameInMap("webhook")
        public java.util.List<String> webhook;

        /**
         * <p>The list of notification targets for the WeCom channel.</p>
         */
        @NameInMap("wechat")
        public java.util.List<String> wechat;

        public static CreateMissionRequestNotification build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestNotification self = new CreateMissionRequestNotification();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestNotification setCall(java.util.List<String> call) {
            this.call = call;
            return this;
        }
        public java.util.List<String> getCall() {
            return this.call;
        }

        public CreateMissionRequestNotification setConnector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
            this.connector = connector;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getConnector() {
            return this.connector;
        }

        public CreateMissionRequestNotification setContactGroup(java.util.List<String> contactGroup) {
            this.contactGroup = contactGroup;
            return this;
        }
        public java.util.List<String> getContactGroup() {
            return this.contactGroup;
        }

        public CreateMissionRequestNotification setDingtalk(java.util.List<String> dingtalk) {
            this.dingtalk = dingtalk;
            return this;
        }
        public java.util.List<String> getDingtalk() {
            return this.dingtalk;
        }

        public CreateMissionRequestNotification setEmail(java.util.List<String> email) {
            this.email = email;
            return this;
        }
        public java.util.List<String> getEmail() {
            return this.email;
        }

        public CreateMissionRequestNotification setFeishu(java.util.List<String> feishu) {
            this.feishu = feishu;
            return this;
        }
        public java.util.List<String> getFeishu() {
            return this.feishu;
        }

        public CreateMissionRequestNotification setSlack(java.util.List<String> slack) {
            this.slack = slack;
            return this;
        }
        public java.util.List<String> getSlack() {
            return this.slack;
        }

        public CreateMissionRequestNotification setSms(java.util.List<String> sms) {
            this.sms = sms;
            return this;
        }
        public java.util.List<String> getSms() {
            return this.sms;
        }

        public CreateMissionRequestNotification setWebhook(java.util.List<String> webhook) {
            this.webhook = webhook;
            return this;
        }
        public java.util.List<String> getWebhook() {
            return this.webhook;
        }

        public CreateMissionRequestNotification setWechat(java.util.List<String> wechat) {
            this.wechat = wechat;
            return this;
        }
        public java.util.List<String> getWechat() {
            return this.wechat;
        }

    }

    public static class CreateMissionRequestNotificationPolicy extends TeaModel {
        /**
         * <p>The HIL IM notification channels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;U0DEMO001&quot;,&quot;targetType&quot;:&quot;user&quot;}]}</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The region ID associated with the notification policy. This must be specified when configuring a workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the observability workspace associated with the notification policy. This must be specified when configuring a region.</p>
         * 
         * <strong>example:</strong>
         * <p>test_workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static CreateMissionRequestNotificationPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateMissionRequestNotificationPolicy self = new CreateMissionRequestNotificationPolicy();
            return TeaModel.build(map, self);
        }

        public CreateMissionRequestNotificationPolicy setHilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
            this.hilChannels = hilChannels;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getHilChannels() {
            return this.hilChannels;
        }

        public CreateMissionRequestNotificationPolicy setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public CreateMissionRequestNotificationPolicy setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
