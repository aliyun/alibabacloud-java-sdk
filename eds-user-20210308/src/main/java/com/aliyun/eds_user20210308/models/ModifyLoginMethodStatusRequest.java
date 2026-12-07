// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyLoginMethodStatusRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>Specifies whether to enable the specified logon method.</p>
     */
    @NameInMap("Enable")
    public Boolean enable;

    /**
     * <p>The ID of the identity source corresponding to the logon method.</p>
     * 
     * <strong>example:</strong>
     * <p>idp-hlyexfvwert9m8****</p>
     */
    @NameInMap("IdpId")
    public String idpId;

    public static ModifyLoginMethodStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyLoginMethodStatusRequest self = new ModifyLoginMethodStatusRequest();
        return TeaModel.build(map, self);
    }

    public ModifyLoginMethodStatusRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public ModifyLoginMethodStatusRequest setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public ModifyLoginMethodStatusRequest setIdpId(String idpId) {
        this.idpId = idpId;
        return this;
    }
    public String getIdpId() {
        return this.idpId;
    }

}
