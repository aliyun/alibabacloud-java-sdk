// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class DownloadControlMatchExpression extends TeaModel {
    @NameInMap("Conditions")
    public java.util.List<DownloadControlMatchExpressionCondition> conditions;

    @NameInMap("Formula")
    public String formula;

    public static DownloadControlMatchExpression build(java.util.Map<String, ?> map) throws Exception {
        DownloadControlMatchExpression self = new DownloadControlMatchExpression();
        return TeaModel.build(map, self);
    }

    public DownloadControlMatchExpression setConditions(java.util.List<DownloadControlMatchExpressionCondition> conditions) {
        this.conditions = conditions;
        return this;
    }
    public java.util.List<DownloadControlMatchExpressionCondition> getConditions() {
        return this.conditions;
    }

    public DownloadControlMatchExpression setFormula(String formula) {
        this.formula = formula;
        return this;
    }
    public String getFormula() {
        return this.formula;
    }

}
