// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetJobSummaryByPreComputeRequest extends TeaModel {
    @NameInMap("body")
    public String body;

    @NameInMap("region")
    public String region;

    @NameInMap("tenantId")
    public String tenantId;

    public static GetJobSummaryByPreComputeRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobSummaryByPreComputeRequest self = new GetJobSummaryByPreComputeRequest();
        return TeaModel.build(map, self);
    }

    public GetJobSummaryByPreComputeRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public GetJobSummaryByPreComputeRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public GetJobSummaryByPreComputeRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
