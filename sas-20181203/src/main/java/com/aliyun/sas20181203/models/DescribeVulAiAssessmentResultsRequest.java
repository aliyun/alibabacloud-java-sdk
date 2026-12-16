// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeVulAiAssessmentResultsRequest extends TeaModel {
    /**
     * <p>The list of vulnerability names.</p>
     */
    @NameInMap("RuleNameList")
    public java.util.List<String> ruleNameList;

    /**
     * <p>The list of vulnerability types.</p>
     */
    @NameInMap("TypeList")
    public java.util.List<String> typeList;

    public static DescribeVulAiAssessmentResultsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeVulAiAssessmentResultsRequest self = new DescribeVulAiAssessmentResultsRequest();
        return TeaModel.build(map, self);
    }

    public DescribeVulAiAssessmentResultsRequest setRuleNameList(java.util.List<String> ruleNameList) {
        this.ruleNameList = ruleNameList;
        return this;
    }
    public java.util.List<String> getRuleNameList() {
        return this.ruleNameList;
    }

    public DescribeVulAiAssessmentResultsRequest setTypeList(java.util.List<String> typeList) {
        this.typeList = typeList;
        return this;
    }
    public java.util.List<String> getTypeList() {
        return this.typeList;
    }

}
