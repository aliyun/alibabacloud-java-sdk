// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CheckRamRoleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CheckRamRoleResponseBody body;

    public static CheckRamRoleResponse build(java.util.Map<String, ?> map) throws Exception {
        CheckRamRoleResponse self = new CheckRamRoleResponse();
        return TeaModel.build(map, self);
    }

    public CheckRamRoleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CheckRamRoleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CheckRamRoleResponse setBody(CheckRamRoleResponseBody body) {
        this.body = body;
        return this;
    }
    public CheckRamRoleResponseBody getBody() {
        return this.body;
    }

}
