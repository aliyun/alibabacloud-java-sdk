// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateDerivedIndexResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateDerivedIndexResponseBody body;

    public static UpdateDerivedIndexResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateDerivedIndexResponse self = new UpdateDerivedIndexResponse();
        return TeaModel.build(map, self);
    }

    public UpdateDerivedIndexResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateDerivedIndexResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateDerivedIndexResponse setBody(UpdateDerivedIndexResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateDerivedIndexResponseBody getBody() {
        return this.body;
    }

}
