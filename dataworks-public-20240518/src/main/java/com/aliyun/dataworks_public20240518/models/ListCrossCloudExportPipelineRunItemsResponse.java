// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudExportPipelineRunItemsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCrossCloudExportPipelineRunItemsResponseBody body;

    public static ListCrossCloudExportPipelineRunItemsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudExportPipelineRunItemsResponse self = new ListCrossCloudExportPipelineRunItemsResponse();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudExportPipelineRunItemsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCrossCloudExportPipelineRunItemsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCrossCloudExportPipelineRunItemsResponse setBody(ListCrossCloudExportPipelineRunItemsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCrossCloudExportPipelineRunItemsResponseBody getBody() {
        return this.body;
    }

}
