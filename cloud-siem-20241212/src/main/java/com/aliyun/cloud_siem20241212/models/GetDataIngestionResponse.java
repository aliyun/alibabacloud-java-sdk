// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class GetDataIngestionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDataIngestionResponseBody body;

    public static GetDataIngestionResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDataIngestionResponse self = new GetDataIngestionResponse();
        return TeaModel.build(map, self);
    }

    public GetDataIngestionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDataIngestionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDataIngestionResponse setBody(GetDataIngestionResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDataIngestionResponseBody getBody() {
        return this.body;
    }

}
