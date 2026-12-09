// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class ModifyFlussInstanceSpecShrinkRequest extends TeaModel {
    /**
     * <p>The target resource specifications after the modification. Specify the value based on the <code>FlussResourceSpec</code> structure. For example, you can specify the node specifications for TabletServer in the target specifications.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FlussResourceSpec")
    public String flussResourceSpecShrink;

    /**
     * <p>The ID of the Apache Fluss instance whose resource specifications you want to modify.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>fluss-cn-gyj4k2tbg01</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The coupon code used for this specification change.</p>
     * 
     * <strong>example:</strong>
     * <p>500011220010099</p>
     */
    @NameInMap("PromotionCode")
    public String promotionCode;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>Specifies whether to use a coupon for this specification change.</p>
     */
    @NameInMap("UsePromotionCode")
    public Boolean usePromotionCode;

    public static ModifyFlussInstanceSpecShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyFlussInstanceSpecShrinkRequest self = new ModifyFlussInstanceSpecShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ModifyFlussInstanceSpecShrinkRequest setFlussResourceSpecShrink(String flussResourceSpecShrink) {
        this.flussResourceSpecShrink = flussResourceSpecShrink;
        return this;
    }
    public String getFlussResourceSpecShrink() {
        return this.flussResourceSpecShrink;
    }

    public ModifyFlussInstanceSpecShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ModifyFlussInstanceSpecShrinkRequest setPromotionCode(String promotionCode) {
        this.promotionCode = promotionCode;
        return this;
    }
    public String getPromotionCode() {
        return this.promotionCode;
    }

    public ModifyFlussInstanceSpecShrinkRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ModifyFlussInstanceSpecShrinkRequest setUsePromotionCode(Boolean usePromotionCode) {
        this.usePromotionCode = usePromotionCode;
        return this;
    }
    public Boolean getUsePromotionCode() {
        return this.usePromotionCode;
    }

}
