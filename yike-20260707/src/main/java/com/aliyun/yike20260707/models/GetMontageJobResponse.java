// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetMontageJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMontageJobResponseBody body;

    public static GetMontageJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMontageJobResponse self = new GetMontageJobResponse();
        return TeaModel.build(map, self);
    }

    public GetMontageJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMontageJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMontageJobResponse setBody(GetMontageJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMontageJobResponseBody getBody() {
        return this.body;
    }

}
