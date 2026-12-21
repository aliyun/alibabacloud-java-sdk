// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertMetricGroupsRequest extends TeaModel {
    /**
     * <p>The ID of the alert metric group.</p>
     * 
     * <strong>example:</strong>
     * <p>group-ecs</p>
     */
    @NameInMap("alertMetricGroupId")
    public String alertMetricGroupId;

    /**
     * <p>Filters the results by the prefix of the alert metric group ID. If a non-empty value is specified, only groups whose IDs start with this value are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>group-</p>
     */
    @NameInMap("alertMetricGroupIdPrefix")
    public String alertMetricGroupIdPrefix;

    /**
     * <p>The data source type used to filter alert metric groups that support a specific data source type.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs</p>
     */
    @NameInMap("datasourceType")
    public String datasourceType;

    /**
     * <p>Specifies whether to include configuration details such as params and filters.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeDetails")
    public Boolean includeDetails;

    /**
     * <p>Specifies the display language for the alert metric group content. If you specify <code>en</code>, the English version of the group content is queried. The value <code>en</code> is case-insensitive.</p>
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
     * <p>300</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>aa9d0e569b880xxx</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListAlertMetricGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAlertMetricGroupsRequest self = new ListAlertMetricGroupsRequest();
        return TeaModel.build(map, self);
    }

    public ListAlertMetricGroupsRequest setAlertMetricGroupId(String alertMetricGroupId) {
        this.alertMetricGroupId = alertMetricGroupId;
        return this;
    }
    public String getAlertMetricGroupId() {
        return this.alertMetricGroupId;
    }

    public ListAlertMetricGroupsRequest setAlertMetricGroupIdPrefix(String alertMetricGroupIdPrefix) {
        this.alertMetricGroupIdPrefix = alertMetricGroupIdPrefix;
        return this;
    }
    public String getAlertMetricGroupIdPrefix() {
        return this.alertMetricGroupIdPrefix;
    }

    public ListAlertMetricGroupsRequest setDatasourceType(String datasourceType) {
        this.datasourceType = datasourceType;
        return this;
    }
    public String getDatasourceType() {
        return this.datasourceType;
    }

    public ListAlertMetricGroupsRequest setIncludeDetails(Boolean includeDetails) {
        this.includeDetails = includeDetails;
        return this;
    }
    public Boolean getIncludeDetails() {
        return this.includeDetails;
    }

    public ListAlertMetricGroupsRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListAlertMetricGroupsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertMetricGroupsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}
