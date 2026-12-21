// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertMetricsRequest extends TeaModel {
    /**
     * <p>The unique ID of the metric.</p>
     * 
     * <strong>example:</strong>
     * <p>cpu.usage</p>
     */
    @NameInMap("alertMetricId")
    public String alertMetricId;

    /**
     * <p>The metric group ID used to filter metrics within the group.</p>
     * 
     * <strong>example:</strong>
     * <p>web-service-group</p>
     */
    @NameInMap("group")
    public String group;

    /**
     * <p>Specifies whether to include detail fields such as exprTemplate, params, and filters.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeDetails")
    public Boolean includeDetails;

    /**
     * <p>Specifies the language for the alert metric text. If you pass <code>en</code> (case-insensitive), the English metric data is used. If you omit this parameter or pass other values, the default metric data is used.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The maximum number of results to return.</p>
     * 
     * <strong>example:</strong>
     * <p>1004</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The page number to query, passed as a string. The starting page and default page are both page 1.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListAlertMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertMetricsRequest self = new ListAlertMetricsRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertMetricsRequest setAlertMetricId(String alertMetricId) {
        this.alertMetricId = alertMetricId;
        return this;
    }
    public String getAlertMetricId() {
        return this.alertMetricId;
    }

    public ListAlertMetricsRequest setGroup(String group) {
        this.group = group;
        return this;
    }
    public String getGroup() {
        return this.group;
    }

    public ListAlertMetricsRequest setIncludeDetails(Boolean includeDetails) {
        this.includeDetails = includeDetails;
        return this;
    }
    public Boolean getIncludeDetails() {
        return this.includeDetails;
    }

    public ListAlertMetricsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAlertMetricsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertMetricsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
