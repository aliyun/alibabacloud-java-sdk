// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateSparkSessionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSparkSessionResponseBody body;

    public static CreateSparkSessionResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSparkSessionResponse self = new CreateSparkSessionResponse();
        return TeaModel.build(map, self);
    }

    public CreateSparkSessionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSparkSessionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSparkSessionResponse setBody(CreateSparkSessionResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSparkSessionResponseBody getBody() {
        return this.body;
    }

}
