// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class GetInstagramUserInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetInstagramUserInfoResponseBody body;

    public static GetInstagramUserInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetInstagramUserInfoResponse self = new GetInstagramUserInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetInstagramUserInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetInstagramUserInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetInstagramUserInfoResponse setBody(GetInstagramUserInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetInstagramUserInfoResponseBody getBody() {
        return this.body;
    }

}
