// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdatePipelineIncrementallyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdatePipelineIncrementallyResponseBody body;

    public static UpdatePipelineIncrementallyResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdatePipelineIncrementallyResponse self = new UpdatePipelineIncrementallyResponse();
        return TeaModel.build(map, self);
    }

    public UpdatePipelineIncrementallyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdatePipelineIncrementallyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdatePipelineIncrementallyResponse setBody(UpdatePipelineIncrementallyResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdatePipelineIncrementallyResponseBody getBody() {
        return this.body;
    }

}
