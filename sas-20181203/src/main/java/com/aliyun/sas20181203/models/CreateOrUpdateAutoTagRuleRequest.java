// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateOrUpdateAutoTagRuleRequest extends TeaModel {
    /**
     * <p>Specifies whether to perform a backend check. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes</li>
     * <li><strong>false</strong>: no</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("CheckAll")
    public Boolean checkAll;

    /**
     * <p>The expression of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;groups&quot;:&quot;0&quot;,&quot;fieldValueType&quot;:&quot;string&quot;,&quot;field&quot;:&quot;internetIp&quot;,&quot;operator&quot;:&quot;equals&quot;,&quot;value&quot;:&quot;12.0.0.1&quot;}]</p>
     */
    @NameInMap("Expression")
    public String expression;

    /**
     * <p>The ID of the member accounts in a resource folder (Alibaba Cloud account). You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The description of the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>describe</p>
     */
    @NameInMap("RuleDesc")
    public String ruleDesc;

    /**
     * <p>The rule ID. You can call the <a href="~~ListAutoTagRules~~">ListAutoTagRules</a> operation to obtain the value.</p>
     * 
     * <strong>example:</strong>
     * <p>300566</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    /**
     * <p>The rule name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>text-001</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    /**
     * <p>The tagging content.</p>
     * <ul>
     * <li>If TagType is set to group, set this parameter to {&quot;groupId&quot;:XXX}, where XXX is the group ID. You can call the <a href="~~DescribeGroupStruct~~">DescribeGroupStruct</a> operation to obtain the value.</li>
     * <li>If TagType is set to tag, set this parameter to {&quot;tagId&quot;:XXX}, where XXX is the tag ID. You can call the <a href="~~DescribeGroupedTags~~">DescribeGroupedTags</a> operation to obtain the value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;tagId&quot;:7804789}</p>
     */
    @NameInMap("TagContext")
    public String tagContext;

    /**
     * <p>The tagging type. Valid values:</p>
     * <ul>
     * <li><strong>group</strong>: group</li>
     * <li><strong>tag</strong>: tag</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tag</p>
     */
    @NameInMap("TagType")
    public String tagType;

    public static CreateOrUpdateAutoTagRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOrUpdateAutoTagRuleRequest self = new CreateOrUpdateAutoTagRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateOrUpdateAutoTagRuleRequest setCheckAll(Boolean checkAll) {
        this.checkAll = checkAll;
        return this;
    }
    public Boolean getCheckAll() {
        return this.checkAll;
    }

    public CreateOrUpdateAutoTagRuleRequest setExpression(String expression) {
        this.expression = expression;
        return this;
    }
    public String getExpression() {
        return this.expression;
    }

    public CreateOrUpdateAutoTagRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public CreateOrUpdateAutoTagRuleRequest setRuleDesc(String ruleDesc) {
        this.ruleDesc = ruleDesc;
        return this;
    }
    public String getRuleDesc() {
        return this.ruleDesc;
    }

    public CreateOrUpdateAutoTagRuleRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

    public CreateOrUpdateAutoTagRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public CreateOrUpdateAutoTagRuleRequest setTagContext(String tagContext) {
        this.tagContext = tagContext;
        return this;
    }
    public String getTagContext() {
        return this.tagContext;
    }

    public CreateOrUpdateAutoTagRuleRequest setTagType(String tagType) {
        this.tagType = tagType;
        return this;
    }
    public String getTagType() {
        return this.tagType;
    }

}
