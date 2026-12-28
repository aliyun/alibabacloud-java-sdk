// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ReplaceDataPermissionUserGranularityRowsRequest extends TeaModel {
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
    public java.util.List<ReplaceDataPermissionUserGranularityRowsRequestRows> rows;

    public static ReplaceDataPermissionUserGranularityRowsRequest build(java.util.Map<String, ?> map) throws Exception {
        ReplaceDataPermissionUserGranularityRowsRequest self = new ReplaceDataPermissionUserGranularityRowsRequest();
        return TeaModel.build(map, self);
    }

    public ReplaceDataPermissionUserGranularityRowsRequest setCustomerUserId(String customerUserId) {
        this.customerUserId = customerUserId;
        return this;
    }
    public String getCustomerUserId() {
        return this.customerUserId;
    }

    public ReplaceDataPermissionUserGranularityRowsRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public ReplaceDataPermissionUserGranularityRowsRequest setIntegrationId(String integrationId) {
        this.integrationId = integrationId;
        return this;
    }
    public String getIntegrationId() {
        return this.integrationId;
    }

    public ReplaceDataPermissionUserGranularityRowsRequest setRows(java.util.List<ReplaceDataPermissionUserGranularityRowsRequestRows> rows) {
        this.rows = rows;
        return this;
    }
    public java.util.List<ReplaceDataPermissionUserGranularityRowsRequestRows> getRows() {
        return this.rows;
    }

    public static class ReplaceDataPermissionUserGranularityRowsRequestRows extends TeaModel {
        /**
         * <p>Required. Contains all permission dimension codes for the permission granularity and the corresponding authorization values. Text and 64-bit integers are supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
         */
        @NameInMap("Dimensions")
        public java.util.Map<String, ?> dimensions;

        /**
         * <p>Optional. Used for list display and search. It is not used for permission filtering. Maximum length: 256 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>All brands in East China region</p>
         */
        @NameInMap("Remark")
        public String remark;

        public static ReplaceDataPermissionUserGranularityRowsRequestRows build(java.util.Map<String, ?> map) throws Exception {
            ReplaceDataPermissionUserGranularityRowsRequestRows self = new ReplaceDataPermissionUserGranularityRowsRequestRows();
            return TeaModel.build(map, self);
        }

        public ReplaceDataPermissionUserGranularityRowsRequestRows setDimensions(java.util.Map<String, ?> dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public java.util.Map<String, ?> getDimensions() {
            return this.dimensions;
        }

        public ReplaceDataPermissionUserGranularityRowsRequestRows setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

    }

}
