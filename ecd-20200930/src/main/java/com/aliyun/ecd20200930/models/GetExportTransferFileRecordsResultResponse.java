// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetExportTransferFileRecordsResultResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetExportTransferFileRecordsResultResponseBody body;

    public static GetExportTransferFileRecordsResultResponse build(java.util.Map<String, ?> map) throws Exception {
        GetExportTransferFileRecordsResultResponse self = new GetExportTransferFileRecordsResultResponse();
        return TeaModel.build(map, self);
    }

    public GetExportTransferFileRecordsResultResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetExportTransferFileRecordsResultResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetExportTransferFileRecordsResultResponse setBody(GetExportTransferFileRecordsResultResponseBody body) {
        this.body = body;
        return this;
    }
    public GetExportTransferFileRecordsResultResponseBody getBody() {
        return this.body;
    }

}
