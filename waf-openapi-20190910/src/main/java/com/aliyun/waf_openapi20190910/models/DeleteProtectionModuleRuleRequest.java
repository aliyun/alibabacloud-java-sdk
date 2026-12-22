// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DeleteProtectionModuleRuleRequest extends TeaModel {
    /**
     * <p>The protection feature module to which the rule to be deleted belongs. Valid values:</p>
     * <ul>
     * <li><p><strong>waf-codec</strong>: the decoding settings of the rule protection DPI engine</p>
     * </li>
     * <li><p><strong>tamperproof</strong>: the website tamper-proofing rule configurations</p>
     * </li>
     * <li><p><strong>dlp</strong>: the sensitive information leak prevention rule configurations</p>
     * </li>
     * <li><p><strong>ng_account</strong>: the account security rule configurations</p>
     * </li>
     * <li><p><strong>antifraud</strong>: the data risk control protection request configurations</p>
     * </li>
     * <li><p><strong>antifraud_js</strong>: the JavaScript (JS) insertion page configurations for data risk control</p>
     * </li>
     * <li><p><strong>bot_algorithm</strong>: the intelligent algorithm rules for bot management</p>
     * </li>
     * <li><p><strong>bot_wxbb_pkg</strong>: the version protection rules for app protection</p>
     * </li>
     * <li><p><strong>bot_wxbb</strong>: the path protection rules for app protection</p>
     * </li>
     * <li><p><strong>ac_custom</strong>: the custom mitigation policy rule configurations</p>
     * </li>
     * <li><p><strong>whitelist</strong>: the whitelist rule configurations</p>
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
     * <p>The domain name for which you want to delete the protection rule.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> to query all domain names that are added to WAF.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyundoc.com">www.aliyundoc.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> to query the ID of the WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-mp9153****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The region where the WAF instance resides. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland</p>
     * </li>
     * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the WAF instance belongs in Resource Management. Default value: empty, which indicates the default resource group.</p>
     * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The ID of the protection rule to be deleted.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/100398.html">DescribeProtectionModuleRules</a> to query the IDs of all rules in a specified protection module.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>42754</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    public static DeleteProtectionModuleRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteProtectionModuleRuleRequest self = new DeleteProtectionModuleRuleRequest();
        return TeaModel.build(map, self);
    }

    public DeleteProtectionModuleRuleRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public DeleteProtectionModuleRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DeleteProtectionModuleRuleRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DeleteProtectionModuleRuleRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DeleteProtectionModuleRuleRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public DeleteProtectionModuleRuleRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

}
