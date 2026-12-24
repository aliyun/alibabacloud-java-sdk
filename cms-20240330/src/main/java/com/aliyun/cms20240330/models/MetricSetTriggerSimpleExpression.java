// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class MetricSetTriggerSimpleExpression extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>0.0</p>
     */
    @NameInMap("absDeviation")
    public Double absDeviation;

    /**
     * <strong>example:</strong>
     * <p>AUTO</p>
     */
    @NameInMap("baselinePeriod")
    public String baselinePeriod;

    @NameInMap("expressionType")
    public String expressionType;

    @NameInMap("max")
    public Double max;

    @NameInMap("min")
    public Double min;

    /**
     * <strong>example:</strong>
     * <p>OUT_OF_BAND</p>
     */
    @NameInMap("operator")
    public String operator;

    @NameInMap("queryName")
    public String queryName;

    /**
     * <strong>example:</strong>
     * <p>MEDIUM</p>
     */
    @NameInMap("sensitivity")
    public String sensitivity;

    @NameInMap("threshold")
    public Double threshold;

    public static MetricSetTriggerSimpleExpression build(java.util.Map<String, ?> map) throws Exception {
        MetricSetTriggerSimpleExpression self = new MetricSetTriggerSimpleExpression();
        return TeaModel.build(map, self);
    }

    public MetricSetTriggerSimpleExpression setAbsDeviation(Double absDeviation) {
        this.absDeviation = absDeviation;
        return this;
    }
    public Double getAbsDeviation() {
        return this.absDeviation;
    }

    public MetricSetTriggerSimpleExpression setBaselinePeriod(String baselinePeriod) {
        this.baselinePeriod = baselinePeriod;
        return this;
    }
    public String getBaselinePeriod() {
        return this.baselinePeriod;
    }

    public MetricSetTriggerSimpleExpression setExpressionType(String expressionType) {
        this.expressionType = expressionType;
        return this;
    }
    public String getExpressionType() {
        return this.expressionType;
    }

    public MetricSetTriggerSimpleExpression setMax(Double max) {
        this.max = max;
        return this;
    }
    public Double getMax() {
        return this.max;
    }

    public MetricSetTriggerSimpleExpression setMin(Double min) {
        this.min = min;
        return this;
    }
    public Double getMin() {
        return this.min;
    }

    public MetricSetTriggerSimpleExpression setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    public MetricSetTriggerSimpleExpression setQueryName(String queryName) {
        this.queryName = queryName;
        return this;
    }
    public String getQueryName() {
        return this.queryName;
    }

    public MetricSetTriggerSimpleExpression setSensitivity(String sensitivity) {
        this.sensitivity = sensitivity;
        return this;
    }
    public String getSensitivity() {
        return this.sensitivity;
    }

    public MetricSetTriggerSimpleExpression setThreshold(Double threshold) {
        this.threshold = threshold;
        return this;
    }
    public Double getThreshold() {
        return this.threshold;
    }

}
