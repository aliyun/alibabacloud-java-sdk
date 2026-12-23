// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class AddNisTrafficAnalyzerDataMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public AddNisTrafficAnalyzerDataMappingResponseBody body;

    public static AddNisTrafficAnalyzerDataMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        AddNisTrafficAnalyzerDataMappingResponse self = new AddNisTrafficAnalyzerDataMappingResponse();
        return TeaModel.build(map, self);
    }

    public AddNisTrafficAnalyzerDataMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public AddNisTrafficAnalyzerDataMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public AddNisTrafficAnalyzerDataMappingResponse setBody(AddNisTrafficAnalyzerDataMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public AddNisTrafficAnalyzerDataMappingResponseBody getBody() {
        return this.body;
    }

}
