// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerReportListResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCustomerReportListResponseBody body;

    public static GetCustomerReportListResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerReportListResponse self = new GetCustomerReportListResponse();
        return TeaModel.build(map, self);
    }

    public GetCustomerReportListResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCustomerReportListResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCustomerReportListResponse setBody(GetCustomerReportListResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCustomerReportListResponseBody getBody() {
        return this.body;
    }

}
