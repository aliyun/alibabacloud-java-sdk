// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleStatusRequest extends TeaModel {
    /**
     * <p>The WAF protection feature module to query. Valid values:</p>
     * <ul>
     * <li><strong>waf</strong>: rule protection engine</li>
     * <li><strong>dld</strong>: deep learning engine</li>
     * <li><strong>tamperproof</strong>: web tamper-proofing</li>
     * <li><strong>dlp</strong>: sensitive data leakage prevention</li>
     * <li><strong>normalized</strong>: proactive defense</li>
     * <li><strong>bot_crawler</strong>: allowed crawlers</li>
     * <li><strong>bot_intelligence</strong>: bot threat intelligence</li>
     * <li><strong>antifraud</strong>: data risk control</li>
     * <li><strong>bot_algorithm</strong>: intelligent algorithm</li>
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
     * <p>Only one feature module can be specified.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf</p>
     */
    @NameInMap("DefenseType")
    public String defenseType;

    /**
     * <p>The domain name of the website to query.</p>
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
     * <p>The ID of the WAF instance to query.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> to query the ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-zz11sr5****</p>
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
     * <p>For more information about resource groups, refer to <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek2hw7****ftqi</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeProtectionModuleStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleStatusRequest self = new DescribeProtectionModuleStatusRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleStatusRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public DescribeProtectionModuleStatusRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeProtectionModuleStatusRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeProtectionModuleStatusRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeProtectionModuleStatusRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
