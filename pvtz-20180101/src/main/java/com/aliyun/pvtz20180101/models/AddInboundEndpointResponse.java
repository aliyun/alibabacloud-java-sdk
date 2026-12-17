// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class AddInboundEndpointResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddInboundEndpointResponseBody body;

    public static AddInboundEndpointResponse build(java.util.Map<String, ?> map) throws Exception {
        AddInboundEndpointResponse self = new AddInboundEndpointResponse();
        return TeaModel.build(map, self);
    }

    public AddInboundEndpointResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddInboundEndpointResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddInboundEndpointResponse setBody(AddInboundEndpointResponseBody body) {
        this.body = body;
        return this;
    }
    public AddInboundEndpointResponseBody getBody() {
        return this.body;
    }

}
