// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLMetricPoint extends TeaModel {
    /**
     * <p>The source event time in UTC RFC3339 format with second precision. Aggregation buckets use the time of the last valid source point, which does not indicate when the extreme value occurred.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-10T06:00:00Z</p>
     */
    @NameInMap("GmtTime")
    public String gmtTime;

    /**
     * <p>The number of valid source points after deduplication and the exclusion of non-finite values. The value is a positive integer. This field is returned only for aggregation buckets.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("SampleCount")
    public Long sampleCount;

    /**
     * <p>The minimum step of valid points within the bucket, inclusive. This field is returned only for aggregation buckets.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("StartStep")
    public Long startStep;

    /**
     * <p>The non-negative framework step, where 0 is valid. Aggregation buckets use the step of the last valid source point.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Step")
    public Long step;

    /**
     * <p>The raw finite value or bucket aggregation result. Non-finite points are omitted, and missing intervals are not padded with points or filled with zeros.</p>
     * 
     * <strong>example:</strong>
     * <p>0.012</p>
     */
    @NameInMap("Value")
    public Double value;

    public static RLMetricPoint build(java.util.Map<String, ?> map) throws Exception {
        RLMetricPoint self = new RLMetricPoint();
        return TeaModel.build(map, self);
    }

    public RLMetricPoint setGmtTime(String gmtTime) {
        this.gmtTime = gmtTime;
        return this;
    }
    public String getGmtTime() {
        return this.gmtTime;
    }

    public RLMetricPoint setSampleCount(Long sampleCount) {
        this.sampleCount = sampleCount;
        return this;
    }
    public Long getSampleCount() {
        return this.sampleCount;
    }

    public RLMetricPoint setStartStep(Long startStep) {
        this.startStep = startStep;
        return this;
    }
    public Long getStartStep() {
        return this.startStep;
    }

    public RLMetricPoint setStep(Long step) {
        this.step = step;
        return this;
    }
    public Long getStep() {
        return this.step;
    }

    public RLMetricPoint setValue(Double value) {
        this.value = value;
        return this;
    }
    public Double getValue() {
        return this.value;
    }

}
