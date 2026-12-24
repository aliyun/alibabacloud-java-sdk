// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class NotifyStrategyForSNSModify extends TeaModel {
    @NameInMap("customTemplateEntries")
    public java.util.List<NotifyStrategyForSNSModifyCustomTemplateEntries> customTemplateEntries;

    @NameInMap("description")
    public String description;

    @NameInMap("enableIncidentManagement")
    public Boolean enableIncidentManagement;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("groupingSetting")
    public NotifyStrategyForSNSModifyGroupingSetting groupingSetting;

    @NameInMap("ignoreRestoredNotification")
    public Boolean ignoreRestoredNotification;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("routes")
    public java.util.List<NotifyStrategyForSNSModifyRoutes> routes;

    public static NotifyStrategyForSNSModify build(java.util.Map<String, ?> map) throws Exception {
        NotifyStrategyForSNSModify self = new NotifyStrategyForSNSModify();
        return TeaModel.build(map, self);
    }

    public NotifyStrategyForSNSModify setCustomTemplateEntries(java.util.List<NotifyStrategyForSNSModifyCustomTemplateEntries> customTemplateEntries) {
        this.customTemplateEntries = customTemplateEntries;
        return this;
    }
    public java.util.List<NotifyStrategyForSNSModifyCustomTemplateEntries> getCustomTemplateEntries() {
        return this.customTemplateEntries;
    }

    public NotifyStrategyForSNSModify setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public NotifyStrategyForSNSModify setEnableIncidentManagement(Boolean enableIncidentManagement) {
        this.enableIncidentManagement = enableIncidentManagement;
        return this;
    }
    public Boolean getEnableIncidentManagement() {
        return this.enableIncidentManagement;
    }

    public NotifyStrategyForSNSModify setGroupingSetting(NotifyStrategyForSNSModifyGroupingSetting groupingSetting) {
        this.groupingSetting = groupingSetting;
        return this;
    }
    public NotifyStrategyForSNSModifyGroupingSetting getGroupingSetting() {
        return this.groupingSetting;
    }

    public NotifyStrategyForSNSModify setIgnoreRestoredNotification(Boolean ignoreRestoredNotification) {
        this.ignoreRestoredNotification = ignoreRestoredNotification;
        return this;
    }
    public Boolean getIgnoreRestoredNotification() {
        return this.ignoreRestoredNotification;
    }

    public NotifyStrategyForSNSModify setRoutes(java.util.List<NotifyStrategyForSNSModifyRoutes> routes) {
        this.routes = routes;
        return this;
    }
    public java.util.List<NotifyStrategyForSNSModifyRoutes> getRoutes() {
        return this.routes;
    }

    public static class NotifyStrategyForSNSModifyCustomTemplateEntries extends TeaModel {
        @NameInMap("targetType")
        public String targetType;

        @NameInMap("templateUuid")
        public String templateUuid;

        public static NotifyStrategyForSNSModifyCustomTemplateEntries build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyCustomTemplateEntries self = new NotifyStrategyForSNSModifyCustomTemplateEntries();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyCustomTemplateEntries setTargetType(String targetType) {
            this.targetType = targetType;
            return this;
        }
        public String getTargetType() {
            return this.targetType;
        }

        public NotifyStrategyForSNSModifyCustomTemplateEntries setTemplateUuid(String templateUuid) {
            this.templateUuid = templateUuid;
            return this;
        }
        public String getTemplateUuid() {
            return this.templateUuid;
        }

    }

    public static class NotifyStrategyForSNSModifyGroupingSetting extends TeaModel {
        @NameInMap("groupingKeys")
        public java.util.List<String> groupingKeys;

        @NameInMap("periodMin")
        public Integer periodMin;

        @NameInMap("silenceSec")
        public Integer silenceSec;

        @NameInMap("times")
        public Integer times;

        public static NotifyStrategyForSNSModifyGroupingSetting build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyGroupingSetting self = new NotifyStrategyForSNSModifyGroupingSetting();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyGroupingSetting setGroupingKeys(java.util.List<String> groupingKeys) {
            this.groupingKeys = groupingKeys;
            return this;
        }
        public java.util.List<String> getGroupingKeys() {
            return this.groupingKeys;
        }

        public NotifyStrategyForSNSModifyGroupingSetting setPeriodMin(Integer periodMin) {
            this.periodMin = periodMin;
            return this;
        }
        public Integer getPeriodMin() {
            return this.periodMin;
        }

        public NotifyStrategyForSNSModifyGroupingSetting setSilenceSec(Integer silenceSec) {
            this.silenceSec = silenceSec;
            return this;
        }
        public Integer getSilenceSec() {
            return this.silenceSec;
        }

        public NotifyStrategyForSNSModifyGroupingSetting setTimes(Integer times) {
            this.times = times;
            return this;
        }
        public Integer getTimes() {
            return this.times;
        }

    }

    public static class NotifyStrategyForSNSModifyRoutesChannels extends TeaModel {
        /**
         * <p>通知渠道类型，必须为以下大写枚举值之一：DING（钉钉机器人）、WEIXIN（企业微信机器人）、FEISHU（飞书机器人）、SLACK、TEAMS、WEBHOOK（自定义 Webhook）、CONTACT（联系人，需配合 enabledSubChannels 指定子渠道）、GROUP（联系人组）、DUTY（值班表）、DING_COOL_APP（钉钉酷应用）。注意：不支持 EMAIL/SMS 等小写值，邮件/短信/电话通知请使用 channelType=CONTACT 并在 enabledSubChannels 中指定 EMAIL/SMS/VOICE。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WEBHOOK</p>
         */
        @NameInMap("channelType")
        public String channelType;

        /**
         * <p>仅当 channelType 为 CONTACT/GROUP/DUTY 时必填。可选值：EMAIL（邮件）、SMS（短信）、VOICE（电话）、DING（钉钉工作通知）、WEIXIN（企微消息）、FEISHU（飞书消息）、WEBHOOK。例如要邮件+短信通知联系人，设 channelType=CONTACT, enabledSubChannels=[&quot;EMAIL&quot;,&quot;SMS&quot;]。其他 channelType（如 WEBHOOK/DING）无需设置此字段。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;EMAIL&quot;,&quot;SMS&quot;]</p>
         */
        @NameInMap("enabledSubChannels")
        public java.util.List<String> enabledSubChannels;

        /**
         * <p>接收方标识列表。WEBHOOK 类型填 webhook uuid；DING/WEIXIN/FEISHU 填机器人 uuid；CONTACT 填联系人 ID；GROUP 填联系人组 ID；DUTY 填排班 uuid。至少一个元素。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;my-webhook-uuid&quot;]</p>
         */
        @NameInMap("receivers")
        public java.util.List<String> receivers;

        public static NotifyStrategyForSNSModifyRoutesChannels build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyRoutesChannels self = new NotifyStrategyForSNSModifyRoutesChannels();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyRoutesChannels setChannelType(String channelType) {
            this.channelType = channelType;
            return this;
        }
        public String getChannelType() {
            return this.channelType;
        }

        public NotifyStrategyForSNSModifyRoutesChannels setEnabledSubChannels(java.util.List<String> enabledSubChannels) {
            this.enabledSubChannels = enabledSubChannels;
            return this;
        }
        public java.util.List<String> getEnabledSubChannels() {
            return this.enabledSubChannels;
        }

        public NotifyStrategyForSNSModifyRoutesChannels setReceivers(java.util.List<String> receivers) {
            this.receivers = receivers;
            return this;
        }
        public java.util.List<String> getReceivers() {
            return this.receivers;
        }

    }

    public static class NotifyStrategyForSNSModifyRoutesEffectTimeRange extends TeaModel {
        /**
         * <p>一周中哪几天生效，数组元素取值范围 0-6（0=周日，1=周一，2=周二...6=周六）。注意：不支持 7，最大值为 6。全周生效示例：[0,1,2,3,4,5,6]；仅工作日：[1,2,3,4,5]</p>
         * 
         * <strong>example:</strong>
         * <p>[0,1,2,3,4,5,6]</p>
         */
        @NameInMap("dayInWeek")
        public java.util.List<Integer> dayInWeek;

        /**
         * <p>当天结束时间，从00:00起的分钟数，范围 0-1439（23*60+59=1439 表示 23:59）</p>
         * 
         * <strong>example:</strong>
         * <p>1439</p>
         */
        @NameInMap("endTimeInMinute")
        public Integer endTimeInMinute;

        /**
         * <p>当天开始时间，从00:00起的分钟数，范围 0-1439（0 表示 00:00）</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("startTimeInMinute")
        public Integer startTimeInMinute;

        /**
         * <p>IANA 时区标识，如 Asia/Shanghai、America/Los_Angeles</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        public static NotifyStrategyForSNSModifyRoutesEffectTimeRange build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyRoutesEffectTimeRange self = new NotifyStrategyForSNSModifyRoutesEffectTimeRange();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyRoutesEffectTimeRange setDayInWeek(java.util.List<Integer> dayInWeek) {
            this.dayInWeek = dayInWeek;
            return this;
        }
        public java.util.List<Integer> getDayInWeek() {
            return this.dayInWeek;
        }

        public NotifyStrategyForSNSModifyRoutesEffectTimeRange setEndTimeInMinute(Integer endTimeInMinute) {
            this.endTimeInMinute = endTimeInMinute;
            return this;
        }
        public Integer getEndTimeInMinute() {
            return this.endTimeInMinute;
        }

        public NotifyStrategyForSNSModifyRoutesEffectTimeRange setStartTimeInMinute(Integer startTimeInMinute) {
            this.startTimeInMinute = startTimeInMinute;
            return this;
        }
        public Integer getStartTimeInMinute() {
            return this.startTimeInMinute;
        }

        public NotifyStrategyForSNSModifyRoutesEffectTimeRange setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

    }

    public static class NotifyStrategyForSNSModifyRoutesFilterSettingConditions extends TeaModel {
        @NameInMap("field")
        public String field;

        @NameInMap("op")
        public String op;

        @NameInMap("value")
        public String value;

        public static NotifyStrategyForSNSModifyRoutesFilterSettingConditions build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyRoutesFilterSettingConditions self = new NotifyStrategyForSNSModifyRoutesFilterSettingConditions();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyRoutesFilterSettingConditions setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public NotifyStrategyForSNSModifyRoutesFilterSettingConditions setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public NotifyStrategyForSNSModifyRoutesFilterSettingConditions setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class NotifyStrategyForSNSModifyRoutesFilterSetting extends TeaModel {
        @NameInMap("conditions")
        public java.util.List<NotifyStrategyForSNSModifyRoutesFilterSettingConditions> conditions;

        @NameInMap("expression")
        public String expression;

        @NameInMap("relation")
        public String relation;

        public static NotifyStrategyForSNSModifyRoutesFilterSetting build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyRoutesFilterSetting self = new NotifyStrategyForSNSModifyRoutesFilterSetting();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyRoutesFilterSetting setConditions(java.util.List<NotifyStrategyForSNSModifyRoutesFilterSettingConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<NotifyStrategyForSNSModifyRoutesFilterSettingConditions> getConditions() {
            return this.conditions;
        }

        public NotifyStrategyForSNSModifyRoutesFilterSetting setExpression(String expression) {
            this.expression = expression;
            return this;
        }
        public String getExpression() {
            return this.expression;
        }

        public NotifyStrategyForSNSModifyRoutesFilterSetting setRelation(String relation) {
            this.relation = relation;
            return this;
        }
        public String getRelation() {
            return this.relation;
        }

    }

    public static class NotifyStrategyForSNSModifyRoutes extends TeaModel {
        @NameInMap("channels")
        public java.util.List<NotifyStrategyForSNSModifyRoutesChannels> channels;

        @NameInMap("digitalEmployeeName")
        public String digitalEmployeeName;

        /**
         * <p>通知生效时间段设置，定义在哪些天的哪个时间范围内发送通知</p>
         */
        @NameInMap("effectTimeRange")
        public NotifyStrategyForSNSModifyRoutesEffectTimeRange effectTimeRange;

        @NameInMap("enableRca")
        public Boolean enableRca;

        @NameInMap("filterSetting")
        public NotifyStrategyForSNSModifyRoutesFilterSetting filterSetting;

        @NameInMap("severities")
        public java.util.List<String> severities;

        public static NotifyStrategyForSNSModifyRoutes build(java.util.Map<String, ?> map) throws Exception {
            NotifyStrategyForSNSModifyRoutes self = new NotifyStrategyForSNSModifyRoutes();
            return TeaModel.build(map, self);
        }

        public NotifyStrategyForSNSModifyRoutes setChannels(java.util.List<NotifyStrategyForSNSModifyRoutesChannels> channels) {
            this.channels = channels;
            return this;
        }
        public java.util.List<NotifyStrategyForSNSModifyRoutesChannels> getChannels() {
            return this.channels;
        }

        public NotifyStrategyForSNSModifyRoutes setDigitalEmployeeName(String digitalEmployeeName) {
            this.digitalEmployeeName = digitalEmployeeName;
            return this;
        }
        public String getDigitalEmployeeName() {
            return this.digitalEmployeeName;
        }

        public NotifyStrategyForSNSModifyRoutes setEffectTimeRange(NotifyStrategyForSNSModifyRoutesEffectTimeRange effectTimeRange) {
            this.effectTimeRange = effectTimeRange;
            return this;
        }
        public NotifyStrategyForSNSModifyRoutesEffectTimeRange getEffectTimeRange() {
            return this.effectTimeRange;
        }

        public NotifyStrategyForSNSModifyRoutes setEnableRca(Boolean enableRca) {
            this.enableRca = enableRca;
            return this;
        }
        public Boolean getEnableRca() {
            return this.enableRca;
        }

        public NotifyStrategyForSNSModifyRoutes setFilterSetting(NotifyStrategyForSNSModifyRoutesFilterSetting filterSetting) {
            this.filterSetting = filterSetting;
            return this;
        }
        public NotifyStrategyForSNSModifyRoutesFilterSetting getFilterSetting() {
            return this.filterSetting;
        }

        public NotifyStrategyForSNSModifyRoutes setSeverities(java.util.List<String> severities) {
            this.severities = severities;
            return this;
        }
        public java.util.List<String> getSeverities() {
            return this.severities;
        }

    }

}
