// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateMissionRequest extends TeaModel {
    @NameInMap("blueprint")
    public UpdateMissionRequestBlueprint blueprint;

    @NameInMap("configuration")
    public UpdateMissionRequestConfiguration configuration;

    /**
     * <strong>example:</strong>
     * <p>每小时检查核心服务的错误率和响应延迟，并汇总异常。</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-employee</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeName;

    /**
     * <strong>example:</strong>
     * <p>每小时服务巡检</p>
     */
    @NameInMap("displayName")
    public String displayName;

    @NameInMap("enabled")
    public Boolean enabled;

    @NameInMap("notification")
    public UpdateMissionRequestNotification notification;

    @NameInMap("notificationPolicy")
    public UpdateMissionRequestNotificationPolicy notificationPolicy;

    /**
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
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        @NameInMap("delay")
        public Integer delay;

        @NameInMap("description")
        public String description;

        @NameInMap("displayName")
        public String displayName;

        @NameInMap("id")
        public String id;

        @NameInMap("priority")
        public Integer priority;

        @NameInMap("prompt")
        public String prompt;

        @NameInMap("rrule")
        public String rrule;

        @NameInMap("runImmediately")
        public Boolean runImmediately;

        @NameInMap("timeZone")
        public String timeZone;

        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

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
         * <strong>example:</strong>
         * <p>queue</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <strong>example:</strong>
         * <p>0 * * * *</p>
         */
        @NameInMap("cronExpression")
        public String cronExpression;

        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("delay")
        public Integer delay;

        /**
         * <strong>example:</strong>
         * <p>每小时汇总核心服务的错误日志。</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>每小时服务巡检</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <strong>example:</strong>
         * <p>cron-hourly-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <strong>example:</strong>
         * <p>汇总最近一小时的服务错误日志，输出异常摘要。</p>
         */
        @NameInMap("prompt")
        public String prompt;

        @NameInMap("runImmediately")
        public Boolean runImmediately;

        /**
         * <strong>example:</strong>
         * <p>+0800</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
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
         * <strong>example:</strong>
         * <p>skip</p>
         */
        @NameInMap("concurrencyPolicy")
        public String concurrencyPolicy;

        /**
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("debounceSeconds")
        public Integer debounceSeconds;

        /**
         * <strong>example:</strong>
         * <p>核心服务出现错误事件时生成分析摘要。</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <strong>example:</strong>
         * <p>服务错误事件分析</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <strong>example:</strong>
         * <p>event-error-check</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <strong>example:</strong>
         * <p>test-logstore</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxConcurrency")
        public Integer maxConcurrency;

        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <strong>example:</strong>
         * <p>test-project</p>
         */
        @NameInMap("project")
        public String project;

        /**
         * <strong>example:</strong>
         * <p>分析匹配到的错误事件，汇总影响范围和建议处理步骤。</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <strong>example:</strong>
         * <ul>
         * <li>| where stage = &quot;ResponseStarted&quot;</li>
         * </ul>
         */
        @NameInMap("spl")
        public String spl;

        /**
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("variables")
        public java.util.Map<String, ?> variables;

        /**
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
        @NameInMap("calendar")
        public java.util.List<UpdateMissionRequestBlueprintCalendar> calendar;

        @NameInMap("cron")
        public java.util.List<UpdateMissionRequestBlueprintCron> cron;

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
         * <strong>example:</strong>
         * <p>99</p>
         */
        @NameInMap("credits")
        public Integer credits;

        /**
         * <strong>example:</strong>
         * <p>{&quot;reportLanguage&quot;:&quot;zh-CN&quot;}</p>
         */
        @NameInMap("customConfig")
        public java.util.Map<String, ?> customConfig;

        @NameInMap("enableShareToken")
        public Boolean enableShareToken;

        /**
         * <strong>example:</strong>
         * <p>{&quot;temperature&quot;:0.3}</p>
         */
        @NameInMap("modelConfig")
        public String modelConfig;

        /**
         * <strong>example:</strong>
         * <h1>每小时服务巡检</h1>
         * <ol>
         * <li>每小时检查当前工作空间内核心服务的错误率、请求量和响应耗时。将结果与上一小时对比，并记录明显变化的服务名称和发生时间。</li>
         * <li>查看异常时段的错误日志，按服务汇总错误类型和数量。对照同一时段的告警，说明哪些告警与日志中的异常对应，并标出需要进一步核对的现象。</li>
         * <li>输出本次巡检报告，写明观测时间范围、主要发现和待跟进事项。将报告发送给任务绑定的通知对象。若核心指标保持稳定，报告中记录巡检范围和检查时间。</li>
         * <li>在报告中注明数据来源和观测时间窗口，附上便于复查的日志检索条件。按影响范围排序，优先列出需要当班人员确认的异常。</li>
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
        @NameInMap("call")
        public java.util.List<String> call;

        /**
         * <p>按小写 provider 分组的 IM 接收目标；键为 provider（如 dingtalk、slack、wecom、msteams），不是 Connector 名称。配置目标本身不触发任务结束自动群发。</p>
         */
        @NameInMap("connector")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> connector;

        @NameInMap("contactGroup")
        public java.util.List<String> contactGroup;

        @NameInMap("dingtalk")
        public java.util.List<String> dingtalk;

        @NameInMap("email")
        public java.util.List<String> email;

        @NameInMap("feishu")
        public java.util.List<String> feishu;

        @NameInMap("slack")
        public java.util.List<String> slack;

        @NameInMap("sms")
        public java.util.List<String> sms;

        @NameInMap("webhook")
        public java.util.List<String> webhook;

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
         * <p>按小写 provider 分组的 HIL 卡片接收目标；键为 provider（如 dingtalk、slack、wecom、msteams），不是 Connector 名称。未配置时不转发 HIL 卡片。</p>
         */
        @NameInMap("hilChannels")
        public java.util.Map<String, java.util.List<MissionConnectorTarget>> hilChannels;

        /**
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("region")
        public String region;

        /**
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
