// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineDimTableResponseBody body;

    public static OfflineDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineDimTableResponse self = new OfflineDimTableResponse();
        return TeaModel.build(map, self);
    }

    public OfflineDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineDimTableResponse setBody(OfflineDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineDimTableResponseBody getBody() {
        return this.body;
    }

}
