// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpsertDataPermissionGranularityRowsRequest extends TeaModel {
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
    public java.util.List<UpsertDataPermissionGranularityRowsRequestRows> rows;

    public static UpsertDataPermissionGranularityRowsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpsertDataPermissionGranularityRowsRequest self = new UpsertDataPermissionGranularityRowsRequest();
        return TeaModel.build(map, self);
    }

    public UpsertDataPermissionGranularityRowsRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public UpsertDataPermissionGranularityRowsRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public UpsertDataPermissionGranularityRowsRequest setRows(java.util.List<UpsertDataPermissionGranularityRowsRequestRows> rows) {
        this.rows = rows;
        return this;
    }
    public java.util.List<UpsertDataPermissionGranularityRowsRequestRows> getRows() {
        return this.rows;
    }

    public static class UpsertDataPermissionGranularityRowsRequestRows extends TeaModel {
        /**
         * <p>The user identifier in the business system. This parameter is required. The value must be 1 to 256 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        @NameInMap("CustomerUserId")
        public String customerUserId;

        /**
         * <p>The key-value object for permission dimensions. This parameter is required. It contains all permission dimension codes for the permission granularity and the corresponding authorization values. Text and 64-bit integers are supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
         */
        @NameInMap("Dimensions")
        public java.util.Map<String, ?> dimensions;

        /**
         * <p>The remark. This parameter is optional. It is used for list display and search positioning, and does not participate in permission filtering. The value can be up to 256 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Store authorization for the East China region</p>
         */
        @NameInMap("Remark")
        public String remark;

        public static UpsertDataPermissionGranularityRowsRequestRows build(java.util.Map<String, ?> map) throws Exception {
            UpsertDataPermissionGranularityRowsRequestRows self = new UpsertDataPermissionGranularityRowsRequestRows();
            return TeaModel.build(map, self);
        }

        public UpsertDataPermissionGranularityRowsRequestRows setCustomerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        public UpsertDataPermissionGranularityRowsRequestRows setDimensions(java.util.Map<String, ?> dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public java.util.Map<String, ?> getDimensions() {
            return this.dimensions;
        }

        public UpsertDataPermissionGranularityRowsRequestRows setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

    }

}
