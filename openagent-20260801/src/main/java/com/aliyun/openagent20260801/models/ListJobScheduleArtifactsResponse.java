// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListJobScheduleArtifactsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListJobScheduleArtifactsResponseBody body;

    public static ListJobScheduleArtifactsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListJobScheduleArtifactsResponse self = new ListJobScheduleArtifactsResponse();
        return TeaModel.build(map, self);
    }

    public ListJobScheduleArtifactsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListJobScheduleArtifactsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListJobScheduleArtifactsResponse setBody(ListJobScheduleArtifactsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListJobScheduleArtifactsResponseBody getBody() {
        return this.body;
    }

}
