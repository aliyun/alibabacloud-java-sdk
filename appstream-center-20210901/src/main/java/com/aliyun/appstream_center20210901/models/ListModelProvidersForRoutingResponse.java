// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListModelProvidersForRoutingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListModelProvidersForRoutingResponseBody body;

    public static ListModelProvidersForRoutingResponse build(java.util.Map<String, ?> map) throws Exception {
        ListModelProvidersForRoutingResponse self = new ListModelProvidersForRoutingResponse();
        return TeaModel.build(map, self);
    }

    public ListModelProvidersForRoutingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListModelProvidersForRoutingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListModelProvidersForRoutingResponse setBody(ListModelProvidersForRoutingResponseBody body) {
        this.body = body;
        return this;
    }
    public ListModelProvidersForRoutingResponseBody getBody() {
        return this.body;
    }

}
