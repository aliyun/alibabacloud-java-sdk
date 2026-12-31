// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ClearKgDataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ClearKgDataResponseBody body;

    public static ClearKgDataResponse build(java.util.Map<String, ?> map) throws Exception {
        ClearKgDataResponse self = new ClearKgDataResponse();
        return TeaModel.build(map, self);
    }

    public ClearKgDataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ClearKgDataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ClearKgDataResponse setBody(ClearKgDataResponseBody body) {
        this.body = body;
        return this;
    }
    public ClearKgDataResponseBody getBody() {
        return this.body;
    }

}
