// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateOutboundInternetAddressRequest extends TeaModel {
    /**
     * <p>The JSON request body. The oldAddressList parameter specifies the list of addresses before the update, which can be obtained by calling ListOutboundInternetAddress. The newAddressList parameter specifies the list of addresses after the update. Addresses can include ports.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;oldAddressList&quot;:[],&quot;newAddressList&quot;:[&quot;data.example.com:443&quot;]}</p>
     */
    @NameInMap("body")
    public String body;

    public static UpdateOutboundInternetAddressRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateOutboundInternetAddressRequest self = new UpdateOutboundInternetAddressRequest();
        return TeaModel.build(map, self);
    }

    public UpdateOutboundInternetAddressRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}
