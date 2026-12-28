// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertRuleTemplatesResponseBody extends TeaModel {
    /**
     * <p>The list of alert rule templates.</p>
     */
    @NameInMap("data")
    public java.util.List<ListAlertRuleTemplatesResponseBodyData> data;

    /**
     * <p>The maximum number of results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to query the next page. The string before the first hyphen is the page number of the next page. When you query the next page, use this page number as the value of the nextToken request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>2-42d8-4f3c-8a17-5b2d4061f9ce</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>417</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    public static ListAlertRuleTemplatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertRuleTemplatesResponseBody self = new ListAlertRuleTemplatesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertRuleTemplatesResponseBody setData(java.util.List<ListAlertRuleTemplatesResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListAlertRuleTemplatesResponseBodyData> getData() {
        return this.data;
    }

    public ListAlertRuleTemplatesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertRuleTemplatesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertRuleTemplatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListAlertRuleTemplatesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListAlertRuleTemplatesResponseBodyData extends TeaModel {
        /**
         * <p>The unique ID of the alert rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-e5f6-7890-1234-567890abcdef</p>
         */
        @NameInMap("alertRuleTemplateId")
        public String alertRuleTemplateId;

        /**
         * <p>The Chinese annotations in key-value pair format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;_cms_rule_template_group&quot;:&quot;ActionTrail&quot;}</p>
         */
        @NameInMap("annotationsCn")
        public java.util.Map<String, String> annotationsCn;

        /**
         * <p>The English annotations in key-value pair format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;_cms_rule_template_group&quot;:&quot;actiontrail&quot;}</p>
         */
        @NameInMap("annotationsEn")
        public java.util.Map<String, String> annotationsEn;

        /**
         * <p>The business source (monitoring type), which identifies the business source of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>log_audit</p>
         */
        @NameInMap("bizSource")
        public String bizSource;

        /**
         * <p>The condition configuration of the alert rule. The fields contained in this configuration object depend on the condition type specified by the type field. Different condition types apply to different fields.</p>
         */
        @NameInMap("condition")
        public AlertRuleCondition condition;

        /**
         * <p>The datasource config of the alert rule. The fields contained in this configuration object depend on the data source type specified by the type field. Different data source types apply to different fields.</p>
         */
        @NameInMap("datasource")
        public AlertRuleDataSource datasource;

        /**
         * <p>The Chinese description.</p>
         * 
         * <strong>example:</strong>
         * <p>An alert is triggered when the CPU usage exceeds 80%</p>
         */
        @NameInMap("descriptionCn")
        public String descriptionCn;

        /**
         * <p>The English description.</p>
         * 
         * <strong>example:</strong>
         * <p>Trigger alert when CPU usage exceeds 80%</p>
         */
        @NameInMap("descriptionEn")
        public String descriptionEn;

        /**
         * <p>The Chinese display name.</p>
         * 
         * <strong>example:</strong>
         * <p>高CPU使用率告警</p>
         */
        @NameInMap("displayNameCn")
        public String displayNameCn;

        /**
         * <p>The English display name.</p>
         * 
         * <strong>example:</strong>
         * <p>High CPU Usage Alert</p>
         */
        @NameInMap("displayNameEn")
        public String displayNameEn;

        /**
         * <p>The alert check interval, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("interval")
        public Long interval;

        /**
         * <p>The labels of the alert rule, which can be used for a filtered query of active rules or alert events generated by the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;_cms_log_audit_rule_type&quot;:&quot;actiontrail&quot;,&quot;_cms_log_audit_rule_template_id&quot;:&quot;console_login_fail&quot;,&quot;_cms_log_audit_rule_threat_type&quot;:&quot;brute_force&quot;}</p>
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
         * <p>The alert message in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>服务器 [i-xxxxxx] 的 CPU 使用率达到 85%</p>
         */
        @NameInMap("messageCn")
        public String messageCn;

        /**
         * <p>The alert message in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Server [i-xxxxxx] CPU usage reached 85%</p>
         */
        @NameInMap("messageEn")
        public String messageEn;

        /**
         * <p>The query configuration of the alert rule. The fields contained in this configuration object depend on the query type specified by the type field. Different query types apply to different fields.</p>
         */
        @NameInMap("query")
        public AlertRuleQuery query;

        public static ListAlertRuleTemplatesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListAlertRuleTemplatesResponseBodyData self = new ListAlertRuleTemplatesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListAlertRuleTemplatesResponseBodyData setAlertRuleTemplateId(String alertRuleTemplateId) {
            this.alertRuleTemplateId = alertRuleTemplateId;
            return this;
        }
        public String getAlertRuleTemplateId() {
            return this.alertRuleTemplateId;
        }

        public ListAlertRuleTemplatesResponseBodyData setAnnotationsCn(java.util.Map<String, String> annotationsCn) {
            this.annotationsCn = annotationsCn;
            return this;
        }
        public java.util.Map<String, String> getAnnotationsCn() {
            return this.annotationsCn;
        }

        public ListAlertRuleTemplatesResponseBodyData setAnnotationsEn(java.util.Map<String, String> annotationsEn) {
            this.annotationsEn = annotationsEn;
            return this;
        }
        public java.util.Map<String, String> getAnnotationsEn() {
            return this.annotationsEn;
        }

        public ListAlertRuleTemplatesResponseBodyData setBizSource(String bizSource) {
            this.bizSource = bizSource;
            return this;
        }
        public String getBizSource() {
            return this.bizSource;
        }

        public ListAlertRuleTemplatesResponseBodyData setCondition(AlertRuleCondition condition) {
            this.condition = condition;
            return this;
        }
        public AlertRuleCondition getCondition() {
            return this.condition;
        }

        public ListAlertRuleTemplatesResponseBodyData setDatasource(AlertRuleDataSource datasource) {
            this.datasource = datasource;
            return this;
        }
        public AlertRuleDataSource getDatasource() {
            return this.datasource;
        }

        public ListAlertRuleTemplatesResponseBodyData setDescriptionCn(String descriptionCn) {
            this.descriptionCn = descriptionCn;
            return this;
        }
        public String getDescriptionCn() {
            return this.descriptionCn;
        }

        public ListAlertRuleTemplatesResponseBodyData setDescriptionEn(String descriptionEn) {
            this.descriptionEn = descriptionEn;
            return this;
        }
        public String getDescriptionEn() {
            return this.descriptionEn;
        }

        public ListAlertRuleTemplatesResponseBodyData setDisplayNameCn(String displayNameCn) {
            this.displayNameCn = displayNameCn;
            return this;
        }
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        public ListAlertRuleTemplatesResponseBodyData setDisplayNameEn(String displayNameEn) {
            this.displayNameEn = displayNameEn;
            return this;
        }
        public String getDisplayNameEn() {
            return this.displayNameEn;
        }

        public ListAlertRuleTemplatesResponseBodyData setInterval(Long interval) {
            this.interval = interval;
            return this;
        }
        public Long getInterval() {
            return this.interval;
        }

        public ListAlertRuleTemplatesResponseBodyData setLabels(java.util.Map<String, String> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, String> getLabels() {
            return this.labels;
        }

        public ListAlertRuleTemplatesResponseBodyData setLevel(String level) {
            this.level = level;
            return this;
        }
        public String getLevel() {
            return this.level;
        }

        public ListAlertRuleTemplatesResponseBodyData setMessageCn(String messageCn) {
            this.messageCn = messageCn;
            return this;
        }
        public String getMessageCn() {
            return this.messageCn;
        }

        public ListAlertRuleTemplatesResponseBodyData setMessageEn(String messageEn) {
            this.messageEn = messageEn;
            return this;
        }
        public String getMessageEn() {
            return this.messageEn;
        }

        public ListAlertRuleTemplatesResponseBodyData setQuery(AlertRuleQuery query) {
            this.query = query;
            return this;
        }
        public AlertRuleQuery getQuery() {
            return this.query;
        }

    }

}
