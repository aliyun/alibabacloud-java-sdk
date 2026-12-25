// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateWorkFlowTemplateResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateWorkFlowTemplateResponseBody body;

    public static CreateWorkFlowTemplateResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkFlowTemplateResponse self = new CreateWorkFlowTemplateResponse();
        return TeaModel.build(map, self);
    }

    public CreateWorkFlowTemplateResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateWorkFlowTemplateResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateWorkFlowTemplateResponse setBody(CreateWorkFlowTemplateResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateWorkFlowTemplateResponseBody getBody() {
        return this.body;
    }

}
