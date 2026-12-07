// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DescribeUsersBasicInfoByWyIdResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeUsersBasicInfoByWyIdResponseBody body;

    public static DescribeUsersBasicInfoByWyIdResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeUsersBasicInfoByWyIdResponse self = new DescribeUsersBasicInfoByWyIdResponse();
        return TeaModel.build(map, self);
    }

    public DescribeUsersBasicInfoByWyIdResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeUsersBasicInfoByWyIdResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeUsersBasicInfoByWyIdResponse setBody(DescribeUsersBasicInfoByWyIdResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeUsersBasicInfoByWyIdResponseBody getBody() {
        return this.body;
    }

}
