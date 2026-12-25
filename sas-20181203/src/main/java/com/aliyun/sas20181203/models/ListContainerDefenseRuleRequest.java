// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListContainerDefenseRuleRequest extends TeaModel {
    /**
     * <p>The list of conditions.</p>
     */
    @NameInMap("Conditions")
    public java.util.List<ListContainerDefenseRuleRequestConditions> conditions;

    /**
     * <p>Specifies the page number of the returned results. Default value: <strong>1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether the rule is a default system rule. <notice><strong>[Deprecated]</strong></notice></p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("IsDefaultRule")
    @Deprecated
    public Integer isDefaultRule;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>Specifies the maximum number of entries to return on each page during a paged query. The default number of entries per page is 20. If the PageSize parameter is left empty, 20 entries are returned by default for paging.</p>
     * <blockquote>
     * <p>Specify a value for PageSize.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The rule type. Valid values:</p>
     * <ul>
     * <li>1: System rule.</li>
     * <li>2: User rule.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RuleType")
    public Integer ruleType;

    public static ListContainerDefenseRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        ListContainerDefenseRuleRequest self = new ListContainerDefenseRuleRequest();
        return TeaModel.build(map, self);
    }

    public ListContainerDefenseRuleRequest setConditions(java.util.List<ListContainerDefenseRuleRequestConditions> conditions) {
        this.conditions = conditions;
        return this;
    }
    public java.util.List<ListContainerDefenseRuleRequestConditions> getConditions() {
        return this.conditions;
    }

    public ListContainerDefenseRuleRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    @Deprecated
    public ListContainerDefenseRuleRequest setIsDefaultRule(Integer isDefaultRule) {
        this.isDefaultRule = isDefaultRule;
        return this;
    }
    public Integer getIsDefaultRule() {
        return this.isDefaultRule;
    }

    public ListContainerDefenseRuleRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListContainerDefenseRuleRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListContainerDefenseRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListContainerDefenseRuleRequest setRuleType(Integer ruleType) {
        this.ruleType = ruleType;
        return this;
    }
    public Integer getRuleType() {
        return this.ruleType;
    }

    public static class ListContainerDefenseRuleRequestConditions extends TeaModel {
        /**
         * <p>The condition type. Valid values:</p>
         * <ul>
         * <li><strong>ruleName</strong>: The rule name.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ruleName</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The condition value.</p>
         * 
         * <strong>example:</strong>
         * <p>auto-test-rule-**</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListContainerDefenseRuleRequestConditions build(java.util.Map<String, ?> map) throws Exception {
            ListContainerDefenseRuleRequestConditions self = new ListContainerDefenseRuleRequestConditions();
            return TeaModel.build(map, self);
        }

        public ListContainerDefenseRuleRequestConditions setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListContainerDefenseRuleRequestConditions setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
