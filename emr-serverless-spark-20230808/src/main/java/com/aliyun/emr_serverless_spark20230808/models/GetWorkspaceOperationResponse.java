// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr_serverless_spark20230808.models;

import com.aliyun.tea.*;

public class GetWorkspaceOperationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetWorkspaceOperationResponseBody body;

    public static GetWorkspaceOperationResponse build(java.util.Map<String, ?> map) throws Exception {
        GetWorkspaceOperationResponse self = new GetWorkspaceOperationResponse();
        return TeaModel.build(map, self);
    }

    public GetWorkspaceOperationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetWorkspaceOperationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetWorkspaceOperationResponse setBody(GetWorkspaceOperationResponseBody body) {
        this.body = body;
        return this;
    }
    public GetWorkspaceOperationResponseBody getBody() {
        return this.body;
    }

}
