// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListUserResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUserResourceResponseBody body;

    public static ListUserResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUserResourceResponse self = new ListUserResourceResponse();
        return TeaModel.build(map, self);
    }

    public ListUserResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUserResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUserResourceResponse setBody(ListUserResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUserResourceResponseBody getBody() {
        return this.body;
    }

}
