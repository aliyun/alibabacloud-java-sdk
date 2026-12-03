// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateQuotaScheduleRequest extends TeaModel {
    /**
     * <p>A JSON array. For daily schedule items, specify type=daily, plan, condition.at, and timezone. Both condition.at and the optional condition.after use the 24-hour HH:mm format. The timezone defaults to UTC+8. To manually trigger an execution, send a separate item with type=once and plan. A maximum of one once item is allowed per request.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *   {
     *     &quot;id&quot;: &quot;business_hours&quot;,
     *     &quot;type&quot;: &quot;daily&quot;,
     *     &quot;condition&quot;: {
     *       &quot;at&quot;: &quot;08:30&quot;
     *     },
     *     &quot;plan&quot;: &quot;business_hours&quot;,
     *     &quot;timezone&quot;: &quot;UTC+8&quot;
     *   }
     * ]</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-chengdu</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The tenant ID.</p>
     * 
     * <strong>example:</strong>
     * <p>478403690625249</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static UpdateQuotaScheduleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateQuotaScheduleRequest self = new UpdateQuotaScheduleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateQuotaScheduleRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UpdateQuotaScheduleRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public UpdateQuotaScheduleRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
