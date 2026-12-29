// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBookingSummaryResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaBookingSummaryResponseBody body;

    public static TravelokaBookingSummaryResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBookingSummaryResponse self = new TravelokaBookingSummaryResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaBookingSummaryResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaBookingSummaryResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaBookingSummaryResponse setBody(TravelokaBookingSummaryResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaBookingSummaryResponseBody getBody() {
        return this.body;
    }

}
