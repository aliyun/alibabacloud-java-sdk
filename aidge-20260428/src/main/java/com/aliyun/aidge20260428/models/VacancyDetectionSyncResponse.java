// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aidge20260428.models;

import com.aliyun.tea.*;

public class VacancyDetectionSyncResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public VacancyDetectionSyncResponseBody body;

    public static VacancyDetectionSyncResponse build(java.util.Map<String, ?> map) throws Exception {
        VacancyDetectionSyncResponse self = new VacancyDetectionSyncResponse();
        return TeaModel.build(map, self);
    }

    public VacancyDetectionSyncResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public VacancyDetectionSyncResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public VacancyDetectionSyncResponse setBody(VacancyDetectionSyncResponseBody body) {
        this.body = body;
        return this;
    }
    public VacancyDetectionSyncResponseBody getBody() {
        return this.body;
    }

}
