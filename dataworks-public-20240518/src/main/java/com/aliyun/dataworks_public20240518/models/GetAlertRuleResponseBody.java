// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAlertRuleResponseBody extends TeaModel {
    /**
     * <p>The details of the custom rule.</p>
     */
    @NameInMap("AlertRule")
    public GetAlertRuleResponseBodyAlertRule alertRule;

    /**
     * <p>The ID of the request. You can use the ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>8abcb91f-d266-4073-b907-2ed****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAlertRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAlertRuleResponseBody self = new GetAlertRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAlertRuleResponseBody setAlertRule(GetAlertRuleResponseBodyAlertRule alertRule) {
        this.alertRule = alertRule;
        return this;
    }
    public GetAlertRuleResponseBodyAlertRule getAlertRule() {
        return this.alertRule;
    }

    public GetAlertRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAlertRuleResponseBodyAlertRuleNotificationReceivers extends TeaModel {
        /**
         * <p>The additional configuration required for the alert recipient. If ReceiverType is set to DingdingUrl, you can set this parameter to {&quot;atAll&quot;:true} to mention all members.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;atAll&quot;:true}</p>
         */
        @NameInMap("Extension")
        public String extension;

        /**
         * <p>The alert recipient type. Valid values:</p>
         * <ul>
         * <li>AliUid: Alibaba Cloud UID</li>
         * <li>ShiftSchedule: shift schedule</li>
         * <li>TaskOwner: node owner, applicable to custom alerting and event alerting</li>
         * <li>Owner: owner, applicable to baseline alerting</li>
         * <li>WebhookUrl: custom webhook URL</li>
         * <li>DingdingUrl: DingTalk webhook URL</li>
         * <li>FeishuUrl: Lark webhook URL</li>
         * <li>WeixinUrl: WeCom webhook URL</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>WebhookUrl</p>
         */
        @NameInMap("ReceiverType")
        public String receiverType;

        /**
         * <p>The values of the alert recipients.</p>
         */
        @NameInMap("ReceiverValues")
        public java.util.List<String> receiverValues;

        public static GetAlertRuleResponseBodyAlertRuleNotificationReceivers build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleNotificationReceivers self = new GetAlertRuleResponseBodyAlertRuleNotificationReceivers();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleNotificationReceivers setExtension(String extension) {
            this.extension = extension;
            return this;
        }
        public String getExtension() {
            return this.extension;
        }

        public GetAlertRuleResponseBodyAlertRuleNotificationReceivers setReceiverType(String receiverType) {
            this.receiverType = receiverType;
            return this;
        }
        public String getReceiverType() {
            return this.receiverType;
        }

        public GetAlertRuleResponseBodyAlertRuleNotificationReceivers setReceiverValues(java.util.List<String> receiverValues) {
            this.receiverValues = receiverValues;
            return this;
        }
        public java.util.List<String> getReceiverValues() {
            return this.receiverValues;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleNotification extends TeaModel {
        /**
         * <p>The list of alert channels.</p>
         */
        @NameInMap("Channels")
        public java.util.List<String> channels;

        /**
         * <p>The alert interval, in minutes. Valid values: 5 to 10000.</p>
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
        public java.util.List<GetAlertRuleResponseBodyAlertRuleNotificationReceivers> receivers;

        /**
         * <p>The end time of the alert silence period, in the 24-hour format <code>HH:mm</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>23:00</p>
         */
        @NameInMap("SilenceEndTime")
        public String silenceEndTime;

        /**
         * <p>The start time of the alert silence period, in the 24-hour format <code>HH:mm</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>22:00</p>
         */
        @NameInMap("SilenceStartTime")
        public String silenceStartTime;

        public static GetAlertRuleResponseBodyAlertRuleNotification build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleNotification self = new GetAlertRuleResponseBodyAlertRuleNotification();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleNotification setChannels(java.util.List<String> channels) {
            this.channels = channels;
            return this;
        }
        public java.util.List<String> getChannels() {
            return this.channels;
        }

        public GetAlertRuleResponseBodyAlertRuleNotification setIntervalInMinutes(Integer intervalInMinutes) {
            this.intervalInMinutes = intervalInMinutes;
            return this;
        }
        public Integer getIntervalInMinutes() {
            return this.intervalInMinutes;
        }

        public GetAlertRuleResponseBodyAlertRuleNotification setMaximum(Integer maximum) {
            this.maximum = maximum;
            return this;
        }
        public Integer getMaximum() {
            return this.maximum;
        }

        public GetAlertRuleResponseBodyAlertRuleNotification setReceivers(java.util.List<GetAlertRuleResponseBodyAlertRuleNotificationReceivers> receivers) {
            this.receivers = receivers;
            return this;
        }
        public java.util.List<GetAlertRuleResponseBodyAlertRuleNotificationReceivers> getReceivers() {
            return this.receivers;
        }

        public GetAlertRuleResponseBodyAlertRuleNotification setSilenceEndTime(String silenceEndTime) {
            this.silenceEndTime = silenceEndTime;
            return this;
        }
        public String getSilenceEndTime() {
            return this.silenceEndTime;
        }

        public GetAlertRuleResponseBodyAlertRuleNotification setSilenceStartTime(String silenceStartTime) {
            this.silenceStartTime = silenceStartTime;
            return this;
        }
        public String getSilenceStartTime() {
            return this.silenceStartTime;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime extends TeaModel {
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
         * <p>12:00</p>
         */
        @NameInMap("Time")
        public String time;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime setCycleId(Integer cycleId) {
            this.cycleId = cycleId;
            return this;
        }
        public Integer getCycleId() {
            return this.cycleId;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished extends TeaModel {
        /**
         * <p>The list of cycle and time configurations.</p>
         */
        @NameInMap("CycleAndTime")
        public java.util.List<GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime> cycleAndTime;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished setCycleAndTime(java.util.List<GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime> cycleAndTime) {
            this.cycleAndTime = cycleAndTime;
            return this;
        }
        public java.util.List<GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinishedCycleAndTime> getCycleAndTime() {
            return this.cycleAndTime;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError extends TeaModel {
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

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError setAutoRerunAlertEnabled(Boolean autoRerunAlertEnabled) {
            this.autoRerunAlertEnabled = autoRerunAlertEnabled;
            return this;
        }
        public Boolean getAutoRerunAlertEnabled() {
            return this.autoRerunAlertEnabled;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError setStreamTaskIds(java.util.List<Long> streamTaskIds) {
            this.streamTaskIds = streamTaskIds;
            return this;
        }
        public java.util.List<Long> getStreamTaskIds() {
            return this.streamTaskIds;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount extends TeaModel {
        /**
         * <p>The number of error instances. Valid values: 1 to 10000.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage extends TeaModel {
        /**
         * <p>The percentage of error instances. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate extends TeaModel {
        /**
         * <p>The fluctuation percentage of the task-to-instance transfer. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        /**
         * <p>The fluctuation type of the task-to-instance transfer. Valid values:</p>
         * <ul>
         * <li>abs: absolute value</li>
         * <li>increase: increase</li>
         * <li>decrease: decrease</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Trend")
        public String trend;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate setTrend(String trend) {
            this.trend = trend;
            return this;
        }
        public String getTrend() {
            return this.trend;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout extends TeaModel {
        /**
         * <p>The timeout period, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TimeoutInMinutes")
        public Integer timeoutInMinutes;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout setTimeoutInMinutes(Integer timeoutInMinutes) {
            this.timeoutInMinutes = timeoutInMinutes;
            return this;
        }
        public Integer getTimeoutInMinutes() {
            return this.timeoutInMinutes;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished extends TeaModel {
        /**
         * <p>The deadline for completion, in <code>hh:mm</code> format. Valid values for <code>hh</code>: 0 to 47. Valid values for <code>mm</code>: 0 to 59.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00</p>
         */
        @NameInMap("UnFinishedTime")
        public String unFinishedTime;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished setUnFinishedTime(String unFinishedTime) {
            this.unFinishedTime = unFinishedTime;
            return this;
        }
        public String getUnFinishedTime() {
            return this.unFinishedTime;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension extends TeaModel {
        /**
         * <p>The settings for alerts when a cycle has not finished.</p>
         */
        @NameInMap("CycleUnfinished")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished cycleUnfinished;

        /**
         * <p>The error alert configuration.</p>
         */
        @NameInMap("Error")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError error;

        /**
         * <p>The instance error count alert configuration.</p>
         */
        @NameInMap("InstanceErrorCount")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount instanceErrorCount;

        /**
         * <p>The instance error percentage alert configuration.</p>
         */
        @NameInMap("InstanceErrorPercentage")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage instanceErrorPercentage;

        /**
         * <p>The task-to-instance transfer fluctuation alert configuration.</p>
         */
        @NameInMap("InstanceTransferFluctuate")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate instanceTransferFluctuate;

        /**
         * <p>The timeout alert configuration.</p>
         */
        @NameInMap("Timeout")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout timeout;

        /**
         * <p>The settings for alerts when an instance has not finished.</p>
         */
        @NameInMap("UnFinished")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished unFinished;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setCycleUnfinished(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished cycleUnfinished) {
            this.cycleUnfinished = cycleUnfinished;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionCycleUnfinished getCycleUnfinished() {
            return this.cycleUnfinished;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setError(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError error) {
            this.error = error;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionError getError() {
            return this.error;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setInstanceErrorCount(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount instanceErrorCount) {
            this.instanceErrorCount = instanceErrorCount;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorCount getInstanceErrorCount() {
            return this.instanceErrorCount;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setInstanceErrorPercentage(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage instanceErrorPercentage) {
            this.instanceErrorPercentage = instanceErrorPercentage;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceErrorPercentage getInstanceErrorPercentage() {
            return this.instanceErrorPercentage;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setInstanceTransferFluctuate(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate instanceTransferFluctuate) {
            this.instanceTransferFluctuate = instanceTransferFluctuate;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionInstanceTransferFluctuate getInstanceTransferFluctuate() {
            return this.instanceTransferFluctuate;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setTimeout(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout timeout) {
            this.timeout = timeout;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionTimeout getTimeout() {
            return this.timeout;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension setUnFinished(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished unFinished) {
            this.unFinished = unFinished;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtensionUnFinished getUnFinished() {
            return this.unFinished;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget extends TeaModel {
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
         * <li>Task: node</li>
         * <li>Baseline: baseline</li>
         * <li>Project: workspace</li>
         * <li>BizProcess: business flow</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Task</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget self = new GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget setAllowTasks(java.util.List<Long> allowTasks) {
            this.allowTasks = allowTasks;
            return this;
        }
        public java.util.List<Long> getAllowTasks() {
            return this.allowTasks;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget setIds(java.util.List<Long> ids) {
            this.ids = ids;
            return this;
        }
        public java.util.List<Long> getIds() {
            return this.ids;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRuleTriggerCondition extends TeaModel {
        /**
         * <p>The extension information. This parameter is required for some trigger conditions.</p>
         */
        @NameInMap("Extension")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension extension;

        /**
         * <p>The monitored object.</p>
         */
        @NameInMap("Target")
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget target;

        /**
         * <p>The type of the trigger condition. Valid values:</p>
         * <ul>
         * <li>Finished: the instance is completed</li>
         * <li>UnFinished: the instance is not completed</li>
         * <li>Error: an error occurs on the instance</li>
         * <li>CycleUnfinished: the instance cycle is not completed</li>
         * <li>Timeout: the instance times out</li>
         * <li>InstanceTransferComplete: the task-to-instance transfer is completed</li>
         * <li>InstanceTransferFluctuate: the number of instances fluctuates</li>
         * <li>ExhaustedError: an error still occurs after automatic reruns</li>
         * <li>InstanceKeyword: the error instance contains a keyword</li>
         * <li>InstanceErrorCount: the number of error instances</li>
         * <li>InstanceErrorPercentage: the proportion of error instances </li>
         * <li>ResourceGroupPercentage: the resource group utilization rate</li>
         * <li>ResourceGroupWaitCount: the number of instances waiting for resources in the resource group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Error</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetAlertRuleResponseBodyAlertRuleTriggerCondition build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRuleTriggerCondition self = new GetAlertRuleResponseBodyAlertRuleTriggerCondition();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerCondition setExtension(GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension extension) {
            this.extension = extension;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionExtension getExtension() {
            return this.extension;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerCondition setTarget(GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget target) {
            this.target = target;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerConditionTarget getTarget() {
            return this.target;
        }

        public GetAlertRuleResponseBodyAlertRuleTriggerCondition setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetAlertRuleResponseBodyAlertRule extends TeaModel {
        /**
         * <p>Indicates whether the alert rule is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>The ID of the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>16035</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>error_rule</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The alert notification configuration.</p>
         */
        @NameInMap("Notification")
        public GetAlertRuleResponseBodyAlertRuleNotification notification;

        /**
         * <p>The Alibaba Cloud UID of the owner of the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>279961421580845157</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The conditions that trigger the alert.</p>
         */
        @NameInMap("TriggerCondition")
        public GetAlertRuleResponseBodyAlertRuleTriggerCondition triggerCondition;

        public static GetAlertRuleResponseBodyAlertRule build(java.util.Map<String, ?> map) throws Exception {
            GetAlertRuleResponseBodyAlertRule self = new GetAlertRuleResponseBodyAlertRule();
            return TeaModel.build(map, self);
        }

        public GetAlertRuleResponseBodyAlertRule setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetAlertRuleResponseBodyAlertRule setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public GetAlertRuleResponseBodyAlertRule setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAlertRuleResponseBodyAlertRule setNotification(GetAlertRuleResponseBodyAlertRuleNotification notification) {
            this.notification = notification;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleNotification getNotification() {
            return this.notification;
        }

        public GetAlertRuleResponseBodyAlertRule setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public GetAlertRuleResponseBodyAlertRule setTriggerCondition(GetAlertRuleResponseBodyAlertRuleTriggerCondition triggerCondition) {
            this.triggerCondition = triggerCondition;
            return this;
        }
        public GetAlertRuleResponseBodyAlertRuleTriggerCondition getTriggerCondition() {
            return this.triggerCondition;
        }

    }

}
