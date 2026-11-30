// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ManageAgentEntitlementsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ManageAgentEntitlementsResponseBody body;

    public static ManageAgentEntitlementsResponse build(java.util.Map<String, ?> map) throws Exception {
        ManageAgentEntitlementsResponse self = new ManageAgentEntitlementsResponse();
        return TeaModel.build(map, self);
    }

    public ManageAgentEntitlementsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ManageAgentEntitlementsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ManageAgentEntitlementsResponse setBody(ManageAgentEntitlementsResponseBody body) {
        this.body = body;
        return this;
    }
    public ManageAgentEntitlementsResponseBody getBody() {
        return this.body;
    }

}
