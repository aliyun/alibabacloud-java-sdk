// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListWorkspaceCrossAccountAcrConfigsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListWorkspaceCrossAccountAcrConfigsResponseBody body;

    public static ListWorkspaceCrossAccountAcrConfigsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceCrossAccountAcrConfigsResponse self = new ListWorkspaceCrossAccountAcrConfigsResponse();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceCrossAccountAcrConfigsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponse setBody(ListWorkspaceCrossAccountAcrConfigsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListWorkspaceCrossAccountAcrConfigsResponseBody getBody() {
        return this.body;
    }

}
