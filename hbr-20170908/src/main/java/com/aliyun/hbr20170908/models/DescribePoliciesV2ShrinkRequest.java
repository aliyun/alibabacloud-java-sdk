// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribePoliciesV2ShrinkRequest extends TeaModel {
    /**
     * <p>The scope of accounts to which the policy applies.</p>
     * 
     * <strong>example:</strong>
     * <p>SPECIFIED_ACCOUNT</p>
     */
    @NameInMap("AccountScope")
    public String accountScope;

    /**
     * <p>The list of account information specified when querying policies.</p>
     */
    @NameInMap("Accounts")
    public String accountsShrink;

    /**
     * <p>The maximum number of entries to return for a single request.</p>
     * <p>Valid values: 10 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to retrieve the next page of policies.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>po-000************2l6</p>
     */
    @NameInMap("PolicyId")
    public String policyId;

    /**
     * <p>The scope used to filter rules when querying policies.</p>
     * 
     * <strong>example:</strong>
     * <p>BACKUP</p>
     */
    @NameInMap("RuleScope")
    public String ruleScope;

    public static DescribePoliciesV2ShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePoliciesV2ShrinkRequest self = new DescribePoliciesV2ShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DescribePoliciesV2ShrinkRequest setAccountScope(String accountScope) {
        this.accountScope = accountScope;
        return this;
    }
    public String getAccountScope() {
        return this.accountScope;
    }

    public DescribePoliciesV2ShrinkRequest setAccountsShrink(String accountsShrink) {
        this.accountsShrink = accountsShrink;
        return this;
    }
    public String getAccountsShrink() {
        return this.accountsShrink;
    }

    public DescribePoliciesV2ShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribePoliciesV2ShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribePoliciesV2ShrinkRequest setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public DescribePoliciesV2ShrinkRequest setRuleScope(String ruleScope) {
        this.ruleScope = ruleScope;
        return this;
    }
    public String getRuleScope() {
        return this.ruleScope;
    }

}
