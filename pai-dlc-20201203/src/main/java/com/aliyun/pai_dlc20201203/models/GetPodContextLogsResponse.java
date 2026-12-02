// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodContextLogsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPodContextLogsResponseBody body;

    public static GetPodContextLogsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPodContextLogsResponse self = new GetPodContextLogsResponse();
        return TeaModel.build(map, self);
    }

    public GetPodContextLogsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPodContextLogsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPodContextLogsResponse setBody(GetPodContextLogsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPodContextLogsResponseBody getBody() {
        return this.body;
    }

}
