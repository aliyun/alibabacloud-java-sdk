// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusMetricsRequest extends TeaModel {
    /**
     * <p>The language. Default value: zh. Valid values: zh, en.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("aliyunLang")
    public String aliyunLang;

    /**
     * <p>The end time, in seconds. Default value: the current time. Limit: endTime - startTime &lt;= 10 minutes.</p>
     * 
     * <strong>example:</strong>
     * <p>1737685396</p>
     */
    @NameInMap("endTime")
    public Integer endTime;

    /**
     * <p>The maximum number of records to return. Maximum value: 3000.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm3gn5i6bigbi</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The start time, in seconds. Default value: 10 minutes before the end time.</p>
     * 
     * <strong>example:</strong>
     * <p>1737685096</p>
     */
    @NameInMap("startTime")
    public Integer startTime;

    public static ListPrometheusMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusMetricsRequest self = new ListPrometheusMetricsRequest();
        return TeaModel.build(map, self);
    }

    public ListPrometheusMetricsRequest setAliyunLang(String aliyunLang) {
        this.aliyunLang = aliyunLang;
        return this;
    }
    public String getAliyunLang() {
        return this.aliyunLang;
    }

    public ListPrometheusMetricsRequest setEndTime(Integer endTime) {
        this.endTime = endTime;
        return this;
    }
    public Integer getEndTime() {
        return this.endTime;
    }

    public ListPrometheusMetricsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListPrometheusMetricsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListPrometheusMetricsRequest setStartTime(Integer startTime) {
        this.startTime = startTime;
        return this;
    }
    public Integer getStartTime() {
        return this.startTime;
    }

}
