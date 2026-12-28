// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class OpenFlinkAiServiceRequest extends TeaModel {
    /**
     * <p>The billing method. Valid values:</p>
     * <ul>
     * <li><p>POSTPAID: pay-as-you-go by token.</p>
     * </li>
     * <li><p>POSTPAID_CREDIT: pay-as-you-go by credit.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>POSTPAID_CREDIT</p>
     */
    @NameInMap("BillingMode")
    public String billingMode;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("Region")
    public String region;

    public static OpenFlinkAiServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        OpenFlinkAiServiceRequest self = new OpenFlinkAiServiceRequest();
        return TeaModel.build(map, self);
    }

    public OpenFlinkAiServiceRequest setBillingMode(String billingMode) {
        this.billingMode = billingMode;
        return this;
    }
    public String getBillingMode() {
        return this.billingMode;
    }

    public OpenFlinkAiServiceRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}
