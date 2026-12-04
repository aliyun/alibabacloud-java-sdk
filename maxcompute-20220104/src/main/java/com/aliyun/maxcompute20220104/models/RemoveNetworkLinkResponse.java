// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveNetworkLinkResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveNetworkLinkResponseBody body;

    public static RemoveNetworkLinkResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveNetworkLinkResponse self = new RemoveNetworkLinkResponse();
        return TeaModel.build(map, self);
    }

    public RemoveNetworkLinkResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveNetworkLinkResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveNetworkLinkResponse setBody(RemoveNetworkLinkResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveNetworkLinkResponseBody getBody() {
        return this.body;
    }

}
