// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class SetDomainRuleGroupRequest extends TeaModel {
    /**
     * <p>The list of domain names for which you want to configure the protection rule group. The value is a string converted from an array.</p>
     * <p>You can configure multiple domain names at a time in the following format: <code>[&quot;&lt;Domain name 1&gt;&quot;,&quot;&lt;Domain name 2&gt;&quot;,...]</code>.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> operation to query all domain names that are added to WAF.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;<a href="http://www.aliyundoc.com%22%5D">www.aliyundoc.com&quot;]</a></p>
     */
    @NameInMap("Domains")
    public String domains;

    /**
     * <p>Instance ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query instance ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-tl32ast****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the website domain name belongs in Resource Management.</p>
     * <p>If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The ID of the protection rule group to be applied to the rule protection engine. Valid values:</p>
     * <ul>
     * <li><strong>1011</strong>: the built-in strict rule group of WAF.</li>
     * <li><strong>1012</strong>: the built-in medium rule group of WAF.</li>
     * <li><strong>1013</strong>: the built-in loose rule group of WAF.</li>
     * </ul>
     * <p>In addition to the preceding built-in rule groups, you can also specify the ID of a custom rule group.</p>
     * <blockquote>
     * <p>You can obtain the ID of a custom rule group on the <strong>Protection Rule Group</strong> page in the <a href="https://yundun.console.aliyun.com/?p=wafnext">Web Application Firewall console</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1012</p>
     */
    @NameInMap("RuleGroupId")
    public Long ruleGroupId;

    /**
     * <p>Specifies whether to enable the intelligent rule hosting feature. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disables the feature.</li>
     * <li><strong>1</strong>: enables the feature. This is the default value.</li>
     * </ul>
     * <p>Intelligent rule hosting allows WAF to intelligently learn the behavior patterns of historical service traffic, identify protection rules that may cause false positives for normal services, and automatically configure the web intrusion protection whitelist to bypass the corresponding protection rules in specific service protection scenarios. After the risk of false positives is eliminated, the bypassed protection rules are restored.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("WafAiStatus")
    public Integer wafAiStatus;

    /**
     * <p>The version number configured for the current settings to implement optimistic locking.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("WafVersion")
    public Long wafVersion;

    public static SetDomainRuleGroupRequest build(java.util.Map<String, ?> map) throws Exception {
        SetDomainRuleGroupRequest self = new SetDomainRuleGroupRequest();
        return TeaModel.build(map, self);
    }

    public SetDomainRuleGroupRequest setDomains(String domains) {
        this.domains = domains;
        return this;
    }
    public String getDomains() {
        return this.domains;
    }

    public SetDomainRuleGroupRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public SetDomainRuleGroupRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public SetDomainRuleGroupRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public SetDomainRuleGroupRequest setRuleGroupId(Long ruleGroupId) {
        this.ruleGroupId = ruleGroupId;
        return this;
    }
    public Long getRuleGroupId() {
        return this.ruleGroupId;
    }

    public SetDomainRuleGroupRequest setWafAiStatus(Integer wafAiStatus) {
        this.wafAiStatus = wafAiStatus;
        return this;
    }
    public Integer getWafAiStatus() {
        return this.wafAiStatus;
    }

    public SetDomainRuleGroupRequest setWafVersion(Long wafVersion) {
        this.wafVersion = wafVersion;
        return this;
    }
    public Long getWafVersion() {
        return this.wafVersion;
    }

}
