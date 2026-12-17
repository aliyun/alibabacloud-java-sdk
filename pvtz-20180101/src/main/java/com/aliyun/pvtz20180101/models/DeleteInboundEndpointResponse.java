// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DeleteInboundEndpointResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteInboundEndpointResponseBody body;

    public static DeleteInboundEndpointResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteInboundEndpointResponse self = new DeleteInboundEndpointResponse();
        return TeaModel.build(map, self);
    }

    public DeleteInboundEndpointResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteInboundEndpointResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteInboundEndpointResponse setBody(DeleteInboundEndpointResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteInboundEndpointResponseBody getBody() {
        return this.body;
    }

}
