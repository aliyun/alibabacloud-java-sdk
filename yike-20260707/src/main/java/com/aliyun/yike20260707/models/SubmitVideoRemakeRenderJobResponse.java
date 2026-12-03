// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoRemakeRenderJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitVideoRemakeRenderJobResponseBody body;

    public static SubmitVideoRemakeRenderJobResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoRemakeRenderJobResponse self = new SubmitVideoRemakeRenderJobResponse();
        return TeaModel.build(map, self);
    }

    public SubmitVideoRemakeRenderJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitVideoRemakeRenderJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitVideoRemakeRenderJobResponse setBody(SubmitVideoRemakeRenderJobResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitVideoRemakeRenderJobResponseBody getBody() {
        return this.body;
    }

}
