// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class BuyLxCommodityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public BuyLxCommodityResponseBody body;

    public static BuyLxCommodityResponse build(java.util.Map<String, ?> map) throws Exception {
        BuyLxCommodityResponse self = new BuyLxCommodityResponse();
        return TeaModel.build(map, self);
    }

    public BuyLxCommodityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public BuyLxCommodityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public BuyLxCommodityResponse setBody(BuyLxCommodityResponseBody body) {
        this.body = body;
        return this;
    }
    public BuyLxCommodityResponseBody getBody() {
        return this.body;
    }

}
