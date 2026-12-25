// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class VerifyItsmOperatorRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>11111111-2222-4333-8444-555555555555</p>
     */
    @NameInMap("contactId")
    public String contactId;

    /**
     * <strong>example:</strong>
     * <p>138****0000</p>
     */
    @NameInMap("phone")
    public String phone;

    /**
     * <strong>example:</strong>
     * <p>86</p>
     */
    @NameInMap("phoneCode")
    public String phoneCode;

    /**
     * <strong>example:</strong>
     * <p>[REDACTED JWT]</p>
     */
    @NameInMap("session")
    public String session;

    /**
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
