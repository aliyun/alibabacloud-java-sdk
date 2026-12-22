// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ScalingRule extends TeaModel {
    /**
     * <p>The scaling activity type. This parameter is required. Valid values:</p>
     * <ul>
     * <li>SCALE_OUT: scale-out.</li>
     * <li>SCALE_IN: scale-in.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SCALE_IN</p>
     */
    @NameInMap("ActivityType")
    public String activityType;

    /**
     * <p>The adjustment value. This parameter is required and must be a positive number that represents the number of instances to scale out or scale in.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("AdjustmentValue")
    public Integer adjustmentValue;

    /**
     * <p>The load-based scaling description.</p>
     * <p>
     */
    @NameInMap("MetricsTrigger")
    public MetricsTrigger metricsTrigger;

    /**
     * <p>The minimum delivery quantity for scale-out.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MinAdjustmentValue")
    public Integer minAdjustmentValue;

    /**
     * <p>The rule name. This parameter is required and cannot be an empty string.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>scalingByYarnMemory</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The time-based scaling description.</p>
     * <p>
     */
    @NameInMap("TimeTrigger")
    public TimeTrigger timeTrigger;

    /**
     * <p>The scaling rule type. This parameter is required. Valid values:</p>
     * <ul>
     * <li>TIME_TRIGGER: time-based scaling.</li>
     * <li>METRICS_TRIGGER: load-based scaling.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TIME_TRIGGER</p>
     */
    @NameInMap("TriggerType")
    public String triggerType;

    public static ScalingRule build(java.util.Map<String, ?> map) throws Exception {
        ScalingRule self = new ScalingRule();
        return TeaModel.build(map, self);
    }

    public ScalingRule setActivityType(String activityType) {
        this.activityType = activityType;
        return this;
    }
    public String getActivityType() {
        return this.activityType;
    }

    public ScalingRule setAdjustmentValue(Integer adjustmentValue) {
        this.adjustmentValue = adjustmentValue;
        return this;
    }
    public Integer getAdjustmentValue() {
        return this.adjustmentValue;
    }

    public ScalingRule setMetricsTrigger(MetricsTrigger metricsTrigger) {
        this.metricsTrigger = metricsTrigger;
        return this;
    }
    public MetricsTrigger getMetricsTrigger() {
        return this.metricsTrigger;
    }

    public ScalingRule setMinAdjustmentValue(Integer minAdjustmentValue) {
        this.minAdjustmentValue = minAdjustmentValue;
        return this;
    }
    public Integer getMinAdjustmentValue() {
        return this.minAdjustmentValue;
    }

    public ScalingRule setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public ScalingRule setTimeTrigger(TimeTrigger timeTrigger) {
        this.timeTrigger = timeTrigger;
        return this;
    }
    public TimeTrigger getTimeTrigger() {
        return this.timeTrigger;
    }

    public ScalingRule setTriggerType(String triggerType) {
        this.triggerType = triggerType;
        return this;
    }
    public String getTriggerType() {
        return this.triggerType;
    }

}
