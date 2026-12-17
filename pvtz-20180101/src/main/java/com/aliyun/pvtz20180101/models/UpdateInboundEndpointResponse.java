// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class UpdateInboundEndpointResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateInboundEndpointResponseBody body;

    public static UpdateInboundEndpointResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateInboundEndpointResponse self = new UpdateInboundEndpointResponse();
        return TeaModel.build(map, self);
    }

    public UpdateInboundEndpointResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateInboundEndpointResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateInboundEndpointResponse setBody(UpdateInboundEndpointResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateInboundEndpointResponseBody getBody() {
        return this.body;
    }

}
