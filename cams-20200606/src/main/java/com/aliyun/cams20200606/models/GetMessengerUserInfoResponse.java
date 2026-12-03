// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cams20200606.models;

import com.aliyun.tea.*;

public class GetMessengerUserInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMessengerUserInfoResponseBody body;

    public static GetMessengerUserInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMessengerUserInfoResponse self = new GetMessengerUserInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetMessengerUserInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMessengerUserInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMessengerUserInfoResponse setBody(GetMessengerUserInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMessengerUserInfoResponseBody getBody() {
        return this.body;
    }

}
