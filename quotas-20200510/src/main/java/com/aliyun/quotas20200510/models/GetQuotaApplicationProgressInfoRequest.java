// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.quotas20200510.models;

import com.aliyun.tea.*;

public class GetQuotaApplicationProgressInfoRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>d314d6ae-867d-484c-9009-3d421a80****</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    public static GetQuotaApplicationProgressInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetQuotaApplicationProgressInfoRequest self = new GetQuotaApplicationProgressInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetQuotaApplicationProgressInfoRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

}
