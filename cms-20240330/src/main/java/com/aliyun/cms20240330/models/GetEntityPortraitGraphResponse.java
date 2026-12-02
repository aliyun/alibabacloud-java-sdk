// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitGraphResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetEntityPortraitGraphResponseBody body;

    public static GetEntityPortraitGraphResponse build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitGraphResponse self = new GetEntityPortraitGraphResponse();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitGraphResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetEntityPortraitGraphResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetEntityPortraitGraphResponse setBody(GetEntityPortraitGraphResponseBody body) {
        this.body = body;
        return this;
    }
    public GetEntityPortraitGraphResponseBody getBody() {
        return this.body;
    }

}
