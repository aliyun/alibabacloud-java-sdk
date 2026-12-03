// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateQuotaPlanRequest extends TeaModel {
    /**
     * <p>The JSON object that contains the plan name and quota configurations. Each item in quota.subQuotaInfoList must include the nickName of the secondary quota. If the request body contains a tenant ID or region ID, it must match the tenant ID and region ID of the current request. Replace the quota and CU values in the example with the current configurations of the target plan.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;name&quot;: &quot;business_hours&quot;,
     *   &quot;quota&quot;: {
     *     &quot;nickName&quot;: &quot;example_compute_p&quot;,
     *     &quot;parameter&quot;: {
     *       &quot;minCU&quot;: 40,
     *       &quot;maxCU&quot;: 40
     *     },
     *     &quot;subQuotaInfoList&quot;: [
     *       {
     *         &quot;nickName&quot;: &quot;example_compute_batch&quot;,
     *         &quot;type&quot;: &quot;FUXI_ONLINE&quot;,
     *         &quot;parameter&quot;: {
     *           &quot;minCU&quot;: 40,
     *           &quot;maxCU&quot;: 40
     *         }
     *       }
     *     ]
     *   }
     * }</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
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

    public static UpdateQuotaPlanRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateQuotaPlanRequest self = new UpdateQuotaPlanRequest();
        return TeaModel.build(map, self);
    }

    public UpdateQuotaPlanRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UpdateQuotaPlanRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public UpdateQuotaPlanRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
