// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ReplaceDataPermissionUserGranularityRowsShrinkRequest extends TeaModel {
    /**
     * <p>Required. The ID of the business system user whose authorization data is to be overwritten.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>emp_001</p>
     */
    @NameInMap("CustomerUserId")
    public String customerUserId;

    /**
     * <p>Required. The ID of the target permission granularity.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>Optional. If specified, additionally verifies the ownership relationship between the permission granularity and the permission integration.</p>
     * 
     * <strong>example:</strong>
     * <p>dpint_01j8example001</p>
     */
    @NameInMap("IntegrationId")
    public String integrationId;

    /**
     * <p>Required. A JSON array that supports 0 to 2,000 rows per request. Each item contains dimensions (a key-value object for each permission dimension) and an optional remark. Passing an empty array clears all authorizations for the user at this granularity.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001},&quot;Remark&quot;:&quot;华东大区全品牌&quot;}]</p>
     */
    @NameInMap("Rows")
    public String rowsShrink;

    public static ReplaceDataPermissionUserGranularityRowsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ReplaceDataPermissionUserGranularityRowsShrinkRequest self = new ReplaceDataPermissionUserGranularityRowsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ReplaceDataPermissionUserGranularityRowsShrinkRequest setCustomerUserId(String customerUserId) {
        this.customerUserId = customerUserId;
        return this;
    }
    public String getCustomerUserId() {
        return this.customerUserId;
    }

    public ReplaceDataPermissionUserGranularityRowsShrinkRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public ReplaceDataPermissionUserGranularityRowsShrinkRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public ReplaceDataPermissionUserGranularityRowsShrinkRequest setRowsShrink(String rowsShrink) {
        this.rowsShrink = rowsShrink;
        return this;
    }
    public String getRowsShrink() {
        return this.rowsShrink;
    }

}
