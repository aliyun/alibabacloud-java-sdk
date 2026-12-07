// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMatrixByParserTypeAndIdResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMatrixByParserTypeAndIdResponseBody body;

    public static GetMatrixByParserTypeAndIdResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMatrixByParserTypeAndIdResponse self = new GetMatrixByParserTypeAndIdResponse();
        return TeaModel.build(map, self);
    }

    public GetMatrixByParserTypeAndIdResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMatrixByParserTypeAndIdResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMatrixByParserTypeAndIdResponse setBody(GetMatrixByParserTypeAndIdResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMatrixByParserTypeAndIdResponseBody getBody() {
        return this.body;
    }

}
