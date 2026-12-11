// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class ListUploadInstancesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUploadInstancesResponseBody body;

    public static ListUploadInstancesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUploadInstancesResponse self = new ListUploadInstancesResponse();
        return TeaModel.build(map, self);
    }

    public ListUploadInstancesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUploadInstancesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUploadInstancesResponse setBody(ListUploadInstancesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUploadInstancesResponseBody getBody() {
        return this.body;
    }

}
