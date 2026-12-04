// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSparkSessionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSparkSessionResponseBody body;

    public static GetSparkSessionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSparkSessionResponse self = new GetSparkSessionResponse();
        return TeaModel.build(map, self);
    }

    public GetSparkSessionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSparkSessionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSparkSessionResponse setBody(GetSparkSessionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSparkSessionResponseBody getBody() {
        return this.body;
    }

}
