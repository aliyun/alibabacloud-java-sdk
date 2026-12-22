// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleRulesResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The rule configuration information, including the rule ID, creation time, and status.</p>
     */
    @NameInMap("Rules")
    public java.util.List<DescribeProtectionModuleRulesResponseBodyRules> rules;

    /**
     * <p>The total number of queried rule configurations.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeProtectionModuleRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleRulesResponseBody self = new DescribeProtectionModuleRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeProtectionModuleRulesResponseBody setRules(java.util.List<DescribeProtectionModuleRulesResponseBodyRules> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.List<DescribeProtectionModuleRulesResponseBodyRules> getRules() {
        return this.rules;
    }

    public DescribeProtectionModuleRulesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeProtectionModuleRulesResponseBodyRules extends TeaModel {
        /**
         * <p>The configuration content of the rule, which is converted into a JSON string constructed by a series of parameters.</p>
         * <blockquote>
         * <p>The specific parameters involved vary based on the specified protection feature module configuration (<strong>DefenseType</strong>). For more information, see the specific description of the <strong>Content</strong> parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;count&quot;:60,&quot;interval&quot;:60,&quot;ttl&quot;:300}</p>
         */
        @NameInMap("Content")
        public java.util.Map<String, ?> content;

        /**
         * <p>The ID of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>42755</p>
         */
        @NameInMap("RuleId")
        public Long ruleId;

        /**
         * <p>The status of the rule. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: disabled.</p>
         * </li>
         * <li><p><strong>1</strong>: enabled.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Status")
        public Long status;

        /**
         * <p>The time when the rule was created. The value is a UNIX timestamp. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1570700044</p>
         */
        @NameInMap("Time")
        public Long time;

        /**
         * <p>The version number of the current rule configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Version")
        public Long version;

        public static DescribeProtectionModuleRulesResponseBodyRules build(java.util.Map<String, ?> map) throws Exception {
            DescribeProtectionModuleRulesResponseBodyRules self = new DescribeProtectionModuleRulesResponseBodyRules();
            return TeaModel.build(map, self);
        }

        public DescribeProtectionModuleRulesResponseBodyRules setContent(java.util.Map<String, ?> content) {
            this.content = content;
            return this;
        }
        public java.util.Map<String, ?> getContent() {
            return this.content;
        }

        public DescribeProtectionModuleRulesResponseBodyRules setRuleId(Long ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public Long getRuleId() {
            return this.ruleId;
        }

        public DescribeProtectionModuleRulesResponseBodyRules setStatus(Long status) {
            this.status = status;
            return this;
        }
        public Long getStatus() {
            return this.status;
        }

        public DescribeProtectionModuleRulesResponseBodyRules setTime(Long time) {
            this.time = time;
            return this;
        }
        public Long getTime() {
            return this.time;
        }

        public DescribeProtectionModuleRulesResponseBodyRules setVersion(Long version) {
            this.version = version;
            return this;
        }
        public Long getVersion() {
            return this.version;
        }

    }

}
