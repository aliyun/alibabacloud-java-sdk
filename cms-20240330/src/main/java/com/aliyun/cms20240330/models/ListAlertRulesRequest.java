// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRulesRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>ac36a3f3-25b7-470a-82ba-01278bb6ede0</p>
     */
    @NameInMap("alertRuleId")
    public String alertRuleId;

    /**
     * <strong>example:</strong>
     * <p>application_insights</p>
     */
    @NameInMap("bizSource")
    public String bizSource;

    /**
     * <strong>example:</strong>
     * <p>CMS_BASIC_DS</p>
     */
    @NameInMap("datasourceType")
    public String datasourceType;

    /**
     * <strong>example:</strong>
     * <p>demo</p>
     */
    @NameInMap("displayNameKeyWord")
    public String displayNameKeyWord;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    @NameInMap("labelFilter")
    public AlertRuleLabelFilter labelFilter;

    /**
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <strong>example:</strong>
     * <p>2-2f28-415d-ac79-73b40694bc71</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    @NameInMap("notificationFilter")
    public AlertRuleNotificationFilter notificationFilter;

    /**
     * <strong>example:</strong>
     * <p>old-strategy</p>
     */
    @NameInMap("notifyStrategyId")
    public String notifyStrategyId;

    @NameInMap("observeResourceGlobalScope")
    public Boolean observeResourceGlobalScope;

    /**
     * <strong>example:</strong>
     * <p>og-61fd2e3d2ef140db</p>
     */
    @NameInMap("observeResourceInstanceId")
    public String observeResourceInstanceId;

    /**
     * <strong>example:</strong>
     * <p>apm.service</p>
     */
    @NameInMap("observeResourceType")
    public String observeResourceType;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <strong>example:</strong>
     * <p>partition-1</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    /**
     * <strong>example:</strong>
     * <p>CRITICAL,ERROR</p>
     */
    @NameInMap("severityLevels")
    public String severityLevels;

    /**
     * <strong>example:</strong>
     * <p>Alarm</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <strong>example:</strong>
     * <p>default-cms-<userId>-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListAlertRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRulesRequest self = new ListAlertRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertRulesRequest setAlertRuleId(String alertRuleId) {
        this.alertRuleId = alertRuleId;
        return this;
    }
    public String getAlertRuleId() {
        return this.alertRuleId;
    }

    public ListAlertRulesRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public ListAlertRulesRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public ListAlertRulesRequest setDisplayNameKeyWord(String displayNameKeyWord) {
        this.displayNameKeyWord = displayNameKeyWord;
        return this;
    }
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    public ListAlertRulesRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public ListAlertRulesRequest setLabelFilter(AlertRuleLabelFilter labelFilter) {
        this.labelFilter = labelFilter;
        return this;
    }
    public AlertRuleLabelFilter getLabelFilter() {
        return this.labelFilter;
    }

    public ListAlertRulesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRulesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertRulesRequest setNotificationFilter(AlertRuleNotificationFilter notificationFilter) {
        this.notificationFilter = notificationFilter;
        return this;
    }
    public AlertRuleNotificationFilter getNotificationFilter() {
        return this.notificationFilter;
    }

    public ListAlertRulesRequest setNotifyStrategyId(String notifyStrategyId) {
        this.notifyStrategyId = notifyStrategyId;
        return this;
    }
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    public ListAlertRulesRequest setObserveResourceGlobalScope(Boolean observeResourceGlobalScope) {
        this.observeResourceGlobalScope = observeResourceGlobalScope;
        return this;
    }
    public Boolean getObserveResourceGlobalScope() {
        return this.observeResourceGlobalScope;
    }

    public ListAlertRulesRequest setObserveResourceInstanceId(String observeResourceInstanceId) {
        this.observeResourceInstanceId = observeResourceInstanceId;
        return this;
    }
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    public ListAlertRulesRequest setObserveResourceType(String observeResourceType) {
        this.observeResourceType = observeResourceType;
        return this;
    }
    public String getObserveResourceType() {
        return this.observeResourceType;
    }

    public ListAlertRulesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertRulesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertRulesRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

    public ListAlertRulesRequest setSeverityLevels(String severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }
    public String getSeverityLevels() {
        return this.severityLevels;
    }

    public ListAlertRulesRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListAlertRulesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
