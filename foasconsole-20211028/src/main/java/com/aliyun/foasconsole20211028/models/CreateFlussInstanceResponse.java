// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class CreateFlussInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateFlussInstanceResponseBody body;

    public static CreateFlussInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateFlussInstanceResponse self = new CreateFlussInstanceResponse();
        return TeaModel.build(map, self);
    }

    public CreateFlussInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateFlussInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateFlussInstanceResponse setBody(CreateFlussInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateFlussInstanceResponseBody getBody() {
        return this.body;
    }

}
