// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitMontageJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitMontageJobResponseBody body;

    public static SubmitMontageJobResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitMontageJobResponse self = new SubmitMontageJobResponse();
        return TeaModel.build(map, self);
    }

    public SubmitMontageJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitMontageJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitMontageJobResponse setBody(SubmitMontageJobResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitMontageJobResponseBody getBody() {
        return this.body;
    }

}
