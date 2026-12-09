// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.foasconsole20211028.models;

import com.aliyun.tea.*;

public class DescribeCloneNamespaceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeCloneNamespaceResponseBody body;

    public static DescribeCloneNamespaceResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeCloneNamespaceResponse self = new DescribeCloneNamespaceResponse();
        return TeaModel.build(map, self);
    }

    public DescribeCloneNamespaceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeCloneNamespaceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeCloneNamespaceResponse setBody(DescribeCloneNamespaceResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeCloneNamespaceResponseBody getBody() {
        return this.body;
    }

}
