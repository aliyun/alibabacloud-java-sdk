// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class CreateProtectionModuleRuleRequest extends TeaModel {
    /**
     * <p>The protection feature to configure. Valid values:</p>
     * <ul>
     * <li><p><strong>waf-codec</strong>: decoding settings of the rule protection DPI engine.</p>
     * </li>
     * <li><p><strong>tamperproof</strong>: website tamper-proofing rule configuration.</p>
     * </li>
     * <li><p><strong>dlp</strong>: sensitive information leakage prevention rule configuration.</p>
     * </li>
     * <li><p><strong>ng_account</strong>: account security rule configuration.</p>
     * </li>
     * <li><p><strong>antifraud</strong>: data risk control request configuration.</p>
     * </li>
     * <li><p><strong>antifraud_js</strong>: data risk control JavaScript insertion page configuration.</p>
     * </li>
     * <li><p><strong>bot_algorithm</strong>: intelligent algorithm rules for bot management.</p>
     * </li>
     * <li><p><strong>bot_wxbb_pkg</strong>: version protection rules for app protection.</p>
     * </li>
     * <li><p><strong>bot_wxbb</strong>: path protection rules for app protection.</p>
     * </li>
     * <li><p><strong>ac_custom</strong>: custom protection policy rule configuration.</p>
     * </li>
     * <li><p><strong>whitelist</strong>: whitelist rule configuration.</p>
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
     * <p>The domain name for which you want to add a protection rule configuration.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/86373.html">DescribeDomainNames</a> operation to query all domain names that are added to WAF for protection.</p>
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
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query instance ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-0xldbqt****</p>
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
     * <p>The ID of the resource group to which the WAF instance belongs in Resource Management. Default value: empty, which indicates the default resource group.</p>
     * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-atstuj3rtop****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The rule configuration content, which is a JSON string constructed from a series of parameters.</p>
     * <blockquote>
     * <p>The specific parameters vary based on the specified protection module (<strong>DefenseType</strong>). For more information, see the detailed description of the Rule parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;action&quot;:&quot;monitor&quot;,&quot;name&quot;:&quot;test&quot;,&quot;scene&quot;:&quot;custom_acl&quot;,&quot;conditions&quot;:[{&quot;opCode&quot;:1,&quot;key&quot;:&quot;URL&quot;,&quot;values&quot;:&quot;/example&quot;}]}</p>
     */
    @NameInMap("Rule")
    public String rule;

    public static CreateProtectionModuleRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateProtectionModuleRuleRequest self = new CreateProtectionModuleRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateProtectionModuleRuleRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public CreateProtectionModuleRuleRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public CreateProtectionModuleRuleRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateProtectionModuleRuleRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateProtectionModuleRuleRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateProtectionModuleRuleRequest setRule(String rule) {
        this.rule = rule;
        return this;
    }
    public String getRule() {
        return this.rule;
    }

}
