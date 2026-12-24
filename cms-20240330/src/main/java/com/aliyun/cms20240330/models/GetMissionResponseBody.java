// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetMissionResponseBody extends TeaModel {
    /**
     * <p>The scheduling blueprint configuration of the long-term task, grouped by Cron, calendar, and event triggers.</p>
     */
    @NameInMap("blueprint")
    public GetMissionResponseBodyBlueprint blueprint;

    /**
     * <p>The runtime configuration of the long-term task, including the execution plan, model configuration, and user-defined configuration.</p>
     */
    @NameInMap("configuration")
    public GetMissionResponseBodyConfiguration configuration;

    /**
     * <p>The creation time of the long-term task, returned in the <code>YYYY-MM-DD HH:mm:ss</code> format.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-06-01 08:00:00</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The description of the long-term task, which describes the task objectives and execution content.</p>
     * 
     * <strong>example:</strong>
     * <p>Periodically checks application error rates and response latencies, and summarizes anomalies</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the digital employee associated with the long-term task.</p>
     * 
     * <strong>example:</strong>
     * <p>ops-bot</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The display name of the long-term task.</p>
     * 
     * <strong>example:</strong>
     * <p>Application health inspection</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The overall enabled status of the long-term task.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The name of the long-term task, which identifies the task within the associated account.</p>
     * 
     * <strong>example:</strong>
     * <p>m-plain</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The notification recipient configuration for the long-term task, including CloudMonitor notification recipient IDs and IM connector receiving targets.</p>
     */
    @NameInMap("notification")
    public GetMissionResponseBodyNotification notification;

    /**
     * <p>The notification policy configuration for the long-term task, including the associated region, workspace, and human-in-the-loop (HIL) notification channels.</p>
     */
    @NameInMap("notificationPolicy")
    public GetMissionResponseBodyNotificationPolicy notificationPolicy;

    /**
     * <p>The request ID for the current query, used to trace call records.</p>
     * 
     * <strong>example:</strong>
     * <p>41A7F2BC-7C30-49A2-8E11-10AB32CD45EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The last update time of the long-term task, returned in the <code>YYYY-MM-DD HH:mm:ss</code> format.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-06-02 09:30:00</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    /**
     * <p>The variable object at the long-term task level. The value is a string, such as the workspace or region used by the task.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("variables")
    public java.util.Map<String, ?> variables;

    public static GetMissionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMissionResponseBody self = new GetMissionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMissionResponseBody setBlueprint(GetMissionResponseBodyBlueprint blueprint) {
        this.blueprint = blueprint;
        return this;
    }
    public GetMissionResponseBodyBlueprint getBlueprint() {
        return this.blueprint;
    }

    public GetMissionResponseBody setConfiguration(GetMissionResponseBodyConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }
    public GetMissionResponseBodyConfiguration getConfiguration() {
        return this.configuration;
    }

    public GetMissionResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetMissionResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetMissionResponseBody setDigitalEmployeeName(String digitalEmployeeName) {
        this.digitalEmployeeName = digitalEmployeeName;
        return this;
    }
    public String getDigitalEmployeeName() {
        return this.digitalEmployeeName;
    }

    public GetMissionResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetMissionResponseBody setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public GetMissionResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetMissionResponseBody setNotification(GetMissionResponseBodyNotification notification) {
        this.notification = notification;
        return this;
    }
    public GetMissionResponseBodyNotification getNotification() {
        return this.notification;
    }

    public GetMissionResponseBody setNotificationPolicy(GetMissionResponseBodyNotificationPolicy notificationPolicy) {
        this.notificationPolicy = notificationPolicy;
        return this;
    }
    public GetMissionResponseBodyNotificationPolicy getNotificationPolicy() {
        return this.notificationPolicy;
    }

    public GetMissionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMissionResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public GetMissionResponseBody setVariables(java.util.Map<String, ?> variables) {
        this.variables = variables;
        return this;
    }
    public java.util.Map<String, ?> getVariables() {
        return this.variables;
    }

    public static class GetMissionResponseBodyBlueprintCalendar extends TeaModel {
        /**
         * <p>The concurrency policy configuration saved for the calendar blueprint. Valid values: <code>skip</code> and <code>queue</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The delay in seconds after the scheduled trigger time for the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>The description of the calendar blueprint, which describes the execution content of the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the application health status based on calendar rules</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the calendar blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Calendar health check</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Indicates whether the calendar blueprint is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The unique identifier of the blueprint in the current long-term task.</p>
         * 
         * <strong>example:</strong>
         * <p>ca</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The scheduling priority configuration when the blueprint triggers a task.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The execution instruction passed to the digital employee when the blueprint triggers a task.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks the application health status and records anomalies</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The iCalendar RRULE recurrence rule for calendar scheduling.</p>
         * 
         * <strong>example:</strong>
         * <p>FREQ=DAILY</p>
         */
        @NameInMap("rrule")
        public String rrule;

        /**
         * <p>Indicates whether the task is configured to run immediately when the schedule is created or enabled.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The scheduling time zone of the blueprint, represented as a <code>±HHMM</code> offset from UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>The timeout configuration in seconds for a single task triggered by the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The variable object passed to the task triggered by the blueprint, where both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static GetMissionResponseBodyBlueprintCalendar build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyBlueprintCalendar self = new GetMissionResponseBodyBlueprintCalendar();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyBlueprintCalendar setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public GetMissionResponseBodyBlueprintCalendar setDelay(Integer delay) {
            this.delay = delay;
            return this;
        }
        public Integer getDelay() {
            return this.delay;
        }

        public GetMissionResponseBodyBlueprintCalendar setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMissionResponseBodyBlueprintCalendar setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetMissionResponseBodyBlueprintCalendar setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMissionResponseBodyBlueprintCalendar setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMissionResponseBodyBlueprintCalendar setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public GetMissionResponseBodyBlueprintCalendar setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public GetMissionResponseBodyBlueprintCalendar setRrule(String rrule) {
            this.rrule = rrule;
            return this;
        }
        public String getRrule() {
            return this.rrule;
        }

        public GetMissionResponseBodyBlueprintCalendar setRunImmediately(Boolean runImmediately) {
            this.runImmediately = runImmediately;
            return this;
        }
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        public GetMissionResponseBodyBlueprintCalendar setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public GetMissionResponseBodyBlueprintCalendar setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public GetMissionResponseBodyBlueprintCalendar setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

    public static class GetMissionResponseBodyBlueprintCron extends TeaModel {
        /**
         * <p>The concurrent execution policy of the blueprint. A value of <code>skip</code> indicates that the current trigger is skipped if a task is already running. A value of <code>queue</code> indicates that the task is queued.</p>
         * 
         * <strong>example:</strong>
         * <p>queue</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The Cron expression used to determine the trigger time of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>0 * * * *</p>
         */
        @NameInMap("cronExpression")
        public String cronExpression;

        /**
         * <p>The delay in seconds after the scheduled trigger time for the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <p>The description of the Cron blueprint, which describes the execution content of the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks application error logs and response latencies every hour</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the Cron blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Hourly health check</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Indicates whether the Cron blueprint is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The unique identifier of the blueprint in the current long-term task.</p>
         * 
         * <strong>example:</strong>
         * <p>id1</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The scheduling priority configuration when the blueprint triggers a task.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The execution instruction passed to the digital employee when the blueprint triggers a task.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize application errors and slow requests from the past hour</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>Indicates whether the task is configured to run immediately when the schedule is created or enabled.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The scheduling time zone of the blueprint, represented as a <code>±HHMM</code> offset from UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>+0000</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>The timeout configuration in seconds for a single task triggered by the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The variable object passed to the task triggered by the blueprint, where both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;k&quot;:&quot;v&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        public static GetMissionResponseBodyBlueprintCron build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyBlueprintCron self = new GetMissionResponseBodyBlueprintCron();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyBlueprintCron setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public GetMissionResponseBodyBlueprintCron setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public GetMissionResponseBodyBlueprintCron setDelay(Integer delay) {
            this.delay = delay;
            return this;
        }
        public Integer getDelay() {
            return this.delay;
        }

        public GetMissionResponseBodyBlueprintCron setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMissionResponseBodyBlueprintCron setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetMissionResponseBodyBlueprintCron setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMissionResponseBodyBlueprintCron setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMissionResponseBodyBlueprintCron setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public GetMissionResponseBodyBlueprintCron setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public GetMissionResponseBodyBlueprintCron setRunImmediately(Boolean runImmediately) {
            this.runImmediately = runImmediately;
            return this;
        }
        public Boolean getRunImmediately() {
            return this.runImmediately;
        }

        public GetMissionResponseBodyBlueprintCron setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public GetMissionResponseBodyBlueprintCron setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public GetMissionResponseBodyBlueprintCron setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

    }

    public static class GetMissionResponseBodyBlueprintEvent extends TeaModel {
        /**
         * <p>The concurrency control policy for event triggers. Valid values: <code>skip</code> and <code>queue</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <p>The window length in seconds used to aggregate events after the first event enters the waiting state.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("debounceSeconds")
        public Integer debounceSeconds;

        /**
         * <p>The description of the event blueprint, which describes the execution content of the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Aggregates application error events and generates anomaly analysis</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the event blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>Application alert analysis</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Indicates whether the event blueprint is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The unique identifier of the blueprint in the current long-term task.</p>
         * 
         * <strong>example:</strong>
         * <p>e1</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the Simple Log Service Logstore where the custom event source is located, paired with <code>project</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The maximum number of event-triggered tasks allowed to run concurrently for the blueprint.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxConcurrency")
        public Integer maxConcurrency;

        /**
         * <p>The scheduling priority configuration when the blueprint triggers a task.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>The name of the Simple Log Service project where the custom event source is located, paired with <code>logstore</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The execution instruction passed to the digital employee when the blueprint triggers a task.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyzes aggregated application error events and provides troubleshooting clues</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The SPL filter statement executed before events enter the trigger log. It starts with <code>*</code> and can include filter conditions added through pipes.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where level = &quot;ERROR&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <p>The timeout configuration in seconds for the event blueprint. When triggered manually, it is used to check whether unfinished tasks exist within the specified time.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The variable object passed to the task triggered by the blueprint, where both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        /**
         * <p>The name of the observability workspace associated with the event blueprint, returned with the blueprint if configured.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetMissionResponseBodyBlueprintEvent build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyBlueprintEvent self = new GetMissionResponseBodyBlueprintEvent();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyBlueprintEvent setConcurrencyPolicy(String concurrencyPolicy) {
            this.concurrencyPolicy = concurrencyPolicy;
            return this;
        }
        public String getConcurrencyPolicy() {
            return this.concurrencyPolicy;
        }

        public GetMissionResponseBodyBlueprintEvent setDebounceSeconds(Integer debounceSeconds) {
            this.debounceSeconds = debounceSeconds;
            return this;
        }
        public Integer getDebounceSeconds() {
            return this.debounceSeconds;
        }

        public GetMissionResponseBodyBlueprintEvent setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMissionResponseBodyBlueprintEvent setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetMissionResponseBodyBlueprintEvent setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMissionResponseBodyBlueprintEvent setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMissionResponseBodyBlueprintEvent setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public GetMissionResponseBodyBlueprintEvent setMaxConcurrency(Integer maxConcurrency) {
            this.maxConcurrency = maxConcurrency;
            return this;
        }
        public Integer getMaxConcurrency() {
            return this.maxConcurrency;
        }

        public GetMissionResponseBodyBlueprintEvent setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public GetMissionResponseBodyBlueprintEvent setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

        public GetMissionResponseBodyBlueprintEvent setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public GetMissionResponseBodyBlueprintEvent setSpl(String spl) {
            this.spl = spl;
            return this;
        }
        public String getSpl() {
            return this.spl;
        }

        public GetMissionResponseBodyBlueprintEvent setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public GetMissionResponseBodyBlueprintEvent setVariables(java.util.Map<String, ?> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.Map<String, ?> getVariables() {
            return this.variables;
        }

        public GetMissionResponseBodyBlueprintEvent setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

    public static class GetMissionResponseBodyBlueprint extends TeaModel {
        /**
         * <p>The list of saved calendar scheduling blueprints, which use RRULE to describe recurrence rules.</p>
         */
        @NameInMap("calendar")
        public java.util.List<GetMissionResponseBodyBlueprintCalendar> calendar;

        /**
         * <p>The list of blueprints that are triggered on a schedule by using Cron expressions.</p>
         */
        @NameInMap("cron")
        public java.util.List<GetMissionResponseBodyBlueprintCron> cron;

        /**
         * <p>The list of blueprints triggered by logs or events within the workspace.</p>
         */
        @NameInMap("event")
        public java.util.List<GetMissionResponseBodyBlueprintEvent> event;

        public static GetMissionResponseBodyBlueprint build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyBlueprint self = new GetMissionResponseBodyBlueprint();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyBlueprint setCalendar(java.util.List<GetMissionResponseBodyBlueprintCalendar> calendar) {
            this.calendar = calendar;
            return this;
        }
        public java.util.List<GetMissionResponseBodyBlueprintCalendar> getCalendar() {
            return this.calendar;
        }

        public GetMissionResponseBodyBlueprint setCron(java.util.List<GetMissionResponseBodyBlueprintCron> cron) {
            this.cron = cron;
            return this;
        }
        public java.util.List<GetMissionResponseBodyBlueprintCron> getCron() {
            return this.cron;
        }

        public GetMissionResponseBodyBlueprint setEvent(java.util.List<GetMissionResponseBodyBlueprintEvent> event) {
            this.event = event;
            return this;
        }
        public java.util.List<GetMissionResponseBodyBlueprintEvent> getEvent() {
            return this.event;
        }

    }

    public static class GetMissionResponseBodyConfiguration extends TeaModel {
        /**
         * <p>The reserved credit limit for the long-term task, echoed based on the saved configuration value.</p>
         * 
         * <strong>example:</strong>
         * <p>42</p>
         */
        @NameInMap("credits")
        public Integer credits;

        /**
         * <p>The user-defined extended configuration object, where all values are strings.</p>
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
         * <p>The model configuration, returned as a JSON string. When a model is specified, <code>provider</code> and <code>modelId</code> appear in pairs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <p>The execution plan of the long-term task, returned as Markdown text.</p>
         * 
         * <strong>example:</strong>
         * <h1>Application health inspection plan</h1>
         * <ol>
         * <li>Query application error logs, request volumes, and response latencies from the past hour in the task workspace, and record services with anomalies.</li>
         * <li>Compare the anomalies with time series metrics from the same time period to organize the occurrence time, impact scope, and troubleshooting clues.</li>
         * <li>Summarize the inspection results, generate an inspection report, and send it to the configured notification recipients for this task</li>
         * </ol>
         */
        @NameInMap("plan")
        public String plan;

        public static GetMissionResponseBodyConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyConfiguration self = new GetMissionResponseBodyConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyConfiguration setCredits(Integer credits) {
            this.credits = credits;
            return this;
        }
        public Integer getCredits() {
            return this.credits;
        }

        public GetMissionResponseBodyConfiguration setCustomConfig(java.util.Map<String, ?> customConfig) {
            this.customConfig = customConfig;
            return this;
        }
        public java.util.Map<String, ?> getCustomConfig() {
            return this.customConfig;
        }

        public GetMissionResponseBodyConfiguration setEnableShareToken(Boolean enableShareToken) {
            this.enableShareToken = enableShareToken;
            return this;
        }
        public Boolean getEnableShareToken() {
            return this.enableShareToken;
        }

        public GetMissionResponseBodyConfiguration setModelConfig(String modelConfig) {
            this.modelConfig = modelConfig;
            return this;
        }
        public String getModelConfig() {
            return this.modelConfig;
        }

        public GetMissionResponseBodyConfiguration setPlan(String plan) {
            this.plan = plan;
            return this;
        }
        public String getPlan() {
            return this.plan;
        }

    }

    public static class GetMissionResponseBodyNotification extends TeaModel {
        /**
         * <p>Reserved field. The IDs of voice notification recipients.</p>
         */
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>The IM connector notification targets.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C01EXAMPLE1&quot;,&quot;displayName&quot;:&quot;On-call notification group&quot;,&quot;targetType&quot;:&quot;group&quot;}]}</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        /**
         * <p>Reserved field. The IDs of CloudMonitor contact groups.</p>
         */
        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        /**
         * <p>The list of CloudMonitor DingTalk chatbot IDs.</p>
         */
        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        /**
         * <p>The IDs of CloudMonitor contacts configured with email addresses.</p>
         */
        @NameInMap("email")
        public java.util.List<String> email;

        /**
         * <p>The IDs of CloudMonitor Lark chatbots.</p>
         */
        @NameInMap("feishu")
        public java.util.List<String> feishu;

        /**
         * <p>The list of CloudMonitor Slack bot IDs.</p>
         */
        @NameInMap("slack")
        public java.util.List<String> slack;

        /**
         * <p>The IDs of CloudMonitor contacts configured with phone numbers.</p>
         */
        @NameInMap("sms")
        public java.util.List<String> sms;

        /**
         * <p>The IDs of CloudMonitor custom webhook objects.</p>
         */
        @NameInMap("webhook")
        public java.util.List<String> webhook;

        /**
         * <p>The list of CloudMonitor WeCom bot IDs.</p>
         */
        @NameInMap("wechat")
        public java.util.List<String> wechat;

        public static GetMissionResponseBodyNotification build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyNotification self = new GetMissionResponseBodyNotification();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyNotification setCall(java.util.List<String> call) {
            this.call = call;
            return this;
        }
        public java.util.List<String> getCall() {
            return this.call;
        }

        public GetMissionResponseBodyNotification setConnector(java.util.Map<String, java.util.List<MissionConnectorTarget>> connector) {
            this.connector = connector;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getConnector() {
            return this.connector;
        }

        public GetMissionResponseBodyNotification setContactGroup(java.util.List<String> contactGroup) {
            this.contactGroup = contactGroup;
            return this;
        }
        public java.util.List<String> getContactGroup() {
            return this.contactGroup;
        }

        public GetMissionResponseBodyNotification setDingtalk(java.util.List<String> dingtalk) {
            this.dingtalk = dingtalk;
            return this;
        }
        public java.util.List<String> getDingtalk() {
            return this.dingtalk;
        }

        public GetMissionResponseBodyNotification setEmail(java.util.List<String> email) {
            this.email = email;
            return this;
        }
        public java.util.List<String> getEmail() {
            return this.email;
        }

        public GetMissionResponseBodyNotification setFeishu(java.util.List<String> feishu) {
            this.feishu = feishu;
            return this;
        }
        public java.util.List<String> getFeishu() {
            return this.feishu;
        }

        public GetMissionResponseBodyNotification setSlack(java.util.List<String> slack) {
            this.slack = slack;
            return this;
        }
        public java.util.List<String> getSlack() {
            return this.slack;
        }

        public GetMissionResponseBodyNotification setSms(java.util.List<String> sms) {
            this.sms = sms;
            return this;
        }
        public java.util.List<String> getSms() {
            return this.sms;
        }

        public GetMissionResponseBodyNotification setWebhook(java.util.List<String> webhook) {
            this.webhook = webhook;
            return this;
        }
        public java.util.List<String> getWebhook() {
            return this.webhook;
        }

        public GetMissionResponseBodyNotification setWechat(java.util.List<String> wechat) {
            this.wechat = wechat;
            return this;
        }
        public java.util.List<String> getWechat() {
            return this.wechat;
        }

    }

    public static class GetMissionResponseBodyNotificationPolicy extends TeaModel {
        /**
         * <p>The HIL IM notification channels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;slack&quot;:[{&quot;id&quot;:&quot;C02EXAMPLE2&quot;,&quot;displayName&quot;:&quot;On-call confirmation group&quot;,&quot;targetType&quot;:&quot;group&quot;}]}</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The ID of the region associated with the notification policy, paired with <code>workspace</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the observability workspace associated with the notification policy, paired with <code>region</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>default-workspace</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetMissionResponseBodyNotificationPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetMissionResponseBodyNotificationPolicy self = new GetMissionResponseBodyNotificationPolicy();
            return TeaModel.build(map, self);
        }

        public GetMissionResponseBodyNotificationPolicy setHilChannels(java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels) {
            this.hilChannels = hilChannels;
            return this;
        }
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> getHilChannels() {
            return this.hilChannels;
        }

        public GetMissionResponseBodyNotificationPolicy setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetMissionResponseBodyNotificationPolicy setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
