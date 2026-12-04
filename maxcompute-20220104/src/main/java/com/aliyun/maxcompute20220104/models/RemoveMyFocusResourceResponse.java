// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveMyFocusResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveMyFocusResourceResponseBody body;

    public static RemoveMyFocusResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveMyFocusResourceResponse self = new RemoveMyFocusResourceResponse();
        return TeaModel.build(map, self);
    }

    public RemoveMyFocusResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveMyFocusResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveMyFocusResourceResponse setBody(RemoveMyFocusResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveMyFocusResourceResponseBody getBody() {
        return this.body;
    }

}
