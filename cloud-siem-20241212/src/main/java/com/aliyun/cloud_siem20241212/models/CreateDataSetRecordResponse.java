// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class CreateDataSetRecordResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDataSetRecordResponseBody body;

    public static CreateDataSetRecordResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDataSetRecordResponse self = new CreateDataSetRecordResponse();
        return TeaModel.build(map, self);
    }

    public CreateDataSetRecordResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDataSetRecordResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDataSetRecordResponse setBody(CreateDataSetRecordResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDataSetRecordResponseBody getBody() {
        return this.body;
    }

}
