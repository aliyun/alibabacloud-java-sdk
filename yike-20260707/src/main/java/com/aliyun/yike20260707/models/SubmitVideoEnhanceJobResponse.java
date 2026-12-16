// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoEnhanceJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitVideoEnhanceJobResponseBody body;

    public static SubmitVideoEnhanceJobResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoEnhanceJobResponse self = new SubmitVideoEnhanceJobResponse();
        return TeaModel.build(map, self);
    }

    public SubmitVideoEnhanceJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitVideoEnhanceJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitVideoEnhanceJobResponse setBody(SubmitVideoEnhanceJobResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitVideoEnhanceJobResponseBody getBody() {
        return this.body;
    }

}
