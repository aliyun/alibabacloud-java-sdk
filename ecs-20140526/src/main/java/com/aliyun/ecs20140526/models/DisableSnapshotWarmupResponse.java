// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecs20140526.models;

import com.aliyun.tea.*;

public class DisableSnapshotWarmupResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableSnapshotWarmupResponseBody body;

    public static DisableSnapshotWarmupResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableSnapshotWarmupResponse self = new DisableSnapshotWarmupResponse();
        return TeaModel.build(map, self);
    }

    public DisableSnapshotWarmupResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableSnapshotWarmupResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableSnapshotWarmupResponse setBody(DisableSnapshotWarmupResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableSnapshotWarmupResponseBody getBody() {
        return this.body;
    }

}
