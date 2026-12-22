// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleModeRequest extends TeaModel {
    /**
     * <p>The protection module whose pattern you want to query. Valid values:</p>
     * <ul>
     * <li><strong>waf</strong>: the rule protection engine.</li>
     * <li><strong>dld</strong>: the deep learning engine.</li>
     * <li><strong>ac_cc</strong>: HTTP flood protection.</li>
     * <li><strong>antifraud</strong>: data risk control.</li>
     * <li><strong>normalized</strong>: proactive defense.</li>
     * </ul>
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
     * <p>The domain name must be added to WAF for protection. You can call the <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> operation to query all domain names that are added to WAF.</p>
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
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query the ID of the WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf-cn-tl32ast****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The region where the WAF instance resides. Valid values: cn-hangzhou (the Chinese mainland) and ap-southeast-1 (outside the Chinese mainland).</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the domain name belongs in Resource Management. If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-atstuj3rtop****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeProtectionModuleModeRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleModeRequest self = new DescribeProtectionModuleModeRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleModeRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public DescribeProtectionModuleModeRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeProtectionModuleModeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeProtectionModuleModeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeProtectionModuleModeRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
