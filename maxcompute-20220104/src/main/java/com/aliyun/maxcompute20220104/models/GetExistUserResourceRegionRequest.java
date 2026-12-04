// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetExistUserResourceRegionRequest extends TeaModel {
    /**
     * <p>Filters by billing method. Valid values: payasyougo for pay-as-you-go, and subscription for subscription.</p>
     * 
     * <strong>example:</strong>
     * <p>payasyougo</p>
     */
    @NameInMap("billingMethod")
    public String billingMethod;

    /**
     * <p>The region ID used to filter user resources.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static GetExistUserResourceRegionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetExistUserResourceRegionRequest self = new GetExistUserResourceRegionRequest();
        return TeaModel.build(map, self);
    }

    public GetExistUserResourceRegionRequest setBillingMethod(String billingMethod) {
        this.billingMethod = billingMethod;
        return this;
    }
    public String getBillingMethod() {
        return this.billingMethod;
    }

    public GetExistUserResourceRegionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
