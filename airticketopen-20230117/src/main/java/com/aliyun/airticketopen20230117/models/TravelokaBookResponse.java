// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaBookResponseBody body;

    public static TravelokaBookResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookResponse self = new TravelokaBookResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaBookResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaBookResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaBookResponse setBody(TravelokaBookResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaBookResponseBody getBody() {
        return this.body;
    }

}
