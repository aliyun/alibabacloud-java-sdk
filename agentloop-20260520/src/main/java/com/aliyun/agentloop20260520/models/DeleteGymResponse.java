// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeleteGymResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteGymResponseBody body;

    public static DeleteGymResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteGymResponse self = new DeleteGymResponse();
        return TeaModel.build(map, self);
    }

    public DeleteGymResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteGymResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteGymResponse setBody(DeleteGymResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteGymResponseBody getBody() {
        return this.body;
    }

}
