// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertHistoriesByTimeShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the alert rule used to filter the history of a specific rule.</p>
     * 
     * <strong>example:</strong>
     * <p>rule-abc123</p>
     */
    @NameInMap("alertRuleId")
    public String alertRuleId;

    /**
     * <p>The business source, such as CI for CloudInsight.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("bizSource")
    public String bizSource;

    /**
     * <p>The keyword used to filter the display name of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>Monitoring topic</p>
     */
    @NameInMap("displayNameKeyWord")
    public String displayNameKeyWord;

    /**
     * <p>The unique identifier of the alert object.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1234567890abcdef</p>
     */
    @NameInMap("instanceKey")
    public String instanceKey;

    /**
     * <p>The statistical time interval, in seconds. Default value: 300.</p>
     * 
     * <strong>example:</strong>
     * <p>300</p>
     */
    @NameInMap("interval")
    public Integer interval;

    /**
     * <p>The label filter conditions.</p>
     */
    @NameInMap("labelFilter")
    public String labelFilterShrink;

    /**
     * <p>The latest alert level of the alert records.</p>
     * 
     * <strong>example:</strong>
     * <p>WARNING</p>
     */
    @NameInMap("latestLevel")
    public String latestLevel;

    /**
     * <p>The maximum alert level of the alert records.</p>
     * 
     * <strong>example:</strong>
     * <p>CRITICAL</p>
     */
    @NameInMap("maxLevel")
    public String maxLevel;

    /**
     * <p>The filter used for the alert rule list. Only rules that contain at least one Notification Recipient specified in notifyTargets are included in the result list.</p>
     */
    @NameInMap("notificationFilter")
    public String notificationFilterShrink;

    /**
     * <p>The filtering method for the monitored resource scope. If you set this parameter to <code>true</code>, only alert records in the global monitoring scope are counted, and instance IDs are ignored. If you set this parameter to <code>false</code>, alert records are filtered by instance ID. In this case, you must also specify <code>observeResourceInstanceId</code>. Alert records triggered by global rules that meet the instance conditions are also counted.</p>
     */
    @NameInMap("observeResourceGlobalScope")
    public Boolean observeResourceGlobalScope;

    /**
     * <p>The ID of the monitored resource instance used to filter the alert history. Separate multiple IDs with commas (,). The system matches any of the specified instances. When you specify instance IDs, you must explicitly specify <code>observeResourceGlobalScope</code>. If <code>observeResourceGlobalScope</code> is set to <code>false</code>, the system filters by instance. If it is set to <code>true</code>, the system ignores the instance IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>demoapp001@demo</p>
     */
    @NameInMap("observeResourceInstanceId")
    public String observeResourceInstanceId;

    /**
     * <p>The identifier of the monitored resource type used to filter the alert history. For example, <code>apm.service</code> indicates the application monitoring service.</p>
     * 
     * <strong>example:</strong>
     * <p>apm.service</p>
     */
    @NameInMap("observeResourceType")
    public String observeResourceType;

    /**
     * <p>The start timestamp of the alert start time range, in milliseconds. Example: 1739866071668. If you do not specify this parameter, the default value is the time one hour ago.</p>
     * 
     * <strong>example:</strong>
     * <p>1739866071668</p>
     */
    @NameInMap("startTimeFrom")
    public Long startTimeFrom;

    /**
     * <p>The end timestamp of the alert start time range, in milliseconds. Example: 1739866071668. If you do not specify this parameter, the default value is the current time.</p>
     * 
     * <strong>example:</strong>
     * <p>1739866071668</p>
     */
    @NameInMap("startTimeTo")
    public Long startTimeTo;

    /**
     * <p>The status used to filter the alert history.</p>
     * 
     * <strong>example:</strong>
     * <p>OK</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The name of the sub-grouping query field. If you specify this parameter, you can group and count the results by this field.</p>
     * 
     * <strong>example:</strong>
     * <p>level</p>
     */
    @NameInMap("subGroupByField")
    public String subGroupByField;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CountAlertHistoriesByTimeShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CountAlertHistoriesByTimeShrinkRequest self = new CountAlertHistoriesByTimeShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CountAlertHistoriesByTimeShrinkRequest setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public CountAlertHistoriesByTimeShrinkRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public CountAlertHistoriesByTimeShrinkRequest setDisplayNameKeyWord(String displayNameKeyWord) {
        this.displayNameKeyWord = displayNameKeyWord;
        return this;
    }
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    public CountAlertHistoriesByTimeShrinkRequest setInstanceKey(String instanceKey) {
        this.instanceKey = instanceKey;
        return this;
    }
    public String getInstanceKey() {
        return this.instanceKey;
    }

    public CountAlertHistoriesByTimeShrinkRequest setInterval(Integer interval) {
        this.interval = interval;
        return this;
    }
    public Integer getInterval() {
        return this.interval;
    }

    public CountAlertHistoriesByTimeShrinkRequest setLabelFilterShrink(String labelFilterShrink) {
        this.labelFilterShrink = labelFilterShrink;
        return this;
    }
    public String getLabelFilterShrink() {
        return this.labelFilterShrink;
    }

    public CountAlertHistoriesByTimeShrinkRequest setLatestLevel(String latestLevel) {
        this.latestLevel = latestLevel;
        return this;
    }
    public String getLatestLevel() {
        return this.latestLevel;
    }

    public CountAlertHistoriesByTimeShrinkRequest setMaxLevel(String maxLevel) {
        this.maxLevel = maxLevel;
        return this;
    }
    public String getMaxLevel() {
        return this.maxLevel;
    }

    public CountAlertHistoriesByTimeShrinkRequest setNotificationFilterShrink(String notificationFilterShrink) {
        this.notificationFilterShrink = notificationFilterShrink;
        return this;
    }
    public String getNotificationFilterShrink() {
        return this.notificationFilterShrink;
    }

    public CountAlertHistoriesByTimeShrinkRequest setObserveResourceGlobalScope(Boolean observeResourceGlobalScope) {
        this.observeResourceGlobalScope = observeResourceGlobalScope;
        return this;
    }
    public Boolean getObserveResourceGlobalScope() {
        return this.observeResourceGlobalScope;
    }

    public CountAlertHistoriesByTimeShrinkRequest setObserveResourceInstanceId(String observeResourceInstanceId) {
        this.observeResourceInstanceId = observeResourceInstanceId;
        return this;
    }
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    public CountAlertHistoriesByTimeShrinkRequest setObserveResourceType(String observeResourceType) {
        this.observeResourceType = observeResourceType;
        return this;
    }
    public String getObserveResourceType() {
        return this.observeResourceType;
    }

    public CountAlertHistoriesByTimeShrinkRequest setStartTimeFrom(Long startTimeFrom) {
        this.startTimeFrom = startTimeFrom;
        return this;
    }
    public Long getStartTimeFrom() {
        return this.startTimeFrom;
    }

    public CountAlertHistoriesByTimeShrinkRequest setStartTimeTo(Long startTimeTo) {
        this.startTimeTo = startTimeTo;
        return this;
    }
    public Long getStartTimeTo() {
        return this.startTimeTo;
    }

    public CountAlertHistoriesByTimeShrinkRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CountAlertHistoriesByTimeShrinkRequest setSubGroupByField(String subGroupByField) {
        this.subGroupByField = subGroupByField;
        return this;
    }
    public String getSubGroupByField() {
        return this.subGroupByField;
    }

    public CountAlertHistoriesByTimeShrinkRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
