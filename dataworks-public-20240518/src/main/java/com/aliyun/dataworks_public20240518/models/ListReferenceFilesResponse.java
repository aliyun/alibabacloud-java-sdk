// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListReferenceFilesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListReferenceFilesResponseBody body;

    public static ListReferenceFilesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListReferenceFilesResponse self = new ListReferenceFilesResponse();
        return TeaModel.build(map, self);
    }

    public ListReferenceFilesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListReferenceFilesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListReferenceFilesResponse setBody(ListReferenceFilesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListReferenceFilesResponseBody getBody() {
        return this.body;
    }

}
