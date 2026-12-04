// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class PageQueryProjectUserInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PageQueryProjectUserInfoResponseBody body;

    public static PageQueryProjectUserInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        PageQueryProjectUserInfoResponse self = new PageQueryProjectUserInfoResponse();
        return TeaModel.build(map, self);
    }

    public PageQueryProjectUserInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PageQueryProjectUserInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PageQueryProjectUserInfoResponse setBody(PageQueryProjectUserInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public PageQueryProjectUserInfoResponseBody getBody() {
        return this.body;
    }

}
