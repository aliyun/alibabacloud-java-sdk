// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class ListDiskPoolsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListDiskPoolsResponseBody body;

    public static ListDiskPoolsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListDiskPoolsResponse self = new ListDiskPoolsResponse();
        return TeaModel.build(map, self);
    }

    public ListDiskPoolsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListDiskPoolsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListDiskPoolsResponse setBody(ListDiskPoolsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListDiskPoolsResponseBody getBody() {
        return this.body;
    }

}
