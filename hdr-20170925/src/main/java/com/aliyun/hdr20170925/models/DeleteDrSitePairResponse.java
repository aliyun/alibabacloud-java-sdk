// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DeleteDrSitePairResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteDrSitePairResponseBody body;

    public static DeleteDrSitePairResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteDrSitePairResponse self = new DeleteDrSitePairResponse();
        return TeaModel.build(map, self);
    }

    public DeleteDrSitePairResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteDrSitePairResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteDrSitePairResponse setBody(DeleteDrSitePairResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteDrSitePairResponseBody getBody() {
        return this.body;
    }

}
