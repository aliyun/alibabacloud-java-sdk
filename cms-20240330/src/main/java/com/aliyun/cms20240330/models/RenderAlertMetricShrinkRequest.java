// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class RenderAlertMetricShrinkRequest extends TeaModel {
    /**
     * <p>The filter condition values.</p>
     */
    @NameInMap("filterValues")
    public String filterValuesShrink;

    /**
     * <p>The actual values of the parameters. This parameter is required if user input is involved, such as INPUT_PARAM or SELECT_PARAM types. Read-only text parameters of the TEXT_PARAM type do not need to be provided.</p>
     */
    @NameInMap("paramValues")
    public String paramValuesShrink;

    public static RenderAlertMetricShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RenderAlertMetricShrinkRequest self = new RenderAlertMetricShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RenderAlertMetricShrinkRequest setFilterValuesShrink(String filterValuesShrink) {
        this.filterValuesShrink = filterValuesShrink;
        return this;
    }
    public String getFilterValuesShrink() {
        return this.filterValuesShrink;
    }

    public RenderAlertMetricShrinkRequest setParamValuesShrink(String paramValuesShrink) {
        this.paramValuesShrink = paramValuesShrink;
        return this;
    }
    public String getParamValuesShrink() {
        return this.paramValuesShrink;
    }

}
