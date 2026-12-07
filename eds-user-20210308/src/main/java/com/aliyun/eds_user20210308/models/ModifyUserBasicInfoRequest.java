// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyUserBasicInfoRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The email address of the convenience account.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:username@example.com">username@example.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The username of the convenience account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("EndUserId")
    public String endUserId;

    /**
     * <p>The phone number of the convenience account.</p>
     * 
     * <strong>example:</strong>
     * <p>1381111****</p>
     */
    @NameInMap("Phone")
    public String phone;

    /**
     * <p>The actual nickname of the convenience account.</p>
     * 
     * <strong>example:</strong>
     * <p>John Doe</p>
     */
    @NameInMap("RealNickName")
    public String realNickName;

    /**
     * <p>The remarks for the convenience account.</p>
     * 
     * <strong>example:</strong>
     * <p>R&amp;D department account</p>
     */
    @NameInMap("Remark")
    public String remark;

    public static ModifyUserBasicInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyUserBasicInfoRequest self = new ModifyUserBasicInfoRequest();
        return TeaModel.build(map, self);
    }

    public ModifyUserBasicInfoRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public ModifyUserBasicInfoRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public ModifyUserBasicInfoRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public ModifyUserBasicInfoRequest setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

    public ModifyUserBasicInfoRequest setRealNickName(String realNickName) {
        this.realNickName = realNickName;
        return this;
    }
    public String getRealNickName() {
        return this.realNickName;
    }

    public ModifyUserBasicInfoRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

}
