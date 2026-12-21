// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aideepsign20260511.models;

import com.aliyun.tea.*;

public class ListOssObjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListOssObjectResponseBody body;

    public static ListOssObjectResponse build(java.util.Map<String, ?> map) throws Exception {
        ListOssObjectResponse self = new ListOssObjectResponse();
        return TeaModel.build(map, self);
    }

    public ListOssObjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListOssObjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListOssObjectResponse setBody(ListOssObjectResponseBody body) {
        this.body = body;
        return this;
    }
    public ListOssObjectResponseBody getBody() {
        return this.body;
    }

}
