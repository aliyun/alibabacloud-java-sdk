// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudauth_intl20220809.models;

import com.aliyun.tea.*;

public class AddressVerifyProRequest extends TeaModel {
    /**
     * <p>The list of allowed countries and regions. Only PHL (Philippines) is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>PHL</p>
     */
    @NameInMap("AllowedCountry")
    public String allowedCountry;

    /**
     * <p>The device token collected by the client SDK.</p>
     * 
     * <strong>example:</strong>
     * <p>Tk9SSUQuMS*****************ZDNmNWY5NzQxOW1o</p>
     */
    @NameInMap("DeviceToken")
    public String deviceToken;

    /**
     * <p>The product solution to be integrated. Valid values: ADD_VERIFY_PRO.</p>
     * 
     * <strong>example:</strong>
     * <p>ADD_VERIFY_PRO</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    public static AddressVerifyProRequest build(java.util.Map<String, ?> map) throws Exception {
        AddressVerifyProRequest self = new AddressVerifyProRequest();
        return TeaModel.build(map, self);
    }

    public AddressVerifyProRequest setAllowedCountry(String allowedCountry) {
        this.allowedCountry = allowedCountry;
        return this;
    }
    public String getAllowedCountry() {
        return this.allowedCountry;
    }

    public AddressVerifyProRequest setDeviceToken(String deviceToken) {
        this.deviceToken = deviceToken;
        return this;
    }
    public String getDeviceToken() {
        return this.deviceToken;
    }

    public AddressVerifyProRequest setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

}
