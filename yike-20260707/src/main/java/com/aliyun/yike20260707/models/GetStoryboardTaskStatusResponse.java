// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetStoryboardTaskStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetStoryboardTaskStatusResponseBody body;

    public static GetStoryboardTaskStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetStoryboardTaskStatusResponse self = new GetStoryboardTaskStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetStoryboardTaskStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetStoryboardTaskStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetStoryboardTaskStatusResponse setBody(GetStoryboardTaskStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetStoryboardTaskStatusResponseBody getBody() {
        return this.body;
    }

}
