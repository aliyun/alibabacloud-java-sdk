// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetUserInfoByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetUserInfoByProjectResponseBody body;

    public static GetUserInfoByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetUserInfoByProjectResponse self = new GetUserInfoByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetUserInfoByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetUserInfoByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetUserInfoByProjectResponse setBody(GetUserInfoByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetUserInfoByProjectResponseBody getBody() {
        return this.body;
    }

}
