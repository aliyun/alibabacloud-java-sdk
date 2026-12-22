// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeRuleGroupsResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>02E9A4B8-90FB-5F41-A049-*</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of rule groups.</p>
     */
    @NameInMap("RuleGroups")
    public java.util.List<DescribeRuleGroupsResponseBodyRuleGroups> ruleGroups;

    /**
     * <p>The execution status of the current request. Valid values: </p>
     * <ul>
     * <li><strong>0</strong>: The task is waiting to be executed.  </li>
     * <li><strong>1</strong>: The task is being executed.  </li>
     * <li><strong>2</strong>: The task is completed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TaskStatus")
    public Integer taskStatus;

    /**
     * <p>The total number of returned entries.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Total")
    public Integer total;

    /**
     * <p>The ID of the WAF request.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("WafTaskId")
    public String wafTaskId;

    public static DescribeRuleGroupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRuleGroupsResponseBody self = new DescribeRuleGroupsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRuleGroupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeRuleGroupsResponseBody setRuleGroups(java.util.List<DescribeRuleGroupsResponseBodyRuleGroups> ruleGroups) {
        this.ruleGroups = ruleGroups;
        return this;
    }
    public java.util.List<DescribeRuleGroupsResponseBodyRuleGroups> getRuleGroups() {
        return this.ruleGroups;
    }

    public DescribeRuleGroupsResponseBody setTaskStatus(Integer taskStatus) {
        this.taskStatus = taskStatus;
        return this;
    }
    public Integer getTaskStatus() {
        return this.taskStatus;
    }

    public DescribeRuleGroupsResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public DescribeRuleGroupsResponseBody setWafTaskId(String wafTaskId) {
        this.wafTaskId = wafTaskId;
        return this;
    }
    public String getWafTaskId() {
        return this.wafTaskId;
    }

    public static class DescribeRuleGroupsResponseBodyRuleGroups extends TeaModel {
        /**
         * <p>The description of the rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        @NameInMap("Desc")
        public String desc;

        /**
         * <p>The list of domain names that reference the current rule group.</p>
         */
        @NameInMap("DomainList")
        public java.util.List<String> domainList;

        /**
         * <p>The name of the rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>rule_group_test</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The ID of the rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>116562</p>
         */
        @NameInMap("PolicyId")
        public Long policyId;

        /**
         * <p>The number of rules in the rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RuleCnt")
        public Integer ruleCnt;

        /**
         * <p>The name of the rule template.</p>
         * 
         * <strong>example:</strong>
         * <p>rule_group_test</p>
         */
        @NameInMap("RuleGroupTemplateName")
        public String ruleGroupTemplateName;

        /**
         * <p>The time when the rule group was updated. The value is a UNIX timestamp accurate to seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1711445265</p>
         */
        @NameInMap("RuleGroupUpdateTime")
        public Long ruleGroupUpdateTime;

        /**
         * <p>The rule group template.</p>
         * 
         * <strong>example:</strong>
         * <p>1102</p>
         */
        @NameInMap("TemplatePolicyId")
        public Long templatePolicyId;

        /**
         * <p>The type of the rule group. Valid values:</p>
         * <ul>
         * <li><strong>10</strong>: system rule group</li>
         * <li><strong>1</strong>: custom rule group</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Type")
        public Integer type;

        /**
         * <p>The version number of the current configuration. This parameter is used to implement optimistic locking.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("WafVersion")
        public Long wafVersion;

        public static DescribeRuleGroupsResponseBodyRuleGroups build(java.util.Map<String, ?> map) throws Exception {
            DescribeRuleGroupsResponseBodyRuleGroups self = new DescribeRuleGroupsResponseBodyRuleGroups();
            return TeaModel.build(map, self);
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setDesc(String desc) {
            this.desc = desc;
            return this;
        }
        public String getDesc() {
            return this.desc;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setDomainList(java.util.List<String> domainList) {
            this.domainList = domainList;
            return this;
        }
        public java.util.List<String> getDomainList() {
            return this.domainList;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setPolicyId(Long policyId) {
            this.policyId = policyId;
            return this;
        }
        public Long getPolicyId() {
            return this.policyId;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setRuleCnt(Integer ruleCnt) {
            this.ruleCnt = ruleCnt;
            return this;
        }
        public Integer getRuleCnt() {
            return this.ruleCnt;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setRuleGroupTemplateName(String ruleGroupTemplateName) {
            this.ruleGroupTemplateName = ruleGroupTemplateName;
            return this;
        }
        public String getRuleGroupTemplateName() {
            return this.ruleGroupTemplateName;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setRuleGroupUpdateTime(Long ruleGroupUpdateTime) {
            this.ruleGroupUpdateTime = ruleGroupUpdateTime;
            return this;
        }
        public Long getRuleGroupUpdateTime() {
            return this.ruleGroupUpdateTime;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setTemplatePolicyId(Long templatePolicyId) {
            this.templatePolicyId = templatePolicyId;
            return this;
        }
        public Long getTemplatePolicyId() {
            return this.templatePolicyId;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setType(Integer type) {
            this.type = type;
            return this;
        }
        public Integer getType() {
            return this.type;
        }

        public DescribeRuleGroupsResponseBodyRuleGroups setWafVersion(Long wafVersion) {
            this.wafVersion = wafVersion;
            return this;
        }
        public Long getWafVersion() {
            return this.wafVersion;
        }

    }

}
