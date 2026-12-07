// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyUserPasswordExpireDaysRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of usernames for which to set the password expiration period.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("EndUserIds")
    public java.util.List<String> endUserIds;

    /**
     * <p>The password expiration period for the user, in days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PasswordExpireDays")
    public Integer passwordExpireDays;

    public static ModifyUserPasswordExpireDaysRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyUserPasswordExpireDaysRequest self = new ModifyUserPasswordExpireDaysRequest();
        return TeaModel.build(map, self);
    }

    public ModifyUserPasswordExpireDaysRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public ModifyUserPasswordExpireDaysRequest setEndUserIds(java.util.List<String> endUserIds) {
        this.endUserIds = endUserIds;
        return this;
    }
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    public ModifyUserPasswordExpireDaysRequest setPasswordExpireDays(Integer passwordExpireDays) {
        this.passwordExpireDays = passwordExpireDays;
        return this;
    }
    public Integer getPasswordExpireDays() {
        return this.passwordExpireDays;
    }

}
