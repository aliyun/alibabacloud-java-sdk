// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaHotelOperationV2Response extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaHotelOperationV2ResponseBody body;

    public static TravelokaHotelOperationV2Response build(java.util.Map<String, ?> map) throws Exception {
        TravelokaHotelOperationV2Response self = new TravelokaHotelOperationV2Response();
        return TeaModel.build(map, self);
    }

    public TravelokaHotelOperationV2Response setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaHotelOperationV2Response setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaHotelOperationV2Response setBody(TravelokaHotelOperationV2ResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaHotelOperationV2ResponseBody getBody() {
        return this.body;
    }

}
