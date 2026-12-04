// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class DeleteCrossRegionReplicationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteCrossRegionReplicationResponseBody body;

    public static DeleteCrossRegionReplicationResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteCrossRegionReplicationResponse self = new DeleteCrossRegionReplicationResponse();
        return TeaModel.build(map, self);
    }

    public DeleteCrossRegionReplicationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteCrossRegionReplicationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteCrossRegionReplicationResponse setBody(DeleteCrossRegionReplicationResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteCrossRegionReplicationResponseBody getBody() {
        return this.body;
    }

}
