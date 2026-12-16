// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class DescribeLangfuseInstanceAttributeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeLangfuseInstanceAttributeResponseBody body;

    public static DescribeLangfuseInstanceAttributeResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeLangfuseInstanceAttributeResponse self = new DescribeLangfuseInstanceAttributeResponse();
        return TeaModel.build(map, self);
    }

    public DescribeLangfuseInstanceAttributeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeLangfuseInstanceAttributeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeLangfuseInstanceAttributeResponse setBody(DescribeLangfuseInstanceAttributeResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeLangfuseInstanceAttributeResponseBody getBody() {
        return this.body;
    }

}
