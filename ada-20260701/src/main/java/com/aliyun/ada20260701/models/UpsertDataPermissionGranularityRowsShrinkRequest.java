// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpsertDataPermissionGranularityRowsShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the target permission granularity. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>The ID of the permission integration. This parameter is optional. If specified, the server additionally verifies the ownership relationship between the permission granularity and the permission integration.</p>
     * 
     * <strong>example:</strong>
     * <p>dpint_01j8example001</p>
     */
    @NameInMap("IntegrationId")
    public String integrationId;

    /**
     * <p>The JSON array of authorization data rows to be written. This parameter is required. A single request supports 1 to 1,000 rows. Each item includes the customer user ID, dimensions (the key-value object for permission dimensions), and an optional remark.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001},&quot;Remark&quot;:&quot;华东大区门店授权&quot;}]</p>
     */
    @NameInMap("Rows")
    public String rowsShrink;

    public static UpsertDataPermissionGranularityRowsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpsertDataPermissionGranularityRowsShrinkRequest self = new UpsertDataPermissionGranularityRowsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpsertDataPermissionGranularityRowsShrinkRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public UpsertDataPermissionGranularityRowsShrinkRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public UpsertDataPermissionGranularityRowsShrinkRequest setRowsShrink(String rowsShrink) {
        this.rowsShrink = rowsShrink;
        return this;
    }
    public String getRowsShrink() {
        return this.rowsShrink;
    }

}
