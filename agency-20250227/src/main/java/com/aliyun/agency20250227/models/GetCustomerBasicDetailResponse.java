// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class GetCustomerBasicDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCustomerBasicDetailResponseBody body;

    public static GetCustomerBasicDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCustomerBasicDetailResponse self = new GetCustomerBasicDetailResponse();
        return TeaModel.build(map, self);
    }

    public GetCustomerBasicDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCustomerBasicDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCustomerBasicDetailResponse setBody(GetCustomerBasicDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCustomerBasicDetailResponseBody getBody() {
        return this.body;
    }

}
