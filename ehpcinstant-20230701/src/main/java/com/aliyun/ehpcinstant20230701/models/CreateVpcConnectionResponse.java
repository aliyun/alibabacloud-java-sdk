// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateVpcConnectionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateVpcConnectionResponseBody body;

    public static CreateVpcConnectionResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcConnectionResponse self = new CreateVpcConnectionResponse();
        return TeaModel.build(map, self);
    }

    public CreateVpcConnectionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateVpcConnectionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateVpcConnectionResponse setBody(CreateVpcConnectionResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateVpcConnectionResponseBody getBody() {
        return this.body;
    }

}
