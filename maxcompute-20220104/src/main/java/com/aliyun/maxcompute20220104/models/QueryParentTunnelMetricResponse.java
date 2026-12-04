// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class QueryParentTunnelMetricResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public QueryParentTunnelMetricResponseBody body;

    public static QueryParentTunnelMetricResponse build(java.util.Map<String, ?> map) throws Exception {
        QueryParentTunnelMetricResponse self = new QueryParentTunnelMetricResponse();
        return TeaModel.build(map, self);
    }

    public QueryParentTunnelMetricResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public QueryParentTunnelMetricResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public QueryParentTunnelMetricResponse setBody(QueryParentTunnelMetricResponseBody body) {
        this.body = body;
        return this;
    }
    public QueryParentTunnelMetricResponseBody getBody() {
        return this.body;
    }

}
