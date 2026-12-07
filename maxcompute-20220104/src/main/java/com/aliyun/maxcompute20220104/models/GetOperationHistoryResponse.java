// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetOperationHistoryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetOperationHistoryResponseBody body;

    public static GetOperationHistoryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetOperationHistoryResponse self = new GetOperationHistoryResponse();
        return TeaModel.build(map, self);
    }

    public GetOperationHistoryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetOperationHistoryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetOperationHistoryResponse setBody(GetOperationHistoryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetOperationHistoryResponseBody getBody() {
        return this.body;
    }

}
