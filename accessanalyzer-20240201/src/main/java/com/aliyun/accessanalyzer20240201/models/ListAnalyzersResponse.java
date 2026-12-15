// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListAnalyzersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAnalyzersResponseBody body;

    public static ListAnalyzersResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAnalyzersResponse self = new ListAnalyzersResponse();
        return TeaModel.build(map, self);
    }

    public ListAnalyzersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAnalyzersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAnalyzersResponse setBody(ListAnalyzersResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAnalyzersResponseBody getBody() {
        return this.body;
    }

}
