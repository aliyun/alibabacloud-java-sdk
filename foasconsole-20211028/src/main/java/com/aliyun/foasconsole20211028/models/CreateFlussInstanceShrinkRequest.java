// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CreateFlussInstanceShrinkRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable auto-renewal for the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoRenew")
    public String autoRenew;

    /**
     * <p>The subscription duration. The unit is specified by <code>PricingCycle</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("Duration")
    public Integer duration;

    /**
     * <p>The resource specifications of the Fluss instance, including the specifications and quantity of TabletServers, the cloud disk capacity, and the fixed and elastic compute resources for lake-stream integration synchronization.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FlussResourceSpec")
    public String flussResourceSpecShrink;

    /**
     * <p>Specifies whether to enable cross-zone high-availability deployment.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Ha")
    public String ha;

    /**
     * <p>The name of the Fluss instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>fluss-test</p>
     */
    @NameInMap("InstanceName")
    public String instanceName;

    /**
     * <p>The unit of the subscription duration. Only <code>Year</code> and <code>Month</code> are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("PricingCycle")
    public String pricingCycle;

    /**
     * <p>The coupon code used for this subscription.</p>
     * 
     * <strong>example:</strong>
     * <p>500043499350689</p>
     */
    @NameInMap("PromotionCode")
    public String promotionCode;

    /**
     * <p>The ID of the region where the Fluss instance is created.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>Specifies whether to use a coupon for this subscription.</p>
     */
    @NameInMap("UsePromotionCode")
    public Boolean usePromotionCode;

    /**
     * <p>The IDs of the vSwitches used to deploy the Fluss instance. Each vSwitch corresponds to a zone.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("VSwitchIds")
    public String vSwitchIdsShrink;

    /**
     * <p>The ID of the virtual private cloud (VPC) where the Fluss instance is deployed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vpc-2ze9xoh8qyt1rnxfmfcdi</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static CreateFlussInstanceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFlussInstanceShrinkRequest self = new CreateFlussInstanceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateFlussInstanceShrinkRequest setAutoRenew(String autoRenew) {
        this.autoRenew = autoRenew;
        return this;
    }
    public String getAutoRenew() {
        return this.autoRenew;
    }

    public CreateFlussInstanceShrinkRequest setDuration(Integer duration) {
        this.duration = duration;
        return this;
    }
    public Integer getDuration() {
        return this.duration;
    }

    public CreateFlussInstanceShrinkRequest setFlussResourceSpecShrink(String flussResourceSpecShrink) {
        this.flussResourceSpecShrink = flussResourceSpecShrink;
        return this;
    }
    public String getFlussResourceSpecShrink() {
        return this.flussResourceSpecShrink;
    }

    public CreateFlussInstanceShrinkRequest setHa(String ha) {
        this.ha = ha;
        return this;
    }
    public String getHa() {
        return this.ha;
    }

    public CreateFlussInstanceShrinkRequest setInstanceName(String instanceName) {
        this.instanceName = instanceName;
        return this;
    }
    public String getInstanceName() {
        return this.instanceName;
    }

    public CreateFlussInstanceShrinkRequest setPricingCycle(String pricingCycle) {
        this.pricingCycle = pricingCycle;
        return this;
    }
    public String getPricingCycle() {
        return this.pricingCycle;
    }

    public CreateFlussInstanceShrinkRequest setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
    }
    public String getPromotionCode() {
        return this.promotionCode;
    }

    public CreateFlussInstanceShrinkRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public CreateFlussInstanceShrinkRequest setUsePromotionCode(Boolean usePromotionCode) {
        this.usePromotionCode = usePromotionCode;
        return this;
    }
    public Boolean getUsePromotionCode() {
        return this.usePromotionCode;
    }

    public CreateFlussInstanceShrinkRequest setVSwitchIdsShrink(String vSwitchIdsShrink) {
        this.vSwitchIdsShrink = vSwitchIdsShrink;
        return this;
    }
    public String getVSwitchIdsShrink() {
        return this.vSwitchIdsShrink;
    }

    public CreateFlussInstanceShrinkRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
