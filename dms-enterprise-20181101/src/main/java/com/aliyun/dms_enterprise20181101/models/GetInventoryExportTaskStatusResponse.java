// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetInventoryExportTaskStatusResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetInventoryExportTaskStatusResponseBody body;

    public static GetInventoryExportTaskStatusResponse build(java.util.Map<String, ?> map) throws Exception {
        GetInventoryExportTaskStatusResponse self = new GetInventoryExportTaskStatusResponse();
        return TeaModel.build(map, self);
    }

    public GetInventoryExportTaskStatusResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetInventoryExportTaskStatusResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetInventoryExportTaskStatusResponse setBody(GetInventoryExportTaskStatusResponseBody body) {
        this.body = body;
        return this;
    }
    public GetInventoryExportTaskStatusResponseBody getBody() {
        return this.body;
    }

}
