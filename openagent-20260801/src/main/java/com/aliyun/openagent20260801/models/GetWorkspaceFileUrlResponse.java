// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class GetWorkspaceFileUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetWorkspaceFileUrlResponseBody body;

    public static GetWorkspaceFileUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceFileUrlResponse self = new GetWorkspaceFileUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceFileUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetWorkspaceFileUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetWorkspaceFileUrlResponse setBody(GetWorkspaceFileUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetWorkspaceFileUrlResponseBody getBody() {
        return this.body;
    }

}
