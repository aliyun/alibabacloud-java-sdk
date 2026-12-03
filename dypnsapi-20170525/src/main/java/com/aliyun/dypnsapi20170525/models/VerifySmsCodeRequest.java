// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class VerifySmsCodeRequest extends TeaModel {
    /**
     * <p>The mobile phone number. This parameter is returned when the SMS verification code is obtained.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1321111****</p>
     */
    @NameInMap("PhoneNumber")
    public String phoneNumber;

    /**
     * <p>The verification code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12****</p>
     */
    @NameInMap("SmsCode")
    public String smsCode;

    /**
     * <p>The SMS token.
     * When you successfully call the operation for sending verification codes in the SMS verification code SDK, the end user receives an SMS verification code, and the SDK returns an SmsToken for SMS verification code validation. For Android clients, call the sendVerifyCode operation to send the verification code. For iOS clients, call the sendVerifyCodeWithTimeout operation to send the verification code. For more information, see <a href="https://help.aliyun.com/document_detail/400434.html">Integration overview</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sddsbvdbvjd****</p>
     */
    @NameInMap("SmsToken")
    public String smsToken;

    public static VerifySmsCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifySmsCodeRequest self = new VerifySmsCodeRequest();
        return TeaModel.build(map, self);
    }

    public VerifySmsCodeRequest setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public VerifySmsCodeRequest setSmsCode(String smsCode) {
        this.smsCode = smsCode;
        return this;
    }
    public String getSmsCode() {
        return this.smsCode;
    }

    public VerifySmsCodeRequest setSmsToken(String smsToken) {
        this.smsToken = smsToken;
        return this;
    }
    public String getSmsToken() {
        return this.smsToken;
    }

}
