// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCheckServiceLinkedRoleResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpCheckServiceLinkedRoleResponseBody body;

    public static SddpCheckServiceLinkedRoleResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpCheckServiceLinkedRoleResponse self = new SddpCheckServiceLinkedRoleResponse();
        return TeaModel.build(map, self);
    }

    public SddpCheckServiceLinkedRoleResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpCheckServiceLinkedRoleResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpCheckServiceLinkedRoleResponse setBody(SddpCheckServiceLinkedRoleResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpCheckServiceLinkedRoleResponseBody getBody() {
        return this.body;
    }

}
