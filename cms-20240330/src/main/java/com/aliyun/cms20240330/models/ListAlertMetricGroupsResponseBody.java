// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertMetricGroupsResponseBody extends TeaModel {
    /**
     * <p>The list of alert metric groups.</p>
     */
    @NameInMap("data")
    public java.util.List<ListAlertMetricGroupsResponseBodyData> data;

    /**
     * <p>The maximum number of results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>104</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>2-4b9f-4a24-9a70-3c1e5b7d2048</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>123123-3213-345-9941-345345345</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>66</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListAlertMetricGroupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertMetricGroupsResponseBody self = new ListAlertMetricGroupsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertMetricGroupsResponseBody setData(java.util.List<ListAlertMetricGroupsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAlertMetricGroupsResponseBodyData> getData() {
        return this.data;
    }

    public ListAlertMetricGroupsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertMetricGroupsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertMetricGroupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertMetricGroupsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAlertMetricGroupsResponseBodyData extends TeaModel {
        /**
         * <p>The unique ID of the alert metric group. You can use a period (.) as a separator to distinguish the hierarchical structure.</p>
         * 
         * <strong>example:</strong>
         * <p>group-ecs</p>
         */
        @NameInMap("alertMetricGroupId")
        public String alertMetricGroupId;

        /**
         * <p>The list of supported data source types.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs,rds,k8s</p>
         */
        @NameInMap("datasourceTypes")
        public String datasourceTypes;

        /**
         * <p>The Chinese description.</p>
         * 
         * <strong>example:</strong>
         * <p>用于ECS实例CPU、内存等核心指标监控</p>
         */
        @NameInMap("descriptionCn")
        public String descriptionCn;

        /**
         * <p>The English description.</p>
         * 
         * <strong>example:</strong>
         * <p>For monitoring CPU, memory and other core metrics of ECS instances</p>
         */
        @NameInMap("descriptionEn")
        public String descriptionEn;

        /**
         * <p>The Chinese display name.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS instance monitoring</p>
         */
        @NameInMap("displayNameCn")
        public String displayNameCn;

        /**
         * <p>The English display name.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS Instance Monitoring</p>
         */
        @NameInMap("displayNameEn")
        public String displayNameEn;

        /**
         * <p>The shared filters for metrics under the group. Metrics automatically inherit these filters without the need for redundant definitions at the metric level.</p>
         */
        @NameInMap("filters")
        public java.util.List<AlertRuleAlertMetricFilterDef> filters;

        /**
         * <p>The sort priority. A larger value indicates a higher priority among items at the same level.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("orderIndex")
        public Integer orderIndex;

        /**
         * <p>The shared parameters for the group, which are automatically inherited by all metrics. Only read-only text parameters can be defined at the group level. If a parameter value references other parameters, the referenced parameters must be defined first.</p>
         */
        @NameInMap("params")
        public java.util.List<AlertRuleAlertMetricParamDef> params;

        public static ListAlertMetricGroupsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAlertMetricGroupsResponseBodyData self = new ListAlertMetricGroupsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAlertMetricGroupsResponseBodyData setAlertMetricGroupId(String alertMetricGroupId) {
            this.alertMetricGroupId = alertMetricGroupId;
            return this;
        }
        public String getAlertMetricGroupId() {
            return this.alertMetricGroupId;
        }

        public ListAlertMetricGroupsResponseBodyData setDatasourceTypes(String datasourceTypes) {
            this.datasourceTypes = datasourceTypes;
            return this;
        }
        public String getDatasourceTypes() {
            return this.datasourceTypes;
        }

        public ListAlertMetricGroupsResponseBodyData setDescriptionCn(String descriptionCn) {
            this.descriptionCn = descriptionCn;
            return this;
        }
        public String getDescriptionCn() {
            return this.descriptionCn;
        }

        public ListAlertMetricGroupsResponseBodyData setDescriptionEn(String descriptionEn) {
            this.descriptionEn = descriptionEn;
            return this;
        }
        public String getDescriptionEn() {
            return this.descriptionEn;
        }

        public ListAlertMetricGroupsResponseBodyData setDisplayNameCn(String displayNameCn) {
            this.displayNameCn = displayNameCn;
            return this;
        }
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        public ListAlertMetricGroupsResponseBodyData setDisplayNameEn(String displayNameEn) {
            this.displayNameEn = displayNameEn;
            return this;
        }
        public String getDisplayNameEn() {
            return this.displayNameEn;
        }

        public ListAlertMetricGroupsResponseBodyData setFilters(java.util.List<AlertRuleAlertMetricFilterDef> filters) {
            this.filters = filters;
            return this;
        }
        public java.util.List<AlertRuleAlertMetricFilterDef> getFilters() {
            return this.filters;
        }

        public ListAlertMetricGroupsResponseBodyData setOrderIndex(Integer orderIndex) {
            this.orderIndex = orderIndex;
            return this;
        }
        public Integer getOrderIndex() {
            return this.orderIndex;
        }

        public ListAlertMetricGroupsResponseBodyData setParams(java.util.List<AlertRuleAlertMetricParamDef> params) {
            this.params = params;
            return this;
        }
        public java.util.List<AlertRuleAlertMetricParamDef> getParams() {
            return this.params;
        }

    }

}
