// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class RemoveNisTrafficAnalyzerDataMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public RemoveNisTrafficAnalyzerDataMappingResponseBody body;

    public static RemoveNisTrafficAnalyzerDataMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        RemoveNisTrafficAnalyzerDataMappingResponse self = new RemoveNisTrafficAnalyzerDataMappingResponse();
        return TeaModel.build(map, self);
    }

    public RemoveNisTrafficAnalyzerDataMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public RemoveNisTrafficAnalyzerDataMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public RemoveNisTrafficAnalyzerDataMappingResponse setBody(RemoveNisTrafficAnalyzerDataMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public RemoveNisTrafficAnalyzerDataMappingResponseBody getBody() {
        return this.body;
    }

}
