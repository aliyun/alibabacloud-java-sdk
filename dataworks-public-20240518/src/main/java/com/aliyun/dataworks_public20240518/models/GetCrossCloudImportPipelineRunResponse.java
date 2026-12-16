// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCrossCloudImportPipelineRunResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCrossCloudImportPipelineRunResponseBody body;

    public static GetCrossCloudImportPipelineRunResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCrossCloudImportPipelineRunResponse self = new GetCrossCloudImportPipelineRunResponse();
        return TeaModel.build(map, self);
    }

    public GetCrossCloudImportPipelineRunResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCrossCloudImportPipelineRunResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCrossCloudImportPipelineRunResponse setBody(GetCrossCloudImportPipelineRunResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCrossCloudImportPipelineRunResponseBody getBody() {
        return this.body;
    }

}
