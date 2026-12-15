// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class OutboundQueryRecordListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OutboundQueryRecordListResponseBody body;

    public static OutboundQueryRecordListResponse build(java.util.Map<String, ?> map) throws Exception {
        OutboundQueryRecordListResponse self = new OutboundQueryRecordListResponse();
        return TeaModel.build(map, self);
    }

    public OutboundQueryRecordListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OutboundQueryRecordListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OutboundQueryRecordListResponse setBody(OutboundQueryRecordListResponseBody body) {
        this.body = body;
        return this;
    }
    public OutboundQueryRecordListResponseBody getBody() {
        return this.body;
    }

}
