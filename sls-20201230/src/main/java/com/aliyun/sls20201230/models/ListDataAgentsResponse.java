// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListDataAgentsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDataAgentsResponseBody body;

    public static ListDataAgentsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDataAgentsResponse self = new ListDataAgentsResponse();
        return TeaModel.build(map, self);
    }

    public ListDataAgentsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDataAgentsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDataAgentsResponse setBody(ListDataAgentsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDataAgentsResponseBody getBody() {
        return this.body;
    }

}
