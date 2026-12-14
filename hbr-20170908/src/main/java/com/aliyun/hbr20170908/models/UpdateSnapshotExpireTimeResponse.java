// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class UpdateSnapshotExpireTimeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateSnapshotExpireTimeResponseBody body;

    public static UpdateSnapshotExpireTimeResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateSnapshotExpireTimeResponse self = new UpdateSnapshotExpireTimeResponse();
        return TeaModel.build(map, self);
    }

    public UpdateSnapshotExpireTimeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateSnapshotExpireTimeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateSnapshotExpireTimeResponse setBody(UpdateSnapshotExpireTimeResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateSnapshotExpireTimeResponseBody getBody() {
        return this.body;
    }

}
