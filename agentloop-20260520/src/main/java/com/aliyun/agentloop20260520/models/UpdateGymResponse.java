// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateGymResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateGymResponseBody body;

    public static UpdateGymResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateGymResponse self = new UpdateGymResponse();
        return TeaModel.build(map, self);
    }

    public UpdateGymResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateGymResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateGymResponse setBody(UpdateGymResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateGymResponseBody getBody() {
        return this.body;
    }

}
