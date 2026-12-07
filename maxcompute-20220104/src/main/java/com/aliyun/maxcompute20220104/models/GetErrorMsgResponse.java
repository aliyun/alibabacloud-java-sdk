// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetErrorMsgResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetErrorMsgResponseBody body;

    public static GetErrorMsgResponse build(java.util.Map<String, ?> map) throws Exception {
        GetErrorMsgResponse self = new GetErrorMsgResponse();
        return TeaModel.build(map, self);
    }

    public GetErrorMsgResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetErrorMsgResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetErrorMsgResponse setBody(GetErrorMsgResponseBody body) {
        this.body = body;
        return this;
    }
    public GetErrorMsgResponseBody getBody() {
        return this.body;
    }

}
