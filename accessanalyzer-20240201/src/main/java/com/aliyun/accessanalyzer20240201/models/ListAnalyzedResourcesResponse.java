// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListAnalyzedResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAnalyzedResourcesResponseBody body;

    public static ListAnalyzedResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAnalyzedResourcesResponse self = new ListAnalyzedResourcesResponse();
        return TeaModel.build(map, self);
    }

    public ListAnalyzedResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAnalyzedResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAnalyzedResourcesResponse setBody(ListAnalyzedResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAnalyzedResourcesResponseBody getBody() {
        return this.body;
    }

}
