// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertHistoriesByFieldsShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the alert rule used to filter alert history records.</p>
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
     * <p>The keyword in the display name of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>High CPU load</p>
     */
    @NameInMap("displayNameKeyWord")
    public String displayNameKeyWord;

    /**
     * <p>The names of the fields used for aggregation. Supported fields:
     * maxLevel, latestLevel, bizSource, status, and workspace.</p>
     */
    @NameInMap("fieldList")
    public String fieldListShrink;

    /**
     * <p>The unique identifier of the alerted object.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1234567890abcdef</p>
     */
    @NameInMap("instanceKey")
    public String instanceKey;

    /**
     * <p>The label filter conditions.</p>
     */
    @NameInMap("labelFilter")
    public String labelFilterShrink;

    /**
     * <p>The latest alert level of the alert history records.</p>
     * 
     * <strong>example:</strong>
     * <p>WARNING</p>
     */
    @NameInMap("latestLevel")
    public String latestLevel;

    /**
     * <p>The maximum alert level of the alert history records.</p>
     * 
     * <strong>example:</strong>
     * <p>CRITICAL</p>
     */
    @NameInMap("maxLevel")
    public String maxLevel;

    /**
     * <p>The notification filter used to filter the alert rule list. Only rules that contain at least one Notification Recipient specified in notifyTargets are included in the result list.</p>
     */
    @NameInMap("notificationFilter")
    public String notificationFilterShrink;

    /**
     * <p>Specifies whether to filter alert history records based on the global monitoring scope. Valid values:</p>
     * <ul>
     * <li>true: Counts only alert history records within the global monitoring scope and ignores observeResourceInstanceId.</li>
     * <li>false: Filters by instance. You must also specify observeResourceInstanceId. When you specify an instance ID, you must explicitly pass this parameter.</li>
     * </ul>
     */
    @NameInMap("observeResourceGlobalScope")
    public Boolean observeResourceGlobalScope;

    /**
     * <p>The IDs of the resource instances used to filter alert history records. Separate multiple IDs with commas (,). When you specify this parameter, you must explicitly specify observeResourceGlobalScope. If observeResourceGlobalScope is set to false, the records are filtered by instance. If observeResourceGlobalScope is set to true, this parameter is ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>demoapp123@demo</p>
     */
    @NameInMap("observeResourceInstanceId")
    public String observeResourceInstanceId;

    /**
     * <p>The type of the observable resource used to filter alert history records. For example, apm.service indicates the application monitoring service.</p>
     * 
     * <strong>example:</strong>
     * <p>apm.service</p>
     */
    @NameInMap("observeResourceType")
    public String observeResourceType;

    /**
     * <p>The start timestamp of the alert start time range, in milliseconds. Example: 1739866071668. If you do not specify this parameter, the default value is 30 days ago.</p>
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
     * <p>The status used to filter alert history records.</p>
     * 
     * <strong>example:</strong>
     * <p>ALARM</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>test2</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CountAlertHistoriesByFieldsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CountAlertHistoriesByFieldsShrinkRequest self = new CountAlertHistoriesByFieldsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CountAlertHistoriesByFieldsShrinkRequest setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setDisplayNameKeyWord(String displayNameKeyWord) {
        this.displayNameKeyWord = displayNameKeyWord;
        return this;
    }
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setFieldListShrink(String fieldListShrink) {
        this.fieldListShrink = fieldListShrink;
        return this;
    }
    public String getFieldListShrink() {
        return this.fieldListShrink;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setInstanceKey(String instanceKey) {
        this.instanceKey = instanceKey;
        return this;
    }
    public String getInstanceKey() {
        return this.instanceKey;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setLabelFilterShrink(String labelFilterShrink) {
        this.labelFilterShrink = labelFilterShrink;
        return this;
    }
    public String getLabelFilterShrink() {
        return this.labelFilterShrink;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setLatestLevel(String latestLevel) {
        this.latestLevel = latestLevel;
        return this;
    }
    public String getLatestLevel() {
        return this.latestLevel;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setMaxLevel(String maxLevel) {
        this.maxLevel = maxLevel;
        return this;
    }
    public String getMaxLevel() {
        return this.maxLevel;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setNotificationFilterShrink(String notificationFilterShrink) {
        this.notificationFilterShrink = notificationFilterShrink;
        return this;
    }
    public String getNotificationFilterShrink() {
        return this.notificationFilterShrink;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setObserveResourceGlobalScope(Boolean observeResourceGlobalScope) {
        this.observeResourceGlobalScope = observeResourceGlobalScope;
        return this;
    }
    public Boolean getObserveResourceGlobalScope() {
        return this.observeResourceGlobalScope;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setObserveResourceInstanceId(String observeResourceInstanceId) {
        this.observeResourceInstanceId = observeResourceInstanceId;
        return this;
    }
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setObserveResourceType(String observeResourceType) {
        this.observeResourceType = observeResourceType;
        return this;
    }
    public String getObserveResourceType() {
        return this.observeResourceType;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setStartTimeFrom(Long startTimeFrom) {
        this.startTimeFrom = startTimeFrom;
        return this;
    }
    public Long getStartTimeFrom() {
        return this.startTimeFrom;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setStartTimeTo(Long startTimeTo) {
        this.startTimeTo = startTimeTo;
        return this;
    }
    public Long getStartTimeTo() {
        return this.startTimeTo;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CountAlertHistoriesByFieldsShrinkRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
