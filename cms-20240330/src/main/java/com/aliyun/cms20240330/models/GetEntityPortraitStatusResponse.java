// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEntityPortraitStatusResponseBody body;

    public static GetEntityPortraitStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitStatusResponse self = new GetEntityPortraitStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEntityPortraitStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEntityPortraitStatusResponse setBody(GetEntityPortraitStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEntityPortraitStatusResponseBody getBody() {
        return this.body;
    }

}
