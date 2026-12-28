// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class NotificationStrategy extends TeaModel {
    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>Sends critical alerts in the production environment to on-call personnel</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The escalation settings.</p>
     */
    @NameInMap("EscalationSetting")
    public NotificationStrategyEscalationSetting escalationSetting;

    /**
     * <p>The filter settings.</p>
     */
    @NameInMap("FilterSetting")
    public NotificationStrategyFilterSetting filterSetting;

    /**
     * <p>The grouping settings.</p>
     */
    @NameInMap("GroupingSetting")
    public NotificationStrategyGroupingSetting groupingSetting;

    /**
     * <p>The name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Production environment alert notification</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The associated product.</p>
     * 
     * <strong>example:</strong>
     * <p>Cms</p>
     */
    @NameInMap("Product")
    public String product;

    /**
     * <p>The push settings.</p>
     */
    @NameInMap("PushingSetting")
    public NotificationStrategyPushingSetting pushingSetting;

    /**
     * <p>The routing settings.</p>
     */
    @NameInMap("RouteSetting")
    public NotificationStrategyRouteSetting routeSetting;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1735776000000</p>
     */
    @NameInMap("UpdateTime")
    public String updateTime;

    /**
     * <p>The user ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>The universally unique identifier (UUID) of the notification policy.</p>
     * 
     * <strong>example:</strong>
     * <p>a85cf0de7b5042cf91e368c97b026be4</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static NotificationStrategy build(java.util.Map<String, ?> map) throws Exception {
        NotificationStrategy self = new NotificationStrategy();
        return TeaModel.build(map, self);
    }

    public NotificationStrategy setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public NotificationStrategy setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public NotificationStrategy setEscalationSetting(NotificationStrategyEscalationSetting escalationSetting) {
        this.escalationSetting = escalationSetting;
        return this;
    }
    public NotificationStrategyEscalationSetting getEscalationSetting() {
        return this.escalationSetting;
    }

    public NotificationStrategy setFilterSetting(NotificationStrategyFilterSetting filterSetting) {
        this.filterSetting = filterSetting;
        return this;
    }
    public NotificationStrategyFilterSetting getFilterSetting() {
        return this.filterSetting;
    }

    public NotificationStrategy setGroupingSetting(NotificationStrategyGroupingSetting groupingSetting) {
        this.groupingSetting = groupingSetting;
        return this;
    }
    public NotificationStrategyGroupingSetting getGroupingSetting() {
        return this.groupingSetting;
    }

    public NotificationStrategy setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public NotificationStrategy setProduct(String product) {
        this.product = product;
        return this;
    }
    public String getProduct() {
        return this.product;
    }

    public NotificationStrategy setPushingSetting(NotificationStrategyPushingSetting pushingSetting) {
        this.pushingSetting = pushingSetting;
        return this;
    }
    public NotificationStrategyPushingSetting getPushingSetting() {
        return this.pushingSetting;
    }

    public NotificationStrategy setRouteSetting(NotificationStrategyRouteSetting routeSetting) {
        this.routeSetting = routeSetting;
        return this;
    }
    public NotificationStrategyRouteSetting getRouteSetting() {
        return this.routeSetting;
    }

    public NotificationStrategy setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public NotificationStrategy setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public NotificationStrategy setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public static class NotificationStrategyEscalationSettingCustomChannels extends TeaModel {
        /**
         * <p>The channel type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MAIL</p>
         */
        @NameInMap("ChannelType")
        public String channelType;

        /**
         * <p>The severity list.</p>
         */
        @NameInMap("Severities")
        public java.util.List<String> severities;

        /**
         * <p>The UUID of the notification template.</p>
         * 
         * <strong>example:</strong>
         * <p>811cd1300d02443daf6802fd11700002</p>
         */
        @NameInMap("TemplateUuid")
        public String templateUuid;

        public static NotificationStrategyEscalationSettingCustomChannels build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyEscalationSettingCustomChannels self = new NotificationStrategyEscalationSettingCustomChannels();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyEscalationSettingCustomChannels setChannelType(String channelType) {
            this.channelType = channelType;
            return this;
        }
        public String getChannelType() {
            return this.channelType;
        }

        public NotificationStrategyEscalationSettingCustomChannels setSeverities(java.util.List<String> severities) {
            this.severities = severities;
            return this;
        }
        public java.util.List<String> getSeverities() {
            return this.severities;
        }

        public NotificationStrategyEscalationSettingCustomChannels setTemplateUuid(String templateUuid) {
            this.templateUuid = templateUuid;
            return this;
        }
        public String getTemplateUuid() {
            return this.templateUuid;
        }

    }

    public static class NotificationStrategyEscalationSetting extends TeaModel {
        /**
         * <p>The auto-resolve duration in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("AutoResolveMin")
        public Long autoResolveMin;

        /**
         * <p>The custom notification channels.</p>
         */
        @NameInMap("CustomChannels")
        public java.util.List<NotificationStrategyEscalationSettingCustomChannels> customChannels;

        /**
         * <p>The minimum escalation level.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("EscalationLevel")
        public String escalationLevel;

        /**
         * <p>The UUID of the escalation rule.</p>
         * 
         * <strong>example:</strong>
         * <p>3b59e0423b444d729f8e2a1bc4400001</p>
         */
        @NameInMap("EscalationUuid")
        public String escalationUuid;

        /**
         * <p>The data range.</p>
         * 
         * <strong>example:</strong>
         * <p>GROUPPED</p>
         */
        @NameInMap("Range")
        public String range;

        /**
         * <p>The retrigger interval in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("RetriggerMin")
        public Long retriggerMin;

        public static NotificationStrategyEscalationSetting build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyEscalationSetting self = new NotificationStrategyEscalationSetting();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyEscalationSetting setAutoResolveMin(Long autoResolveMin) {
            this.autoResolveMin = autoResolveMin;
            return this;
        }
        public Long getAutoResolveMin() {
            return this.autoResolveMin;
        }

        public NotificationStrategyEscalationSetting setCustomChannels(java.util.List<NotificationStrategyEscalationSettingCustomChannels> customChannels) {
            this.customChannels = customChannels;
            return this;
        }
        public java.util.List<NotificationStrategyEscalationSettingCustomChannels> getCustomChannels() {
            return this.customChannels;
        }

        public NotificationStrategyEscalationSetting setEscalationLevel(String escalationLevel) {
            this.escalationLevel = escalationLevel;
            return this;
        }
        public String getEscalationLevel() {
            return this.escalationLevel;
        }

        public NotificationStrategyEscalationSetting setEscalationUuid(String escalationUuid) {
            this.escalationUuid = escalationUuid;
            return this;
        }
        public String getEscalationUuid() {
            return this.escalationUuid;
        }

        public NotificationStrategyEscalationSetting setRange(String range) {
            this.range = range;
            return this;
        }
        public String getRange() {
            return this.range;
        }

        public NotificationStrategyEscalationSetting setRetriggerMin(Long retriggerMin) {
            this.retriggerMin = retriggerMin;
            return this;
        }
        public Long getRetriggerMin() {
            return this.retriggerMin;
        }

    }

    public static class NotificationStrategyFilterSettingBlackList extends TeaModel {
        /**
         * <p>The filter field.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>severity</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Op")
        public String op;

        /**
         * <p>The filter data.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>INFO</p>
         */
        @NameInMap("Value")
        public String value;

        public static NotificationStrategyFilterSettingBlackList build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyFilterSettingBlackList self = new NotificationStrategyFilterSettingBlackList();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyFilterSettingBlackList setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public NotificationStrategyFilterSettingBlackList setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public NotificationStrategyFilterSettingBlackList setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class NotificationStrategyFilterSettingWhiteList extends TeaModel {
        /**
         * <p>The filter field.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>severity</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The filter type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Op")
        public String op;

        /**
         * <p>The filter data.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("Value")
        public String value;

        public static NotificationStrategyFilterSettingWhiteList build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyFilterSettingWhiteList self = new NotificationStrategyFilterSettingWhiteList();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyFilterSettingWhiteList setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public NotificationStrategyFilterSettingWhiteList setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public NotificationStrategyFilterSettingWhiteList setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class NotificationStrategyFilterSetting extends TeaModel {
        /**
         * <p>The blacklist.</p>
         */
        @NameInMap("BlackList")
        public java.util.List<java.util.List<NotificationStrategyFilterSettingBlackList>> blackList;

        /**
         * <p>The whitelist.</p>
         */
        @NameInMap("WhiteList")
        public java.util.List<java.util.List<NotificationStrategyFilterSettingWhiteList>> whiteList;

        public static NotificationStrategyFilterSetting build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyFilterSetting self = new NotificationStrategyFilterSetting();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyFilterSetting setBlackList(java.util.List<java.util.List<NotificationStrategyFilterSettingBlackList>> blackList) {
            this.blackList = blackList;
            return this;
        }
        public java.util.List<java.util.List<NotificationStrategyFilterSettingBlackList>> getBlackList() {
            return this.blackList;
        }

        public NotificationStrategyFilterSetting setWhiteList(java.util.List<java.util.List<NotificationStrategyFilterSettingWhiteList>> whiteList) {
            this.whiteList = whiteList;
            return this;
        }
        public java.util.List<java.util.List<NotificationStrategyFilterSettingWhiteList>> getWhiteList() {
            return this.whiteList;
        }

    }

    public static class NotificationStrategyGroupingSettingGroupingItems extends TeaModel {
        /**
         * <p>The grouping keys.</p>
         */
        @NameInMap("Keys")
        public java.util.List<String> keys;

        /**
         * <p>The grouping type.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTENT</p>
         */
        @NameInMap("Type")
        public String type;

        public static NotificationStrategyGroupingSettingGroupingItems build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyGroupingSettingGroupingItems self = new NotificationStrategyGroupingSettingGroupingItems();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyGroupingSettingGroupingItems setKeys(java.util.List<String> keys) {
            this.keys = keys;
            return this;
        }
        public java.util.List<String> getKeys() {
            return this.keys;
        }

        public NotificationStrategyGroupingSettingGroupingItems setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class NotificationStrategyGroupingSetting extends TeaModel {
        /**
         * <p>Specifies whether to enable direct forwarding of raw alert data.</p>
         */
        @NameInMap("EnableRawAlertDispatching")
        public Boolean enableRawAlertDispatching;

        /**
         * <p>The grouping items.</p>
         */
        @NameInMap("GroupingItems")
        public java.util.List<NotificationStrategyGroupingSettingGroupingItems> groupingItems;

        /**
         * <p>The check period in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("PeriodMin")
        public Integer periodMin;

        /**
         * <p>The silence duration in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("SilenceSec")
        public Integer silenceSec;

        /**
         * <p>The number of triggers.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Times")
        public Integer times;

        public static NotificationStrategyGroupingSetting build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyGroupingSetting self = new NotificationStrategyGroupingSetting();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyGroupingSetting setEnableRawAlertDispatching(Boolean enableRawAlertDispatching) {
            this.enableRawAlertDispatching = enableRawAlertDispatching;
            return this;
        }
        public Boolean getEnableRawAlertDispatching() {
            return this.enableRawAlertDispatching;
        }

        public NotificationStrategyGroupingSetting setGroupingItems(java.util.List<NotificationStrategyGroupingSettingGroupingItems> groupingItems) {
            this.groupingItems = groupingItems;
            return this;
        }
        public java.util.List<NotificationStrategyGroupingSettingGroupingItems> getGroupingItems() {
            return this.groupingItems;
        }

        public NotificationStrategyGroupingSetting setPeriodMin(Integer periodMin) {
            this.periodMin = periodMin;
            return this;
        }
        public Integer getPeriodMin() {
            return this.periodMin;
        }

        public NotificationStrategyGroupingSetting setSilenceSec(Integer silenceSec) {
            this.silenceSec = silenceSec;
            return this;
        }
        public Integer getSilenceSec() {
            return this.silenceSec;
        }

        public NotificationStrategyGroupingSetting setTimes(Integer times) {
            this.times = times;
            return this;
        }
        public Integer getTimes() {
            return this.times;
        }

    }

    public static class NotificationStrategyPushingSetting extends TeaModel {
        /**
         * <p>The push message format.</p>
         * 
         * <strong>example:</strong>
         * <p>LEGACY</p>
         */
        @NameInMap("PushingDataFormat")
        public String pushingDataFormat;

        /**
         * <p>The data range.</p>
         * 
         * <strong>example:</strong>
         * <p>RAW</p>
         */
        @NameInMap("Range")
        public String range;

        /**
         * <p>The list of push target UUIDs.</p>
         */
        @NameInMap("TargetUuids")
        public java.util.List<String> targetUuids;

        /**
         * <p>The UUID of the template.</p>
         * 
         * <strong>example:</strong>
         * <p>315bf288b63c469a868401e50de00003</p>
         */
        @NameInMap("TemplateUuid")
        public String templateUuid;

        public static NotificationStrategyPushingSetting build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyPushingSetting self = new NotificationStrategyPushingSetting();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyPushingSetting setPushingDataFormat(String pushingDataFormat) {
            this.pushingDataFormat = pushingDataFormat;
            return this;
        }
        public String getPushingDataFormat() {
            return this.pushingDataFormat;
        }

        public NotificationStrategyPushingSetting setRange(String range) {
            this.range = range;
            return this;
        }
        public String getRange() {
            return this.range;
        }

        public NotificationStrategyPushingSetting setTargetUuids(java.util.List<String> targetUuids) {
            this.targetUuids = targetUuids;
            return this;
        }
        public java.util.List<String> getTargetUuids() {
            return this.targetUuids;
        }

        public NotificationStrategyPushingSetting setTemplateUuid(String templateUuid) {
            this.templateUuid = templateUuid;
            return this;
        }
        public String getTemplateUuid() {
            return this.templateUuid;
        }

    }

    public static class NotificationStrategyRouteSettingRoutesConditions extends TeaModel {
        /**
         * <p>The field.</p>
         * 
         * <strong>example:</strong>
         * <p>severity</p>
         */
        @NameInMap("Field")
        public String field;

        /**
         * <p>The comparison operator.</p>
         * 
         * <strong>example:</strong>
         * <p>EQ</p>
         */
        @NameInMap("Op")
        public String op;

        /**
         * <p>The comparison value.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("Value")
        public String value;

        public static NotificationStrategyRouteSettingRoutesConditions build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyRouteSettingRoutesConditions self = new NotificationStrategyRouteSettingRoutesConditions();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyRouteSettingRoutesConditions setField(String field) {
            this.field = field;
            return this;
        }
        public String getField() {
            return this.field;
        }

        public NotificationStrategyRouteSettingRoutesConditions setOp(String op) {
            this.op = op;
            return this;
        }
        public String getOp() {
            return this.op;
        }

        public NotificationStrategyRouteSettingRoutesConditions setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class NotificationStrategyRouteSettingRoutes extends TeaModel {
        /**
         * <p>The routing conditions.</p>
         */
        @NameInMap("Conditions")
        public java.util.List<NotificationStrategyRouteSettingRoutesConditions> conditions;

        /**
         * <p>The route notification configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>40598c7555df49a38f89494911c00004</p>
         */
        @NameInMap("EscalationUuid")
        public String escalationUuid;

        public static NotificationStrategyRouteSettingRoutes build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyRouteSettingRoutes self = new NotificationStrategyRouteSettingRoutes();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyRouteSettingRoutes setConditions(java.util.List<NotificationStrategyRouteSettingRoutesConditions> conditions) {
            this.conditions = conditions;
            return this;
        }
        public java.util.List<NotificationStrategyRouteSettingRoutesConditions> getConditions() {
            return this.conditions;
        }

        public NotificationStrategyRouteSettingRoutes setEscalationUuid(String escalationUuid) {
            this.escalationUuid = escalationUuid;
            return this;
        }
        public String getEscalationUuid() {
            return this.escalationUuid;
        }

    }

    public static class NotificationStrategyRouteSetting extends TeaModel {
        /**
         * <p>The list of routing branches.</p>
         */
        @NameInMap("Routes")
        public java.util.List<NotificationStrategyRouteSettingRoutes> routes;

        public static NotificationStrategyRouteSetting build(java.util.Map<String, ?> map) throws Exception {
            NotificationStrategyRouteSetting self = new NotificationStrategyRouteSetting();
            return TeaModel.build(map, self);
        }

        public NotificationStrategyRouteSetting setRoutes(java.util.List<NotificationStrategyRouteSettingRoutes> routes) {
            this.routes = routes;
            return this;
        }
        public java.util.List<NotificationStrategyRouteSettingRoutes> getRoutes() {
            return this.routes;
        }

    }

}
