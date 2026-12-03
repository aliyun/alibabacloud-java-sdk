// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class VerifyResourceOwnershipUniqueRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of Wuying resource group IDs for which to check resource ownership.</p>
     */
    @NameInMap("ResourceGroupIds")
    public java.util.List<String> resourceGroupIds;

    public static VerifyResourceOwnershipUniqueRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifyResourceOwnershipUniqueRequest self = new VerifyResourceOwnershipUniqueRequest();
        return TeaModel.build(map, self);
    }

    public VerifyResourceOwnershipUniqueRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public VerifyResourceOwnershipUniqueRequest setResourceGroupIds(java.util.List<String> resourceGroupIds) {
        this.resourceGroupIds = resourceGroupIds;
        return this;
    }
    public java.util.List<String> getResourceGroupIds() {
        return this.resourceGroupIds;
    }

}
