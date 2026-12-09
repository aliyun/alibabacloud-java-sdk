// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLMetricScalar extends TeaModel {
    /**
     * <p>The source event time of this scalar in UTC RFC3339 format with second precision.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-10T06:00:00Z</p>
     */
    @NameInMap("GmtTime")
    public String gmtTime;

    /**
     * <p>The exact and case-sensitive native metric key.</p>
     * 
     * <strong>example:</strong>
     * <p>actor/ppo_kl</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The highest observed step for this metric within the effective log window, where 0 is valid. Steps for sparse metrics may vary.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Step")
    public Long step;

    /**
     * <p>The latest observed value. Null or non-finite values are null, without falling back to earlier finite values or defaulting to 0. The status is Available for complete reads, and a null value itself does not generate a reason code. The status remains Partial when the query is restricted or the record is corrupted.</p>
     * 
     * <strong>example:</strong>
     * <p>0.012</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("Value")
    public Double value;

    public static RLMetricScalar build(java.util.Map<String, ?> map) throws Exception {
        RLMetricScalar self = new RLMetricScalar();
        return TeaModel.build(map, self);
    }

    public RLMetricScalar setGmtTime(String gmtTime) {
        this.gmtTime = gmtTime;
        return this;
    }
    public String getGmtTime() {
        return this.gmtTime;
    }

    public RLMetricScalar setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public RLMetricScalar setStep(Long step) {
        this.step = step;
        return this;
    }
    public Long getStep() {
        return this.step;
    }

    public RLMetricScalar setValue(Double value) {
        this.value = value;
        return this;
    }
    public Double getValue() {
        return this.value;
    }

}
