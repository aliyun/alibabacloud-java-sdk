// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRulesResponseBody extends TeaModel {
    @NameInMap("data")
    public java.util.List<ListAlertRulesResponseBodyData> data;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <strong>example:</strong>
     * <p>2-ba4d-4b9f-aa24-dcb067a30f1c</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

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
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A7488E71-8287-5C58-8CB6-7C6758750D9A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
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
         * <strong>example:</strong>
         * <p>b3af7daa-7545-4975-a077-81d7f65f299f</p>
         */
        @NameInMap("alertRuleId")
        public String alertRuleId;

        @NameInMap("annotations")
        public java.util.Map<String, String> annotations;

        /**
         * <strong>example:</strong>
         * <p>log_audit</p>
         */
        @NameInMap("bizSource")
        public String bizSource;

        @NameInMap("condition")
        public AlertRuleCondition condition;

        /**
         * <strong>example:</strong>
         * <p>integrationCenter</p>
         */
        @NameInMap("createdBy")
        public String createdBy;

        @NameInMap("datasource")
        public AlertRuleDataSource datasource;

        /**
         * <strong>example:</strong>
         * <p>CMS_BASIC_DS</p>
         */
        @NameInMap("datasourceType")
        public String datasourceType;

        /**
         * <strong>example:</strong>
         * <p>集群Pod出现CrashLooping异常</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <strong>example:</strong>
         * <p>1751608363000</p>
         */
        @NameInMap("gmtCreate")
        public Long gmtCreate;

        /**
         * <strong>example:</strong>
         * <p>1751608363000</p>
         */
        @NameInMap("gmtModified")
        public Long gmtModified;

        /**
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("interval")
        public Long interval;

        @NameInMap("labels")
        public java.util.Map<String, String> labels;

        /**
         * <strong>example:</strong>
         * <p>INFO</p>
         */
        @NameInMap("level")
        public String level;

        /**
         * <strong>example:</strong>
         * <p>运行在实例{{$tags.instanceId}}上的进程{{$tags.comm}}【用户名：{{$tags.user}}，pid：{{$tags.pid}}】的僵尸子进程数量大于 128，当前值{{ printf &quot;%.0f&quot; $value }}</p>
         */
        @NameInMap("message")
        public String message;

        @NameInMap("observeResourceGlobalScope")
        public Boolean observeResourceGlobalScope;

        /**
         * <strong>example:</strong>
         * <p>app-1,app-2</p>
         */
        @NameInMap("observeResourceList")
        public String observeResourceList;

        /**
         * <strong>example:</strong>
         * <p>apm.service</p>
         */
        @NameInMap("observeResourceType")
        public String observeResourceType;

        @NameInMap("query")
        public AlertRuleQuery query;

        /**
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        @NameInMap("send")
        public AlertRuleSend send;

        /**
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("severityFlags")
        public Integer severityFlags;

        /**
         * <strong>example:</strong>
         * <p>Ok</p>
         */
        @NameInMap("status")
        public String status;

        /**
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
