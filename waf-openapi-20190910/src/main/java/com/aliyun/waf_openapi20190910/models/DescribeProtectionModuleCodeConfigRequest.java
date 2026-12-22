// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class DescribeProtectionModuleCodeConfigRequest extends TeaModel {
    /**
     * <p>The type of code to query. Set the value to <strong>14</strong>, which indicates region codes applicable to the region-level IP blacklist configuration of WAF.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>14</p>
     */
    @NameInMap("CodeType")
    public Integer codeType;

    /**
     * <p>The type of region code to query. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: queries region codes for regions inside the Chinese mainland.</li>
     * <li><strong>1</strong>: queries region codes for regions outside the Chinese mainland.</li>
     * </ul>
     * <p>If you do not specify this parameter, region codes of all types are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("CodeValue")
    public Integer codeValue;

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
     * <p>The region where the WAF instance resides. Valid values: cn-hangzhou for the Chinese mainland, and ap-southeast-1 for regions outside the Chinese mainland.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the resource group to which the website domain name belongs in Resource Management. If you do not specify this parameter, the default resource group is used.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm2pz25js****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static DescribeProtectionModuleCodeConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeProtectionModuleCodeConfigRequest self = new DescribeProtectionModuleCodeConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribeProtectionModuleCodeConfigRequest setCodeType(Integer codeType) {
        this.codeType = codeType;
        return this;
    }
    public Integer getCodeType() {
        return this.codeType;
    }

    public DescribeProtectionModuleCodeConfigRequest setCodeValue(Integer codeValue) {
        this.codeValue = codeValue;
        return this;
    }
    public Integer getCodeValue() {
        return this.codeValue;
    }

    public DescribeProtectionModuleCodeConfigRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeProtectionModuleCodeConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeProtectionModuleCodeConfigRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
