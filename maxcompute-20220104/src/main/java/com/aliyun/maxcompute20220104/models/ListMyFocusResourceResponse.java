// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMyFocusResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMyFocusResourceResponseBody body;

    public static ListMyFocusResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMyFocusResourceResponse self = new ListMyFocusResourceResponse();
        return TeaModel.build(map, self);
    }

    public ListMyFocusResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMyFocusResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMyFocusResourceResponse setBody(ListMyFocusResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMyFocusResourceResponseBody getBody() {
        return this.body;
    }

}
