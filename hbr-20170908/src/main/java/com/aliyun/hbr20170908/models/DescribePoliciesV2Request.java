// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribePoliciesV2Request extends TeaModel {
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
    public java.util.List<DescribePoliciesV2RequestAccounts> accounts;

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

    public static DescribePoliciesV2Request build(java.util.Map<String, ?> map) throws Exception {
        DescribePoliciesV2Request self = new DescribePoliciesV2Request();
        return TeaModel.build(map, self);
    }

    public DescribePoliciesV2Request setAccountScope(String accountScope) {
        this.accountScope = accountScope;
        return this;
    }
    public String getAccountScope() {
        return this.accountScope;
    }

    public DescribePoliciesV2Request setAccounts(java.util.List<DescribePoliciesV2RequestAccounts> accounts) {
        this.accounts = accounts;
        return this;
    }
    public java.util.List<DescribePoliciesV2RequestAccounts> getAccounts() {
        return this.accounts;
    }

    public DescribePoliciesV2Request setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribePoliciesV2Request setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribePoliciesV2Request setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public DescribePoliciesV2Request setRuleScope(String ruleScope) {
        this.ruleScope = ruleScope;
        return this;
    }
    public String getRuleScope() {
        return this.ruleScope;
    }

    public static class DescribePoliciesV2RequestAccounts extends TeaModel {
        /**
         * <p>The name of the RAM role created in the account whose resources need to be backed up.</p>
         * 
         * <strong>example:</strong>
         * <p>hbrcrossrole</p>
         */
        @NameInMap("CrossAccountRoleName")
        public String crossAccountRoleName;

        /**
         * <p>The account association type, which is used to distinguish between the current account and cross-account scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>CROSS_ACCOUNT_BY_RD</p>
         */
        @NameInMap("CrossAccountType")
        public String crossAccountType;

        /**
         * <p>The Alibaba Cloud account ID of the account whose resources need to be backed up.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("CrossAccountUserId")
        public Long crossAccountUserId;

        public static DescribePoliciesV2RequestAccounts build(java.util.Map<String, ?> map) throws Exception {
            DescribePoliciesV2RequestAccounts self = new DescribePoliciesV2RequestAccounts();
            return TeaModel.build(map, self);
        }

        public DescribePoliciesV2RequestAccounts setCrossAccountRoleName(String crossAccountRoleName) {
            this.crossAccountRoleName = crossAccountRoleName;
            return this;
        }
        public String getCrossAccountRoleName() {
            return this.crossAccountRoleName;
        }

        public DescribePoliciesV2RequestAccounts setCrossAccountType(String crossAccountType) {
            this.crossAccountType = crossAccountType;
            return this;
        }
        public String getCrossAccountType() {
            return this.crossAccountType;
        }

        public DescribePoliciesV2RequestAccounts setCrossAccountUserId(Long crossAccountUserId) {
            this.crossAccountUserId = crossAccountUserId;
            return this;
        }
        public Long getCrossAccountUserId() {
            return this.crossAccountUserId;
        }

    }

}
