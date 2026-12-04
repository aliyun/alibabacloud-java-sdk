// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ListStorageAccessPointsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListStorageAccessPointsResponseBody body;

    public static ListStorageAccessPointsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListStorageAccessPointsResponse self = new ListStorageAccessPointsResponse();
        return TeaModel.build(map, self);
    }

    public ListStorageAccessPointsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListStorageAccessPointsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListStorageAccessPointsResponse setBody(ListStorageAccessPointsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListStorageAccessPointsResponseBody getBody() {
        return this.body;
    }

}
