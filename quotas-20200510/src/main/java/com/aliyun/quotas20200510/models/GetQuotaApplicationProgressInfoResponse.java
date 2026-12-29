// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quotas20200510.models;

import com.aliyun.tea.*;

public class GetQuotaApplicationProgressInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetQuotaApplicationProgressInfoResponseBody body;

    public static GetQuotaApplicationProgressInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaApplicationProgressInfoResponse self = new GetQuotaApplicationProgressInfoResponse();
        return TeaModel.build(map, self);
    }

    public GetQuotaApplicationProgressInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetQuotaApplicationProgressInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetQuotaApplicationProgressInfoResponse setBody(GetQuotaApplicationProgressInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public GetQuotaApplicationProgressInfoResponseBody getBody() {
        return this.body;
    }

}
