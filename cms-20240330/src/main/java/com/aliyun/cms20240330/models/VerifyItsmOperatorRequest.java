// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class VerifyItsmOperatorRequest extends TeaModel {
    /**
     * <p>The ID of the contact in the CloudMonitor Event Center, which is used to look up the mobile phone number that receives the verification code based on the contact.</p>
     * 
     * <strong>example:</strong>
     * <p>11111111-2222-4333-8444-555555555555</p>
     */
    @NameInMap("contactId")
    public String contactId;

    /**
     * <p>The mobile phone number used for H5 verification. The number must be the same as the registered and verified mobile phone number of the contact. The country or region code is specified by <code>phoneCode</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>138****0000</p>
     */
    @NameInMap("phone")
    public String phone;

    /**
     * <p>The country code of the phone number, such as 86, 852, or 65. If this parameter is not specified or is set to 86, the number is considered a phone number in the Chinese mainland. If the value is not 86, the downstream service concatenates the number in the 00<country code><phone number> format.</p>
     * 
     * <strong>example:</strong>
     * <p>86</p>
     */
    @NameInMap("phoneCode")
    public String phoneCode;

    /**
     * <p>The H5 session credential in the event notification. This parameter must be passed together with <code>phone</code> when verification is performed by using a mobile phone number.</p>
     * 
     * <strong>example:</strong>
     * <p>[REDACTED JWT]</p>
     */
    @NameInMap("session")
    public String session;

    /**
     * <p>The workspace identifier of the CloudMonitor Event Center.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static VerifyItsmOperatorRequest build(java.util.Map<String, ?> map) throws Exception {
        VerifyItsmOperatorRequest self = new VerifyItsmOperatorRequest();
        return TeaModel.build(map, self);
    }

    public VerifyItsmOperatorRequest setContactId(String contactId) {
        this.contactId = contactId;
        return this;
    }
    public String getContactId() {
        return this.contactId;
    }

    public VerifyItsmOperatorRequest setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

    public VerifyItsmOperatorRequest setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
        return this;
    }
    public String getPhoneCode() {
        return this.phoneCode;
    }

    public VerifyItsmOperatorRequest setSession(String session) {
        this.session = session;
        return this;
    }
    public String getSession() {
        return this.session;
    }

    public VerifyItsmOperatorRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
