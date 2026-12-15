// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppWebsiteRequirementAnalysisForPartnerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAppWebsiteRequirementAnalysisForPartnerResponseBody body;

    public static GetAppWebsiteRequirementAnalysisForPartnerResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAppWebsiteRequirementAnalysisForPartnerResponse self = new GetAppWebsiteRequirementAnalysisForPartnerResponse();
        return TeaModel.build(map, self);
    }

    public GetAppWebsiteRequirementAnalysisForPartnerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAppWebsiteRequirementAnalysisForPartnerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAppWebsiteRequirementAnalysisForPartnerResponse setBody(GetAppWebsiteRequirementAnalysisForPartnerResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAppWebsiteRequirementAnalysisForPartnerResponseBody getBody() {
        return this.body;
    }

}
