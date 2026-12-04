// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class AddMyFocusResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddMyFocusResourceResponseBody body;

    public static AddMyFocusResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        AddMyFocusResourceResponse self = new AddMyFocusResourceResponse();
        return TeaModel.build(map, self);
    }

    public AddMyFocusResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddMyFocusResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddMyFocusResourceResponse setBody(AddMyFocusResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public AddMyFocusResourceResponseBody getBody() {
        return this.body;
    }

}
