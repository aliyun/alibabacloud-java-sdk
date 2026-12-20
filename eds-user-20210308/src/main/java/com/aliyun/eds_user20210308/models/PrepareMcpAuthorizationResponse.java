// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class PrepareMcpAuthorizationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PrepareMcpAuthorizationResponseBody body;

    public static PrepareMcpAuthorizationResponse build(java.util.Map<String, ?> map) throws Exception {
        PrepareMcpAuthorizationResponse self = new PrepareMcpAuthorizationResponse();
        return TeaModel.build(map, self);
    }

    public PrepareMcpAuthorizationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PrepareMcpAuthorizationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PrepareMcpAuthorizationResponse setBody(PrepareMcpAuthorizationResponseBody body) {
        this.body = body;
        return this;
    }
    public PrepareMcpAuthorizationResponseBody getBody() {
        return this.body;
    }

}
