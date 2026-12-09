// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class GetNacosSkillDetailResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetNacosSkillDetailResponseBody body;

    public static GetNacosSkillDetailResponse build(java.util.Map<String, ?> map) throws Exception {
        GetNacosSkillDetailResponse self = new GetNacosSkillDetailResponse();
        return TeaModel.build(map, self);
    }

    public GetNacosSkillDetailResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetNacosSkillDetailResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetNacosSkillDetailResponse setBody(GetNacosSkillDetailResponseBody body) {
        this.body = body;
        return this;
    }
    public GetNacosSkillDetailResponseBody getBody() {
        return this.body;
    }

}
