// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class UpdateFindingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateFindingsResponseBody body;

    public static UpdateFindingsResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateFindingsResponse self = new UpdateFindingsResponse();
        return TeaModel.build(map, self);
    }

    public UpdateFindingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateFindingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateFindingsResponse setBody(UpdateFindingsResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateFindingsResponseBody getBody() {
        return this.body;
    }

}
