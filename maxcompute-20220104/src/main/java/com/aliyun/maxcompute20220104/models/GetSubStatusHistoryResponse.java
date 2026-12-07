// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetSubStatusHistoryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetSubStatusHistoryResponseBody body;

    public static GetSubStatusHistoryResponse build(java.util.Map<String, ?> map) throws Exception {
        GetSubStatusHistoryResponse self = new GetSubStatusHistoryResponse();
        return TeaModel.build(map, self);
    }

    public GetSubStatusHistoryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetSubStatusHistoryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetSubStatusHistoryResponse setBody(GetSubStatusHistoryResponseBody body) {
        this.body = body;
        return this;
    }
    public GetSubStatusHistoryResponseBody getBody() {
        return this.body;
    }

}
