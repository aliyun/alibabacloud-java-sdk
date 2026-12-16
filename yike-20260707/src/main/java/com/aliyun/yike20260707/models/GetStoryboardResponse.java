// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetStoryboardResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStoryboardResponseBody body;

    public static GetStoryboardResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStoryboardResponse self = new GetStoryboardResponse();
        return TeaModel.build(map, self);
    }

    public GetStoryboardResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStoryboardResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStoryboardResponse setBody(GetStoryboardResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStoryboardResponseBody getBody() {
        return this.body;
    }

}
