// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListLLMGatewayMetricsRequest extends TeaModel {
    /**
     * <p>The end time for the metric query in ISO 8601 format. The time must be later than StartTime and is aligned to the minute. The maximum query range is 7 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-05-26T20:55:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The time granularity. Default value: minute.</p>
     * 
     * <strong>example:</strong>
     * <p>minute</p>
     */
    @NameInMap("Granularity")
    public String granularity;

    /**
     * <p>The name of the Supabase instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ra-supabase-7kox9010itfcn1</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The metric type. The match is case-insensitive. Valid values:</p>
     * <ul>
     * <li>tokenPerMinute: tokens per minute</li>
     * <li>requestPerMinute: requests per minute</li>
     * <li>errorRequestPerMinute: error requests per minute</li>
     * <li>timeToFirstToken: time to first token percentiles</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tokenPerMinute</p>
     */
    @NameInMap("MetricType")
    public String metricType;

    /**
     * <p>The model filter condition. Separate multiple model names with commas. If this parameter is not specified, data for all models is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-plus,deepseek-v4-pro</p>
     */
    @NameInMap("Model")
    public String model;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The start time for the metric query in ISO 8601 format. The time is aligned to the minute. The maximum query range between StartTime and EndTime is 7 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-05-26T20:40:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    public static ListLLMGatewayMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLLMGatewayMetricsRequest self = new ListLLMGatewayMetricsRequest();
        return TeaModel.build(map, self);
    }

    public ListLLMGatewayMetricsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ListLLMGatewayMetricsRequest setGranularity(String granularity) {
        this.granularity = granularity;
        return this;
    }
    public String getGranularity() {
        return this.granularity;
    }

    public ListLLMGatewayMetricsRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public ListLLMGatewayMetricsRequest setMetricType(String metricType) {
        this.metricType = metricType;
        return this;
    }
    public String getMetricType() {
        return this.metricType;
    }

    public ListLLMGatewayMetricsRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public ListLLMGatewayMetricsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListLLMGatewayMetricsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

}
