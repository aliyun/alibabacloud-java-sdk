// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRulesResponseBody extends TeaModel {
    /**
     * <p>The list of alert rules that meet the query conditions.</p>
     */
    @NameInMap("data")
    public java.util.List<ListAlertRulesResponseBodyData> data;

    /**
     * <p>The maximum number of results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>2-ba4d-4b9f-aa24-dcb067a30f1c</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The page number. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A7488E71-8287-5C58-8CB6-7C6758750D9A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of alert rules that meet the conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>81</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListAlertRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRulesResponseBody self = new ListAlertRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertRulesResponseBody setData(java.util.List<ListAlertRulesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAlertRulesResponseBodyData> getData() {
        return this.data;
    }

    public ListAlertRulesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRulesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertRulesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListAlertRulesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListAlertRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertRulesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAlertRulesResponseBodyData extends TeaModel {
        /**
         * <p>The unique ID of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>b3af7daa-7545-4975-a077-81d7f65f299f</p>
         */
        @NameInMap("alertRuleId")
        public String alertRuleId;

        /**
         * <p>The annotations.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;message&quot;:&quot;Node instance {{ $tags.instanceId }}, current memory usage is  {{ printf &quot;%.2f&quot; $value }}%.&quot;}</p>
         */
        @NameInMap("annotations")
        public java.util.Map<String, String> annotations;

        /**
         * <p>The business source, which indicates the monitoring type and serves as the business source identifier for the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>log_audit</p>
         */
        @NameInMap("bizSource")
        public String bizSource;

        /**
         * <p>The alert condition.</p>
         */
        @NameInMap("condition")
        public AlertRuleCondition condition;

        /**
         * <p>A read-only property that indicates the caller who created the rule if it was not manually created by a user, such as rules from automatic creation in the integration center.</p>
         * 
         * <strong>example:</strong>
         * <p>integrationCenter</p>
         */
        @NameInMap("createdBy")
        public String createdBy;

        /**
         * <p>The datasource config.</p>
         */
        @NameInMap("datasource")
        public AlertRuleDataSource datasource;

        /**
         * <p>The data source type of the alert rule, which is the same as datasource.type. Examples include CMS_BASIC_DS for the CloudMonitor basic monitoring data source and PROMETHEUS_DS for the Prometheus data source.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS_BASIC_DS</p>
         */
        @NameInMap("datasourceType")
        public String datasourceType;

        /**
         * <p>The display name.</p>
         * 
         * <strong>example:</strong>
         * <p>Cluster Pod CrashLooping exception</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>Specifies whether the alert rule is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1751608363000</p>
         */
        @NameInMap("gmtCreate")
        public Long gmtCreate;

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>1751608363000</p>
         */
        @NameInMap("gmtModified")
        public Long gmtModified;

        /**
         * <p>The alert check interval, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("interval")
        public Long interval;

        /**
         * <p>The labels of the alert rule, which are active and can be used to filter rules or alert events generated by this rule.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;team&quot;:&quot;system&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <p>The alert level.</p>
         * 
         * <strong>example:</strong>
         * <p>INFO</p>
         */
        @NameInMap("level")
        public String level;

        /**
         * <p>The notification message content of the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>The number of zombie child processes for process {{$tags.comm}} [Username: {{$tags.user}}, PID: {{$tags.pid}}] running on instance {{$tags.instanceId}} is greater than 128. Current value: {{ printf &quot;%.0f&quot; $value }}</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Specifies whether the alert rule applies to all resources of the specified type in the account and region. A value of true indicates a global scope, and false indicates a non-global scope. This field does not indicate whether the rule is enabled; the enabled status is represented by the enabled field.</p>
         */
        @NameInMap("observeResourceGlobalScope")
        public Boolean observeResourceGlobalScope;

        /**
         * <p>The list of monitored resource IDs associated with the alert rule, represented as a comma-separated string rather than a JSON array. Depending on the resource type, this may include APM service IDs, instance IDs, monitoring task IDs, bucket names, or group IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>app-1,app-2</p>
         */
        @NameInMap("observeResourceList")
        public String observeResourceList;

        /**
         * <p>The monitored resource or entity type associated with the alert rule, such as acs.ecs.instance for ECS instances or apm.service for APM services.</p>
         * 
         * <strong>example:</strong>
         * <p>apm.service</p>
         */
        @NameInMap("observeResourceType")
        public String observeResourceType;

        /**
         * <p>The alert query configuration.</p>
         */
        @NameInMap("query")
        public AlertRuleQuery query;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The alert sending configuration.</p>
         */
        @NameInMap("send")
        public AlertRuleSend send;

        /**
         * <p>The bitmap of alert severity levels configured for the rule, not a single level number or the currently triggered level. CRITICAL, ERROR, WARNING, and INFO correspond to bit values 1, 2, 4, and 8, respectively. Multiple levels are combined using bitwise OR. For example, 3 indicates that both CRITICAL and ERROR are configured. The levels are preferentially extracted from the alert condition; if unavailable, the outermost level of the rule is used.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("severityFlags")
        public Integer severityFlags;

        /**
         * <p>The current alert status of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The workspace identifier to which the alert rule belongs. The business source is represented by bizSource, which is different from the workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-<userId>-cn-hangzhou</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static ListAlertRulesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRulesResponseBodyData self = new ListAlertRulesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAlertRulesResponseBodyData setAlertRuleId(String alertRuleId) {
            this.alertRuleId = alertRuleId;
            return this;
        }
        public String getAlertRuleId() {
            return this.alertRuleId;
        }

        public ListAlertRulesResponseBodyData setAnnotations(java.util.Map<String, String> annotations) {
            this.annotations = annotations;
            return this;
        }
        public java.util.Map<String, String> getAnnotations() {
            return this.annotations;
        }

        public ListAlertRulesResponseBodyData setBizSource(String bizSource) {
            this.bizSource = bizSource;
            return this;
        }
        public String getBizSource() {
            return this.bizSource;
        }

        public ListAlertRulesResponseBodyData setCondition(AlertRuleCondition condition) {
            this.condition = condition;
            return this;
        }
        public AlertRuleCondition getCondition() {
            return this.condition;
        }

        public ListAlertRulesResponseBodyData setCreatedBy(String createdBy) {
            this.createdBy = createdBy;
            return this;
        }
        public String getCreatedBy() {
            return this.createdBy;
        }

        public ListAlertRulesResponseBodyData setDatasource(AlertRuleDataSource datasource) {
            this.datasource = datasource;
            return this;
        }
        public AlertRuleDataSource getDatasource() {
            return this.datasource;
        }

        public ListAlertRulesResponseBodyData setDatasourceType(String datasourceType) {
            this.datasourceType = datasourceType;
            return this;
        }
        public String getDatasourceType() {
            return this.datasourceType;
        }

        public ListAlertRulesResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListAlertRulesResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListAlertRulesResponseBodyData setGmtCreate(Long gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        public ListAlertRulesResponseBodyData setGmtModified(Long gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public Long getGmtModified() {
            return this.gmtModified;
        }

        public ListAlertRulesResponseBodyData setInterval(Long interval) {
            this.interval = interval;
            return this;
        }
        public Long getInterval() {
            return this.interval;
        }

        public ListAlertRulesResponseBodyData setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public ListAlertRulesResponseBodyData setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public ListAlertRulesResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ListAlertRulesResponseBodyData setObserveResourceGlobalScope(Boolean observeResourceGlobalScope) {
            this.observeResourceGlobalScope = observeResourceGlobalScope;
            return this;
        }
        public Boolean getObserveResourceGlobalScope() {
            return this.observeResourceGlobalScope;
        }

        public ListAlertRulesResponseBodyData setObserveResourceList(String observeResourceList) {
            this.observeResourceList = observeResourceList;
            return this;
        }
        public String getObserveResourceList() {
            return this.observeResourceList;
        }

        public ListAlertRulesResponseBodyData setObserveResourceType(String observeResourceType) {
            this.observeResourceType = observeResourceType;
            return this;
        }
        public String getObserveResourceType() {
            return this.observeResourceType;
        }

        public ListAlertRulesResponseBodyData setQuery(AlertRuleQuery query) {
            this.query = query;
            return this;
        }
        public AlertRuleQuery getQuery() {
            return this.query;
        }

        public ListAlertRulesResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListAlertRulesResponseBodyData setSend(AlertRuleSend send) {
            this.send = send;
            return this;
        }
        public AlertRuleSend getSend() {
            return this.send;
        }

        public ListAlertRulesResponseBodyData setSeverityFlags(Integer severityFlags) {
            this.severityFlags = severityFlags;
            return this;
        }
        public Integer getSeverityFlags() {
            return this.severityFlags;
        }

        public ListAlertRulesResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListAlertRulesResponseBodyData setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
