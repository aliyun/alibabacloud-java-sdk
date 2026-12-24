// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpListDashboardBucketsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpListDashboardBucketsResponseBody body;

    public static SddpListDashboardBucketsResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpListDashboardBucketsResponse self = new SddpListDashboardBucketsResponse();
        return TeaModel.build(map, self);
    }

    public SddpListDashboardBucketsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpListDashboardBucketsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpListDashboardBucketsResponse setBody(SddpListDashboardBucketsResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpListDashboardBucketsResponseBody getBody() {
        return this.body;
    }

}
