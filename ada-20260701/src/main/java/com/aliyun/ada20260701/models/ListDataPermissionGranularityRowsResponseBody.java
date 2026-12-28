// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDataPermissionGranularityRowsResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the permission granularity corresponding to the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>The full name of the managed authorization table in the current database.</p>
     * 
     * <strong>example:</strong>
     * <p>ada_security.perm_dpgran_01j8example001</p>
     */
    @NameInMap("ManagedTableName")
    public String managedTableName;

    /**
     * <p>The actual number of entries per page used in the current paged query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The opaque token used to query the next page. An empty string indicates the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The unique identifier of the request, which is used to associate the request with server logs.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Each item includes customer_user_id, matched_principals, dimensions, remark, last_request_id, and updated_at_ms.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;MatchedPrincipals&quot;:[{&quot;PrincipalType&quot;:&quot;User&quot;,&quot;PrincipalId&quot;:&quot;ada-1000000000000001&quot;,&quot;DisplayName&quot;:&quot;张三&quot;}],&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001},&quot;Remark&quot;:&quot;华东大区门店授权&quot;,&quot;LastRequestId&quot;:&quot;0A1B2C3D-4E5F-6789-ABCD-EF0123456789&quot;,&quot;UpdatedAtMs&quot;:1788332400000}]</p>
     */
    @NameInMap("Rows")
    public java.util.List<ListDataPermissionGranularityRowsResponseBodyRows> rows;

    /**
     * <p>The array of permission dimension definitions for the granularity, including key, label, data_type, and allow_wildcard.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Key&quot;:&quot;region_code&quot;,&quot;Label&quot;:&quot;销售大区&quot;,&quot;DataType&quot;:&quot;text&quot;,&quot;AllowWildcard&quot;:true},{&quot;Key&quot;:&quot;brand_id&quot;,&quot;Label&quot;:&quot;品牌编号&quot;,&quot;DataType&quot;:&quot;bigint&quot;,&quot;AllowWildcard&quot;:false}]</p>
     */
    @NameInMap("Slots")
    public java.util.List<ListDataPermissionGranularityRowsResponseBodySlots> slots;

    /**
     * <p>The total number of authorization data entries that match the current filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListDataPermissionGranularityRowsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDataPermissionGranularityRowsResponseBody self = new ListDataPermissionGranularityRowsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDataPermissionGranularityRowsResponseBody setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public ListDataPermissionGranularityRowsResponseBody setManagedTableName(String managedTableName) {
        this.managedTableName = managedTableName;
        return this;
    }
    public String getManagedTableName() {
        return this.managedTableName;
    }

    public ListDataPermissionGranularityRowsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDataPermissionGranularityRowsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDataPermissionGranularityRowsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDataPermissionGranularityRowsResponseBody setRows(java.util.List<ListDataPermissionGranularityRowsResponseBodyRows> rows) {
        this.rows = rows;
        return this;
    }
    public java.util.List<ListDataPermissionGranularityRowsResponseBodyRows> getRows() {
        return this.rows;
    }

    public ListDataPermissionGranularityRowsResponseBody setSlots(java.util.List<ListDataPermissionGranularityRowsResponseBodySlots> slots) {
        this.slots = slots;
        return this;
    }
    public java.util.List<ListDataPermissionGranularityRowsResponseBodySlots> getSlots() {
        return this.slots;
    }

    public ListDataPermissionGranularityRowsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals extends TeaModel {
        /**
         * <p>The display name of the member.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The stable principal_id of the member in ADA.</p>
         * 
         * <strong>example:</strong>
         * <p>ada-1000000000000001</p>
         */
        @NameInMap("PrincipalId")
        public String principalId;

        /**
         * <p>The principal type of the member. Valid values: User, RamRole.</p>
         * 
         * <strong>example:</strong>
         * <p>User</p>
         */
        @NameInMap("PrincipalType")
        public String principalType;

        public static ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals build(java.util.Map<String, ?> map) throws Exception {
            ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals self = new ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals();
            return TeaModel.build(map, self);
        }

        public ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals setPrincipalId(String principalId) {
            this.principalId = principalId;
            return this;
        }
        public String getPrincipalId() {
            return this.principalId;
        }

        public ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

    }

    public static class ListDataPermissionGranularityRowsResponseBodyRows extends TeaModel {
        /**
         * <p>The identifier of the business system user to which the authorization row belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        @NameInMap("CustomerUserId")
        public String customerUserId;

        /**
         * <p>The dynamic key-value pairs with the dimension code as the key and the dimension authorization value (text or 64-bit integer) as the value.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
         */
        @NameInMap("Dimensions")
        public java.util.Map<String, ?> dimensions;

        /**
         * <p>The request ID when the authorization row was last written.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        @NameInMap("LastRequestId")
        public String lastRequestId;

        /**
         * <p>The list of summaries of ADA members that have established identity mappings with the business system user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;PrincipalType&quot;:&quot;User&quot;,&quot;PrincipalId&quot;:&quot;ada-1000000000000001&quot;,&quot;DisplayName&quot;:&quot;张三&quot;}]</p>
         */
        @NameInMap("MatchedPrincipals")
        public java.util.List<ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals> matchedPrincipals;

        /**
         * <p>The descriptive text used for display and search positioning, which is not involved in row-level filtering of the data table.</p>
         * 
         * <strong>example:</strong>
         * <p>Store authorization for the East China region</p>
         */
        @NameInMap("Remark")
        public String remark;

        /**
         * <p>The last update time of the authorization row, in the UNIX millisecond timestamp format.</p>
         * 
         * <strong>example:</strong>
         * <p>1788332400000</p>
         */
        @NameInMap("UpdatedAtMs")
        public Long updatedAtMs;

        public static ListDataPermissionGranularityRowsResponseBodyRows build(java.util.Map<String, ?> map) throws Exception {
            ListDataPermissionGranularityRowsResponseBodyRows self = new ListDataPermissionGranularityRowsResponseBodyRows();
            return TeaModel.build(map, self);
        }

        public ListDataPermissionGranularityRowsResponseBodyRows setCustomerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        public ListDataPermissionGranularityRowsResponseBodyRows setDimensions(java.util.Map<String, ?> dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public java.util.Map<String, ?> getDimensions() {
            return this.dimensions;
        }

        public ListDataPermissionGranularityRowsResponseBodyRows setLastRequestId(String lastRequestId) {
            this.lastRequestId = lastRequestId;
            return this;
        }
        public String getLastRequestId() {
            return this.lastRequestId;
        }

        public ListDataPermissionGranularityRowsResponseBodyRows setMatchedPrincipals(java.util.List<ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals> matchedPrincipals) {
            this.matchedPrincipals = matchedPrincipals;
            return this;
        }
        public java.util.List<ListDataPermissionGranularityRowsResponseBodyRowsMatchedPrincipals> getMatchedPrincipals() {
            return this.matchedPrincipals;
        }

        public ListDataPermissionGranularityRowsResponseBodyRows setRemark(String remark) {
            this.remark = remark;
            return this;
        }
        public String getRemark() {
            return this.remark;
        }

        public ListDataPermissionGranularityRowsResponseBodyRows setUpdatedAtMs(Long updatedAtMs) {
            this.updatedAtMs = updatedAtMs;
            return this;
        }
        public Long getUpdatedAtMs() {
            return this.updatedAtMs;
        }

    }

    public static class ListDataPermissionGranularityRowsResponseBodySlots extends TeaModel {
        /**
         * <p>Specifies whether to allow the use of * to wildcard all values. This can be enabled only for dimensions of the text type.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AllowWildcard")
        public Boolean allowWildcard;

        /**
         * <p>The data type of the dimension column. Valid values: text, bigint.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("DataType")
        public String dataType;

        /**
         * <p>The name of the dimension column in the managed authorization table.</p>
         * 
         * <strong>example:</strong>
         * <p>region_code</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The Chinese name of the dimension for display purposes.</p>
         * 
         * <strong>example:</strong>
         * <p>销售大区</p>
         */
        @NameInMap("Label")
        public String label;

        public static ListDataPermissionGranularityRowsResponseBodySlots build(java.util.Map<String, ?> map) throws Exception {
            ListDataPermissionGranularityRowsResponseBodySlots self = new ListDataPermissionGranularityRowsResponseBodySlots();
            return TeaModel.build(map, self);
        }

        public ListDataPermissionGranularityRowsResponseBodySlots setAllowWildcard(Boolean allowWildcard) {
            this.allowWildcard = allowWildcard;
            return this;
        }
        public Boolean getAllowWildcard() {
            return this.allowWildcard;
        }

        public ListDataPermissionGranularityRowsResponseBodySlots setDataType(String dataType) {
            this.dataType = dataType;
            return this;
        }
        public String getDataType() {
            return this.dataType;
        }

        public ListDataPermissionGranularityRowsResponseBodySlots setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListDataPermissionGranularityRowsResponseBodySlots setLabel(String label) {
            this.label = label;
            return this;
        }
        public String getLabel() {
            return this.label;
        }

    }

}
