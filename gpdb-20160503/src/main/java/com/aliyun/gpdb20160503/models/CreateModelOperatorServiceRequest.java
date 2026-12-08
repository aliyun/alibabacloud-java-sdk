// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateModelOperatorServiceRequest extends TeaModel {
    /**
     * <p>The number of compute resource CUs for the model creation operator sub-service. The value must be an integer greater than 0. The available specifications and prices are subject to the actual sales configurations in the target region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Cu")
    public Integer cu;

    /**
     * <p>The billing method. Valid values:</p>
     * <ul>
     * <li>PostPay: pay-as-you-go. This is the default value.</li>
     * <li>PrePay: subscription. If you set this parameter to PrePay, you must also specify UsedTime and Period.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PostPay</p>
     */
    @NameInMap("PayType")
    public String payType;

    /**
     * <p>The unit of the subscription duration. This parameter is required when PayType is set to PrePay. Valid values: Month and Year. This parameter is used together with UsedTime. This parameter is not required for pay-as-you-go services.</p>
     * 
     * <strong>example:</strong>
     * <p>Month</p>
     */
    @NameInMap("Period")
    public String period;

    /**
     * <p>The ID of the region where the service resides. This parameter is required and must be consistent with the request endpoint and the purchase region.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The subscription duration. This parameter is required when PayType is set to PrePay. The value must be a string of a positive integer, and the unit is specified by Period. The actual available subscription duration is subject to the sales configurations. This parameter is not required for pay-as-you-go services.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("UsedTime")
    public String usedTime;

    public static CreateModelOperatorServiceRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateModelOperatorServiceRequest self = new CreateModelOperatorServiceRequest();
        return TeaModel.build(map, self);
    }

    public CreateModelOperatorServiceRequest setCu(Integer cu) {
        this.cu = cu;
        return this;
    }
    public Integer getCu() {
        return this.cu;
    }

    public CreateModelOperatorServiceRequest setPayType(String payType) {
        this.payType = payType;
        return this;
    }
    public String getPayType() {
        return this.payType;
    }

    public CreateModelOperatorServiceRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

    public CreateModelOperatorServiceRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateModelOperatorServiceRequest setUsedTime(String usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public String getUsedTime() {
        return this.usedTime;
    }

}
