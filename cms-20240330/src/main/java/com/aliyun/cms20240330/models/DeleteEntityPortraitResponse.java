// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteEntityPortraitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteEntityPortraitResponseBody body;

    public static DeleteEntityPortraitResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteEntityPortraitResponse self = new DeleteEntityPortraitResponse();
        return TeaModel.build(map, self);
    }

    public DeleteEntityPortraitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteEntityPortraitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteEntityPortraitResponse setBody(DeleteEntityPortraitResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteEntityPortraitResponseBody getBody() {
        return this.body;
    }

}
