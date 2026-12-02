// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UpdateDrSitePairResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateDrSitePairResponseBody body;

    public static UpdateDrSitePairResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateDrSitePairResponse self = new UpdateDrSitePairResponse();
        return TeaModel.build(map, self);
    }

    public UpdateDrSitePairResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateDrSitePairResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateDrSitePairResponse setBody(UpdateDrSitePairResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateDrSitePairResponseBody getBody() {
        return this.body;
    }

}
