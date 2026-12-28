// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class DeleteDataPermissionGranularityRowsRequest extends TeaModel {
    /**
     * <p>Optional. A JSON string array. Clears all authorization data for the specified business system user IDs. You must provide at least one of this parameter and Rows.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;emp_001&quot;,&quot;emp_002&quot;]</p>
     */
    @NameInMap("CustomerUserIds")
    public java.util.List<String> customerUserIds;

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
    public java.util.List<DeleteDataPermissionGranularityRowsRequestRows> rows;

    public static DeleteDataPermissionGranularityRowsRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataPermissionGranularityRowsRequest self = new DeleteDataPermissionGranularityRowsRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDataPermissionGranularityRowsRequest setCustomerUserIds(java.util.List<String> customerUserIds) {
        this.customerUserIds = customerUserIds;
        return this;
    }
    public java.util.List<String> getCustomerUserIds() {
        return this.customerUserIds;
    }

    public DeleteDataPermissionGranularityRowsRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public DeleteDataPermissionGranularityRowsRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public DeleteDataPermissionGranularityRowsRequest setRows(java.util.List<DeleteDataPermissionGranularityRowsRequestRows> rows) {
        this.rows = rows;
        return this;
    }
    public java.util.List<DeleteDataPermissionGranularityRowsRequestRows> getRows() {
        return this.rows;
    }

    public static class DeleteDataPermissionGranularityRowsRequestRows extends TeaModel {
        /**
         * <p>Required. The ID of the business system user to whom the authorization record to be deleted belongs. The length is 1 to 256 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        @NameInMap("CustomerUserId")
        public String customerUserId;

        /**
         * <p>Required. The complete permission dimension key-value pairs corresponding to the authorization record to be deleted.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
         */
        @NameInMap("Dimensions")
        public java.util.Map<String, ?> dimensions;

        public static DeleteDataPermissionGranularityRowsRequestRows build(java.util.Map<String, ?> map) throws Exception {
            DeleteDataPermissionGranularityRowsRequestRows self = new DeleteDataPermissionGranularityRowsRequestRows();
            return TeaModel.build(map, self);
        }

        public DeleteDataPermissionGranularityRowsRequestRows setCustomerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        public DeleteDataPermissionGranularityRowsRequestRows setDimensions(java.util.Map<String, ?> dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public java.util.Map<String, ?> getDimensions() {
            return this.dimensions;
        }

    }

}
