// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasApplicationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSasApplicationsResponseBody body;

    public static DescribeSasApplicationsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasApplicationsResponse self = new DescribeSasApplicationsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSasApplicationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSasApplicationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSasApplicationsResponse setBody(DescribeSasApplicationsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSasApplicationsResponseBody getBody() {
        return this.body;
    }

}
