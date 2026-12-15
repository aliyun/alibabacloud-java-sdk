// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingsStatisticsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFindingsStatisticsResponseBody body;

    public static GetFindingsStatisticsResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFindingsStatisticsResponse self = new GetFindingsStatisticsResponse();
        return TeaModel.build(map, self);
    }

    public GetFindingsStatisticsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFindingsStatisticsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFindingsStatisticsResponse setBody(GetFindingsStatisticsResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFindingsStatisticsResponseBody getBody() {
        return this.body;
    }

}
