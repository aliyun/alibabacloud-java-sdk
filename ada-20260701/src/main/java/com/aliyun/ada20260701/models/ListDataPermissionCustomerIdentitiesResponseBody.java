// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDataPermissionCustomerIdentitiesResponseBody extends TeaModel {
    /**
     * <p>The array of member identity mappings and the number of authorized tables.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;PrincipalType&quot;:&quot;User&quot;,&quot;PrincipalId&quot;:&quot;ada-1000000000000001&quot;,&quot;DisplayName&quot;:&quot;张三&quot;,&quot;EmployeeId&quot;:&quot;084102&quot;,&quot;Email&quot;:&quot;<a href="mailto:zhangsan@example.com">zhangsan@example.com</a>&quot;,&quot;DepartmentNames&quot;:[&quot;华东销售部&quot;],&quot;EngineUser&quot;:&quot;ada_u_01j8example001&quot;,&quot;UserSourceId&quot;:&quot;dpus_01j8example001&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;UserSourceBindings&quot;:[{&quot;UserSourceId&quot;:&quot;dpus_01j8example001&quot;,&quot;UserSourceName&quot;:&quot;零售 ERP 账号体系&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Revision&quot;:3}],&quot;AuthorizedTableCount&quot;:5,&quot;Revision&quot;:3}]</p>
     */
    @NameInMap("Items")
    public java.util.List<ListDataPermissionCustomerIdentitiesResponseBodyItems> items;

    /**
     * <p>The actual number of entries per paging used for this paged query.</p>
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
     * <p>The unique identifier of the request, used to correlate client requests with server logs.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Includes TotalCount, MappedCount, and UnmappedCount.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;TotalCount&quot;:120,&quot;MappedCount&quot;:98,&quot;UnmappedCount&quot;:22}</p>
     */
    @NameInMap("Summary")
    public ListDataPermissionCustomerIdentitiesResponseBodySummary summary;

    public static ListDataPermissionCustomerIdentitiesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDataPermissionCustomerIdentitiesResponseBody self = new ListDataPermissionCustomerIdentitiesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDataPermissionCustomerIdentitiesResponseBody setItems(java.util.List<ListDataPermissionCustomerIdentitiesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListDataPermissionCustomerIdentitiesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListDataPermissionCustomerIdentitiesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDataPermissionCustomerIdentitiesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDataPermissionCustomerIdentitiesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListDataPermissionCustomerIdentitiesResponseBody setSummary(ListDataPermissionCustomerIdentitiesResponseBodySummary summary) {
        this.summary = summary;
        return this;
    }
    public ListDataPermissionCustomerIdentitiesResponseBodySummary getSummary() {
        return this.summary;
    }

    public static class ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings extends TeaModel {
        /**
         * <p>The business system user ID bound to the member under this business identity system.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        @NameInMap("CustomerUserId")
        public String customerUserId;

        /**
         * <p>The incrementing revision number of this identity mapping record.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>The unique identifier of the business identity system.</p>
         * 
         * <strong>example:</strong>
         * <p>dpus_01j8example001</p>
         */
        @NameInMap("UserSourceId")
        public String userSourceId;

        /**
         * <p>The display name of the business identity system.</p>
         * 
         * <strong>example:</strong>
         * <p>Retail ERP Account System</p>
         */
        @NameInMap("UserSourceName")
        public String userSourceName;

        public static ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings build(java.util.Map<String, ?> map) throws Exception {
            ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings self = new ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings();
            return TeaModel.build(map, self);
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings setCustomerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings setUserSourceId(String userSourceId) {
            this.userSourceId = userSourceId;
            return this;
        }
        public String getUserSourceId() {
            return this.userSourceId;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings setUserSourceName(String userSourceName) {
            this.userSourceName = userSourceName;
            return this;
        }
        public String getUserSourceName() {
            return this.userSourceName;
        }

    }

    public static class ListDataPermissionCustomerIdentitiesResponseBodyItems extends TeaModel {
        /**
         * <p>The number of controlled tables that the member has been authorized to access in the current database.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("AuthorizedTableCount")
        public Integer authorizedTableCount;

        /**
         * <p>The business system user ID bound to the member under the currently selected business identity system. An empty string is returned if it is not bound.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        @NameInMap("CustomerUserId")
        public String customerUserId;

        /**
         * <p>The list of names of the departments to which the member belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;华东销售部&quot;,&quot;零售运营组&quot;]</p>
         */
        @NameInMap("DepartmentNames")
        public java.util.List<String> departmentNames;

        /**
         * <p>The display name of the member.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhang San</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The corporate email associated with the member. An empty string is returned if it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:zhangsan@example.com">zhangsan@example.com</a></p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The corporate employee ID associated with the member. An empty string is returned if it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>084102</p>
         */
        @NameInMap("EmployeeId")
        public String employeeId;

        /**
         * <p>The name of the execution account corresponding to the member in the current database. An empty string is returned if it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p>ada_u_01j8example001</p>
         */
        @NameInMap("EngineUser")
        public String engineUser;

        /**
         * <p>The stable principal_id of the member in ADA.</p>
         * 
         * <strong>example:</strong>
         * <p>ada-1000000000000001</p>
         */
        @NameInMap("PrincipalId")
        public String principalId;

        /**
         * <p>The principal type of the member. Valid values: User and RamRole.</p>
         * 
         * <strong>example:</strong>
         * <p>User</p>
         */
        @NameInMap("PrincipalType")
        public String principalType;

        /**
         * <p>The revision number of the mapping record of the member under the current business identity system. The value is 0 if it is not bound.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>The list of binding details of the member under all business identity systems in the current database.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;UserSourceId&quot;:&quot;dpus_01j8example001&quot;,&quot;UserSourceName&quot;:&quot;零售 ERP 账号体系&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Revision&quot;:3}]</p>
         */
        @NameInMap("UserSourceBindings")
        public java.util.List<ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings> userSourceBindings;

        /**
         * <p>The ID of the business identity system corresponding to the current query.</p>
         * 
         * <strong>example:</strong>
         * <p>dpus_01j8example001</p>
         */
        @NameInMap("UserSourceId")
        public String userSourceId;

        public static ListDataPermissionCustomerIdentitiesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListDataPermissionCustomerIdentitiesResponseBodyItems self = new ListDataPermissionCustomerIdentitiesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setAuthorizedTableCount(Integer authorizedTableCount) {
            this.authorizedTableCount = authorizedTableCount;
            return this;
        }
        public Integer getAuthorizedTableCount() {
            return this.authorizedTableCount;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setCustomerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setDepartmentNames(java.util.List<String> departmentNames) {
            this.departmentNames = departmentNames;
            return this;
        }
        public java.util.List<String> getDepartmentNames() {
            return this.departmentNames;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setEmployeeId(String employeeId) {
            this.employeeId = employeeId;
            return this;
        }
        public String getEmployeeId() {
            return this.employeeId;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setEngineUser(String engineUser) {
            this.engineUser = engineUser;
            return this;
        }
        public String getEngineUser() {
            return this.engineUser;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setPrincipalId(String principalId) {
            this.principalId = principalId;
            return this;
        }
        public String getPrincipalId() {
            return this.principalId;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setUserSourceBindings(java.util.List<ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings> userSourceBindings) {
            this.userSourceBindings = userSourceBindings;
            return this;
        }
        public java.util.List<ListDataPermissionCustomerIdentitiesResponseBodyItemsUserSourceBindings> getUserSourceBindings() {
            return this.userSourceBindings;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodyItems setUserSourceId(String userSourceId) {
            this.userSourceId = userSourceId;
            return this;
        }
        public String getUserSourceId() {
            return this.userSourceId;
        }

    }

    public static class ListDataPermissionCustomerIdentitiesResponseBodySummary extends TeaModel {
        /**
         * <p>The number of members bound to a business system user ID under the current filter scope.</p>
         * 
         * <strong>example:</strong>
         * <p>98</p>
         */
        @NameInMap("MappedCount")
        public Integer mappedCount;

        /**
         * <p>The total number of members under the current filter scope.</p>
         * 
         * <strong>example:</strong>
         * <p>120</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        /**
         * <p>The number of members not bound to a business system user ID under the current filter scope.</p>
         * 
         * <strong>example:</strong>
         * <p>22</p>
         */
        @NameInMap("UnmappedCount")
        public Integer unmappedCount;

        public static ListDataPermissionCustomerIdentitiesResponseBodySummary build(java.util.Map<String, ?> map) throws Exception {
            ListDataPermissionCustomerIdentitiesResponseBodySummary self = new ListDataPermissionCustomerIdentitiesResponseBodySummary();
            return TeaModel.build(map, self);
        }

        public ListDataPermissionCustomerIdentitiesResponseBodySummary setMappedCount(Integer mappedCount) {
            this.mappedCount = mappedCount;
            return this;
        }
        public Integer getMappedCount() {
            return this.mappedCount;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodySummary setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

        public ListDataPermissionCustomerIdentitiesResponseBodySummary setUnmappedCount(Integer unmappedCount) {
            this.unmappedCount = unmappedCount;
            return this;
        }
        public Integer getUnmappedCount() {
            return this.unmappedCount;
        }

    }

}
