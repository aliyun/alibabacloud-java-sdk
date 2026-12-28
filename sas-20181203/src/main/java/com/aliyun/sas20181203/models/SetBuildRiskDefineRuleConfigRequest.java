// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetBuildRiskDefineRuleConfigRequest extends TeaModel {
    /**
     * <p>The risk items for the risk scan configuration of image build instructions. Valid values:</p>
     * <ul>
     * <li><strong>classKey</strong>: the value of the ClassKey field in RuleTree</li>
     * <li><strong>ruleList</strong>: the value of the RuleKey field in RuleList<blockquote>
     * <p>Call the <a href="~~GetBuildRiskDefineRuleConfig~~">GetBuildRiskDefineRuleConfig</a> operation to obtain this parameter.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[
     *     {
     *         &quot;classKey&quot;: &quot;other&quot;,
     *         &quot;ruleList&quot;: [
     *             &quot;add&quot;,
     *             &quot;apk&quot;
     *         ]
     *     }
     * ]</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static SetBuildRiskDefineRuleConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        SetBuildRiskDefineRuleConfigRequest self = new SetBuildRiskDefineRuleConfigRequest();
        return TeaModel.build(map, self);
    }

    public SetBuildRiskDefineRuleConfigRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public SetBuildRiskDefineRuleConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
