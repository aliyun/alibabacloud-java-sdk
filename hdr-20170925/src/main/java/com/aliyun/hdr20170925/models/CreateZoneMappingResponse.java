// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateZoneMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateZoneMappingResponseBody body;

    public static CreateZoneMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateZoneMappingResponse self = new CreateZoneMappingResponse();
        return TeaModel.build(map, self);
    }

    public CreateZoneMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateZoneMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateZoneMappingResponse setBody(CreateZoneMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateZoneMappingResponseBody getBody() {
        return this.body;
    }

}
