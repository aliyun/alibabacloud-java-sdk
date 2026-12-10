// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateManagedCollectorResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateManagedCollectorResponseBody body;

    public static UpdateManagedCollectorResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateManagedCollectorResponse self = new UpdateManagedCollectorResponse();
        return TeaModel.build(map, self);
    }

    public UpdateManagedCollectorResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateManagedCollectorResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateManagedCollectorResponse setBody(UpdateManagedCollectorResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateManagedCollectorResponseBody getBody() {
        return this.body;
    }

}
