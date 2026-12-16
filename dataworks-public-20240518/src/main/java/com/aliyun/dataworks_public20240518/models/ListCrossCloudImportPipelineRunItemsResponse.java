// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudImportPipelineRunItemsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCrossCloudImportPipelineRunItemsResponseBody body;

    public static ListCrossCloudImportPipelineRunItemsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudImportPipelineRunItemsResponse self = new ListCrossCloudImportPipelineRunItemsResponse();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudImportPipelineRunItemsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCrossCloudImportPipelineRunItemsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCrossCloudImportPipelineRunItemsResponse setBody(ListCrossCloudImportPipelineRunItemsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCrossCloudImportPipelineRunItemsResponseBody getBody() {
        return this.body;
    }

}
