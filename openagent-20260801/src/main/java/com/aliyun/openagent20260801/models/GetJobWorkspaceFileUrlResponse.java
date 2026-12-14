// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class GetJobWorkspaceFileUrlResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetJobWorkspaceFileUrlResponseBody body;

    public static GetJobWorkspaceFileUrlResponse build(java.util.Map<String, ?> map) throws Exception {
        GetJobWorkspaceFileUrlResponse self = new GetJobWorkspaceFileUrlResponse();
        return TeaModel.build(map, self);
    }

    public GetJobWorkspaceFileUrlResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetJobWorkspaceFileUrlResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetJobWorkspaceFileUrlResponse setBody(GetJobWorkspaceFileUrlResponseBody body) {
        this.body = body;
        return this;
    }
    public GetJobWorkspaceFileUrlResponseBody getBody() {
        return this.body;
    }

}
