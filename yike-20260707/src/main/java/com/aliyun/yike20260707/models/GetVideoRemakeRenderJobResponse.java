// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetVideoRemakeRenderJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetVideoRemakeRenderJobResponseBody body;

    public static GetVideoRemakeRenderJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetVideoRemakeRenderJobResponse self = new GetVideoRemakeRenderJobResponse();
        return TeaModel.build(map, self);
    }

    public GetVideoRemakeRenderJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetVideoRemakeRenderJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetVideoRemakeRenderJobResponse setBody(GetVideoRemakeRenderJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetVideoRemakeRenderJobResponseBody getBody() {
        return this.body;
    }

}
