// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyIdpStatusRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the identity source.</p>
     * 
     * <strong>example:</strong>
     * <p>idp-hlyexfvwert9m8****</p>
     */
    @NameInMap("IdpId")
    public String idpId;

    /**
     * <p>The new status of the identity source.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Long status;

    public static ModifyIdpStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyIdpStatusRequest self = new ModifyIdpStatusRequest();
        return TeaModel.build(map, self);
    }

    public ModifyIdpStatusRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public ModifyIdpStatusRequest setIdpId(String idpId) {
        this.idpId = idpId;
        return this;
    }
    public String getIdpId() {
        return this.idpId;
    }

    public ModifyIdpStatusRequest setStatus(Long status) {
        this.status = status;
        return this;
    }
    public Long getStatus() {
        return this.status;
    }

}
