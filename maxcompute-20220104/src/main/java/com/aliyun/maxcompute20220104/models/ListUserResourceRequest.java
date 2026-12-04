// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListUserResourceRequest extends TeaModel {
    /**
     * <p>The billing method used for filtering. Valid values:</p>
     * <ul>
     * <li>payasyougo: pay-as-you-go</li>
     * <li>subscription: subscription</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>payasyougo</p>
     */
    @NameInMap("billingMethod")
    public String billingMethod;

    /**
     * <p>The ID of the region where the resource resides.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static ListUserResourceRequest build(java.util.Map<String, ?> map) throws Exception {
        ListUserResourceRequest self = new ListUserResourceRequest();
        return TeaModel.build(map, self);
    }

    public ListUserResourceRequest setBillingMethod(String billingMethod) {
        this.billingMethod = billingMethod;
        return this;
    }
    public String getBillingMethod() {
        return this.billingMethod;
    }

    public ListUserResourceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
