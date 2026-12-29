// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.airticketopen20230117.models;

import com.aliyun.tea.*;

public class TravelokaBulkRoomListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public TravelokaBulkRoomListResponseBody body;

    public static TravelokaBulkRoomListResponse build(java.util.Map<String, ?> map) throws Exception {
        TravelokaBulkRoomListResponse self = new TravelokaBulkRoomListResponse();
        return TeaModel.build(map, self);
    }

    public TravelokaBulkRoomListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public TravelokaBulkRoomListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public TravelokaBulkRoomListResponse setBody(TravelokaBulkRoomListResponseBody body) {
        this.body = body;
        return this;
    }
    public TravelokaBulkRoomListResponseBody getBody() {
        return this.body;
    }

}
