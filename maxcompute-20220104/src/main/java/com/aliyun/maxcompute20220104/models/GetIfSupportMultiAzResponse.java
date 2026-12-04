// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetIfSupportMultiAzResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetIfSupportMultiAzResponseBody body;

    public static GetIfSupportMultiAzResponse build(java.util.Map<String, ?> map) throws Exception {
        GetIfSupportMultiAzResponse self = new GetIfSupportMultiAzResponse();
        return TeaModel.build(map, self);
    }

    public GetIfSupportMultiAzResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetIfSupportMultiAzResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetIfSupportMultiAzResponse setBody(GetIfSupportMultiAzResponseBody body) {
        this.body = body;
        return this;
    }
    public GetIfSupportMultiAzResponseBody getBody() {
        return this.body;
    }

}
