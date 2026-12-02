// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class WriteEntityPortraitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public WriteEntityPortraitResponseBody body;

    public static WriteEntityPortraitResponse build(java.util.Map<String, ?> map) throws Exception {
        WriteEntityPortraitResponse self = new WriteEntityPortraitResponse();
        return TeaModel.build(map, self);
    }

    public WriteEntityPortraitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public WriteEntityPortraitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public WriteEntityPortraitResponse setBody(WriteEntityPortraitResponseBody body) {
        this.body = body;
        return this;
    }
    public WriteEntityPortraitResponseBody getBody() {
        return this.body;
    }

}
