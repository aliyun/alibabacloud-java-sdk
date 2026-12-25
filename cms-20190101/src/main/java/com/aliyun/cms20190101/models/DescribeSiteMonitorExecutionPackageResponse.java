// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeSiteMonitorExecutionPackageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeSiteMonitorExecutionPackageResponseBody body;

    public static DescribeSiteMonitorExecutionPackageResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeSiteMonitorExecutionPackageResponse self = new DescribeSiteMonitorExecutionPackageResponse();
        return TeaModel.build(map, self);
    }

    public DescribeSiteMonitorExecutionPackageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeSiteMonitorExecutionPackageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeSiteMonitorExecutionPackageResponse setBody(DescribeSiteMonitorExecutionPackageResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeSiteMonitorExecutionPackageResponseBody getBody() {
        return this.body;
    }

}
