// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertMetricsResponseBody extends TeaModel {
    /**
     * <p>The list of alert metrics.</p>
     */
    @NameInMap("data")
    public java.util.List<ListAlertMetricsResponseBodyData> data;

    /**
     * <p>The maximum number of results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>2-1a2b-4cd5-8ef0-123456789abc</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-BE6E-5F82-A484-CE9C2196C7DC</p>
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

    public static ListAlertMetricsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertMetricsResponseBody self = new ListAlertMetricsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertMetricsResponseBody setData(java.util.List<ListAlertMetricsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAlertMetricsResponseBodyData> getData() {
        return this.data;
    }

    public ListAlertMetricsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertMetricsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertMetricsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertMetricsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAlertMetricsResponseBodyDataExprTemplate extends TeaModel {
        /**
         * <p>The PromQL template.</p>
         * 
         * <strong>example:</strong>
         * <p>sum(rate(container_cpu_usage_seconds_total[5m])) by (pod_name)</p>
         */
        @NameInMap("tpl")
        public String tpl;

        /**
         * <p>The expression template type. Valid values: SIMPLE_EXPR_TPL and LOOP_JOIN_EXPR_TPL.</p>
         * 
         * <strong>example:</strong>
         * <p>SIMPLE_EXPR_TPL</p>
         */
        @NameInMap("type")
        public String type;

        public static ListAlertMetricsResponseBodyDataExprTemplate build(java.util.Map<String, ?> map) throws Exception {
            ListAlertMetricsResponseBodyDataExprTemplate self = new ListAlertMetricsResponseBodyDataExprTemplate();
            return TeaModel.build(map, self);
        }

        public ListAlertMetricsResponseBodyDataExprTemplate setTpl(String tpl) {
            this.tpl = tpl;
            return this;
        }
        public String getTpl() {
            return this.tpl;
        }

        public ListAlertMetricsResponseBodyDataExprTemplate setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListAlertMetricsResponseBodyData extends TeaModel {
        /**
         * <p>The pre-filled level for the alert rule.</p>
         * 
         * <strong>example:</strong>
         * <p>CRITICAL</p>
         */
        @NameInMap("alertLevel")
        public String alertLevel;

        /**
         * <p>The Chinese message template for the alert, which allows the frontend to pre-fill the message field when creating a rule.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU使用率超过{param} %</p>
         */
        @NameInMap("alertMessageCn")
        public String alertMessageCn;

        /**
         * <p>The English message template for the alert, which allows the frontend to pre-fill the message field when creating a rule.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU usage exceeds {param}%</p>
         */
        @NameInMap("alertMessageEn")
        public String alertMessageEn;

        /**
         * <p>The unique key of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu.usage</p>
         */
        @NameInMap("alertMetricId")
        public String alertMetricId;

        /**
         * <p>The unit used to describe the underlying data.</p>
         * 
         * <strong>example:</strong>
         * <p>seconds</p>
         */
        @NameInMap("baseUnit")
        public String baseUnit;

        /**
         * <p>The Chinese display name.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU使用率</p>
         */
        @NameInMap("displayNameCn")
        public String displayNameCn;

        /**
         * <p>The English display name.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU Usage</p>
         */
        @NameInMap("displayNameEn")
        public String displayNameEn;

        /**
         * <p>The Chinese condition description of the alert rule. The referenced param is rendered by the frontend as a user-fillable field.</p>
         * 
         * <strong>example:</strong>
         * <p>当CPU使用率大于{param}时触发告警</p>
         */
        @NameInMap("displayStatementCn")
        public String displayStatementCn;

        /**
         * <p>The Chinese condition description of the alert rule. The referenced param is rendered by the frontend as a user-fillable field.</p>
         * 
         * <strong>example:</strong>
         * <p>Trigger when CPU usage exceeds {param}</p>
         */
        @NameInMap("displayStatementEn")
        public String displayStatementEn;

        /**
         * <p>The data duration for the alert rule, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>365</p>
         */
        @NameInMap("duration")
        public Long duration;

        /**
         * <p>The query statement template.</p>
         */
        @NameInMap("exprTemplate")
        public ListAlertMetricsResponseBodyDataExprTemplate exprTemplate;

        /**
         * <p>The extended properties related to business scenarios:</p>
         * <ul>
         * <li>previewPromContent: Used to generate preview charts. The PromQL for the preview chart can differ from the PromQL executed by the actual rule.</li>
         * <li>previewPromLabel: Used to generate label filter options in the preview chart.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;previewPromLabel&quot;:&quot;[]&quot;,&quot;previewPromContent&quot;:&quot;{&quot;previewPromQL&quot;:&quot;100 - avg by(instance, ecs_instance_id, ecs_instance_name, ecs_vpc_id, ecs_zone_id, region_id) (rate(node_cpu_seconds_total{mode=\&quot;idle\&quot;}[2m])) * 100 &quot;,&quot;unit&quot;:&quot;%&quot;,&quot;lines&quot;:[]}&quot;}</p>
         */
        @NameInMap("extInfo")
        public java.util.Map<String, String> extInfo;

        /**
         * <p>The shared filter conditions for metrics under the group. Metrics automatically inherit these filter conditions without the need for redundant definitions at the metric level.</p>
         */
        @NameInMap("filters")
        public java.util.List<AlertRuleAlertMetricFilterDef> filters;

        /**
         * <p>The key of the group to which the metric belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs</p>
         */
        @NameInMap("group")
        public String group;

        /**
         * <p>The shared parameters under the group, which are automatically inherited by all metrics. Only read-only text type parameters can be defined at the group level.</p>
         * <ul>
         * <li>If a parameter value references other parameters, the referenced parameters must be defined first.</li>
         * </ul>
         */
        @NameInMap("params")
        public java.util.List<AlertRuleAlertMetricParamDef> params;

        /**
         * <p>The Chinese unit of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>%</p>
         */
        @NameInMap("unitCn")
        public String unitCn;

        /**
         * <p>The English unit of the metric.</p>
         * 
         * <strong>example:</strong>
         * <p>%</p>
         */
        @NameInMap("unitEn")
        public String unitEn;

        public static ListAlertMetricsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAlertMetricsResponseBodyData self = new ListAlertMetricsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAlertMetricsResponseBodyData setAlertLevel(String alertLevel) {
            this.alertLevel = alertLevel;
            return this;
        }
        public String getAlertLevel() {
            return this.alertLevel;
        }

        public ListAlertMetricsResponseBodyData setAlertMessageCn(String alertMessageCn) {
            this.alertMessageCn = alertMessageCn;
            return this;
        }
        public String getAlertMessageCn() {
            return this.alertMessageCn;
        }

        public ListAlertMetricsResponseBodyData setAlertMessageEn(String alertMessageEn) {
            this.alertMessageEn = alertMessageEn;
            return this;
        }
        public String getAlertMessageEn() {
            return this.alertMessageEn;
        }

        public ListAlertMetricsResponseBodyData setAlertMetricId(String alertMetricId) {
            this.alertMetricId = alertMetricId;
            return this;
        }
        public String getAlertMetricId() {
            return this.alertMetricId;
        }

        public ListAlertMetricsResponseBodyData setBaseUnit(String baseUnit) {
            this.baseUnit = baseUnit;
            return this;
        }
        public String getBaseUnit() {
            return this.baseUnit;
        }

        public ListAlertMetricsResponseBodyData setDisplayNameCn(String displayNameCn) {
            this.displayNameCn = displayNameCn;
            return this;
        }
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        public ListAlertMetricsResponseBodyData setDisplayNameEn(String displayNameEn) {
            this.displayNameEn = displayNameEn;
            return this;
        }
        public String getDisplayNameEn() {
            return this.displayNameEn;
        }

        public ListAlertMetricsResponseBodyData setDisplayStatementCn(String displayStatementCn) {
            this.displayStatementCn = displayStatementCn;
            return this;
        }
        public String getDisplayStatementCn() {
            return this.displayStatementCn;
        }

        public ListAlertMetricsResponseBodyData setDisplayStatementEn(String displayStatementEn) {
            this.displayStatementEn = displayStatementEn;
            return this;
        }
        public String getDisplayStatementEn() {
            return this.displayStatementEn;
        }

        public ListAlertMetricsResponseBodyData setDuration(Long duration) {
            this.duration = duration;
            return this;
        }
        public Long getDuration() {
            return this.duration;
        }

        public ListAlertMetricsResponseBodyData setExprTemplate(ListAlertMetricsResponseBodyDataExprTemplate exprTemplate) {
            this.exprTemplate = exprTemplate;
            return this;
        }
        public ListAlertMetricsResponseBodyDataExprTemplate getExprTemplate() {
            return this.exprTemplate;
        }

        public ListAlertMetricsResponseBodyData setExtInfo(java.util.Map<String, String> extInfo) {
            this.extInfo = extInfo;
            return this;
        }
        public java.util.Map<String, String> getExtInfo() {
            return this.extInfo;
        }

        public ListAlertMetricsResponseBodyData setFilters(java.util.List<AlertRuleAlertMetricFilterDef> filters) {
            this.filters = filters;
            return this;
        }
        public java.util.List<AlertRuleAlertMetricFilterDef> getFilters() {
            return this.filters;
        }

        public ListAlertMetricsResponseBodyData setGroup(String group) {
            this.group = group;
            return this;
        }
        public String getGroup() {
            return this.group;
        }

        public ListAlertMetricsResponseBodyData setParams(java.util.List<AlertRuleAlertMetricParamDef> params) {
            this.params = params;
            return this;
        }
        public java.util.List<AlertRuleAlertMetricParamDef> getParams() {
            return this.params;
        }

        public ListAlertMetricsResponseBodyData setUnitCn(String unitCn) {
            this.unitCn = unitCn;
            return this;
        }
        public String getUnitCn() {
            return this.unitCn;
        }

        public ListAlertMetricsResponseBodyData setUnitEn(String unitEn) {
            this.unitEn = unitEn;
            return this;
        }
        public String getUnitEn() {
            return this.unitEn;
        }

    }

}
