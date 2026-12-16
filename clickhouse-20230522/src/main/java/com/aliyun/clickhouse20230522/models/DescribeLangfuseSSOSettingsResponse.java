// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class DescribeLangfuseSSOSettingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeLangfuseSSOSettingsResponseBody body;

    public static DescribeLangfuseSSOSettingsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeLangfuseSSOSettingsResponse self = new DescribeLangfuseSSOSettingsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeLangfuseSSOSettingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeLangfuseSSOSettingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeLangfuseSSOSettingsResponse setBody(DescribeLangfuseSSOSettingsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeLangfuseSSOSettingsResponseBody getBody() {
        return this.body;
    }

}
