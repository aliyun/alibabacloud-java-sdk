// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateCrossCloudExportPipelineRunResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateCrossCloudExportPipelineRunResponseBody body;

    public static CreateCrossCloudExportPipelineRunResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateCrossCloudExportPipelineRunResponse self = new CreateCrossCloudExportPipelineRunResponse();
        return TeaModel.build(map, self);
    }

    public CreateCrossCloudExportPipelineRunResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateCrossCloudExportPipelineRunResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateCrossCloudExportPipelineRunResponse setBody(CreateCrossCloudExportPipelineRunResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateCrossCloudExportPipelineRunResponseBody getBody() {
        return this.body;
    }

}
