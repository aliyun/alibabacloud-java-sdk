// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCreateServiceLinkedRoleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpCreateServiceLinkedRoleResponseBody body;

    public static SddpCreateServiceLinkedRoleResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpCreateServiceLinkedRoleResponse self = new SddpCreateServiceLinkedRoleResponse();
        return TeaModel.build(map, self);
    }

    public SddpCreateServiceLinkedRoleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpCreateServiceLinkedRoleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpCreateServiceLinkedRoleResponse setBody(SddpCreateServiceLinkedRoleResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpCreateServiceLinkedRoleResponseBody getBody() {
        return this.body;
    }

}
