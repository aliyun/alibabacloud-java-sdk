// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateTransformerSortIdResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTransformerSortIdResponseBody body;

    public static UpdateTransformerSortIdResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTransformerSortIdResponse self = new UpdateTransformerSortIdResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTransformerSortIdResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTransformerSortIdResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTransformerSortIdResponse setBody(UpdateTransformerSortIdResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTransformerSortIdResponseBody getBody() {
        return this.body;
    }

}
