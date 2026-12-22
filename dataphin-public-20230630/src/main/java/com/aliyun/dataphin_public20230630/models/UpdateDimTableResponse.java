// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateDimTableResponseBody body;

    public static UpdateDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateDimTableResponse self = new UpdateDimTableResponse();
        return TeaModel.build(map, self);
    }

    public UpdateDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateDimTableResponse setBody(UpdateDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateDimTableResponseBody getBody() {
        return this.body;
    }

}
