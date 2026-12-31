// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ComparePipelineVersionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ComparePipelineVersionsResponseBody body;

    public static ComparePipelineVersionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ComparePipelineVersionsResponse self = new ComparePipelineVersionsResponse();
        return TeaModel.build(map, self);
    }

    public ComparePipelineVersionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ComparePipelineVersionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ComparePipelineVersionsResponse setBody(ComparePipelineVersionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ComparePipelineVersionsResponseBody getBody() {
        return this.body;
    }

}
