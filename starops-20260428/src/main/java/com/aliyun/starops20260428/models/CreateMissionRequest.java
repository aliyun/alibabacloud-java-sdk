// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class CreateMissionRequest extends TeaModel {
    /**
     * <p>The blueprint scheduling configuration of the mission. Currently, cron (scheduled) and event (event-triggered) types are supported. The calendar type is not supported. A single mission can contain up to 10 blueprints.</p>
     */
    @NameInMap("blueprint")
    public CreateMissionRequestBlueprint blueprint;

    /**
     * <p>The runtime configuration of the mission.</p>
     */
    @NameInMap("configuration")
    public CreateMissionRequestConfiguration configuration;

    /**
     * <p>The description of the mission. The description can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Automatically checks the health status of core services daily and summarizes alerts</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the associated digital employee.</p>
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
     * <p>Specifies whether the mission is enabled. Default value: true. You cannot set this parameter to false during creation if an event-type blueprint is configured.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The name of the mission. The name can contain lowercase letters, digits, hyphens (-), and underscores (_). It must start with a lowercase letter or a digit and can be up to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>daily-ops-mission</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The notification configuration for a mission, including a list of CloudMonitor notification recipient IDs (the total number of recipients excluding connectors must not exceed 10) and IM connector receiving targets.</p>
     */
    @NameInMap("notification")
    public CreateMissionRequestNotification notification;

    /**
     * <p>The notification policy configuration for the mission, including the event routing region, workspace, and human-in-the-loop (HIL) notification channels.</p>
     */
    @NameInMap("notificationPolicy")
    public CreateMissionRequestNotificationPolicy notificationPolicy;

    /**
     * <p>The custom variable key-value pairs at the mission level. The value is a JSON object with string values. You can optionally specify workspace or project as the default observability context. If specified, resource ownership is verified. You can also optionally specify region to indicate the region where the workspace resides.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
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
         * <p>(Reserved field. Not supported.) The concurrent execution policy. Valid values:</p>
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
         * <p>(Reserved field. Not supported.) The trigger delay time in seconds. Valid values: 0 to 86400. Default value: 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>(Reserved field. Not supported.) The description of the blueprint. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>(Reserved field. Not supported.) The display name of the blueprint. The name can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>(Reserved field. Not supported.) The unique identifier of the blueprint. The identifier must be unique within the current mission and can be 1 to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>calendar-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>(Reserved field. Not supported.) The task scheduling priority. Valid values: 1 to 10. A larger value indicates a higher priority. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>(Reserved field. Not supported.) The execution prompt passed to the digital employee when the task is triggered. The prompt can be up to 65,536 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>(Reserved field. Not supported.) The iCalendar RRULE recurrence rule expression that complies with RFC 5545. The expression can be up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>FREQ=WEEKLY;BYDAY=MO,WE,FR;BYHOUR=9;BYMINUTE=0</p>
         */
        @NameInMap("rrule")
        public String rrule;

        /**
         * <p>(Reserved field. Not supported.) Specifies whether to trigger an execution immediately after creation or enabling. Do not use this field.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>(Reserved field. Not supported.) The scheduling time zone. The format is ±HHMM. Default value: +0800.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>(Reserved field. Not supported.) The timeout period for a single task execution in seconds. Valid values: 60 to 7200. Default value: 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>(Reserved field. Not supported.) The custom variable key-value pairs passed to the blueprint task. The variables are specified as a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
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
         * <p>The execution prompt passed to the digital employee when the task is triggered. The prompt can be up to 65,536 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>Reserved field. Not supported. Specifies whether to trigger an execution immediately after creation or enabling. Do not use this field.</p>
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
         * <p>The concurrent execution control policy for event triggers. Settings:</p>
         * <ul>
         * <li>skip: Skips the current trigger if the number of nodes in concurrent execution reaches the maxConcurrency value.</li>
         * <li>queue: Does not currently queue nodes, but will execute them as direct triggers.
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
         * <p>The name of the Simple Log Service Logstore to which the event source belongs. You must specify this parameter together with project.</p>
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
         * <p>The name of the Simple Log Service project to which the event source belongs. You must specify this parameter together with logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-log-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The execution prompt passed to the digital employee when the task is triggered. The prompt can be up to 65,536 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The Search Processing Language (SPL) statement for event filtering. The statement must start with an asterisk (*) and use pipe filtering, such as * | where level = &quot;ERROR&quot;. If you leave this parameter empty, all events are forwarded.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where level = &quot;ERROR&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <p>The task timeout period in seconds. Valid values: 60 to 7200. Default value: 3600. Automatic event triggers currently do not cancel tasks based on this timeout value. This value is only used to check the time window for incomplete tasks when manually triggered by using RunMissionTask.</p>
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
         * <p>The name of the observable workspace to which the listened events belong. You can specify this parameter or the project and logstore parameters, or use them together.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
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
         * <p>Reserved field. Not supported. The list of calendar-based scheduled blueprints. Do not use this field.</p>
         */
        @NameInMap("calendar")
        public java.util.List<CreateMissionRequestBlueprintCalendar> calendar;

        /**
         * <p>The list of cron timed scheduling blueprints.</p>
         */
        @NameInMap("cron")
        public java.util.List<CreateMissionRequestBlueprintCron> cron;

        /**
         * <p>The list of event-triggered blueprints based on log or workspace events.</p>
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
         * <p>Reserved field. Not supported. The maximum credit quota for the mission. Currently, this value is only saved and displayed, and does not trigger quota interception. Do not rely on this field.</p>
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
         * <p>Specifies whether to enable a logon-free sharing link for task report artifacts.</p>
         */
        @NameInMap("enableShareToken")
        public Boolean enableShareToken;

        /**
         * <p>The JSON string for model configuration. You can specify the provider and modelId parameters, which must be provided in pairs, as well as inference parameters such as temperature, maxTokens, contextWindow, enableThinking, thinkingBudget, preserveThinking, and reasoningEffort.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;provider&quot;:&quot;qwen&quot;,&quot;modelId&quot;:&quot;qwen3-max&quot;,&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <p>The execution plan description of the mission in Markdown text. This parameter is optional and is used to guide task execution after configuration. If specified, the length must be 256 to 40,960 bytes.</p>
         * 
         * <strong>example:</strong>
         * <h1>Daily inspection plan</h1>
         * <ol>
         * <li>Check the error rate, concurrent requests, and latency changes of core services in the target workspace over the past 24 hours.</li>
         * <li>Summarize anomaly alert and alerting records, locate the root cause, generate an inspection report, and send it to the notification channel.</li>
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
         * <p>Reserved field. This field is not supported. The voice notification channel is currently disabled. Do not use this field.</p>
         */
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>The mapping of notification targets grouped by IM platform identifier (lowercase; valid values include dingtalk, feishu, lark, wecom, slack, and msteams).</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        /**
         * <p>Reserved field. This field is not supported. The contact group notification channel is not currently active. Do not use this field.</p>
         */
        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        /**
         * <p>The list of CloudMonitor DingTalk chatbot IDs.</p>
         */
        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        /**
         * <p>The list of CloudMonitor contact IDs. The contacts must have email addresses configured.</p>
         */
        @NameInMap("email")
        public java.util.List<String> email;

        /**
         * <p>The list of CloudMonitor Lark chatbot IDs.</p>
         */
        @NameInMap("feishu")
        public java.util.List<String> feishu;

        /**
         * <p>The list of CloudMonitor Slack chatbot IDs.</p>
         */
        @NameInMap("slack")
        public java.util.List<String> slack;

        /**
         * <p>The list of CloudMonitor contact IDs. The contacts must have phone numbers configured.</p>
         */
        @NameInMap("sms")
        public java.util.List<String> sms;

        /**
         * <p>The list of CloudMonitor custom alert webhook IDs.</p>
         */
        @NameInMap("webhook")
        public java.util.List<String> webhook;

        /**
         * <p>The list of CloudMonitor WeCom chatbot IDs.</p>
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
         * <p>The mapping of human-in-the-loop (HIL) interactive card targets grouped by IM platform identifier (lowercase; valid values include dingtalk, feishu, lark, wecom, slack, and msteams).</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The region ID associated with the notification policy. This parameter must be specified together with workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the observability workspace associated with the notification policy. This parameter must be specified together with region.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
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
