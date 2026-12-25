// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateWorkFlowTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateWorkFlowTemplateResponseBody body;

    public static UpdateWorkFlowTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkFlowTemplateResponse self = new UpdateWorkFlowTemplateResponse();
        return TeaModel.build(map, self);
    }

    public UpdateWorkFlowTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateWorkFlowTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateWorkFlowTemplateResponse setBody(UpdateWorkFlowTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateWorkFlowTemplateResponseBody getBody() {
        return this.body;
    }

}
