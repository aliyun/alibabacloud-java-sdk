// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaHotelListResponseBody body;

    public static TravelokaHotelListResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelListResponse self = new TravelokaHotelListResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaHotelListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaHotelListResponse setBody(TravelokaHotelListResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaHotelListResponseBody getBody() {
        return this.body;
    }

}
