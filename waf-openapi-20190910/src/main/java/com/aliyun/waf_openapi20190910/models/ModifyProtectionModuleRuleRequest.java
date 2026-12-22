// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class ModifyProtectionModuleRuleRequest extends TeaModel {
    /**
     * <p>The protection feature module to which the rule configuration belongs. Valid values:</p>
     * <ul>
     * <li><p><strong>tamperproof</strong>: web tamper-proofing rules.</p>
     * </li>
     * <li><p><strong>dlp</strong>: sensitive information leak prevention rules.</p>
     * </li>
     * <li><p><strong>ng_account</strong>: account security rules.</p>
     * </li>
     * <li><p><strong>bot_intelligence</strong>: crawler threat intelligence.</p>
     * </li>
     * <li><p><strong>antifraud</strong>: data risk control protection requests.</p>
     * </li>
     * <li><p><strong>antifraud_js</strong>: data risk control JS insertion pages.</p>
     * </li>
     * <li><p><strong>bot_algorithm</strong>: intelligent algorithm rules for bot management.</p>
     * </li>
     * <li><p><strong>bot_wxbb_pkg</strong>: version protection rules for app protection.</p>
     * </li>
     * <li><p><strong>bot_wxbb</strong>: path protection rules for app protection.</p>
     * </li>
     * <li><p><strong>ac_blacklist</strong>: IP blacklist rules.</p>
     * </li>
     * <li><p><strong>ac_highfreq</strong>: automatic blocking rules for high-frequency web attack IP addresses.</p>
     * </li>
     * <li><p><strong>ac_dirscan</strong>: folder scan protection rules.</p>
     * </li>
     * <li><p><strong>ac_custom</strong>: custom mitigation policy rules.</p>
     * </li>
     * <li><p><strong>whitelist</strong>: whitelist rules.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ac_custom</p>
     */
    @NameInMap("DefenseType")
    public String defenseType;

    /**
     * <p>The domain name whose rule configurations you want to modify.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/86373.html">DescribeDomainNames</a> to query all domain names that are added to WAF for protection.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>Instance ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> to query instance ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-0xldbqt****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The version number of the rule configuration to modify.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/100398.html">DescribeProtectionModuleRules</a> to query the version number of a rule configuration.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("LockVersion")
    public Long lockVersion;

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
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek2lav****s77i</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The rule configuration content, specified as a string converted from a JSON object constructed with a series of parameters.</p>
     * <blockquote>
     * <p>The specific parameters vary depending on the protection module configuration (<strong>DefenseType</strong>) you specify. For more information, see the detailed description of the Rule parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;action&quot;:&quot;monitor&quot;,&quot;name&quot;:&quot;test&quot;,&quot;scene&quot;:&quot;custom_acl&quot;,&quot;conditions&quot;:[{&quot;opCode&quot;:1,&quot;key&quot;:&quot;URL&quot;,&quot;values&quot;:&quot;/example&quot;}]}</p>
     */
    @NameInMap("Rule")
    public String rule;

    /**
     * <p>The ID of the rule configuration to modify.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/100398.html">DescribeProtectionModuleRules</a> to query the IDs of all created rules.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>369998</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    public static ModifyProtectionModuleRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyProtectionModuleRuleRequest self = new ModifyProtectionModuleRuleRequest();
        return TeaModel.build(map, self);
    }

    public ModifyProtectionModuleRuleRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public ModifyProtectionModuleRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ModifyProtectionModuleRuleRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyProtectionModuleRuleRequest setLockVersion(Long lockVersion) {
        this.lockVersion = lockVersion;
        return this;
    }
    public Long getLockVersion() {
        return this.lockVersion;
    }

    public ModifyProtectionModuleRuleRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyProtectionModuleRuleRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModifyProtectionModuleRuleRequest setRule(String rule) {
        this.rule = rule;
        return this;
    }
    public String getRule() {
        return this.rule;
    }

    public ModifyProtectionModuleRuleRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

}
