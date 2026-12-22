// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ScalingRuleV1 extends TeaModel {
    /**
     * <p>The adjustment type.</p>
     * 
     * <strong>example:</strong>
     * <p>QUANTITY_CHANGE_IN_CAPACITY</p>
     */
    @NameInMap("AdjustmentType")
    public String adjustmentType;

    /**
     * <p>The adjustment value. A positive value indicates scale-out, and a negative value indicates scale-in.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AdjustmentValue")
    public Integer adjustmentValue;

    /**
     * <p>The cooldown time in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CoolDownTime")
    public Integer coolDownTime;

    /**
     * <p>The rule name.</p>
     * 
     * <strong>example:</strong>
     * <p>tule1</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The rule parameters.</p>
     */
    @NameInMap("RuleParam")
    public RuleParam ruleParam;

    /**
     * <p>The rule type.</p>
     * 
     * <strong>example:</strong>
     * <p>BY_LOAD</p>
     */
    @NameInMap("RuleType")
    public String ruleType;

    /**
     * <p>The ID of the elastic scaling rule configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>SCB-DCD96BCCFED1****</p>
     */
    @NameInMap("ScalingConfigBizId")
    public String scalingConfigBizId;

    public static ScalingRuleV1 build(java.util.Map<String, ?> map) throws Exception {
        ScalingRuleV1 self = new ScalingRuleV1();
        return TeaModel.build(map, self);
    }

    public ScalingRuleV1 setAdjustmentType(String adjustmentType) {
        this.adjustmentType = adjustmentType;
        return this;
    }
    public String getAdjustmentType() {
        return this.adjustmentType;
    }

    public ScalingRuleV1 setAdjustmentValue(Integer adjustmentValue) {
        this.adjustmentValue = adjustmentValue;
        return this;
    }
    public Integer getAdjustmentValue() {
        return this.adjustmentValue;
    }

    public ScalingRuleV1 setCoolDownTime(Integer coolDownTime) {
        this.coolDownTime = coolDownTime;
        return this;
    }
    public Integer getCoolDownTime() {
        return this.coolDownTime;
    }

    public ScalingRuleV1 setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public ScalingRuleV1 setRuleParam(RuleParam ruleParam) {
        this.ruleParam = ruleParam;
        return this;
    }
    public RuleParam getRuleParam() {
        return this.ruleParam;
    }

    public ScalingRuleV1 setRuleType(String ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public String getRuleType() {
        return this.ruleType;
    }

    public ScalingRuleV1 setScalingConfigBizId(String scalingConfigBizId) {
        this.scalingConfigBizId = scalingConfigBizId;
        return this;
    }
    public String getScalingConfigBizId() {
        return this.scalingConfigBizId;
    }

    public static class RuleParam extends TeaModel {
        /**
         * <p>[Load trigger parameter] The comparison operator.</p>
         * 
         * <strong>example:</strong>
         * <blockquote>
         * </blockquote>
         */
        @NameInMap("ComparisonOperator")
        public String comparisonOperator;

        /**
         * <p>[Load trigger parameter] The evaluation count.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("EvaluationCount")
        public Integer evaluationCount;

        /**
         * <p>[Time scheduling parameter] The recurrence expiration time.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("LaunchExpirationTime")
        public Integer launchExpirationTime;

        /**
         * <p>[Time scheduling parameter] The start time of the period.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-09-15T04:02Z</p>
         */
        @NameInMap("LaunchTime")
        public String launchTime;

        /**
         * <p>[Load trigger parameter] The metric name.</p>
         * 
         * <strong>example:</strong>
         * <p>YarnRootAvailableVCores</p>
         */
        @NameInMap("MetricName")
        public String metricName;

        /**
         * <p>[Load trigger parameter] The statistical period in minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Period")
        public Integer period;

        /**
         * <p>[Time scheduling parameter] The end time of the recurrence.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-09-16T05:02Z</p>
         */
        @NameInMap("RecurrenceEndTime")
        public String recurrenceEndTime;

        /**
         * <p>[Time scheduling parameter] The recurrence type.</p>
         * 
         * <strong>example:</strong>
         * <p>Daily</p>
         */
        @NameInMap("RecurrenceType")
        public String recurrenceType;

        /**
         * <p>[Time scheduling parameter] The recurrence value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RecurrenceValue")
        public String recurrenceValue;

        /**
         * <p>[Load trigger parameter] The statistical method.</p>
         * 
         * <strong>example:</strong>
         * <p>Average</p>
         */
        @NameInMap("Statistics")
        public String statistics;

        /**
         * <p>[Load trigger parameter] The threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Threshold")
        public Integer threshold;

        public static RuleParam build(java.util.Map<String, ?> map) throws Exception {
            RuleParam self = new RuleParam();
            return TeaModel.build(map, self);
        }

        public RuleParam setComparisonOperator(String comparisonOperator) {
            this.comparisonOperator = comparisonOperator;
            return this;
        }
        public String getComparisonOperator() {
            return this.comparisonOperator;
        }

        public RuleParam setEvaluationCount(Integer evaluationCount) {
            this.evaluationCount = evaluationCount;
            return this;
        }
        public Integer getEvaluationCount() {
            return this.evaluationCount;
        }

        public RuleParam setLaunchExpirationTime(Integer launchExpirationTime) {
            this.launchExpirationTime = launchExpirationTime;
            return this;
        }
        public Integer getLaunchExpirationTime() {
            return this.launchExpirationTime;
        }

        public RuleParam setLaunchTime(String launchTime) {
            this.launchTime = launchTime;
            return this;
        }
        public String getLaunchTime() {
            return this.launchTime;
        }

        public RuleParam setMetricName(String metricName) {
            this.metricName = metricName;
            return this;
        }
        public String getMetricName() {
            return this.metricName;
        }

        public RuleParam setPeriod(Integer period) {
            this.period = period;
            return this;
        }
        public Integer getPeriod() {
            return this.period;
        }

        public RuleParam setRecurrenceEndTime(String recurrenceEndTime) {
            this.recurrenceEndTime = recurrenceEndTime;
            return this;
        }
        public String getRecurrenceEndTime() {
            return this.recurrenceEndTime;
        }

        public RuleParam setRecurrenceType(String recurrenceType) {
            this.recurrenceType = recurrenceType;
            return this;
        }
        public String getRecurrenceType() {
            return this.recurrenceType;
        }

        public RuleParam setRecurrenceValue(String recurrenceValue) {
            this.recurrenceValue = recurrenceValue;
            return this;
        }
        public String getRecurrenceValue() {
            return this.recurrenceValue;
        }

        public RuleParam setStatistics(String statistics) {
            this.statistics = statistics;
            return this;
        }
        public String getStatistics() {
            return this.statistics;
        }

        public RuleParam setThreshold(Integer threshold) {
            this.threshold = threshold;
            return this;
        }
        public Integer getThreshold() {
            return this.threshold;
        }

    }

}
