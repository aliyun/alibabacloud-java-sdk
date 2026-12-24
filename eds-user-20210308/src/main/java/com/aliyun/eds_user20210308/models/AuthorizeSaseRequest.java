// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class AuthorizeSaseRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    public static AuthorizeSaseRequest build(java.util.Map<String, ?> map) throws Exception {
        AuthorizeSaseRequest self = new AuthorizeSaseRequest();
        return TeaModel.build(map, self);
    }

    public AuthorizeSaseRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

}
