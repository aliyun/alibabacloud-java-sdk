// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SlsMultiConditionCaseConfig extends TeaModel {
    @NameInMap("condition")
    public String condition;

    @NameInMap("countCondition")
    public String countCondition;

    @NameInMap("countOperator")
    @Deprecated
    public String countOperator;

    @NameInMap("countThreshold")
    @Deprecated
    public Long countThreshold;

    @NameInMap("matchField")
    @Deprecated
    public String matchField;

    @NameInMap("matchOperator")
    @Deprecated
    public String matchOperator;

    @NameInMap("matchValue")
    @Deprecated
    public String matchValue;

    /**
     * <strong>example:</strong>
     * <p>HAS_DATA</p>
     */
    @NameInMap("operator")
    public String operator;

    @NameInMap("rawCondition")
    @Deprecated
    public String rawCondition;

    @NameInMap("severity")
    public String severity;

    public static SlsMultiConditionCaseConfig build(java.util.Map<String, ?> map) throws Exception {
        SlsMultiConditionCaseConfig self = new SlsMultiConditionCaseConfig();
        return TeaModel.build(map, self);
    }

    public SlsMultiConditionCaseConfig setCondition(String condition) {
        this.condition = condition;
        return this;
    }
    public String getCondition() {
        return this.condition;
    }

    public SlsMultiConditionCaseConfig setCountCondition(String countCondition) {
        this.countCondition = countCondition;
        return this;
    }
    public String getCountCondition() {
        return this.countCondition;
    }

    @Deprecated
    public SlsMultiConditionCaseConfig setCountOperator(String countOperator) {
        this.countOperator = countOperator;
        return this;
    }
    public String getCountOperator() {
        return this.countOperator;
    }

    @Deprecated
    public SlsMultiConditionCaseConfig setCountThreshold(Long countThreshold) {
        this.countThreshold = countThreshold;
        return this;
    }
    public Long getCountThreshold() {
        return this.countThreshold;
    }

    @Deprecated
    public SlsMultiConditionCaseConfig setMatchField(String matchField) {
        this.matchField = matchField;
        return this;
    }
    public String getMatchField() {
        return this.matchField;
    }

    @Deprecated
    public SlsMultiConditionCaseConfig setMatchOperator(String matchOperator) {
        this.matchOperator = matchOperator;
        return this;
    }
    public String getMatchOperator() {
        return this.matchOperator;
    }

    @Deprecated
    public SlsMultiConditionCaseConfig setMatchValue(String matchValue) {
        this.matchValue = matchValue;
        return this;
    }
    public String getMatchValue() {
        return this.matchValue;
    }

    public SlsMultiConditionCaseConfig setOperator(String operator) {
        this.operator = operator;
        return this;
    }
    public String getOperator() {
        return this.operator;
    }

    @Deprecated
    public SlsMultiConditionCaseConfig setRawCondition(String rawCondition) {
        this.rawCondition = rawCondition;
        return this;
    }
    public String getRawCondition() {
        return this.rawCondition;
    }

    public SlsMultiConditionCaseConfig setSeverity(String severity) {
        this.severity = severity;
        return this;
    }
    public String getSeverity() {
        return this.severity;
    }

}
