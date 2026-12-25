// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetForecastAgentInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetForecastAgentInstanceResponseBody body;

    public static GetForecastAgentInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        GetForecastAgentInstanceResponse self = new GetForecastAgentInstanceResponse();
        return TeaModel.build(map, self);
    }

    public GetForecastAgentInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetForecastAgentInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetForecastAgentInstanceResponse setBody(GetForecastAgentInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public GetForecastAgentInstanceResponseBody getBody() {
        return this.body;
    }

}
