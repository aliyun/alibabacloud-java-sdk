// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetAppWebsiteRequirementAnalysisForPartnerRequest extends TeaModel {
    /**
     * <p>The ID of the customer website instance. Design service authorization for the current site is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>app-example-123456</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    public static GetAppWebsiteRequirementAnalysisForPartnerRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAppWebsiteRequirementAnalysisForPartnerRequest self = new GetAppWebsiteRequirementAnalysisForPartnerRequest();
        return TeaModel.build(map, self);
    }

    public GetAppWebsiteRequirementAnalysisForPartnerRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

}
