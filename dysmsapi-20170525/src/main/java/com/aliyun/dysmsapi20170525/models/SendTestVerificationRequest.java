// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SendTestVerificationRequest extends TeaModel {
    /**
     * <p>The phone number to receive the SMS message.</p>
     * 
     * <strong>example:</strong>
     * <p>1390000****</p>
     */
    @NameInMap("Phone")
    public String phone;

    public static SendTestVerificationRequest build(java.util.Map<String, ?> map) throws Exception {
        SendTestVerificationRequest self = new SendTestVerificationRequest();
        return TeaModel.build(map, self);
    }

    public SendTestVerificationRequest setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

}
