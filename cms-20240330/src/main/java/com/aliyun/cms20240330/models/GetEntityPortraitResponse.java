// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEntityPortraitResponseBody body;

    public static GetEntityPortraitResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitResponse self = new GetEntityPortraitResponse();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEntityPortraitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEntityPortraitResponse setBody(GetEntityPortraitResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEntityPortraitResponseBody getBody() {
        return this.body;
    }

}
