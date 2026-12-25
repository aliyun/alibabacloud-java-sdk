// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateWorkFlowNodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateWorkFlowNodeResponseBody body;

    public static UpdateWorkFlowNodeResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkFlowNodeResponse self = new UpdateWorkFlowNodeResponse();
        return TeaModel.build(map, self);
    }

    public UpdateWorkFlowNodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateWorkFlowNodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateWorkFlowNodeResponse setBody(UpdateWorkFlowNodeResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateWorkFlowNodeResponseBody getBody() {
        return this.body;
    }

}
