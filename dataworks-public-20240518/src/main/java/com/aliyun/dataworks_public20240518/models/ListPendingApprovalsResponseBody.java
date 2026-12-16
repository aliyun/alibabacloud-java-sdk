// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListPendingApprovalsResponseBody extends TeaModel {
    /**
     * <p>The paginated results.</p>
     */
    @NameInMap("Data")
    public ListPendingApprovalsResponseBodyData data;

    /**
     * <p>The ID of the API request, which is a UUID.</p>
     * 
     * <strong>example:</strong>
     * <p>0bc5df3a17****903790e8e8a</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListPendingApprovalsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListPendingApprovalsResponseBody self = new ListPendingApprovalsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListPendingApprovalsResponseBody setData(ListPendingApprovalsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListPendingApprovalsResponseBodyData getData() {
        return this.data;
    }

    public ListPendingApprovalsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListPendingApprovalsResponseBodyDataDataContentsGrantee extends TeaModel {
        /**
         * <p>The ID of the principal.</p>
         * <p>Note: The semantic meaning varies based on the principalType:</p>
         * <ul>
         * <li>RamUser: DataWorks user ID</li>
         * <li>RamRole: DataWorks user ID starting with &quot;ROLE_&quot;</li>
         * <li>DataworksTenantMember: DataWorks user ID</li>
         * <li>DataworksTenantRole: DataWorks tenant role code</li>
         * <li>DataworksProjectRole: DataWorks workspace role code</li>
         * <li>DataworksProjectMember: DataWorks user ID</li>
         * <li>DlfRole: DlfNext role name</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>213463068144525171</p>
         */
        @NameInMap("PrincipalId")
        public String principalId;

        /**
         * <p>The type of the principal. Valid values:</p>
         * <ul>
         * <li>RamRole</li>
         * <li>RamUser</li>
         * <li>DataworksTenantMember</li>
         * <li>DataworksTenantRole</li>
         * <li>DataworksProjectMember</li>
         * <li>DataworksProjectRole</li>
         * <li>DlfRole</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RamUser</p>
         */
        @NameInMap("PrincipalType")
        public String principalType;

        public static ListPendingApprovalsResponseBodyDataDataContentsGrantee build(java.util.Map<String, ?> map) throws Exception {
            ListPendingApprovalsResponseBodyDataDataContentsGrantee self = new ListPendingApprovalsResponseBodyDataDataContentsGrantee();
            return TeaModel.build(map, self);
        }

        public ListPendingApprovalsResponseBodyDataDataContentsGrantee setPrincipalId(String principalId) {
            this.principalId = principalId;
            return this;
        }
        public String getPrincipalId() {
            return this.principalId;
        }

        public ListPendingApprovalsResponseBodyDataDataContentsGrantee setPrincipalType(String principalType) {
            this.principalType = principalType;
            return this;
        }
        public String getPrincipalType() {
            return this.principalType;
        }

    }

    public static class ListPendingApprovalsResponseBodyDataDataContentsResource extends TeaModel {
        /**
         * <p>The ResourceSchema.name that the resource parsing depends on.</p>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        @NameInMap("DefSchema")
        public String defSchema;

        /**
         * <p>The ResourceSchema.version that the resource parsing depends on.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        @NameInMap("DefVersion")
        public String defVersion;

        /**
         * <p>The resource metadata. The data content is constrained by ResourceSchema.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;schema&quot;: &quot;default&quot;, &quot;threeTierModel&quot;: false, &quot;project&quot;: &quot;sync_dtestn&quot;, &quot;workspace&quot;: &quot;4477656&quot;, &quot;table&quot;: &quot;order&quot;, &quot;tenant&quot;: &quot;524257424864736&quot;}</p>
         */
        @NameInMap("MetaData")
        public java.util.Map<String, ?> metaData;

        public static ListPendingApprovalsResponseBodyDataDataContentsResource build(java.util.Map<String, ?> map) throws Exception {
            ListPendingApprovalsResponseBodyDataDataContentsResource self = new ListPendingApprovalsResponseBodyDataDataContentsResource();
            return TeaModel.build(map, self);
        }

        public ListPendingApprovalsResponseBodyDataDataContentsResource setDefSchema(String defSchema) {
            this.defSchema = defSchema;
            return this;
        }
        public String getDefSchema() {
            return this.defSchema;
        }

        public ListPendingApprovalsResponseBodyDataDataContentsResource setDefVersion(String defVersion) {
            this.defVersion = defVersion;
            return this;
        }
        public String getDefVersion() {
            return this.defVersion;
        }

        public ListPendingApprovalsResponseBodyDataDataContentsResource setMetaData(java.util.Map<String, ?> metaData) {
            this.metaData = metaData;
            return this;
        }
        public java.util.Map<String, ?> getMetaData() {
            return this.metaData;
        }

    }

    public static class ListPendingApprovalsResponseBodyDataDataContents extends TeaModel {
        /**
         * <p>The resource operation permissions requested in the application.</p>
         */
        @NameInMap("AccessTypes")
        public java.util.List<String> accessTypes;

        /**
         * <p>The authorization method.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("AuthMethod")
        public String authMethod;

        /**
         * <p>The time when the application content was created, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1778641560000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        @NameInMap("DefSchema")
        public String defSchema;

        /**
         * <p>The expiration date of the permissions, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1782354014507</p>
         */
        @NameInMap("ExpirationTime")
        public Long expirationTime;

        /**
         * <p>The final approved resource operation permissions.</p>
         */
        @NameInMap("FinalAccessTypes")
        public java.util.List<String> finalAccessTypes;

        /**
         * <p>The description of the authorization principal.</p>
         */
        @NameInMap("Grantee")
        public ListPendingApprovalsResponseBodyDataDataContentsGrantee grantee;

        /**
         * <p>The unique identifier of the application content.</p>
         * 
         * <strong>example:</strong>
         * <p>210001918826</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p><strong>The flow instance ID.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>176906667488145</p>
         */
        @NameInMap("ProcessInstanceId")
        public String processInstanceId;

        /**
         * <p>The resource declaration.</p>
         */
        @NameInMap("Resource")
        public ListPendingApprovalsResponseBodyDataDataContentsResource resource;

        /**
         * <p>The least privilege resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>table</p>
         */
        @NameInMap("ResourceName")
        public String resourceName;

        /**
         * <p>The approval status. Valid values:</p>
         * <ul>
         * <li>WaitApproval: pending approval</li>
         * <li>Confirmed: pending authorization</li>
         * <li>RejectApproval: approval rejected</li>
         * <li>AuthorizeSucceed: authorization succeeded</li>
         * <li>AuthorizeFailed: authorization failed</li>
         * <li>Deleted: deleted</li>
         * <li>Canceled: withdrawn</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Deleted</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The ID of the tenant.</p>
         * 
         * <strong>example:</strong>
         * <p>69973837489</p>
         */
        @NameInMap("TenantId")
        public String tenantId;

        /**
         * <p>The time when the application content was updated, specified as a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1778641620000</p>
         */
        @NameInMap("UpdateTime")
        public Long updateTime;

        public static ListPendingApprovalsResponseBodyDataDataContents build(java.util.Map<String, ?> map) throws Exception {
            ListPendingApprovalsResponseBodyDataDataContents self = new ListPendingApprovalsResponseBodyDataDataContents();
            return TeaModel.build(map, self);
        }

        public ListPendingApprovalsResponseBodyDataDataContents setAccessTypes(java.util.List<String> accessTypes) {
            this.accessTypes = accessTypes;
            return this;
        }
        public java.util.List<String> getAccessTypes() {
            return this.accessTypes;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setAuthMethod(String authMethod) {
            this.authMethod = authMethod;
            return this;
        }
        public String getAuthMethod() {
            return this.authMethod;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setDefSchema(String defSchema) {
            this.defSchema = defSchema;
            return this;
        }
        public String getDefSchema() {
            return this.defSchema;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setExpirationTime(Long expirationTime) {
            this.expirationTime = expirationTime;
            return this;
        }
        public Long getExpirationTime() {
            return this.expirationTime;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setFinalAccessTypes(java.util.List<String> finalAccessTypes) {
            this.finalAccessTypes = finalAccessTypes;
            return this;
        }
        public java.util.List<String> getFinalAccessTypes() {
            return this.finalAccessTypes;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setGrantee(ListPendingApprovalsResponseBodyDataDataContentsGrantee grantee) {
            this.grantee = grantee;
            return this;
        }
        public ListPendingApprovalsResponseBodyDataDataContentsGrantee getGrantee() {
            return this.grantee;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setProcessInstanceId(String processInstanceId) {
            this.processInstanceId = processInstanceId;
            return this;
        }
        public String getProcessInstanceId() {
            return this.processInstanceId;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setResource(ListPendingApprovalsResponseBodyDataDataContentsResource resource) {
            this.resource = resource;
            return this;
        }
        public ListPendingApprovalsResponseBodyDataDataContentsResource getResource() {
            return this.resource;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setResourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }
        public String getResourceName() {
            return this.resourceName;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public ListPendingApprovalsResponseBodyDataDataContents setUpdateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public Long getUpdateTime() {
            return this.updateTime;
        }

    }

    public static class ListPendingApprovalsResponseBodyDataData extends TeaModel {
        /**
         * <p>The time when the application was initiated, specified as a 13-digit UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1778641560000</p>
         */
        @NameInMap("ApplicationTime")
        public Long applicationTime;

        /**
         * <p>The application content.</p>
         */
        @NameInMap("Contents")
        public java.util.List<ListPendingApprovalsResponseBodyDataDataContents> contents;

        /**
         * <p>The resource type.</p>
         * 
         * <strong>example:</strong>
         * <p>MaxCompute</p>
         */
        @NameInMap("DefSchema")
        public String defSchema;

        /**
         * <p>The flow instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>176906667488145</p>
         */
        @NameInMap("ProcessInstanceId")
        public String processInstanceId;

        /**
         * <p>The reason for the application.</p>
         * 
         * <strong>example:</strong>
         * <p>Business requirement</p>
         */
        @NameInMap("Reason")
        public String reason;

        /**
         * <p>The approval status. Valid values:</p>
         * <ul>
         * <li>WaitApproval: pending approval</li>
         * <li>Confirmed: pending authorization</li>
         * <li>RejectApproval: approval rejected</li>
         * <li>AuthorizeSucceed: authorization succeeded</li>
         * <li>AuthorizeFailed: authorization failed</li>
         * <li>Deleted: deleted</li>
         * <li>Canceled: withdrawn</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Deleted</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListPendingApprovalsResponseBodyDataData build(java.util.Map<String, ?> map) throws Exception {
            ListPendingApprovalsResponseBodyDataData self = new ListPendingApprovalsResponseBodyDataData();
            return TeaModel.build(map, self);
        }

        public ListPendingApprovalsResponseBodyDataData setApplicationTime(Long applicationTime) {
            this.applicationTime = applicationTime;
            return this;
        }
        public Long getApplicationTime() {
            return this.applicationTime;
        }

        public ListPendingApprovalsResponseBodyDataData setContents(java.util.List<ListPendingApprovalsResponseBodyDataDataContents> contents) {
            this.contents = contents;
            return this;
        }
        public java.util.List<ListPendingApprovalsResponseBodyDataDataContents> getContents() {
            return this.contents;
        }

        public ListPendingApprovalsResponseBodyDataData setDefSchema(String defSchema) {
            this.defSchema = defSchema;
            return this;
        }
        public String getDefSchema() {
            return this.defSchema;
        }

        public ListPendingApprovalsResponseBodyDataData setProcessInstanceId(String processInstanceId) {
            this.processInstanceId = processInstanceId;
            return this;
        }
        public String getProcessInstanceId() {
            return this.processInstanceId;
        }

        public ListPendingApprovalsResponseBodyDataData setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public ListPendingApprovalsResponseBodyDataData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListPendingApprovalsResponseBodyData extends TeaModel {
        /**
         * <p>The list of data in the paginated results.</p>
         */
        @NameInMap("Data")
        public java.util.List<ListPendingApprovalsResponseBodyDataData> data;

        /**
         * <p>Indicates whether more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJpZCI6MTIzfQ==</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        /**
         * <p>The number of items per page. Default value: 10. Maximum value: 200.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        public static ListPendingApprovalsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListPendingApprovalsResponseBodyData self = new ListPendingApprovalsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListPendingApprovalsResponseBodyData setData(java.util.List<ListPendingApprovalsResponseBodyDataData> data) {
            this.data = data;
            return this;
        }
        public java.util.List<ListPendingApprovalsResponseBodyDataData> getData() {
            return this.data;
        }

        public ListPendingApprovalsResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListPendingApprovalsResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public ListPendingApprovalsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

    }

}
