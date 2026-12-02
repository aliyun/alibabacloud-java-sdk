// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetJobPagedLogsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetJobPagedLogsResponseBody body;

    public static GetJobPagedLogsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetJobPagedLogsResponse self = new GetJobPagedLogsResponse();
        return TeaModel.build(map, self);
    }

    public GetJobPagedLogsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetJobPagedLogsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetJobPagedLogsResponse setBody(GetJobPagedLogsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetJobPagedLogsResponseBody getBody() {
        return this.body;
    }

}
