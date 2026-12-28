// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class DescribeSnapshotWarmupsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSnapshotWarmupsResponseBody body;

    public static DescribeSnapshotWarmupsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSnapshotWarmupsResponse self = new DescribeSnapshotWarmupsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSnapshotWarmupsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSnapshotWarmupsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSnapshotWarmupsResponse setBody(DescribeSnapshotWarmupsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSnapshotWarmupsResponseBody getBody() {
        return this.body;
    }

}
