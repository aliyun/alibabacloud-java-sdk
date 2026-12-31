// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ListPipelineVersionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListPipelineVersionsResponseBody body;

    public static ListPipelineVersionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListPipelineVersionsResponse self = new ListPipelineVersionsResponse();
        return TeaModel.build(map, self);
    }

    public ListPipelineVersionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListPipelineVersionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListPipelineVersionsResponse setBody(ListPipelineVersionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListPipelineVersionsResponseBody getBody() {
        return this.body;
    }

}
