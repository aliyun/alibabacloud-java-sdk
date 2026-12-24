// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class SendItsmVerifyCodeRequest extends TeaModel {
    /**
     * <p>The ID of the contact who receives the verification code. When the verification code is sent by this ID, it is sent to the mobile phone number registered for the contact.</p>
     * 
     * <strong>example:</strong>
     * <p>72f1c6e4-2b35-4d90-8fa1-eca70b439d26</p>
     */
    @NameInMap("contactId")
    public String contactId;

    /**
     * <p>The mobile phone number used to receive the verification code in the H5 process. The number must match the registered and verified number of the contact. You can specify the country or region code by using <code>phoneCode</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>138****0000</p>
     */
    @NameInMap("phone")
    public String phone;

    /**
     * <p>The country code of the phone number, such as 86, 852, or 65. If this parameter is not specified or is set to 86, the number is considered a number in the Chinese mainland. If the value is not 86, the downstream service concatenates the number in the 00<country code><phone number> format.</p>
     * 
     * <strong>example:</strong>
     * <p>86</p>
     */
    @NameInMap("phoneCode")
    public String phoneCode;

    /**
     * <p>The H5 session token for ITSM. When sending a verification code by mobile phone number through an H5 session, pass this parameter together with <code>phone</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>[REDACTED JWT]</p>
     */
    @NameInMap("session")
    public String session;

    /**
     * <p>The name of the CloudMonitor workspace used when sending the verification code by contact ID. The H5 process uses the workspace in the session.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static SendItsmVerifyCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        SendItsmVerifyCodeRequest self = new SendItsmVerifyCodeRequest();
        return TeaModel.build(map, self);
    }

    public SendItsmVerifyCodeRequest setContactId(String contactId) {
        this.contactId = contactId;
        return this;
    }
    public String getContactId() {
        return this.contactId;
    }

    public SendItsmVerifyCodeRequest setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

    public SendItsmVerifyCodeRequest setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
        return this;
    }
    public String getPhoneCode() {
        return this.phoneCode;
    }

    public SendItsmVerifyCodeRequest setSession(String session) {
        this.session = session;
        return this;
    }
    public String getSession() {
        return this.session;
    }

    public SendItsmVerifyCodeRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
