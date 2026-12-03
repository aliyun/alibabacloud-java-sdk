// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class CreateStoryboardResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateStoryboardResponseBody body;

    public static CreateStoryboardResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateStoryboardResponse self = new CreateStoryboardResponse();
        return TeaModel.build(map, self);
    }

    public CreateStoryboardResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateStoryboardResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateStoryboardResponse setBody(CreateStoryboardResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateStoryboardResponseBody getBody() {
        return this.body;
    }

}
