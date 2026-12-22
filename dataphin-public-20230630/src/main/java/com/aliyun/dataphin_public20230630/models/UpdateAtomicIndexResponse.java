// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateAtomicIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAtomicIndexResponseBody body;

    public static UpdateAtomicIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAtomicIndexResponse self = new UpdateAtomicIndexResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAtomicIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAtomicIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAtomicIndexResponse setBody(UpdateAtomicIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAtomicIndexResponseBody getBody() {
        return this.body;
    }

}
