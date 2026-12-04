// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetResourceInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetResourceInfoResponseBody body;

    public static GetResourceInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetResourceInfoResponse self = new GetResourceInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetResourceInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetResourceInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetResourceInfoResponse setBody(GetResourceInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetResourceInfoResponseBody getBody() {
        return this.body;
    }

}
