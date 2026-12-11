// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListPipelineDraftsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPipelineDraftsResponseBody body;

    public static ListPipelineDraftsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineDraftsResponse self = new ListPipelineDraftsResponse();
        return TeaModel.build(map, self);
    }

    public ListPipelineDraftsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPipelineDraftsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPipelineDraftsResponse setBody(ListPipelineDraftsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPipelineDraftsResponseBody getBody() {
        return this.body;
    }

}
