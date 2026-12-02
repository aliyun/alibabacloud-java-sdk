// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodPagedEventsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPodPagedEventsResponseBody body;

    public static GetPodPagedEventsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPodPagedEventsResponse self = new GetPodPagedEventsResponse();
        return TeaModel.build(map, self);
    }

    public GetPodPagedEventsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPodPagedEventsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPodPagedEventsResponse setBody(GetPodPagedEventsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPodPagedEventsResponseBody getBody() {
        return this.body;
    }

}
