// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaRoomListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaRoomListResponseBody body;

    public static TravelokaRoomListResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaRoomListResponse self = new TravelokaRoomListResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaRoomListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaRoomListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaRoomListResponse setBody(TravelokaRoomListResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaRoomListResponseBody getBody() {
        return this.body;
    }

}
