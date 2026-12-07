// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class TransferUserResourcesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TransferUserResourcesResponseBody body;

    public static TransferUserResourcesResponse build(java.util.Map<String, ?> map) throws Exception {
        TransferUserResourcesResponse self = new TransferUserResourcesResponse();
        return TeaModel.build(map, self);
    }

    public TransferUserResourcesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TransferUserResourcesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TransferUserResourcesResponse setBody(TransferUserResourcesResponseBody body) {
        this.body = body;
        return this;
    }
    public TransferUserResourcesResponseBody getBody() {
        return this.body;
    }

}
