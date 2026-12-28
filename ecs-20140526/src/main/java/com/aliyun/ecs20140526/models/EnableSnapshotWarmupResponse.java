// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class EnableSnapshotWarmupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableSnapshotWarmupResponseBody body;

    public static EnableSnapshotWarmupResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableSnapshotWarmupResponse self = new EnableSnapshotWarmupResponse();
        return TeaModel.build(map, self);
    }

    public EnableSnapshotWarmupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableSnapshotWarmupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableSnapshotWarmupResponse setBody(EnableSnapshotWarmupResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableSnapshotWarmupResponseBody getBody() {
        return this.body;
    }

}
