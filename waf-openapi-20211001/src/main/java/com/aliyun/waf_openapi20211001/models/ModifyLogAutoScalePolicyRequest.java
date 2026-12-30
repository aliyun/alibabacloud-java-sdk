// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class ModifyLogAutoScalePolicyRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable automatic scaling for log storage capacity. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: enables automatic scaling.</li>
     * <li><strong>false</strong>: disables automatic scaling.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ExpandEnabled")
    public Boolean expandEnabled;

    /**
     * <p>The maximum log storage capacity for automatic scaling. Unit: TB. Valid values: 0.1 to 500. The value can be rounded to one decimal place. This parameter is required when <strong>ExpandEnabled</strong> is set to <strong>true</strong>.</p>
     * <blockquote>
     * <p>Automatic scaling stops when the capacity of the Logstore reaches or exceeds the specified upper limit.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("ExpandMaxCapacityTB")
    public Double expandMaxCapacityTB;

    /**
     * <p>The log storage capacity increment for each scaling event. Unit: TB. Valid values: 0.1 to 10. The value can be rounded to one decimal place. This parameter is required when <strong>ExpandEnabled</strong> is set to <strong>true</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>0.1</p>
     */
    @NameInMap("ExpandStepTB")
    public Double expandStepTB;

    /**
     * <p>The log usage threshold that triggers automatic scaling. Unit: percentage. Valid values: 50 to 95. This parameter is required when <strong>ExpandEnabled</strong> is set to <strong>true</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>70</p>
     */
    @NameInMap("ExpandThresholdPercent")
    public Integer expandThresholdPercent;

    /**
     * <p>Instance ID of the WAF instance.</p>
     * <blockquote>
     * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>waf_v3prepaid_public_cn-***</p>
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
     * <p>The ID of the Alibaba Cloud resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-dyrdyz****</p>
     */
    @NameInMap("ResourceManagerResourceGroupId")
    public String resourceManagerResourceGroupId;

    public static ModifyLogAutoScalePolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyLogAutoScalePolicyRequest self = new ModifyLogAutoScalePolicyRequest();
        return TeaModel.build(map, self);
    }

    public ModifyLogAutoScalePolicyRequest setExpandEnabled(Boolean expandEnabled) {
        this.expandEnabled = expandEnabled;
        return this;
    }
    public Boolean getExpandEnabled() {
        return this.expandEnabled;
    }

    public ModifyLogAutoScalePolicyRequest setExpandMaxCapacityTB(Double expandMaxCapacityTB) {
        this.expandMaxCapacityTB = expandMaxCapacityTB;
        return this;
    }
    public Double getExpandMaxCapacityTB() {
        return this.expandMaxCapacityTB;
    }

    public ModifyLogAutoScalePolicyRequest setExpandStepTB(Double expandStepTB) {
        this.expandStepTB = expandStepTB;
        return this;
    }
    public Double getExpandStepTB() {
        return this.expandStepTB;
    }

    public ModifyLogAutoScalePolicyRequest setExpandThresholdPercent(Integer expandThresholdPercent) {
        this.expandThresholdPercent = expandThresholdPercent;
        return this;
    }
    public Integer getExpandThresholdPercent() {
        return this.expandThresholdPercent;
    }

    public ModifyLogAutoScalePolicyRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyLogAutoScalePolicyRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ModifyLogAutoScalePolicyRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

}
