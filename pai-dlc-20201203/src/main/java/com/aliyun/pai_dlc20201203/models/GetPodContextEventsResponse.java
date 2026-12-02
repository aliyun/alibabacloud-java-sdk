// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodContextEventsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPodContextEventsResponseBody body;

    public static GetPodContextEventsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPodContextEventsResponse self = new GetPodContextEventsResponse();
        return TeaModel.build(map, self);
    }

    public GetPodContextEventsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPodContextEventsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPodContextEventsResponse setBody(GetPodContextEventsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPodContextEventsResponseBody getBody() {
        return this.body;
    }

}
