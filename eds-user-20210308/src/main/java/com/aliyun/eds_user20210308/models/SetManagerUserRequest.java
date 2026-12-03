// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class SetManagerUserRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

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
     * <p>Specifies whether to set the user as a tenant administrator.</p>
     */
    @NameInMap("IsTenantManager")
    public Boolean isTenantManager;

    public static SetManagerUserRequest build(java.util.Map<String, ?> map) throws Exception {
        SetManagerUserRequest self = new SetManagerUserRequest();
        return TeaModel.build(map, self);
    }

    public SetManagerUserRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public SetManagerUserRequest setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public SetManagerUserRequest setIsTenantManager(Boolean isTenantManager) {
        this.isTenantManager = isTenantManager;
        return this;
    }
    public Boolean getIsTenantManager() {
        return this.isTenantManager;
    }

}
