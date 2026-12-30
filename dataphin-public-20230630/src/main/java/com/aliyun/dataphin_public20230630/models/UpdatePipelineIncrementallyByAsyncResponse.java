// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class UpdatePipelineIncrementallyByAsyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdatePipelineIncrementallyByAsyncResponseBody body;

    public static UpdatePipelineIncrementallyByAsyncResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdatePipelineIncrementallyByAsyncResponse self = new UpdatePipelineIncrementallyByAsyncResponse();
        return TeaModel.build(map, self);
    }

    public UpdatePipelineIncrementallyByAsyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdatePipelineIncrementallyByAsyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdatePipelineIncrementallyByAsyncResponse setBody(UpdatePipelineIncrementallyByAsyncResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdatePipelineIncrementallyByAsyncResponseBody getBody() {
        return this.body;
    }

}
