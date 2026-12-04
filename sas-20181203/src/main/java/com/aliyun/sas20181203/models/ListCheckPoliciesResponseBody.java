// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCheckPoliciesResponseBody extends TeaModel {
    /**
     * <p>The pagination information of the query result.</p>
     */
    @NameInMap("PageInfo")
    public ListCheckPoliciesResponseBodyPageInfo pageInfo;

    /**
     * <p>The list of policies.</p>
     */
    @NameInMap("Policies")
    public java.util.List<ListCheckPoliciesResponseBodyPolicies> policies;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>ADE57832-9666-511C-9A80-B87DE2E8****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListCheckPoliciesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCheckPoliciesResponseBody self = new ListCheckPoliciesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCheckPoliciesResponseBody setPageInfo(ListCheckPoliciesResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListCheckPoliciesResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListCheckPoliciesResponseBody setPolicies(java.util.List<ListCheckPoliciesResponseBodyPolicies> policies) {
        this.policies = policies;
        return this;
    }
    public java.util.List<ListCheckPoliciesResponseBodyPolicies> getPolicies() {
        return this.policies;
    }

    public ListCheckPoliciesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCheckPoliciesResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of data entries displayed on the current page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Count")
        public String count;

        /**
         * <p>The current page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The maximum number of data entries displayed per page during paging in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of policies returned.</p>
         * 
         * <strong>example:</strong>
         * <p>69</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListCheckPoliciesResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListCheckPoliciesResponseBodyPageInfo self = new ListCheckPoliciesResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListCheckPoliciesResponseBodyPageInfo setCount(String count) {
            this.count = count;
            return this;
        }
        public String getCount() {
            return this.count;
        }

        public ListCheckPoliciesResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListCheckPoliciesResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCheckPoliciesResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

    public static class ListCheckPoliciesResponseBodyPolicies extends TeaModel {
        /**
         * <p>The source type of the Threat Detection Service check item. Valid values:</p>
         * <ul>
         * <li><strong>CUSTOM</strong>: user-defined.</li>
         * <li><strong>SYSTEM</strong>: predefined by Threat Detection Service.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM</p>
         */
        @NameInMap("CheckType")
        public String checkType;

        /**
         * <p>The ID of the associated parent policy.
         * The dependency hierarchy from lowest to highest is section &gt; requirement &gt; standard.</p>
         * 
         * <strong>example:</strong>
         * <p>100000000002</p>
         */
        @NameInMap("DependentPolicyId")
        public Long dependentPolicyId;

        /**
         * <p>The ID of the policy.</p>
         * 
         * <strong>example:</strong>
         * <p>100000000001</p>
         */
        @NameInMap("PolicyId")
        public Long policyId;

        /**
         * <p>The name of the custom policy.</p>
         * 
         * <strong>example:</strong>
         * <p>testPolicyName</p>
         */
        @NameInMap("PolicyShowName")
        public String policyShowName;

        /**
         * <p>The policy type of the custom check item rule. Valid values:</p>
         * <ul>
         * <li><strong>STANDARD</strong>: standard.</li>
         * <li><strong>REQUIREMENT</strong>: requirement.</li>
         * <li><strong>SECTION</strong>: section.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("PolicyType")
        public String policyType;

        /**
         * <p>The name of the associated policy category. This parameter is required when PolicyType is set to STANDARD. Valid values:</p>
         * <ul>
         * <li><strong>AISPM</strong>: AI security posture management (AI-SPM).</li>
         * <li><strong>KISPM</strong>: Kubernetes security posture management (KSPM).</li>
         * <li><strong>IDENTITY_PERMISSION</strong>: identity and permission management (CIEM).</li>
         * <li><strong>RISK</strong>: security risk.</li>
         * <li><strong>COMPLIANCE</strong>: compliance risk.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AISPM</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListCheckPoliciesResponseBodyPolicies build(java.util.Map<String, ?> map) throws Exception {
            ListCheckPoliciesResponseBodyPolicies self = new ListCheckPoliciesResponseBodyPolicies();
            return TeaModel.build(map, self);
        }

        public ListCheckPoliciesResponseBodyPolicies setCheckType(String checkType) {
            this.checkType = checkType;
            return this;
        }
        public String getCheckType() {
            return this.checkType;
        }

        public ListCheckPoliciesResponseBodyPolicies setDependentPolicyId(Long dependentPolicyId) {
            this.dependentPolicyId = dependentPolicyId;
            return this;
        }
        public Long getDependentPolicyId() {
            return this.dependentPolicyId;
        }

        public ListCheckPoliciesResponseBodyPolicies setPolicyId(Long policyId) {
            this.policyId = policyId;
            return this;
        }
        public Long getPolicyId() {
            return this.policyId;
        }

        public ListCheckPoliciesResponseBodyPolicies setPolicyShowName(String policyShowName) {
            this.policyShowName = policyShowName;
            return this;
        }
        public String getPolicyShowName() {
            return this.policyShowName;
        }

        public ListCheckPoliciesResponseBodyPolicies setPolicyType(String policyType) {
            this.policyType = policyType;
            return this;
        }
        public String getPolicyType() {
            return this.policyType;
        }

        public ListCheckPoliciesResponseBodyPolicies setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}
