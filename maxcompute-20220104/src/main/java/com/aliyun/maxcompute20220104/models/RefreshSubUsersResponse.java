// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RefreshSubUsersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RefreshSubUsersResponseBody body;

    public static RefreshSubUsersResponse build(java.util.Map<String, ?> map) throws Exception {
        RefreshSubUsersResponse self = new RefreshSubUsersResponse();
        return TeaModel.build(map, self);
    }

    public RefreshSubUsersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RefreshSubUsersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RefreshSubUsersResponse setBody(RefreshSubUsersResponseBody body) {
        this.body = body;
        return this;
    }
    public RefreshSubUsersResponseBody getBody() {
        return this.body;
    }

}
