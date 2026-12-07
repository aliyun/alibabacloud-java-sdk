// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersBasicInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeUsersBasicInfoResponseBody body;

    public static DescribeUsersBasicInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersBasicInfoResponse self = new DescribeUsersBasicInfoResponse();
        return TeaModel.build(map, self);
    }

    public DescribeUsersBasicInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeUsersBasicInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeUsersBasicInfoResponse setBody(DescribeUsersBasicInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeUsersBasicInfoResponseBody getBody() {
        return this.body;
    }

}
