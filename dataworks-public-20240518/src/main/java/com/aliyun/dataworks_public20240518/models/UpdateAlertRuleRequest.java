// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable the alert rule. This parameter is required. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <p>The ID of the alert rule to update. You can obtain the ID from the PagingInfo.AlertRules[].Id parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListAlertRules">ListAlertRules</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>105412</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The name of the alert rule. This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>collection_name</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The alert notification configuration.</p>
     */
    @NameInMap("Notification")
    public UpdateAlertRuleRequestNotification notification;

    /**
     * <p>The UID of the Alibaba Cloud account of the alert rule owner. This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>193379****</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The condition that triggers the alert. This parameter is required.</p>
     */
    @NameInMap("TriggerCondition")
    public UpdateAlertRuleRequestTriggerCondition triggerCondition;

    public static UpdateAlertRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleRequest self = new UpdateAlertRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public UpdateAlertRuleRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateAlertRuleRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateAlertRuleRequest setNotification(UpdateAlertRuleRequestNotification notification) {
        this.notification = notification;
        return this;
    }
    public UpdateAlertRuleRequestNotification getNotification() {
        return this.notification;
    }

    public UpdateAlertRuleRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateAlertRuleRequest setTriggerCondition(UpdateAlertRuleRequestTriggerCondition triggerCondition) {
        this.triggerCondition = triggerCondition;
        return this;
    }
    public UpdateAlertRuleRequestTriggerCondition getTriggerCondition() {
        return this.triggerCondition;
    }

    public static class UpdateAlertRuleRequestNotificationReceivers extends TeaModel {
        /**
         * <p>The additional configuration required for the alert recipient. If ReceiverType is set to DingdingUrl, you can set this parameter to <code>{&quot;atAll&quot;:true}</code> to mention all members.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;atAll&quot;:true}</p>
         */
        @NameInMap("Extension")
        public String extension;

        /**
         * <p>The alert recipient type. Valid values:</p>
         * <ul>
         * <li>AliUid: Alibaba Cloud UID.</li>
         * <li>ShiftSchedule: Shift schedule.</li>
         * <li>TaskOwner: Node owner. This value applies to custom alerting and event alerting.</li>
         * <li>Owner: Owner. This value applies to baseline alerting.</li>
         * <li>WebhookUrl: Custom webhook URL.</li>
         * <li>DingdingUrl: DingTalk webhook URL.</li>
         * <li>FeishuUrl: Lark webhook URL.</li>
         * <li>WeixinUrl: WeCom webhook URL.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TaskOwner</p>
         */
        @NameInMap("ReceiverType")
        public String receiverType;

        /**
         * <p>The values of the alert recipients.</p>
         */
        @NameInMap("ReceiverValues")
        public java.util.List<String> receiverValues;

        public static UpdateAlertRuleRequestNotificationReceivers build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestNotificationReceivers self = new UpdateAlertRuleRequestNotificationReceivers();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestNotificationReceivers setExtension(String extension) {
            this.extension = extension;
            return this;
        }
        public String getExtension() {
            return this.extension;
        }

        public UpdateAlertRuleRequestNotificationReceivers setReceiverType(String receiverType) {
            this.receiverType = receiverType;
            return this;
        }
        public String getReceiverType() {
            return this.receiverType;
        }

        public UpdateAlertRuleRequestNotificationReceivers setReceiverValues(java.util.List<String> receiverValues) {
            this.receiverValues = receiverValues;
            return this;
        }
        public java.util.List<String> getReceiverValues() {
            return this.receiverValues;
        }

    }

    public static class UpdateAlertRuleRequestNotification extends TeaModel {
        /**
         * <p>The list of alert channels.</p>
         */
        @NameInMap("Channels")
        public java.util.List<String> channels;

        /**
         * <p>The alert interval. Unit: minutes. Valid values: 5 to 10000.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("IntervalInMinutes")
        public Integer intervalInMinutes;

        /**
         * <p>The maximum number of alerts per calendar day. Valid values: 1 to 10000.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Maximum")
        public Integer maximum;

        /**
         * <p>The alert recipients.</p>
         */
        @NameInMap("Receivers")
        public java.util.List<UpdateAlertRuleRequestNotificationReceivers> receivers;

        /**
         * <p>The end time of the alert silence period. Use the 24-hour clock. Format: <code>HH:mm</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>23:00</p>
         */
        @NameInMap("SilenceEndTime")
        public String silenceEndTime;

        /**
         * <p>The start time of the alert silence period. Use the 24-hour clock. Format: <code>HH:mm</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>22:00</p>
         */
        @NameInMap("SilenceStartTime")
        public String silenceStartTime;

        public static UpdateAlertRuleRequestNotification build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestNotification self = new UpdateAlertRuleRequestNotification();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestNotification setChannels(java.util.List<String> channels) {
            this.channels = channels;
            return this;
        }
        public java.util.List<String> getChannels() {
            return this.channels;
        }

        public UpdateAlertRuleRequestNotification setIntervalInMinutes(Integer intervalInMinutes) {
            this.intervalInMinutes = intervalInMinutes;
            return this;
        }
        public Integer getIntervalInMinutes() {
            return this.intervalInMinutes;
        }

        public UpdateAlertRuleRequestNotification setMaximum(Integer maximum) {
            this.maximum = maximum;
            return this;
        }
        public Integer getMaximum() {
            return this.maximum;
        }

        public UpdateAlertRuleRequestNotification setReceivers(java.util.List<UpdateAlertRuleRequestNotificationReceivers> receivers) {
            this.receivers = receivers;
            return this;
        }
        public java.util.List<UpdateAlertRuleRequestNotificationReceivers> getReceivers() {
            return this.receivers;
        }

        public UpdateAlertRuleRequestNotification setSilenceEndTime(String silenceEndTime) {
            this.silenceEndTime = silenceEndTime;
            return this;
        }
        public String getSilenceEndTime() {
            return this.silenceEndTime;
        }

        public UpdateAlertRuleRequestNotification setSilenceStartTime(String silenceStartTime) {
            this.silenceStartTime = silenceStartTime;
            return this;
        }
        public String getSilenceStartTime() {
            return this.silenceStartTime;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime extends TeaModel {
        /**
         * <p>The cycle ID. Valid values: 1 to 288.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CycleId")
        public Integer cycleId;

        /**
         * <p>The deadline for completion, in <code>hh:mm</code> format. Valid values for <code>hh</code>: 0 to 47. Valid values for <code>mm</code>: 0 to 59.</p>
         * 
         * <strong>example:</strong>
         * <p>01:00</p>
         */
        @NameInMap("Time")
        public String time;

        public static UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime self = new UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime setCycleId(Integer cycleId) {
            this.cycleId = cycleId;
            return this;
        }
        public Integer getCycleId() {
            return this.cycleId;
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished extends TeaModel {
        /**
         * <p>The list of cycle and time configurations.</p>
         */
        @NameInMap("CycleAndTime")
        public java.util.List<UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime> cycleAndTime;

        public static UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished self = new UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished setCycleAndTime(java.util.List<UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime> cycleAndTime) {
            this.cycleAndTime = cycleAndTime;
            return this;
        }
        public java.util.List<UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinishedCycleAndTime> getCycleAndTime() {
            return this.cycleAndTime;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionError extends TeaModel {
        /**
         * <p>Specifies whether to generate an alert when an offline task is automatically rerun due to a failure.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoRerunAlertEnabled")
        public Boolean autoRerunAlertEnabled;

        /**
         * <p>The IDs of the real-time computing tasks to monitor.</p>
         */
        @NameInMap("StreamTaskIds")
        public java.util.List<Long> streamTaskIds;

        public static UpdateAlertRuleRequestTriggerConditionExtensionError build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionError self = new UpdateAlertRuleRequestTriggerConditionExtensionError();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionError setAutoRerunAlertEnabled(Boolean autoRerunAlertEnabled) {
            this.autoRerunAlertEnabled = autoRerunAlertEnabled;
            return this;
        }
        public Boolean getAutoRerunAlertEnabled() {
            return this.autoRerunAlertEnabled;
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionError setStreamTaskIds(java.util.List<Long> streamTaskIds) {
            this.streamTaskIds = streamTaskIds;
            return this;
        }
        public java.util.List<Long> getStreamTaskIds() {
            return this.streamTaskIds;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount extends TeaModel {
        /**
         * <p>The number of task instances with errors. Valid values: 1 to 10000.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        public static UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount self = new UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage extends TeaModel {
        /**
         * <p>The percentage of instances with errors. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        public static UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage self = new UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate extends TeaModel {
        /**
         * <p>The percentage of fluctuation in the number of transferred instances. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        /**
         * <p>The type of fluctuation in the number of transferred instances. Valid values:</p>
         * <ul>
         * <li>abs: Absolute value.</li>
         * <li>increase: Increase.</li>
         * <li>decrease: Decrease.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>abs</p>
         */
        @NameInMap("Trend")
        public String trend;

        public static UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate self = new UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate setTrend(String trend) {
            this.trend = trend;
            return this;
        }
        public String getTrend() {
            return this.trend;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionTimeout extends TeaModel {
        /**
         * <p>The timeout period. Unit: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TimeoutInMinutes")
        public Integer timeoutInMinutes;

        public static UpdateAlertRuleRequestTriggerConditionExtensionTimeout build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionTimeout self = new UpdateAlertRuleRequestTriggerConditionExtensionTimeout();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionTimeout setTimeoutInMinutes(Integer timeoutInMinutes) {
            this.timeoutInMinutes = timeoutInMinutes;
            return this;
        }
        public Integer getTimeoutInMinutes() {
            return this.timeoutInMinutes;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtensionUnFinished extends TeaModel {
        /**
         * <p>The deadline for completion, in <code>hh:mm</code> format. Valid values for <code>hh</code>: 0 to 47. Valid values for <code>mm</code>: 0 to 59.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00</p>
         */
        @NameInMap("UnFinishedTime")
        public String unFinishedTime;

        public static UpdateAlertRuleRequestTriggerConditionExtensionUnFinished build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtensionUnFinished self = new UpdateAlertRuleRequestTriggerConditionExtensionUnFinished();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtensionUnFinished setUnFinishedTime(String unFinishedTime) {
            this.unFinishedTime = unFinishedTime;
            return this;
        }
        public String getUnFinishedTime() {
            return this.unFinishedTime;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionExtension extends TeaModel {
        /**
         * <p>The settings for alerts when a cycle has not finished.</p>
         */
        @NameInMap("CycleUnfinished")
        public UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished cycleUnfinished;

        /**
         * <p>The alert configuration for error alerting.</p>
         */
        @NameInMap("Error")
        public UpdateAlertRuleRequestTriggerConditionExtensionError error;

        /**
         * <p>The alert configuration for node instance error count alerting.</p>
         */
        @NameInMap("InstanceErrorCount")
        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount instanceErrorCount;

        /**
         * <p>The alert configuration for node instance error percentage alerting.</p>
         */
        @NameInMap("InstanceErrorPercentage")
        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage instanceErrorPercentage;

        /**
         * <p>The alert configuration for transferred instance fluctuation alerting.</p>
         */
        @NameInMap("InstanceTransferFluctuate")
        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate instanceTransferFluctuate;

        /**
         * <p>The alert configuration for timeout alerting.</p>
         */
        @NameInMap("Timeout")
        public UpdateAlertRuleRequestTriggerConditionExtensionTimeout timeout;

        /**
         * <p>The settings for alerts when an instance has not finished.</p>
         */
        @NameInMap("UnFinished")
        public UpdateAlertRuleRequestTriggerConditionExtensionUnFinished unFinished;

        public static UpdateAlertRuleRequestTriggerConditionExtension build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionExtension self = new UpdateAlertRuleRequestTriggerConditionExtension();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setCycleUnfinished(UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished cycleUnfinished) {
            this.cycleUnfinished = cycleUnfinished;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionCycleUnfinished getCycleUnfinished() {
            return this.cycleUnfinished;
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setError(UpdateAlertRuleRequestTriggerConditionExtensionError error) {
            this.error = error;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionError getError() {
            return this.error;
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setInstanceErrorCount(UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount instanceErrorCount) {
            this.instanceErrorCount = instanceErrorCount;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorCount getInstanceErrorCount() {
            return this.instanceErrorCount;
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setInstanceErrorPercentage(UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage instanceErrorPercentage) {
            this.instanceErrorPercentage = instanceErrorPercentage;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceErrorPercentage getInstanceErrorPercentage() {
            return this.instanceErrorPercentage;
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setInstanceTransferFluctuate(UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate instanceTransferFluctuate) {
            this.instanceTransferFluctuate = instanceTransferFluctuate;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionInstanceTransferFluctuate getInstanceTransferFluctuate() {
            return this.instanceTransferFluctuate;
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setTimeout(UpdateAlertRuleRequestTriggerConditionExtensionTimeout timeout) {
            this.timeout = timeout;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionTimeout getTimeout() {
            return this.timeout;
        }

        public UpdateAlertRuleRequestTriggerConditionExtension setUnFinished(UpdateAlertRuleRequestTriggerConditionExtensionUnFinished unFinished) {
            this.unFinished = unFinished;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtensionUnFinished getUnFinished() {
            return this.unFinished;
        }

    }

    public static class UpdateAlertRuleRequestTriggerConditionTarget extends TeaModel {
        /**
         * <p>The whitelist of monitored tasks.</p>
         */
        @NameInMap("AllowTasks")
        public java.util.List<Long> allowTasks;

        /**
         * <p>The list of monitored object IDs.</p>
         */
        @NameInMap("Ids")
        public java.util.List<Long> ids;

        /**
         * <p>The monitored object type. Valid values:</p>
         * <ul>
         * <li>Task: Node.</li>
         * <li>Baseline: Baseline.</li>
         * <li>Project: Workspace.</li>
         * <li>BizProcess: Business flow.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Task</p>
         */
        @NameInMap("Type")
        public String type;

        public static UpdateAlertRuleRequestTriggerConditionTarget build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerConditionTarget self = new UpdateAlertRuleRequestTriggerConditionTarget();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerConditionTarget setAllowTasks(java.util.List<Long> allowTasks) {
            this.allowTasks = allowTasks;
            return this;
        }
        public java.util.List<Long> getAllowTasks() {
            return this.allowTasks;
        }

        public UpdateAlertRuleRequestTriggerConditionTarget setIds(java.util.List<Long> ids) {
            this.ids = ids;
            return this;
        }
        public java.util.List<Long> getIds() {
            return this.ids;
        }

        public UpdateAlertRuleRequestTriggerConditionTarget setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateAlertRuleRequestTriggerCondition extends TeaModel {
        /**
         * <p>The extension information. This parameter is required for specific trigger conditions.</p>
         */
        @NameInMap("Extension")
        public UpdateAlertRuleRequestTriggerConditionExtension extension;

        /**
         * <p>The monitored object.</p>
         */
        @NameInMap("Target")
        public UpdateAlertRuleRequestTriggerConditionTarget target;

        /**
         * <p>The type of the trigger condition. The value is case-sensitive. Valid values:</p>
         * <ul>
         * <li>Finished: The instance is completed.</li>
         * <li>UnFinished: The instance is not completed.</li>
         * <li>Error: An error occurs on the instance.</li>
         * <li>CycleUnfinished: The instance cycle is not completed.</li>
         * <li>Timeout: The instance times out.</li>
         * <li>InstanceTransferComplete: The task is transferred to an instance.</li>
         * <li>InstanceTransferFluctuate: The number of instances fluctuates.</li>
         * <li>ExhaustedError: An error still occurs after automatic reruns.</li>
         * <li>InstanceKeyword: The error instance contains a keyword.</li>
         * <li>InstanceErrorCount: The number of error instances.</li>
         * <li>InstanceErrorPercentage: The percentage of error instances.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Error</p>
         */
        @NameInMap("Type")
        public String type;

        public static UpdateAlertRuleRequestTriggerCondition build(java.util.Map<String, ?> map) throws Exception {
            UpdateAlertRuleRequestTriggerCondition self = new UpdateAlertRuleRequestTriggerCondition();
            return TeaModel.build(map, self);
        }

        public UpdateAlertRuleRequestTriggerCondition setExtension(UpdateAlertRuleRequestTriggerConditionExtension extension) {
            this.extension = extension;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionExtension getExtension() {
            return this.extension;
        }

        public UpdateAlertRuleRequestTriggerCondition setTarget(UpdateAlertRuleRequestTriggerConditionTarget target) {
            this.target = target;
            return this;
        }
        public UpdateAlertRuleRequestTriggerConditionTarget getTarget() {
            return this.target;
        }

        public UpdateAlertRuleRequestTriggerCondition setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
