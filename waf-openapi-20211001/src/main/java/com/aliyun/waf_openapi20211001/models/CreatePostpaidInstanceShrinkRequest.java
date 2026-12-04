// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.waf_openapi20211001.models;

import com.aliyun.tea.*;

public class CreatePostpaidInstanceShrinkRequest extends TeaModel {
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
     * <p>rg-acfm4gh****wela</p>
     */
    @NameInMap("ResourceManagerResourceGroupId")
    public String resourceManagerResourceGroupId;

    /**
     * <p>The sale features of the instance.</p>
     */
    @NameInMap("SaleSpec")
    public String saleSpecShrink;

    public static CreatePostpaidInstanceShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreatePostpaidInstanceShrinkRequest self = new CreatePostpaidInstanceShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreatePostpaidInstanceShrinkRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreatePostpaidInstanceShrinkRequest setResourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
        this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
        return this;
    }
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    public CreatePostpaidInstanceShrinkRequest setSaleSpecShrink(String saleSpecShrink) {
        this.saleSpecShrink = saleSpecShrink;
        return this;
    }
    public String getSaleSpecShrink() {
        return this.saleSpecShrink;
    }

}
