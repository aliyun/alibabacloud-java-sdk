// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class ModifyNisTrafficAnalyzerDataMappingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ModifyNisTrafficAnalyzerDataMappingResponseBody body;

    public static ModifyNisTrafficAnalyzerDataMappingResponse build(java.util.Map<String, ?> map) throws Exception {
        ModifyNisTrafficAnalyzerDataMappingResponse self = new ModifyNisTrafficAnalyzerDataMappingResponse();
        return TeaModel.build(map, self);
    }

    public ModifyNisTrafficAnalyzerDataMappingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ModifyNisTrafficAnalyzerDataMappingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ModifyNisTrafficAnalyzerDataMappingResponse setBody(ModifyNisTrafficAnalyzerDataMappingResponseBody body) {
        this.body = body;
        return this;
    }
    public ModifyNisTrafficAnalyzerDataMappingResponseBody getBody() {
        return this.body;
    }

}
