// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class DeleteDataPermissionGranularityRowsShrinkRequest extends TeaModel {
    /**
     * <p>Optional. A JSON string array. Clears all authorization data for the specified business system user IDs. You must provide at least one of this parameter and Rows.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;emp_001&quot;,&quot;emp_002&quot;]</p>
     */
    @NameInMap("CustomerUserIds")
    public String customerUserIdsShrink;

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
     * <p>Optional. If provided, the server additionally verifies the ownership relationship between the permission granularity and the permission integration.</p>
     * 
     * <strong>example:</strong>
     * <p>dpint_01j8example001</p>
     */
    @NameInMap("IntegrationId")
    public String integrationId;

    /**
     * <p>Optional. A JSON array where each item contains customer_user_id and dimensions. You must provide at least one of this parameter and CustomerUserIds.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}}]</p>
     */
    @NameInMap("Rows")
    public String rowsShrink;

    public static DeleteDataPermissionGranularityRowsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataPermissionGranularityRowsShrinkRequest self = new DeleteDataPermissionGranularityRowsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDataPermissionGranularityRowsShrinkRequest setCustomerUserIdsShrink(String customerUserIdsShrink) {
        this.customerUserIdsShrink = customerUserIdsShrink;
        return this;
    }
    public String getCustomerUserIdsShrink() {
        return this.customerUserIdsShrink;
    }

    public DeleteDataPermissionGranularityRowsShrinkRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public DeleteDataPermissionGranularityRowsShrinkRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public DeleteDataPermissionGranularityRowsShrinkRequest setRowsShrink(String rowsShrink) {
        this.rowsShrink = rowsShrink;
        return this;
    }
    public String getRowsShrink() {
        return this.rowsShrink;
    }

}
