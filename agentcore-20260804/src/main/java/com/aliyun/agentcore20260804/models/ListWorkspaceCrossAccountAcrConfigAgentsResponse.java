// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListWorkspaceCrossAccountAcrConfigAgentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody body;

    public static ListWorkspaceCrossAccountAcrConfigAgentsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceCrossAccountAcrConfigAgentsResponse self = new ListWorkspaceCrossAccountAcrConfigAgentsResponse();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponse setBody(ListWorkspaceCrossAccountAcrConfigAgentsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody getBody() {
        return this.body;
    }

}
