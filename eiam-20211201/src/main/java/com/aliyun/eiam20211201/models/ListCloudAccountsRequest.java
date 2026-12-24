// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam20211201.models;

import com.aliyun.tea.*;

public class ListCloudAccountsRequest extends TeaModel {
    /**
     * <p>The health status of the cloud account. Valid values: healthy, unhealthy, and unknown. If omitted, this condition is not applied and is intersected with other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>healthy</p>
     */
    @NameInMap("CloudAccountHealth")
    public String cloudAccountHealth;

    /**
     * <p>The prefix of the cloud account name. Matches by name prefix. Wildcards are treated as literal characters. If omitted, this condition is not applied and is intersected with other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>prod</p>
     */
    @NameInMap("CloudAccountNameStartsWith")
    public String cloudAccountNameStartsWith;

    /**
     * <p>The filter conditions.</p>
     */
    @NameInMap("Filter")
    public java.util.List<ListCloudAccountsRequestFilter> filter;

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
     * <li>If this parameter is not specified, the default value is 20.</li>
     * <li>The maximum value is 100.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that specifies the starting position of the next page.</p>
     * <ul>
     * <li>If this parameter is not specified, the query starts from the first page by default.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>NTxxxxxexample</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The privilege status. Valid values: enabled and disabled. If omitted, this condition is not applied and is intersected with other conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>enabled</p>
     */
    @NameInMap("PrivilegeStatus")
    public String privilegeStatus;

    public static ListCloudAccountsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCloudAccountsRequest self = new ListCloudAccountsRequest();
        return TeaModel.build(map, self);
    }

    public ListCloudAccountsRequest setCloudAccountHealth(String cloudAccountHealth) {
        this.cloudAccountHealth = cloudAccountHealth;
        return this;
    }
    public String getCloudAccountHealth() {
        return this.cloudAccountHealth;
    }

    public ListCloudAccountsRequest setCloudAccountNameStartsWith(String cloudAccountNameStartsWith) {
        this.cloudAccountNameStartsWith = cloudAccountNameStartsWith;
        return this;
    }
    public String getCloudAccountNameStartsWith() {
        return this.cloudAccountNameStartsWith;
    }

    public ListCloudAccountsRequest setFilter(java.util.List<ListCloudAccountsRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<ListCloudAccountsRequestFilter> getFilter() {
        return this.filter;
    }

    public ListCloudAccountsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListCloudAccountsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCloudAccountsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListCloudAccountsRequest setPrivilegeStatus(String privilegeStatus) {
        this.privilegeStatus = privilegeStatus;
        return this;
    }
    public String getPrivilegeStatus() {
        return this.privilegeStatus;
    }

    public static class ListCloudAccountsRequestFilter extends TeaModel {
        /**
         * <p>The name of the filter field. Valid values:</p>
         * <ul>
         * <li>CloudAccountId: the ID of the cloud account.</li>
         * <li>CloudAccountExternalId: the external unique identifier of the cloud account.</li>
         * <li>CloudAccountVendorType: the type of the cloud account.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CloudAccountId</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The list of values for the filter field.</p>
         */
        @NameInMap("Value")
        public java.util.List<String> value;

        public static ListCloudAccountsRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            ListCloudAccountsRequestFilter self = new ListCloudAccountsRequestFilter();
            return TeaModel.build(map, self);
        }

        public ListCloudAccountsRequestFilter setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCloudAccountsRequestFilter setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

}
