// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineAtomicIndexResponseBody body;

    public static OfflineAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineAtomicIndexResponse self = new OfflineAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public OfflineAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineAtomicIndexResponse setBody(OfflineAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
