// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListAgentUsageConversationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAgentUsageConversationsResponseBody body;

    public static ListAgentUsageConversationsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAgentUsageConversationsResponse self = new ListAgentUsageConversationsResponse();
        return TeaModel.build(map, self);
    }

    public ListAgentUsageConversationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAgentUsageConversationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAgentUsageConversationsResponse setBody(ListAgentUsageConversationsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAgentUsageConversationsResponseBody getBody() {
        return this.body;
    }

}
