// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRulesShrinkRequest extends TeaModel {
    /**
     * <p>The UUID of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>ac36a3f3-25b7-470a-82ba-01278bb6ede0</p>
     */
    @NameInMap("alertRuleId")
    public String alertRuleId;

    /**
     * <p>The business source, which indicates the monitoring type.</p>
     * 
     * <strong>example:</strong>
     * <p>application_insights</p>
     */
    @NameInMap("bizSource")
    public String bizSource;

    /**
     * <p>The data source type used to filter alert rules, such as CMS_BASIC_DS for the CloudMonitor basic monitoring data source or PROMETHEUS_DS for the Prometheus data source.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS_BASIC_DS</p>
     */
    @NameInMap("datasourceType")
    public String datasourceType;

    /**
     * <p>The keyword contained in the display name of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>demo</p>
     */
    @NameInMap("displayNameKeyWord")
    public String displayNameKeyWord;

    /**
     * <p>Specifies whether the alert rule is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The labels used to filter alert rules.</p>
     */
    @NameInMap("labelFilter")
    public String labelFilterShrink;

    /**
     * <p>The maximum number of entries to return.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>2-2f28-415d-ac79-73b40694bc71</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The notification recipients used to filter alert rules.</p>
     */
    @NameInMap("notificationFilter")
    public String notificationFilterShrink;

    /**
     * <p>The ID of the associated notification policy used to filter alert rules. This matches the ID of the first notification policy in the send.notifyStrategies configuration of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>old-strategy</p>
     */
    @NameInMap("notifyStrategyId")
    public String notifyStrategyId;

    /**
     * <p>Specifies whether to filter by the global scope of the monitored resources. A value of true indicates that the alert rule applies to all resources of the specified type in the account and region. A value of false indicates that the alert rule does not apply to all resources. If observeResourceInstanceId is specified, the API queries non-global scopes, and this parameter is overridden to false even if true is passed.</p>
     */
    @NameInMap("observeResourceGlobalScope")
    public Boolean observeResourceGlobalScope;

    /**
     * <p>The monitored resource instance or observation group ID used to filter alert rules. Only non-global rules are returned, and the resource ID list of the rule must contain this ID. For observation groups synchronized from CloudMonitor 1.0, the original group ID is also matched.</p>
     * 
     * <strong>example:</strong>
     * <p>og-61fd2e3d2ef140db</p>
     */
    @NameInMap("observeResourceInstanceId")
    public String observeResourceInstanceId;

    /**
     * <p>The monitored resource or entity type associated with the alert rule, used for filtering. Examples include acs.ecs.instance for ECS instances and apm.service for APM services.</p>
     * 
     * <strong>example:</strong>
     * <p>apm.service</p>
     */
    @NameInMap("observeResourceType")
    public String observeResourceType;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>The tenant partition key used to filter alert rules. The partition key is the QwenCloud UID, which is different from the workspace identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>partition-1</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    /**
     * <p>The alert severity levels configured for the rule, used for filtering. Separate multiple levels with commas (,). The values are case-insensitive, and rules matching any specified level are returned. Valid values: CRITICAL, ERROR, WARNING, and INFO. If this parameter is not specified or is left empty, rules are not filtered by severity level. Unrecognized levels return a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>CRITICAL,ERROR</p>
     */
    @NameInMap("severityLevels")
    public String severityLevels;

    /**
     * <p>The status used to filter alert rules.</p>
     * 
     * <strong>example:</strong>
     * <p>Alarm</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The workspace used to filter alert rules.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-<userId>-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListAlertRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRulesShrinkRequest self = new ListAlertRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertRulesShrinkRequest setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public ListAlertRulesShrinkRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public ListAlertRulesShrinkRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public ListAlertRulesShrinkRequest setDisplayNameKeyWord(String displayNameKeyWord) {
        this.displayNameKeyWord = displayNameKeyWord;
        return this;
    }
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    public ListAlertRulesShrinkRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public ListAlertRulesShrinkRequest setLabelFilterShrink(String labelFilterShrink) {
        this.labelFilterShrink = labelFilterShrink;
        return this;
    }
    public String getLabelFilterShrink() {
        return this.labelFilterShrink;
    }

    public ListAlertRulesShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRulesShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertRulesShrinkRequest setNotificationFilterShrink(String notificationFilterShrink) {
        this.notificationFilterShrink = notificationFilterShrink;
        return this;
    }
    public String getNotificationFilterShrink() {
        return this.notificationFilterShrink;
    }

    public ListAlertRulesShrinkRequest setNotifyStrategyId(String notifyStrategyId) {
        this.notifyStrategyId = notifyStrategyId;
        return this;
    }
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    public ListAlertRulesShrinkRequest setObserveResourceGlobalScope(Boolean observeResourceGlobalScope) {
        this.observeResourceGlobalScope = observeResourceGlobalScope;
        return this;
    }
    public Boolean getObserveResourceGlobalScope() {
        return this.observeResourceGlobalScope;
    }

    public ListAlertRulesShrinkRequest setObserveResourceInstanceId(String observeResourceInstanceId) {
        this.observeResourceInstanceId = observeResourceInstanceId;
        return this;
    }
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    public ListAlertRulesShrinkRequest setObserveResourceType(String observeResourceType) {
        this.observeResourceType = observeResourceType;
        return this;
    }
    public String getObserveResourceType() {
        return this.observeResourceType;
    }

    public ListAlertRulesShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertRulesShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertRulesShrinkRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

    public ListAlertRulesShrinkRequest setSeverityLevels(String severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }
    public String getSeverityLevels() {
        return this.severityLevels;
    }

    public ListAlertRulesShrinkRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListAlertRulesShrinkRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
