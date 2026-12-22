// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeRulesResponseBody extends TeaModel {
    /**
     * <p>The automatic update status of the rule group. Valid values:</p>
     * <ul>
     * <li><p>1: automatic update</p>
     * </li>
     * <li><p>2: no automatic update</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IsSubscribe")
    public Long isSubscribe;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>D7861F61-5B61-46CE-A47C-*</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The name of the regular expression rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>test111</p>
     */
    @NameInMap("RuleGroupName")
    public String ruleGroupName;

    /**
     * <p>The ID of the regular expression rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>1012</p>
     */
    @NameInMap("RuleGroupTemplateId")
    public String ruleGroupTemplateId;

    /**
     * <p>The name of the rule group.</p>
     * 
     * <strong>example:</strong>
     * <p>rule_group_test</p>
     */
    @NameInMap("RuleGroupTemplateName")
    public String ruleGroupTemplateName;

    /**
     * <p>The list of rules.</p>
     */
    @NameInMap("Rules")
    public java.util.List<DescribeRulesResponseBodyRules> rules;

    /**
     * <p>The total number of rules returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DescribeRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeRulesResponseBody self = new DescribeRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeRulesResponseBody setIsSubscribe(Long isSubscribe) {
        this.isSubscribe = isSubscribe;
        return this;
    }
    public Long getIsSubscribe() {
        return this.isSubscribe;
    }

    public DescribeRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeRulesResponseBody setRuleGroupName(String ruleGroupName) {
        this.ruleGroupName = ruleGroupName;
        return this;
    }
    public String getRuleGroupName() {
        return this.ruleGroupName;
    }

    public DescribeRulesResponseBody setRuleGroupTemplateId(String ruleGroupTemplateId) {
        this.ruleGroupTemplateId = ruleGroupTemplateId;
        return this;
    }
    public String getRuleGroupTemplateId() {
        return this.ruleGroupTemplateId;
    }

    public DescribeRulesResponseBody setRuleGroupTemplateName(String ruleGroupTemplateName) {
        this.ruleGroupTemplateName = ruleGroupTemplateName;
        return this;
    }
    public String getRuleGroupTemplateName() {
        return this.ruleGroupTemplateName;
    }

    public DescribeRulesResponseBody setRules(java.util.List<DescribeRulesResponseBodyRules> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.List<DescribeRulesResponseBodyRules> getRules() {
        return this.rules;
    }

    public DescribeRulesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeRulesResponseBodyRules extends TeaModel {
        /**
         * <p>The application type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: general</li>
         * <li><strong>1</strong>: WordPress</li>
         * <li><strong>2</strong>: DedeCMS</li>
         * <li><strong>3</strong>: Discuz</li>
         * <li><strong>4</strong>: phpCMS</li>
         * <li><strong>5</strong>: ECShop</li>
         * <li><strong>6</strong>: ShopEx</li>
         * <li><strong>7</strong>: Drupal</li>
         * <li><strong>8</strong>: Joomla</li>
         * <li><strong>9</strong>: MetInfo</li>
         * <li><strong>10</strong>: Struts2</li>
         * <li><strong>11</strong>: SpringBoot</li>
         * <li><strong>12</strong>: JBoss</li>
         * <li><strong>13</strong>: WebLogic</li>
         * <li><strong>14</strong>: WebSphere</li>
         * <li><strong>15</strong>: Tomcat</li>
         * <li><strong>16</strong>: ES</li>
         * <li><strong>17</strong>: ThinkPHP</li>
         * <li><strong>18</strong>: Fastjson</li>
         * <li><strong>19</strong>: ImageMagick</li>
         * <li><strong>20</strong>: PHPWind</li>
         * <li><strong>21</strong>: PHPAdmin</li>
         * <li><strong>99</strong>: other</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        @NameInMap("ApplicationType")
        public Integer applicationType;

        /**
         * <p>The CVE ID.</p>
         * 
         * <strong>example:</strong>
         * <p>CVE-2021-*</p>
         */
        @NameInMap("CveId")
        public String cveId;

        /**
         * <p>The CVE link.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://avd.aliyun.com/">https://avd.aliyun.com/</a></p>
         */
        @NameInMap("CveUrl")
        public String cveUrl;

        /**
         * <p>The description of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Default</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The protection type. Valid values:</p>
         * <ul>
         * <li><strong>11</strong>: SQL injection      </li>
         * <li><strong>12</strong>: cross-site scripting (XSS)              </li>
         * <li><strong>13</strong>: code execute    </li>
         * <li><strong>14</strong>: CRLF      </li>
         * <li><strong>15</strong>: local file inclusion (LFI) </li>
         * <li><strong>16</strong>: remote file inclusion (RFI)</li>
         * <li><strong>17</strong>: webshell             </li>
         * <li><strong>19</strong>: cross-site request forgery            </li>
         * <li><strong>20</strong>: other               </li>
         * <li><strong>21</strong>: SEMA</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("ProtectionType")
        public Integer protectionType;

        /**
         * <p>The risk level of the rule. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: high risk</li>
         * <li><strong>1</strong>: medium risk</li>
         * <li><strong>2</strong>: low risk</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("RiskLevel")
        public Integer riskLevel;

        /**
         * <p>The ID of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>42755</p>
         */
        @NameInMap("RuleId")
        public Long ruleId;

        /**
         * <p>The name of the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>rules_41</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The time when the rule was updated.</p>
         * 
         * <strong>example:</strong>
         * <p>1684120148.0</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static DescribeRulesResponseBodyRules build(java.util.Map<String, ?> map) throws Exception {
            DescribeRulesResponseBodyRules self = new DescribeRulesResponseBodyRules();
            return TeaModel.build(map, self);
        }

        public DescribeRulesResponseBodyRules setApplicationType(Integer applicationType) {
            this.applicationType = applicationType;
            return this;
        }
        public Integer getApplicationType() {
            return this.applicationType;
        }

        public DescribeRulesResponseBodyRules setCveId(String cveId) {
            this.cveId = cveId;
            return this;
        }
        public String getCveId() {
            return this.cveId;
        }

        public DescribeRulesResponseBodyRules setCveUrl(String cveUrl) {
            this.cveUrl = cveUrl;
            return this;
        }
        public String getCveUrl() {
            return this.cveUrl;
        }

        public DescribeRulesResponseBodyRules setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeRulesResponseBodyRules setProtectionType(Integer protectionType) {
            this.protectionType = protectionType;
            return this;
        }
        public Integer getProtectionType() {
            return this.protectionType;
        }

        public DescribeRulesResponseBodyRules setRiskLevel(Integer riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public Integer getRiskLevel() {
            return this.riskLevel;
        }

        public DescribeRulesResponseBodyRules setRuleId(Long ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public Long getRuleId() {
            return this.ruleId;
        }

        public DescribeRulesResponseBodyRules setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public DescribeRulesResponseBodyRules setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

}
