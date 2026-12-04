// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetAclAuthInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAclAuthInfoResponseBody body;

    public static GetAclAuthInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAclAuthInfoResponse self = new GetAclAuthInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetAclAuthInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAclAuthInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAclAuthInfoResponse setBody(GetAclAuthInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAclAuthInfoResponseBody getBody() {
        return this.body;
    }

}
