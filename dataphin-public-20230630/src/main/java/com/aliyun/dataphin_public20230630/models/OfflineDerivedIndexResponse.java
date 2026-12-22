// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineDerivedIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OfflineDerivedIndexResponseBody body;

    public static OfflineDerivedIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        OfflineDerivedIndexResponse self = new OfflineDerivedIndexResponse();
        return TeaModel.build(map, self);
    }

    public OfflineDerivedIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OfflineDerivedIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OfflineDerivedIndexResponse setBody(OfflineDerivedIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public OfflineDerivedIndexResponseBody getBody() {
        return this.body;
    }

}
