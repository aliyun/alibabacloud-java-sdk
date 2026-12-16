// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCrossCloudExportPipelineRunResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetCrossCloudExportPipelineRunResponseBody body;

    public static GetCrossCloudExportPipelineRunResponse build(java.util.Map<String, ?> map) throws Exception {
        GetCrossCloudExportPipelineRunResponse self = new GetCrossCloudExportPipelineRunResponse();
        return TeaModel.build(map, self);
    }

    public GetCrossCloudExportPipelineRunResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetCrossCloudExportPipelineRunResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetCrossCloudExportPipelineRunResponse setBody(GetCrossCloudExportPipelineRunResponseBody body) {
        this.body = body;
        return this;
    }
    public GetCrossCloudExportPipelineRunResponseBody getBody() {
        return this.body;
    }

}
