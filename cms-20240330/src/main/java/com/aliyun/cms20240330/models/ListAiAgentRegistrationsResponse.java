// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAiAgentRegistrationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAiAgentRegistrationsResponseBody body;

    public static ListAiAgentRegistrationsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAiAgentRegistrationsResponse self = new ListAiAgentRegistrationsResponse();
        return TeaModel.build(map, self);
    }

    public ListAiAgentRegistrationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAiAgentRegistrationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAiAgentRegistrationsResponse setBody(ListAiAgentRegistrationsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAiAgentRegistrationsResponseBody getBody() {
        return this.body;
    }

}
