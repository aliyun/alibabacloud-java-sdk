// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SetCollaborationGroupBusinessScopeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetCollaborationGroupBusinessScopeResponseBody body;

    public static SetCollaborationGroupBusinessScopeResponse build(java.util.Map<String, ?> map) throws Exception {
        SetCollaborationGroupBusinessScopeResponse self = new SetCollaborationGroupBusinessScopeResponse();
        return TeaModel.build(map, self);
    }

    public SetCollaborationGroupBusinessScopeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetCollaborationGroupBusinessScopeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetCollaborationGroupBusinessScopeResponse setBody(SetCollaborationGroupBusinessScopeResponseBody body) {
        this.body = body;
        return this;
    }
    public SetCollaborationGroupBusinessScopeResponseBody getBody() {
        return this.body;
    }

}
