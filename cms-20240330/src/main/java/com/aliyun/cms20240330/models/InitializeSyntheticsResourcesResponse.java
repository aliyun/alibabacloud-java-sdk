// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class InitializeSyntheticsResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public InitializeSyntheticsResourcesResponseBody body;

    public static InitializeSyntheticsResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        InitializeSyntheticsResourcesResponse self = new InitializeSyntheticsResourcesResponse();
        return TeaModel.build(map, self);
    }

    public InitializeSyntheticsResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public InitializeSyntheticsResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public InitializeSyntheticsResourcesResponse setBody(InitializeSyntheticsResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public InitializeSyntheticsResourcesResponseBody getBody() {
        return this.body;
    }

}
