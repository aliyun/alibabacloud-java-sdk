// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineFactTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineFactTableResponseBody body;

    public static OfflineFactTableResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineFactTableResponse self = new OfflineFactTableResponse();
        return TeaModel.build(map, self);
    }

    public OfflineFactTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineFactTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineFactTableResponse setBody(OfflineFactTableResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineFactTableResponseBody getBody() {
        return this.body;
    }

}
