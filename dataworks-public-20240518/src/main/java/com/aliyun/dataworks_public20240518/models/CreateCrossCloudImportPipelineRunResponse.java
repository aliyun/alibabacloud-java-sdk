// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateCrossCloudImportPipelineRunResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateCrossCloudImportPipelineRunResponseBody body;

    public static CreateCrossCloudImportPipelineRunResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateCrossCloudImportPipelineRunResponse self = new CreateCrossCloudImportPipelineRunResponse();
        return TeaModel.build(map, self);
    }

    public CreateCrossCloudImportPipelineRunResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateCrossCloudImportPipelineRunResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateCrossCloudImportPipelineRunResponse setBody(CreateCrossCloudImportPipelineRunResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateCrossCloudImportPipelineRunResponseBody getBody() {
        return this.body;
    }

}
