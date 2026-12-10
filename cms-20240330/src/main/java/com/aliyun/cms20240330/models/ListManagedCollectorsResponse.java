// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListManagedCollectorsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListManagedCollectorsResponseBody body;

    public static ListManagedCollectorsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListManagedCollectorsResponse self = new ListManagedCollectorsResponse();
        return TeaModel.build(map, self);
    }

    public ListManagedCollectorsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListManagedCollectorsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListManagedCollectorsResponse setBody(ListManagedCollectorsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListManagedCollectorsResponseBody getBody() {
        return this.body;
    }

}
