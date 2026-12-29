// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam20211201.models;

import com.aliyun.tea.*;

public class ListCloudAccountRolesRequest extends TeaModel {
    /**
     * <p>The cloud account ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ca_01kmegjc11qa1txxxxx</p>
     */
    @NameInMap("CloudAccountId")
    public String cloudAccountId;

    /**
     * <p>The health status of the cloud account role.</p>
     * 
     * <strong>example:</strong>
     * <p>healthy</p>
     */
    @NameInMap("CloudAccountRoleHealth")
    public String cloudAccountRoleHealth;

    /**
     * <p>The prefix of the cloud account role name.</p>
     * 
     * <strong>example:</strong>
     * <p>prod</p>
     */
    @NameInMap("CloudAccountRoleNameStartsWith")
    public String cloudAccountRoleNameStartsWith;

    /**
     * <p>The filter conditions.</p>
     */
    @NameInMap("Filter")
    public java.util.List<ListCloudAccountRolesRequestFilter> filter;

    /**
     * <p>The instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The maximum number of entries per page.</p>
     * <ul>
     * <li><p>Default value: 20.</p>
     * </li>
     * <li><p>Maximum value: 100.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to mark the starting position of the next page.</p>
     * <ul>
     * <li>If you do not specify this parameter, the query starts from the first page by default.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NTxxxxxexample</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The status of the cloud account role.</p>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("Status")
    public String status;

    public static ListCloudAccountRolesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCloudAccountRolesRequest self = new ListCloudAccountRolesRequest();
        return TeaModel.build(map, self);
    }

    public ListCloudAccountRolesRequest setCloudAccountId(String cloudAccountId) {
        this.cloudAccountId = cloudAccountId;
        return this;
    }
    public String getCloudAccountId() {
        return this.cloudAccountId;
    }

    public ListCloudAccountRolesRequest setCloudAccountRoleHealth(String cloudAccountRoleHealth) {
        this.cloudAccountRoleHealth = cloudAccountRoleHealth;
        return this;
    }
    public String getCloudAccountRoleHealth() {
        return this.cloudAccountRoleHealth;
    }

    public ListCloudAccountRolesRequest setCloudAccountRoleNameStartsWith(String cloudAccountRoleNameStartsWith) {
        this.cloudAccountRoleNameStartsWith = cloudAccountRoleNameStartsWith;
        return this;
    }
    public String getCloudAccountRoleNameStartsWith() {
        return this.cloudAccountRoleNameStartsWith;
    }

    public ListCloudAccountRolesRequest setFilter(java.util.List<ListCloudAccountRolesRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<ListCloudAccountRolesRequestFilter> getFilter() {
        return this.filter;
    }

    public ListCloudAccountRolesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListCloudAccountRolesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCloudAccountRolesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListCloudAccountRolesRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public static class ListCloudAccountRolesRequestFilter extends TeaModel {
        /**
         * <p>The name of the filter field. Valid values:</p>
         * <ul>
         * <li>CloudAccountRoleId: the cloud account role ID.</li>
         * <li>CloudAccountRoleName: the cloud account role name.</li>
         * <li>CloudAccountRoleExternalId: the business identifier of the cloud account role.</li>
         * <li>CloudAccountRoleUsageType: the usage type of the cloud account role.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CloudAccountRoleId</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The list of filter field values.</p>
         */
        @NameInMap("Value")
        public java.util.List<String> value;

        public static ListCloudAccountRolesRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            ListCloudAccountRolesRequestFilter self = new ListCloudAccountRolesRequestFilter();
            return TeaModel.build(map, self);
        }

        public ListCloudAccountRolesRequestFilter setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCloudAccountRolesRequestFilter setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

}
