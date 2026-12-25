// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ListModelCardsRequest extends TeaModel {
    /**
     * <p>The ID of the target gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-example01</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The model provider identifier used to filter model cards by provider.</p>
     * 
     * <strong>example:</strong>
     * <p>provider-xxxxxxxx</p>
     */
    @NameInMap("provider")
    public String provider;

    public static ListModelCardsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListModelCardsRequest self = new ListModelCardsRequest();
        return TeaModel.build(map, self);
    }

    public ListModelCardsRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ListModelCardsRequest setProvider(String provider) {
        this.provider = provider;
        return this;
    }
    public String getProvider() {
        return this.provider;
    }

}
