// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetNetworkLinkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetNetworkLinkResponseBody body;

    public static GetNetworkLinkResponse build(java.util.Map<String, ?> map) throws Exception {
        GetNetworkLinkResponse self = new GetNetworkLinkResponse();
        return TeaModel.build(map, self);
    }

    public GetNetworkLinkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetNetworkLinkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetNetworkLinkResponse setBody(GetNetworkLinkResponseBody body) {
        this.body = body;
        return this;
    }
    public GetNetworkLinkResponseBody getBody() {
        return this.body;
    }

}
