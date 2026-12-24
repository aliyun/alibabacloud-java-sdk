// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListPrometheusClustersResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPrometheusClustersResponseBody body;

    public static ListPrometheusClustersResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPrometheusClustersResponse self = new ListPrometheusClustersResponse();
        return TeaModel.build(map, self);
    }

    public ListPrometheusClustersResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPrometheusClustersResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPrometheusClustersResponse setBody(ListPrometheusClustersResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPrometheusClustersResponseBody getBody() {
        return this.body;
    }

}
