// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdateEnumDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateEnumDimTableResponseBody body;

    public static UpdateEnumDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateEnumDimTableResponse self = new UpdateEnumDimTableResponse();
        return TeaModel.build(map, self);
    }

    public UpdateEnumDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateEnumDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateEnumDimTableResponse setBody(UpdateEnumDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateEnumDimTableResponseBody getBody() {
        return this.body;
    }

}
