// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class ModifyProtectionModuleStatusRequest extends TeaModel {
    /**
     * <p>The WAF protection feature module. Valid values:</p>
     * <ul>
     * <li><strong>waf</strong>: the rule protection engine</li>
     * <li><strong>dld</strong>: the depth learning engine</li>
     * <li><strong>tamperproof</strong>: web tamper-proofing</li>
     * <li><strong>dlp</strong>: sensitive information leakage prevention</li>
     * <li><strong>normalized</strong>: proactive defense</li>
     * <li><strong>bot_crawler</strong>: allowed crawlers</li>
     * <li><strong>bot_intelligence</strong>: crawler threat intelligence</li>
     * <li><strong>antifraud</strong>: data risk control</li>
     * <li><strong>bot_algorithm</strong>: intelligent algorithms</li>
     * <li><strong>bot_wxbb</strong>: app protection</li>
     * <li><strong>bot_wxbb_pkg</strong>: version protection in app protection</li>
     * <li><strong>ac_cc</strong>: CC security protection</li>
     * <li><strong>ac_blacklist</strong>: IP blacklist</li>
     * <li><strong>ac_highfreq</strong>: high-frequency web attack blocking in scan protection</li>
     * <li><strong>ac_dirscan</strong>: directory traversal protection in scan protection</li>
     * <li><strong>ac_scantools</strong>: scan tool blocking in scan protection</li>
     * <li><strong>ac_collaborative</strong>: collaborative defense in scan protection</li>
     * <li><strong>ac_custom</strong>: custom protection policy</li>
     * </ul>
     * <blockquote>
     * <p>You can configure only one feature module.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf</p>
     */
    @NameInMap("DefenseType")
    public String defenseType;

    /**
     * <p>The domain name of the website.</p>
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
     * <p>waf-cn-zz11sr5****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The status of the protection feature module. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disables the feature module</li>
     * <li><strong>1</strong>: enables the feature module</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ModuleStatus")
    public Integer moduleStatus;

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
     * <p>The ID of the resource group to which the WAF instance belongs in Resource Management.</p>
     * <p>If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aekztsixucs****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static ModifyProtectionModuleStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyProtectionModuleStatusRequest self = new ModifyProtectionModuleStatusRequest();
        return TeaModel.build(map, self);
    }

    public ModifyProtectionModuleStatusRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public ModifyProtectionModuleStatusRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ModifyProtectionModuleStatusRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyProtectionModuleStatusRequest setModuleStatus(Integer moduleStatus) {
        this.moduleStatus = moduleStatus;
        return this;
    }
    public Integer getModuleStatus() {
        return this.moduleStatus;
    }

    public ModifyProtectionModuleStatusRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyProtectionModuleStatusRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
