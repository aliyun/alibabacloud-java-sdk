// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerBasicDetailRequest extends TeaModel {
    /**
     * <p>The account association type. Valid values: 1: Cloud association. 2: MaaS association.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BusinessRelationType")
    public Integer businessRelationType;

    /**
     * <p>The account ID (customer UID). It must be a positive number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("CustomerPk")
    public Long customerPk;

    public static GetCustomerBasicDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerBasicDetailRequest self = new GetCustomerBasicDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetCustomerBasicDetailRequest setBusinessRelationType(Integer businessRelationType) {
        this.businessRelationType = businessRelationType;
        return this;
    }
    public Integer getBusinessRelationType() {
        return this.businessRelationType;
    }

    public GetCustomerBasicDetailRequest setCustomerPk(Long customerPk) {
        this.customerPk = customerPk;
        return this;
    }
    public Long getCustomerPk() {
        return this.customerPk;
    }

}
