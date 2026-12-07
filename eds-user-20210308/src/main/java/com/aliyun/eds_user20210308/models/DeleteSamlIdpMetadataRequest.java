// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DeleteSamlIdpMetadataRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the SAML identity source whose metadata you want to delete.</p>
     * 
     * <strong>example:</strong>
     * <p>idp-hlyexfvwert9m8****</p>
     */
    @NameInMap("IdpId")
    public String idpId;

    public static DeleteSamlIdpMetadataRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSamlIdpMetadataRequest self = new DeleteSamlIdpMetadataRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSamlIdpMetadataRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DeleteSamlIdpMetadataRequest setIdpId(String idpId) {
        this.idpId = idpId;
        return this;
    }
    public String getIdpId() {
        return this.idpId;
    }

}
