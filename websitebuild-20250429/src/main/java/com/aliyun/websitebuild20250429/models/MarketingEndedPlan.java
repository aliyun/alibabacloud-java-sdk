// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class MarketingEndedPlan extends TeaModel {
    /**
     * <p>The end date of the plan, in yyyy-MM-dd format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-25</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The creation plan ID.</p>
     * 
     * <strong>example:</strong>
     * <p>plan_example001</p>
     */
    @NameInMap("PlanId")
    public String planId;

    /**
     * <p>The GEO project ID.</p>
     * 
     * <strong>example:</strong>
     * <p>AW20261126000000000001</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    public static MarketingEndedPlan build(java.util.Map<String, ?> map) throws Exception {
        MarketingEndedPlan self = new MarketingEndedPlan();
        return TeaModel.build(map, self);
    }

    public MarketingEndedPlan setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public MarketingEndedPlan setPlanId(String planId) {
        this.planId = planId;
        return this;
    }
    public String getPlanId() {
        return this.planId;
    }

    public MarketingEndedPlan setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

}
