// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodPagedLogsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetPodPagedLogsResponseBody body;

    public static GetPodPagedLogsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetPodPagedLogsResponse self = new GetPodPagedLogsResponse();
        return TeaModel.build(map, self);
    }

    public GetPodPagedLogsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetPodPagedLogsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetPodPagedLogsResponse setBody(GetPodPagedLogsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetPodPagedLogsResponseBody getBody() {
        return this.body;
    }

}
