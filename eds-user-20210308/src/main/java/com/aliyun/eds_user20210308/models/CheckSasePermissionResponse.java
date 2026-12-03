// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class CheckSasePermissionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckSasePermissionResponseBody body;

    public static CheckSasePermissionResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckSasePermissionResponse self = new CheckSasePermissionResponse();
        return TeaModel.build(map, self);
    }

    public CheckSasePermissionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckSasePermissionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckSasePermissionResponse setBody(CheckSasePermissionResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckSasePermissionResponseBody getBody() {
        return this.body;
    }

}
