// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sasrasp20240727.models;

import com.aliyun.tea.*;

public class DescribeSasInstancesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSasInstancesResponseBody body;

    public static DescribeSasInstancesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSasInstancesResponse self = new DescribeSasInstancesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSasInstancesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSasInstancesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSasInstancesResponse setBody(DescribeSasInstancesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSasInstancesResponseBody getBody() {
        return this.body;
    }

}
