// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20190910.models;

import com.aliyun.tea.*;

public class ModifyProtectionModuleModeRequest extends TeaModel {
    /**
     * <p>The protection module. Valid values:</p>
     * <ul>
     * <li><p><strong>waf</strong>: RegEx protection engine</p>
     * </li>
     * <li><p><strong>dld</strong>: big data deep learning engine</p>
     * </li>
     * <li><p><strong>ac_cc</strong>: CC attack protection</p>
     * </li>
     * <li><p><strong>antifraud</strong>: data risk control</p>
     * </li>
     * <li><p><strong>normalized</strong>: proactive defense.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf</p>
     */
    @NameInMap("DefenseType")
    public String defenseType;

    /**
     * <p>The domain name that has been added to WAF.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query the ID of the current WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_elasticity-cn-0xldbqt****</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The protection mode.</p>
     * <blockquote>
     * <p>The meaning of the <strong>Mode</strong> value varies depending on the specified protection module (<strong>DefenseType</strong>).</p>
     * </blockquote>
     * <ul>
     * <li>RegEx protection engine (<strong>waf</strong>)<ul>
     * <li><strong>0</strong>: Block mode.</li>
     * <li><strong>1</strong>: Warn mode.</li>
     * </ul>
     * </li>
     * <li>Big data deep learning engine (<strong>dld</strong>)<ul>
     * <li><strong>0</strong>: Warn mode.</li>
     * <li><strong>1</strong>: Block mode.</li>
     * </ul>
     * </li>
     * <li>CC attack protection (<strong>ac_cc</strong>)<ul>
     * <li><strong>0</strong>: Protection mode.</li>
     * <li><strong>1</strong>: Protection-emergency mode.</li>
     * </ul>
     * </li>
     * <li>Data risk control (<strong>antifraud</strong>)<ul>
     * <li><strong>0</strong>: Warn mode.</li>
     * <li><strong>1</strong>: Block mode.</li>
     * <li><strong>2</strong>: Strict block mode.</li>
     * </ul>
     * </li>
     * <li>Proactive defense (<strong>normalized</strong>)<ul>
     * <li><strong>1</strong>: Block mode.</li>
     * <li><strong>0</strong>: Warn mode.</li>
     * </ul>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Mode")
    public Integer mode;

    /**
     * <p>The region where the WAF instance is deployed. Valid values:</p>
     * <ul>
     * <li><p><strong>cn-hangzhou</strong>: Chinese mainland.</p>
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

    public static ModifyProtectionModuleModeRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyProtectionModuleModeRequest self = new ModifyProtectionModuleModeRequest();
        return TeaModel.build(map, self);
    }

    public ModifyProtectionModuleModeRequest setDefenseType(String defenseType) {
        this.defenseType = defenseType;
        return this;
    }
    public String getDefenseType() {
        return this.defenseType;
    }

    public ModifyProtectionModuleModeRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public ModifyProtectionModuleModeRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyProtectionModuleModeRequest setMode(Integer mode) {
        this.mode = mode;
        return this;
    }
    public Integer getMode() {
        return this.mode;
    }

    public ModifyProtectionModuleModeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyProtectionModuleModeRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}
