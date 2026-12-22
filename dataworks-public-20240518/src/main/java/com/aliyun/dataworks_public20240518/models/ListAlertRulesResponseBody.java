// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PagingInfo")
    public ListAlertRulesResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID. You can use this ID to locate logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A6C6B486-E3A2-5D52-9E76-D938048****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRulesResponseBody self = new ListAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertRulesResponseBody setPagingInfo(ListAlertRulesResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListAlertRulesResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime extends TeaModel {
        /**
         * <p>The cycle ID. Valid values: 1 to 288.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CycleId")
        public Integer cycleId;

        /**
         * <p>The time for triggering an unfinished-cycle alert, in hh:mm format. Valid values for hh: 0 to 47. Valid values for mm: 0 to 59.</p>
         * 
         * <strong>example:</strong>
         * <p>01:00</p>
         */
        @NameInMap("Time")
        public String time;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime setCycleId(Integer cycleId) {
            this.cycleId = cycleId;
            return this;
        }
        public Integer getCycleId() {
            return this.cycleId;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished extends TeaModel {
        /**
         * <p>The list of cycle and time configurations.</p>
         */
        @NameInMap("CycleAndTime")
        public java.util.List<ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime> cycleAndTime;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished setCycleAndTime(java.util.List<ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime> cycleAndTime) {
            this.cycleAndTime = cycleAndTime;
            return this;
        }
        public java.util.List<ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinishedCycleAndTime> getCycleAndTime() {
            return this.cycleAndTime;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError extends TeaModel {
        /**
         * <p>Specifies whether to generate an alert when an offline task is automatically rerun due to a failure.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("AutoRerunAlertEnabled")
        public Boolean autoRerunAlertEnabled;

        /**
         * <p>The IDs of the real-time computing tasks to be monitored.</p>
         */
        @NameInMap("StreamTaskIds")
        public java.util.List<Long> streamTaskIds;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError setAutoRerunAlertEnabled(Boolean autoRerunAlertEnabled) {
            this.autoRerunAlertEnabled = autoRerunAlertEnabled;
            return this;
        }
        public Boolean getAutoRerunAlertEnabled() {
            return this.autoRerunAlertEnabled;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError setStreamTaskIds(java.util.List<Long> streamTaskIds) {
            this.streamTaskIds = streamTaskIds;
            return this;
        }
        public java.util.List<Long> getStreamTaskIds() {
            return this.streamTaskIds;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount extends TeaModel {
        /**
         * <p>The number of failed task instances. Valid values: 1 to 10000.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage extends TeaModel {
        /**
         * <p>The percentage of failed instances. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate extends TeaModel {
        /**
         * <p>The percentage of the task-to-instance transfer count fluctuation. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Percentage")
        public Integer percentage;

        /**
         * <p>The type of the task-to-instance transfer count fluctuation. Valid values:</p>
         * <ul>
         * <li>abs: absolute value</li>
         * <li>increase: increase</li>
         * <li>decrease: decrease</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>abs</p>
         */
        @NameInMap("Trend")
        public String trend;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate setPercentage(Integer percentage) {
            this.percentage = percentage;
            return this;
        }
        public Integer getPercentage() {
            return this.percentage;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate setTrend(String trend) {
            this.trend = trend;
            return this;
        }
        public String getTrend() {
            return this.trend;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout extends TeaModel {
        /**
         * <p>The timeout period, in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("TimeoutInMinutes")
        public Integer timeoutInMinutes;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout setTimeoutInMinutes(Integer timeoutInMinutes) {
            this.timeoutInMinutes = timeoutInMinutes;
            return this;
        }
        public Integer getTimeoutInMinutes() {
            return this.timeoutInMinutes;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished extends TeaModel {
        /**
         * <p>The time for triggering an unfinished-instance alert, in hh:mm format. Valid values for hh: 0 to 47. Valid values for mm: 0 to 59.</p>
         * 
         * <strong>example:</strong>
         * <p>12:00</p>
         */
        @NameInMap("UnFinishedTime")
        public String unFinishedTime;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished setUnFinishedTime(String unFinishedTime) {
            this.unFinishedTime = unFinishedTime;
            return this;
        }
        public String getUnFinishedTime() {
            return this.unFinishedTime;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension extends TeaModel {
        /**
         * <p>The alert configuration for unfinished cycles.</p>
         */
        @NameInMap("CycleUnfinished")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished cycleUnfinished;

        /**
         * <p>The error alert configuration.</p>
         */
        @NameInMap("Error")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError error;

        /**
         * <p>The alert configuration for the number of failed task instances.</p>
         */
        @NameInMap("InstanceErrorCount")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount instanceErrorCount;

        /**
         * <p>The alert configuration for the percentage of failed task instances.</p>
         */
        @NameInMap("InstanceErrorPercentage")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage instanceErrorPercentage;

        /**
         * <p>The task-to-instance transfer count fluctuation alert configuration.</p>
         */
        @NameInMap("InstanceTransferFluctuate")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate instanceTransferFluctuate;

        /**
         * <p>The timeout alert configuration.</p>
         */
        @NameInMap("Timeout")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout timeout;

        /**
         * <p>The alert configuration for unfinished instances.</p>
         */
        @NameInMap("UnFinished")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished unFinished;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setCycleUnfinished(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished cycleUnfinished) {
            this.cycleUnfinished = cycleUnfinished;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionCycleUnfinished getCycleUnfinished() {
            return this.cycleUnfinished;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setError(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError error) {
            this.error = error;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionError getError() {
            return this.error;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setInstanceErrorCount(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount instanceErrorCount) {
            this.instanceErrorCount = instanceErrorCount;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorCount getInstanceErrorCount() {
            return this.instanceErrorCount;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setInstanceErrorPercentage(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage instanceErrorPercentage) {
            this.instanceErrorPercentage = instanceErrorPercentage;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceErrorPercentage getInstanceErrorPercentage() {
            return this.instanceErrorPercentage;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setInstanceTransferFluctuate(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate instanceTransferFluctuate) {
            this.instanceTransferFluctuate = instanceTransferFluctuate;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionInstanceTransferFluctuate getInstanceTransferFluctuate() {
            return this.instanceTransferFluctuate;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setTimeout(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout timeout) {
            this.timeout = timeout;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionTimeout getTimeout() {
            return this.timeout;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension setUnFinished(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished unFinished) {
            this.unFinished = unFinished;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtensionUnFinished getUnFinished() {
            return this.unFinished;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget extends TeaModel {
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
         * <li>BizProcess: business process</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Task</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget setAllowTasks(java.util.List<Long> allowTasks) {
            this.allowTasks = allowTasks;
            return this;
        }
        public java.util.List<Long> getAllowTasks() {
            return this.allowTasks;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget setIds(java.util.List<Long> ids) {
            this.ids = ids;
            return this;
        }
        public java.util.List<Long> getIds() {
            return this.ids;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition extends TeaModel {
        /**
         * <p>The extension information. Some trigger conditions require configuration.</p>
         */
        @NameInMap("Extension")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension extension;

        /**
         * <p>The monitored object.</p>
         */
        @NameInMap("Target")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget target;

        /**
         * <p>The alert trigger type. Valid values:</p>
         * <ul>
         * <li>Finished: instance completed</li>
         * <li>UnFinished: instance not completed</li>
         * <li>Error: instance failed</li>
         * <li>CycleUnfinished: instance cycle not completed</li>
         * <li>Timeout: instance timeout</li>
         * <li>InstanceTransferComplete: task-to-instance transfer completed</li>
         * <li>InstanceTransferFluctuate: instance count fluctuation</li>
         * <li>ExhaustedError: error persists after automatic reruns</li>
         * <li>InstanceKeyword: failed instance contains a keyword</li>
         * <li>InstanceErrorCount: number of failed instances</li>
         * <li>InstanceErrorPercentage: percentage of failed instances</li>
         * <li>ResourceGroupPercentage: resource group utilization rate</li>
         * <li>ResourceGroupWaitCount: number of instances waiting for resources in the resource group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Error</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition self = new ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition setExtension(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension extension) {
            this.extension = extension;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionExtension getExtension() {
            return this.extension;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition setTarget(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget target) {
            this.target = target;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerConditionTarget getTarget() {
            return this.target;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfoAlertRules extends TeaModel {
        /**
         * <p>Specifies whether the alert rule is enabled.</p>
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
         * <p>22125</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The name of the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>error_test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The Alibaba Cloud UID of the owner of the custom rule.</p>
         * 
         * <strong>example:</strong>
         * <p>1933790683****</p>
         */
        @NameInMap("Owner")
        public String owner;

        /**
         * <p>The condition that triggers the alert.</p>
         */
        @NameInMap("TriggerCondition")
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition triggerCondition;

        public static ListAlertRulesResponseBodyPagingInfoAlertRules build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfoAlertRules self = new ListAlertRulesResponseBodyPagingInfoAlertRules();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRules setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRules setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRules setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRules setOwner(String owner) {
            this.owner = owner;
            return this;
        }
        public String getOwner() {
            return this.owner;
        }

        public ListAlertRulesResponseBodyPagingInfoAlertRules setTriggerCondition(ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition triggerCondition) {
            this.triggerCondition = triggerCondition;
            return this;
        }
        public ListAlertRulesResponseBodyPagingInfoAlertRulesTriggerCondition getTriggerCondition() {
            return this.triggerCondition;
        }

    }

    public static class ListAlertRulesResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The list of alert rules that meet the query conditions. You can pass the <code>Id</code> of a list item to the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetAlertRule">GetAlertRule</a> operation to query details such as the notification configuration.</p>
         */
        @NameInMap("AlertRules")
        public java.util.List<ListAlertRulesResponseBodyPagingInfoAlertRules> alertRules;

        /**
         * <p>The page number of the requested data.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Integer pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of alert rules that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAlertRulesResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyPagingInfo self = new ListAlertRulesResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyPagingInfo setAlertRules(java.util.List<ListAlertRulesResponseBodyPagingInfoAlertRules> alertRules) {
            this.alertRules = alertRules;
            return this;
        }
        public java.util.List<ListAlertRulesResponseBodyPagingInfoAlertRules> getAlertRules() {
            return this.alertRules;
        }

        public ListAlertRulesResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListAlertRulesResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListAlertRulesResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
