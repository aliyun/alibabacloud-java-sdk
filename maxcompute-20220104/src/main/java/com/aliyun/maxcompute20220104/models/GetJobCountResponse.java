// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobCountResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetJobCountResponseBody body;

    public static GetJobCountResponse build(java.util.Map<String, ?> map) throws Exception {
        GetJobCountResponse self = new GetJobCountResponse();
        return TeaModel.build(map, self);
    }

    public GetJobCountResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetJobCountResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetJobCountResponse setBody(GetJobCountResponseBody body) {
        this.body = body;
        return this;
    }
    public GetJobCountResponseBody getBody() {
        return this.body;
    }

}
