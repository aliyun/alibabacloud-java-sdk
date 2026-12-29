// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaCancelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaCancelResponseBody body;

    public static TravelokaCancelResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaCancelResponse self = new TravelokaCancelResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaCancelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaCancelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaCancelResponse setBody(TravelokaCancelResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaCancelResponseBody getBody() {
        return this.body;
    }

}
