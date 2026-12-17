// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeMetricDataForAlertPreviewRequest extends TeaModel {
    /**
     * <p>The comparison direction.</p>
     * 
     * <strong>example:</strong>
     * <p>gt</p>
     */
    @NameInMap("comparator")
    public String comparator;

    /**
     * <p>The detection condition configuration (V2, recommended).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;APM_SIMPLE_CONDITION&quot;,&quot;operator&quot;:&quot;GT&quot;,&quot;aggregate&quot;:&quot;AVG&quot;,&quot;thresholdList&quot;:[{&quot;severity&quot;:&quot;CRITICAL&quot;,&quot;threshold&quot;:1000}]}</p>
     */
    @NameInMap("conditionConfig")
    public String conditionConfig;

    /**
     * <p>The applicable data source types: APM_DS and PROMETHEUS_DS.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;PROMETHEUS_DS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;instanceId&quot;:&quot;prom-xxxxxxx&quot;}</p>
     */
    @NameInMap("datasource")
    public String datasource;

    /**
     * <p>The datasource config (V2, recommended).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;APM&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("datasourceConfig")
    public String datasourceConfig;

    /**
     * <p>The threshold direction.</p>
     * 
     * <strong>example:</strong>
     * <p>upper</p>
     */
    @NameInMap("direction")
    public String direction;

    /**
     * <p>The end timestamp of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>1790000187</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The forecast horizon in seconds for the baseline preview.</p>
     * 
     * <strong>example:</strong>
     * <p>21600</p>
     */
    @NameInMap("forecastHorizonSecs")
    public Integer forecastHorizonSecs;

    /**
     * <p>The maximum number of time series returned during a standard curve preview.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("limit")
    public Integer limit;

    /**
     * <p>The preview action.</p>
     * 
     * <strong>example:</strong>
     * <p>alertCountPreview</p>
     */
    @NameInMap("previewAction")
    public String previewAction;

    /**
     * <p>The PromQL or custom query statement used to retrieve metric data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;PROMQL_QUERY&quot;,&quot;expr&quot;:&quot;sum(rate(container_cpu_usage_seconds_total[5m])) by (pod_name)&quot;,&quot;checkAfterDataComplete&quot;:true,&quot;duration&quot;:60}</p>
     */
    @NameInMap("query")
    public String query;

    /**
     * <p>The query configuration (V2, recommended).</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;type&quot;:&quot;APM_MULTI_QUERY&quot;,&quot;serviceIdList&quot;:[&quot;svc-001&quot;],&quot;measureList&quot;:[{&quot;measureCode&quot;:&quot;responseTime&quot;,&quot;windowSecs&quot;:60,&quot;groupBy&quot;:[&quot;serviceName&quot;,&quot;endpoint&quot;]}]}</p>
     */
    @NameInMap("queryConfig")
    public String queryConfig;

    /**
     * <p>The index of the multi-subquery.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("queryIndex")
    public Integer queryIndex;

    /**
     * <p>The start timestamp of the query.</p>
     * 
     * <strong>example:</strong>
     * <p>1790000007</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>The playback threshold.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("threshold")
    public Double threshold;

    /**
     * <p>The workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1654218***343050-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DescribeMetricDataForAlertPreviewRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetricDataForAlertPreviewRequest self = new DescribeMetricDataForAlertPreviewRequest();
        return TeaModel.build(map, self);
    }

    public DescribeMetricDataForAlertPreviewRequest setComparator(String comparator) {
        this.comparator = comparator;
        return this;
    }
    public String getComparator() {
        return this.comparator;
    }

    public DescribeMetricDataForAlertPreviewRequest setConditionConfig(String conditionConfig) {
        this.conditionConfig = conditionConfig;
        return this;
    }
    public String getConditionConfig() {
        return this.conditionConfig;
    }

    public DescribeMetricDataForAlertPreviewRequest setDatasource(String datasource) {
        this.datasource = datasource;
        return this;
    }
    public String getDatasource() {
        return this.datasource;
    }

    public DescribeMetricDataForAlertPreviewRequest setDatasourceConfig(String datasourceConfig) {
        this.datasourceConfig = datasourceConfig;
        return this;
    }
    public String getDatasourceConfig() {
        return this.datasourceConfig;
    }

    public DescribeMetricDataForAlertPreviewRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public DescribeMetricDataForAlertPreviewRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeMetricDataForAlertPreviewRequest setForecastHorizonSecs(Integer forecastHorizonSecs) {
        this.forecastHorizonSecs = forecastHorizonSecs;
        return this;
    }
    public Integer getForecastHorizonSecs() {
        return this.forecastHorizonSecs;
    }

    public DescribeMetricDataForAlertPreviewRequest setLimit(Integer limit) {
        this.limit = limit;
        return this;
    }
    public Integer getLimit() {
        return this.limit;
    }

    public DescribeMetricDataForAlertPreviewRequest setPreviewAction(String previewAction) {
        this.previewAction = previewAction;
        return this;
    }
    public String getPreviewAction() {
        return this.previewAction;
    }

    public DescribeMetricDataForAlertPreviewRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public DescribeMetricDataForAlertPreviewRequest setQueryConfig(String queryConfig) {
        this.queryConfig = queryConfig;
        return this;
    }
    public String getQueryConfig() {
        return this.queryConfig;
    }

    public DescribeMetricDataForAlertPreviewRequest setQueryIndex(Integer queryIndex) {
        this.queryIndex = queryIndex;
        return this;
    }
    public Integer getQueryIndex() {
        return this.queryIndex;
    }

    public DescribeMetricDataForAlertPreviewRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public DescribeMetricDataForAlertPreviewRequest setThreshold(Double threshold) {
        this.threshold = threshold;
        return this;
    }
    public Double getThreshold() {
        return this.threshold;
    }

    public DescribeMetricDataForAlertPreviewRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
