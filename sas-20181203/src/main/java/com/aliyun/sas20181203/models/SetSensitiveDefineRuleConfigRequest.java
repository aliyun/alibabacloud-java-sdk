// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetSensitiveDefineRuleConfigRequest extends TeaModel {
    /**
     * <p>The custom rule configuration. The key can be set to the following values:</p>
     * <ul>
     * <li><strong>classKey</strong>: the keyword of the check item category.</li>
     * <li><strong>ruleList</strong>: the keyword of the rule.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;classKey&quot;: &quot;password&quot;, &quot;ruleList&quot;: [&quot;huaweicloud_ak&quot;, &quot;ak_leak&quot;]}]</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>Specifies whether to enable automatic checks for new rules. This parameter takes effect only for agentless checks. Valid values:</p>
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
    @NameInMap("EnableNewRule")
    public Integer enableNewRule;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The source of the sensitive file check item. Valid values:</p>
     * <ul>
     * <li><strong>image</strong>: image.</li>
     * <li><strong>agentless</strong>: agentless.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>agentless</p>
     */
    @NameInMap("Source")
    public String source;

    public static SetSensitiveDefineRuleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        SetSensitiveDefineRuleConfigRequest self = new SetSensitiveDefineRuleConfigRequest();
        return TeaModel.build(map, self);
    }

    public SetSensitiveDefineRuleConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public SetSensitiveDefineRuleConfigRequest setEnableNewRule(Integer enableNewRule) {
        this.enableNewRule = enableNewRule;
        return this;
    }
    public Integer getEnableNewRule() {
        return this.enableNewRule;
    }

    public SetSensitiveDefineRuleConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public SetSensitiveDefineRuleConfigRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
