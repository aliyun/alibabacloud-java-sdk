// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetVideoEnhanceJobResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetVideoEnhanceJobResponseBody body;

    public static GetVideoEnhanceJobResponse build(java.util.Map<String, ?> map) throws Exception {
        GetVideoEnhanceJobResponse self = new GetVideoEnhanceJobResponse();
        return TeaModel.build(map, self);
    }

    public GetVideoEnhanceJobResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetVideoEnhanceJobResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetVideoEnhanceJobResponse setBody(GetVideoEnhanceJobResponseBody body) {
        this.body = body;
        return this;
    }
    public GetVideoEnhanceJobResponseBody getBody() {
        return this.body;
    }

}
