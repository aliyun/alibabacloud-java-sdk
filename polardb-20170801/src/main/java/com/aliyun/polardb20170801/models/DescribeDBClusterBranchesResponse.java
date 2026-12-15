// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeDBClusterBranchesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeDBClusterBranchesResponseBody body;

    public static DescribeDBClusterBranchesResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeDBClusterBranchesResponse self = new DescribeDBClusterBranchesResponse();
        return TeaModel.build(map, self);
    }

    public DescribeDBClusterBranchesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeDBClusterBranchesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeDBClusterBranchesResponse setBody(DescribeDBClusterBranchesResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeDBClusterBranchesResponseBody getBody() {
        return this.body;
    }

}
