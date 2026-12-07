// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SubmitWorkflowNodeMessageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SubmitWorkflowNodeMessageResponseBody body;

    public static SubmitWorkflowNodeMessageResponse build(java.util.Map<String, ?> map) throws Exception {
        SubmitWorkflowNodeMessageResponse self = new SubmitWorkflowNodeMessageResponse();
        return TeaModel.build(map, self);
    }

    public SubmitWorkflowNodeMessageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SubmitWorkflowNodeMessageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SubmitWorkflowNodeMessageResponse setBody(SubmitWorkflowNodeMessageResponseBody body) {
        this.body = body;
        return this;
    }
    public SubmitWorkflowNodeMessageResponseBody getBody() {
        return this.body;
    }

}
