// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nis20211216.models;

import com.aliyun.tea.*;

public class ListNisTrafficAnalyzerDataMappingsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListNisTrafficAnalyzerDataMappingsResponseBody body;

    public static ListNisTrafficAnalyzerDataMappingsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListNisTrafficAnalyzerDataMappingsResponse self = new ListNisTrafficAnalyzerDataMappingsResponse();
        return TeaModel.build(map, self);
    }

    public ListNisTrafficAnalyzerDataMappingsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListNisTrafficAnalyzerDataMappingsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListNisTrafficAnalyzerDataMappingsResponse setBody(ListNisTrafficAnalyzerDataMappingsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListNisTrafficAnalyzerDataMappingsResponseBody getBody() {
        return this.body;
    }

}
