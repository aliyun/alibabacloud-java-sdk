// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetCollaborationGroupBusinessScopeOptionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCollaborationGroupBusinessScopeOptionsResponseBody body;

    public static GetCollaborationGroupBusinessScopeOptionsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCollaborationGroupBusinessScopeOptionsResponse self = new GetCollaborationGroupBusinessScopeOptionsResponse();
        return TeaModel.build(map, self);
    }

    public GetCollaborationGroupBusinessScopeOptionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCollaborationGroupBusinessScopeOptionsResponse setBody(GetCollaborationGroupBusinessScopeOptionsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCollaborationGroupBusinessScopeOptionsResponseBody getBody() {
        return this.body;
    }

}
