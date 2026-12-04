// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class SwitchCrossRegionReplicationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SwitchCrossRegionReplicationResponseBody body;

    public static SwitchCrossRegionReplicationResponse build(java.util.Map<String, ?> map) throws Exception {
        SwitchCrossRegionReplicationResponse self = new SwitchCrossRegionReplicationResponse();
        return TeaModel.build(map, self);
    }

    public SwitchCrossRegionReplicationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SwitchCrossRegionReplicationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SwitchCrossRegionReplicationResponse setBody(SwitchCrossRegionReplicationResponseBody body) {
        this.body = body;
        return this;
    }
    public SwitchCrossRegionReplicationResponseBody getBody() {
        return this.body;
    }

}
