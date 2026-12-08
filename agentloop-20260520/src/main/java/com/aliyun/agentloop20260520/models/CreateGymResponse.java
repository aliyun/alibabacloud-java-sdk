// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateGymResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateGymResponseBody body;

    public static CreateGymResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateGymResponse self = new CreateGymResponse();
        return TeaModel.build(map, self);
    }

    public CreateGymResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateGymResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateGymResponse setBody(CreateGymResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateGymResponseBody getBody() {
        return this.body;
    }

}
