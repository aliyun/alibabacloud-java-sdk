// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ReflectEntityPortraitResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ReflectEntityPortraitResponseBody body;

    public static ReflectEntityPortraitResponse build(java.util.Map<String, ?> map) throws Exception {
        ReflectEntityPortraitResponse self = new ReflectEntityPortraitResponse();
        return TeaModel.build(map, self);
    }

    public ReflectEntityPortraitResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ReflectEntityPortraitResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ReflectEntityPortraitResponse setBody(ReflectEntityPortraitResponseBody body) {
        this.body = body;
        return this;
    }
    public ReflectEntityPortraitResponseBody getBody() {
        return this.body;
    }

}
