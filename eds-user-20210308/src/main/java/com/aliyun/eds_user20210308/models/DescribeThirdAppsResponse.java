// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeThirdAppsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeThirdAppsResponseBody body;

    public static DescribeThirdAppsResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeThirdAppsResponse self = new DescribeThirdAppsResponse();
        return TeaModel.build(map, self);
    }

    public DescribeThirdAppsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeThirdAppsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeThirdAppsResponse setBody(DescribeThirdAppsResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeThirdAppsResponseBody getBody() {
        return this.body;
    }

}
