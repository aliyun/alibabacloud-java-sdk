// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLMetricSeries extends TeaModel {
    /**
     * <p>The effective aggregation policy, returned even if no downsampling is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>Last</p>
     */
    @NameInMap("Aggregation")
    public String aggregation;

    /**
     * <p>Specifies whether equal-width step bucketing is applied to meet the maximum number of points.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Downsampled")
    public Boolean downsampled;

    /**
     * <p>The exact metric key for the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>actor/ppo_kl</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The finite data points or aggregation buckets sorted by step in ascending order. For the same step, the latest source event is used. Returns [] instead of null when no finite points are available.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Step&quot;:1,&quot;GmtTime&quot;:&quot;2026-09-10T06:00:00Z&quot;,&quot;Value&quot;:0.012}]</p>
     */
    @NameInMap("Points")
    public java.util.List<RLMetricPoint> points;

    public static RLMetricSeries build(java.util.Map<String, ?> map) throws Exception {
        RLMetricSeries self = new RLMetricSeries();
        return TeaModel.build(map, self);
    }

    public RLMetricSeries setAggregation(String aggregation) {
        this.aggregation = aggregation;
        return this;
    }
    public String getAggregation() {
        return this.aggregation;
    }

    public RLMetricSeries setDownsampled(Boolean downsampled) {
        this.downsampled = downsampled;
        return this;
    }
    public Boolean getDownsampled() {
        return this.downsampled;
    }

    public RLMetricSeries setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public RLMetricSeries setPoints(java.util.List<RLMetricPoint> points) {
        this.points = points;
        return this;
    }
    public java.util.List<RLMetricPoint> getPoints() {
        return this.points;
    }

}
