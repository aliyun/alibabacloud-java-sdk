// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class GetMissionResponseBody extends TeaModel {
    /**
     * <p>The blueprint scheduling configuration of the mission. Currently, cron (scheduled) and event (event-triggered) types are supported. The calendar type is not supported. The total number of blueprints under a single mission cannot exceed 10.</p>
     */
    @NameInMap("blueprint")
    public GetMissionResponseBodyBlueprint blueprint;

    /**
     * <p>The runtime configuration of the mission.</p>
     */
    @NameInMap("configuration")
    public GetMissionResponseBodyConfiguration configuration;

    /**
     * <p>The creation time of the mission in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-06-01T08:00:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The description of the mission.</p>
     * 
     * <strong>example:</strong>
     * <p>Automatically checks the health status of core services daily and summarizes alerts</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The name of the associated digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>ops-bot</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <p>The display name of the mission.</p>
     * 
     * <strong>example:</strong>
     * <p>Daily inspection task</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>Indicates whether the mission is enabled.</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The name of the mission. The name can contain lowercase letters, digits, hyphens (-), and underscores (_). It must start with a lowercase letter or a digit and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>daily-ops-mission</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The task notification configuration of the mission, including the list of CloudMonitor notification recipient IDs (the total number of recipients excluding connectors cannot exceed 10) and the IM connector receiving targets.</p>
     */
    @NameInMap("notification")
    public GetMissionResponseBodyNotification notification;

    /**
     * <p>The notification policy configuration for the mission, including the event routing region, workspace, and human-in-the-loop (HIL) notification channels.</p>
     */
    @NameInMap("notificationPolicy")
    public GetMissionResponseBodyNotificationPolicy notificationPolicy;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The last update time of the mission in ISO 8601 UTC format (YYYY-MM-DDTHH:mm:ssZ).</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-06-01T08:00:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    /**
     * <p>The custom variable key-value pairs at the mission level. This is a JSON object where the values are strings.</p>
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
         * <p>(Reserved field. Not currently supported.) The description of the blueprint. The length cannot exceed 512 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>(Reserved field. Not currently supported.) The display name of the blueprint. The length cannot exceed 255 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>(Reserved field. Not currently supported.) Specifies whether the blueprint is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>(Reserved field. Not currently supported.) The unique identifier of the blueprint. It must be unique within the current mission and be 1 to 64 characters in length.</p>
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
         * <p>(Reserved field. Not currently supported.) The execution instruction (prompt) passed to the digital employee when the task is triggered. The length cannot exceed 65,536 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours, and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>(Reserved field. Not currently supported.) The iCalendar RRULE recurrence rule expression that complies with RFC 5545. The length cannot exceed 1,024 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>FREQ=WEEKLY;BYDAY=MO,WE,FR;BYHOUR=9;BYMINUTE=0</p>
         */
        @NameInMap("rrule")
        public String rrule;

        /**
         * <p>(Reserved field. Not currently supported.) Specifies whether to trigger execution immediately after creation or enabling. Do not use this field.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>(Reserved field. Not currently supported.) The scheduling time zone in the ±HHMM format. Default value: +0800.</p>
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
         * <p>(Reserved field. Not currently supported.) The custom variable key-value pairs passed to the blueprint task. The value is a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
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
         * <p>The standard cron expression. The minimum trigger interval is 5 minutes, and the length cannot exceed 256 characters.</p>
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
         * <p>The description of the blueprint. The length cannot exceed 512 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the blueprint. The length cannot exceed 255 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Specifies whether the blueprint is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The unique identifier of the blueprint. It must be unique within the current mission and be 1 to 64 characters in length.</p>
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
         * <p>The execution instruction (prompt) passed to the digital employee when the task is triggered. The length cannot exceed 65,536 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours, and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>Reserved field. Not currently supported. Specifies whether to trigger execution immediately after creation or enabling. Do not use this field.</p>
         */
        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <p>The scheduling time zone in the ±HHMM format. Default value: +0800.</p>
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
         * <p>The custom variable key-value pairs passed to the blueprint task. The value is a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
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
         * <p>The concurrent execution control policy for event triggers. Settings:</p>
         * <ul>
         * <li>skip: skips the current trigger if the number of nodes in concurrent execution reaches maxConcurrency.</li>
         * <li>queue: does not queue the node currently and will execute as a direct trigger.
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
         * <p>The description of the blueprint. The length cannot exceed 512 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Periodically checks the health status of core services daily and outputs an inspection report</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The display name of the blueprint. The length cannot exceed 255 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily health inspection</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Specifies whether the blueprint is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The unique identifier of the blueprint. It must be unique within the current mission and be 1 to 64 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>event-daily-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the Simple Log Service (SLS) Logstore to which the event source belongs. This parameter must be specified together with project.</p>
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
         * <p>The name of the Simple Log Service (SLS) project to which the event source belongs. This parameter must be specified together with logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-log-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <p>The execution instruction (prompt) passed to the digital employee when the task is triggered. The length cannot exceed 65,536 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Check the error logs and latency metrics of core services over the past 24 hours, and output an inspection summary</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The SPL statement for event filtering. It must start with an asterisk (*) and use pipe filtering (for example, * | where level = &quot;ERROR&quot;). If this parameter is left empty, all events are forwarded.</p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li>| where level = &quot;ERROR&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <p>The task timeout period in seconds. Valid values: 60 to 7200. Default value: 3600. Automatic event triggers do not currently enforce timeout cancellation based on this value. It is only used to check the time window for incomplete tasks when manually triggered through RunMissionTask.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The custom variable key-value pairs passed to the blueprint task. The value is a JSON object where values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;default-workspace&quot;,&quot;env&quot;:&quot;prod&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        /**
         * <p>The name of the observable workspace to which the listened events belong. You can specify this parameter alone or in combination with project or logstore.</p>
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
         * <p>Reserved field. Not currently supported. The list of calendar-based scheduled blueprints. Do not use this field.</p>
         */
        @NameInMap("calendar")
        public java.util.List<GetMissionResponseBodyBlueprintCalendar> calendar;

        /**
         * <p>The list of cron timed scheduling blueprints.</p>
         */
        @NameInMap("cron")
        public java.util.List<GetMissionResponseBodyBlueprintCron> cron;

        /**
         * <p>The list of event-triggered blueprints based on log or workspace events.</p>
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
         * <p>Reserved field. Not currently supported. The maximum credit quota for the mission. Currently, this value is only saved and echoed back, and does not trigger quota interception. Do not rely on this field.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("credits")
        public Integer credits;

        /**
         * <p>The user-defined extended configuration key-value pairs. The value is a JSON object where values only support strings. The platform only persistently saves and echoes back the configuration without parsing the specific content.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportLanguage&quot;:&quot;zh-CN&quot;}</p>
         */
        @NameInMap("customConfig")
        public java.util.Map<String, ?> customConfig;

        /**
         * <p>Specifies whether to enable login-free share links for task report artifacts.</p>
         */
        @NameInMap("enableShareToken")
        public Boolean enableShareToken;

        /**
         * <p>The JSON string for model configuration. It supports specifying provider and modelId (which must be provided in pairs), as well as inference parameters such as temperature, maxTokens, contextWindow, enableThinking, thinkingBudget, preserveThinking, and reasoningEffort.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;provider&quot;:&quot;qwen&quot;,&quot;modelId&quot;:&quot;qwen3-max&quot;,&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <p>The execution plan description of the mission in Markdown text. This parameter is optional and is used to guide task execution after configuration. If it is not empty, the length must be 256 to 40,960 bytes.</p>
         * 
         * <strong>example:</strong>
         * <h1>Daily inspection plan</h1>
         * <ol>
         * <li>Check the error rate and latency changes of core services in the target workspace over the past 24 hours.</li>
         * <li>Summarize anomaly alerts, locate the root cause, generate an inspection report, and send it to the notification channel.</li>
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
         * <p>Reserved field. This field is not currently supported. The voice call notification channel is disabled. Do not use this field.</p>
         */
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>The notification receiving target mapping grouped by IM platform identifier. The identifier is in lowercase and supports dingtalk, feishu, lark, wecom, slack, and msteams.</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        /**
         * <p>Reserved field. This field is not currently supported. The contact group notification channel is not active. Do not use this field.</p>
         */
        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        /**
         * <p>The list of CloudMonitor DingTalk chatbot IDs.</p>
         */
        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        /**
         * <p>The list of CloudMonitor contact IDs. Each contact must have an email address configured.</p>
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
         * <p>The list of CloudMonitor contact IDs. Each contact must have a phone number configured.</p>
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
         * <p>The mapping of human-in-the-loop (HIL) interactive card recipients grouped by IM platform identifier. The identifiers are in lowercase and support dingtalk, feishu, lark, wecom, slack, and msteams.</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <p>The ID of the region associated with the notification policy. You must specify this parameter together with workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The name of the observability workspace associated with the notification policy. You must specify this parameter together with region.</p>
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
