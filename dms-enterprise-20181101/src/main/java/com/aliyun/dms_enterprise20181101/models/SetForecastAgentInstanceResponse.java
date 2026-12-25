// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SetForecastAgentInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetForecastAgentInstanceResponseBody body;

    public static SetForecastAgentInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        SetForecastAgentInstanceResponse self = new SetForecastAgentInstanceResponse();
        return TeaModel.build(map, self);
    }

    public SetForecastAgentInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetForecastAgentInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetForecastAgentInstanceResponse setBody(SetForecastAgentInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public SetForecastAgentInstanceResponseBody getBody() {
        return this.body;
    }

}
