// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class RenderAlertMetricRequest extends TeaModel {
    /**
     * <p>The filter condition values.</p>
     */
    @NameInMap("filterValues")
    public java.util.List<AlertRuleAlertMetricInputFilterValue> filterValues;

    /**
     * <p>The actual values of the parameters. This parameter is required if user input is involved, such as INPUT_PARAM or SELECT_PARAM types. Read-only text parameters of the TEXT_PARAM type do not need to be provided.</p>
     */
    @NameInMap("paramValues")
    public java.util.List<AlertRuleAlertMetricInputParamValue> paramValues;

    public static RenderAlertMetricRequest build(java.util.Map<String, ?> map) throws Exception {
        RenderAlertMetricRequest self = new RenderAlertMetricRequest();
        return TeaModel.build(map, self);
    }

    public RenderAlertMetricRequest setFilterValues(java.util.List<AlertRuleAlertMetricInputFilterValue> filterValues) {
        this.filterValues = filterValues;
        return this;
    }
    public java.util.List<AlertRuleAlertMetricInputFilterValue> getFilterValues() {
        return this.filterValues;
    }

    public RenderAlertMetricRequest setParamValues(java.util.List<AlertRuleAlertMetricInputParamValue> paramValues) {
        this.paramValues = paramValues;
        return this;
    }
    public java.util.List<AlertRuleAlertMetricInputParamValue> getParamValues() {
        return this.paramValues;
    }

}
