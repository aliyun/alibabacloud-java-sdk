// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.selectdb20230522.models;

import com.aliyun.tea.*;

public class DescribeAIResourceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DescribeAIResourceResponseBody body;

    public static DescribeAIResourceResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeAIResourceResponse self = new DescribeAIResourceResponse();
        return TeaModel.build(map, self);
    }

    public DescribeAIResourceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeAIResourceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeAIResourceResponse setBody(DescribeAIResourceResponseBody body) {
        this.body = body;
        return this;
    }
    public DescribeAIResourceResponseBody getBody() {
        return this.body;
    }

}
