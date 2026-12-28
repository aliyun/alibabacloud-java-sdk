// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountAlertRulesByFieldsRequest extends TeaModel {
    /**
     * <p>The business source (monitoring type). The valid values are the same as the app codes of CloudMonitor 2.0.</p>
     * 
     * <strong>example:</strong>
     * <p>CMS_ENT</p>
     */
    @NameInMap("bizSource")
    public String bizSource;

    /**
     * <p>Filters alert rules by data source type. For example, <code>ENTITY_DS</code> indicates an entity data source.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTITY_DS</p>
     */
    @NameInMap("datasourceType")
    public String datasourceType;

    /**
     * <p>The keyword contained in the display name of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>Container</p>
     */
    @NameInMap("displayNameKeyWord")
    public String displayNameKeyWord;

    /**
     * <p>The enabled status of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The names of the fields used for aggregation. Valid values: status, level, workspace, enabled, and bizSource.</p>
     */
    @NameInMap("fieldList")
    public java.util.List<String> fieldList;

    /**
     * <p>The tag filter conditions for rules.</p>
     */
    @NameInMap("labelFilter")
    public AlertRuleLabelFilter labelFilter;

    /**
     * <p>The filter list for notification recipients.</p>
     */
    @NameInMap("notificationFilter")
    public AlertRuleNotificationFilter notificationFilter;

    /**
     * <p>Filters alert rules by the scope of monitored resources. A value of <code>true</code> includes only rules that monitor all resources. A value of <code>false</code> includes only rules that monitor specified resources, and you must also specify <code>observeResourceInstanceId</code>. If <code>observeResourceInstanceId</code> is specified, this parameter is processed as <code>false</code>.</p>
     */
    @NameInMap("observeResourceGlobalScope")
    public Boolean observeResourceGlobalScope;

    /**
     * <p>Filters alert rules by resource instance ID. If specified, only rules that do not monitor all resources and include this ID in the monitored resource list are included in the statistics.</p>
     * 
     * <strong>example:</strong>
     * <p>pc-j6ca1b2c3d4e5f6g7</p>
     */
    @NameInMap("observeResourceInstanceId")
    public String observeResourceInstanceId;

    /**
     * <p>Filters alert rules by the type of monitored resources. For example, <code>acs.polardb.cluster</code> indicates a PolarDB cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>acs.polardb.cluster</p>
     */
    @NameInMap("observeResourceType")
    public String observeResourceType;

    /**
     * <p>Filters alert rules by the configured severity levels. Valid values: <code>CRITICAL</code>, <code>ERROR</code>, <code>WARNING</code>, and <code>INFO</code>. Separate multiple levels with commas (<code>,</code>). Rules that match any of the specified levels are included in the statistics.</p>
     * 
     * <strong>example:</strong>
     * <p>CRITICAL,ERROR</p>
     */
    @NameInMap("severityLevels")
    public String severityLevels;

    /**
     * <p>The status used to filter alert rules. Valid values: OK, ALARM, and NODATA.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CountAlertRulesByFieldsRequest build(java.util.Map<String, ?> map) throws Exception {
        CountAlertRulesByFieldsRequest self = new CountAlertRulesByFieldsRequest();
        return TeaModel.build(map, self);
    }

    public CountAlertRulesByFieldsRequest setBizSource(String bizSource) {
        this.bizSource = bizSource;
        return this;
    }
    public String getBizSource() {
        return this.bizSource;
    }

    public CountAlertRulesByFieldsRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public CountAlertRulesByFieldsRequest setDisplayNameKeyWord(String displayNameKeyWord) {
        this.displayNameKeyWord = displayNameKeyWord;
        return this;
    }
    public String getDisplayNameKeyWord() {
        return this.displayNameKeyWord;
    }

    public CountAlertRulesByFieldsRequest setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public CountAlertRulesByFieldsRequest setFieldList(java.util.List<String> fieldList) {
        this.fieldList = fieldList;
        return this;
    }
    public java.util.List<String> getFieldList() {
        return this.fieldList;
    }

    public CountAlertRulesByFieldsRequest setLabelFilter(AlertRuleLabelFilter labelFilter) {
        this.labelFilter = labelFilter;
        return this;
    }
    public AlertRuleLabelFilter getLabelFilter() {
        return this.labelFilter;
    }

    public CountAlertRulesByFieldsRequest setNotificationFilter(AlertRuleNotificationFilter notificationFilter) {
        this.notificationFilter = notificationFilter;
        return this;
    }
    public AlertRuleNotificationFilter getNotificationFilter() {
        return this.notificationFilter;
    }

    public CountAlertRulesByFieldsRequest setObserveResourceGlobalScope(Boolean observeResourceGlobalScope) {
        this.observeResourceGlobalScope = observeResourceGlobalScope;
        return this;
    }
    public Boolean getObserveResourceGlobalScope() {
        return this.observeResourceGlobalScope;
    }

    public CountAlertRulesByFieldsRequest setObserveResourceInstanceId(String observeResourceInstanceId) {
        this.observeResourceInstanceId = observeResourceInstanceId;
        return this;
    }
    public String getObserveResourceInstanceId() {
        return this.observeResourceInstanceId;
    }

    public CountAlertRulesByFieldsRequest setObserveResourceType(String observeResourceType) {
        this.observeResourceType = observeResourceType;
        return this;
    }
    public String getObserveResourceType() {
        return this.observeResourceType;
    }

    public CountAlertRulesByFieldsRequest setSeverityLevels(String severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }
    public String getSeverityLevels() {
        return this.severityLevels;
    }

    public CountAlertRulesByFieldsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public CountAlertRulesByFieldsRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
