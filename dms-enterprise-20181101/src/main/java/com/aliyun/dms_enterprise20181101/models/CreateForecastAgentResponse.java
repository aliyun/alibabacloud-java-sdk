// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateForecastAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateForecastAgentResponseBody body;

    public static CreateForecastAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateForecastAgentResponse self = new CreateForecastAgentResponse();
        return TeaModel.build(map, self);
    }

    public CreateForecastAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateForecastAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateForecastAgentResponse setBody(CreateForecastAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateForecastAgentResponseBody getBody() {
        return this.body;
    }

}
