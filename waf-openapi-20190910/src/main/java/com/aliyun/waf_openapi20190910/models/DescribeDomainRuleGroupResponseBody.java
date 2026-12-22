// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeDomainRuleGroupResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the protection rule group bound to the domain name. Valid values:</p>
     * <ul>
     * <li><strong>1011</strong>: the built-in strict rule group of WAF.</li>
     * <li><strong>1012</strong>: the built-in medium rule group of WAF.</li>
     * <li><strong>1013</strong>: the built-in loose rule group of WAF.</li>
     * </ul>
     * <p>Other values indicate the IDs of custom rule groups.</p>
     * 
     * <strong>example:</strong>
     * <p>1012</p>
     */
    @NameInMap("RuleGroupId")
    public Long ruleGroupId;

    /**
     * <p>The status of the intelligent rule hosting feature. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disabled.</li>
     * <li><strong>1</strong>: enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("WafAiStatus")
    public Integer wafAiStatus;

    public static DescribeDomainRuleGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainRuleGroupResponseBody self = new DescribeDomainRuleGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainRuleGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDomainRuleGroupResponseBody setRuleGroupId(Long ruleGroupId) {
        this.ruleGroupId = ruleGroupId;
        return this;
    }
    public Long getRuleGroupId() {
        return this.ruleGroupId;
    }

    public DescribeDomainRuleGroupResponseBody setWafAiStatus(Integer wafAiStatus) {
        this.wafAiStatus = wafAiStatus;
        return this;
    }
    public Integer getWafAiStatus() {
        return this.wafAiStatus;
    }

}
