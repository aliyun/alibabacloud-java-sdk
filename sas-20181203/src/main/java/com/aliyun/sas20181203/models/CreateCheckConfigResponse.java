// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateCheckConfigResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateCheckConfigResponseBody body;

    public static CreateCheckConfigResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateCheckConfigResponse self = new CreateCheckConfigResponse();
        return TeaModel.build(map, self);
    }

    public CreateCheckConfigResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateCheckConfigResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateCheckConfigResponse setBody(CreateCheckConfigResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateCheckConfigResponseBody getBody() {
        return this.body;
    }

}
