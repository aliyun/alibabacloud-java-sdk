// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpSyncAssetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SddpSyncAssetsResponseBody body;

    public static SddpSyncAssetsResponse build(java.util.Map<String, ?> map) throws Exception {
        SddpSyncAssetsResponse self = new SddpSyncAssetsResponse();
        return TeaModel.build(map, self);
    }

    public SddpSyncAssetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SddpSyncAssetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SddpSyncAssetsResponse setBody(SddpSyncAssetsResponseBody body) {
        this.body = body;
        return this;
    }
    public SddpSyncAssetsResponseBody getBody() {
        return this.body;
    }

}
