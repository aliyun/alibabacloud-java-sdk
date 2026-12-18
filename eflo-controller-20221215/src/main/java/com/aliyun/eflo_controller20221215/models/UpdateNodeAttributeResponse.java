// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class UpdateNodeAttributeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateNodeAttributeResponseBody body;

    public static UpdateNodeAttributeResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateNodeAttributeResponse self = new UpdateNodeAttributeResponse();
        return TeaModel.build(map, self);
    }

    public UpdateNodeAttributeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateNodeAttributeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateNodeAttributeResponse setBody(UpdateNodeAttributeResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateNodeAttributeResponseBody getBody() {
        return this.body;
    }

}
