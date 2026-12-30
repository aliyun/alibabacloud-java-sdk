// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class ListEgressProxyGatewaysRequest extends TeaModel {
    /**
     * <p>The IDs of the egress proxy configurations.</p>
     */
    @NameInMap("EgressProxyConfigurationIds")
    public java.util.List<String> egressProxyConfigurationIds;

    /**
     * <p>The IDs of the egress proxy gateway instances.</p>
     */
    @NameInMap("EgressProxyGatewayIds")
    public java.util.List<String> egressProxyGatewayIds;

    /**
     * <p>The names of the egress proxy gateway instances.</p>
     */
    @NameInMap("EgressProxyGatewayNames")
    public java.util.List<String> egressProxyGatewayNames;

    /**
     * <p>The maximum number of entries to return per page during paging for a paged query. Valid values: 1 to 1000. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to retrieve the next page of results. Valid values:</p>
     * <ul>
     * <li>Leave this parameter empty for the first query or when no subsequent query is required.</li>
     * <li>If a subsequent query is required, set this parameter to the NextToken value returned from the previous API call.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I4FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfm4jcyx5e****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The number of entries to skip during paging for a paged query. The value must be greater than or equal to 0. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Skip")
    public Integer skip;

    /**
     * <p>Filters the results by the instance status. Valid values:</p>
     * <ul>
     * <li><p><strong>Provisioning</strong>: The instance is being created.</p>
     * </li>
     * <li><p><strong>Active</strong>: The instance is running.</p>
     * </li>
     * <li><p><strong>Configuring</strong>: The instance is being reconfigured.</p>
     * </li>
     * <li><p><strong>Inactive</strong>: The instance is stopped.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The list of tags used to filter the results.</p>
     */
    @NameInMap("Tag")
    public java.util.List<ListEgressProxyGatewaysRequestTag> tag;

    /**
     * <p>The IDs of the virtual private clouds (VPCs) to which the instances belong.</p>
     */
    @NameInMap("VpcIds")
    public java.util.List<String> vpcIds;

    public static ListEgressProxyGatewaysRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEgressProxyGatewaysRequest self = new ListEgressProxyGatewaysRequest();
        return TeaModel.build(map, self);
    }

    public ListEgressProxyGatewaysRequest setEgressProxyConfigurationIds(java.util.List<String> egressProxyConfigurationIds) {
        this.egressProxyConfigurationIds = egressProxyConfigurationIds;
        return this;
    }
    public java.util.List<String> getEgressProxyConfigurationIds() {
        return this.egressProxyConfigurationIds;
    }

    public ListEgressProxyGatewaysRequest setEgressProxyGatewayIds(java.util.List<String> egressProxyGatewayIds) {
        this.egressProxyGatewayIds = egressProxyGatewayIds;
        return this;
    }
    public java.util.List<String> getEgressProxyGatewayIds() {
        return this.egressProxyGatewayIds;
    }

    public ListEgressProxyGatewaysRequest setEgressProxyGatewayNames(java.util.List<String> egressProxyGatewayNames) {
        this.egressProxyGatewayNames = egressProxyGatewayNames;
        return this;
    }
    public java.util.List<String> getEgressProxyGatewayNames() {
        return this.egressProxyGatewayNames;
    }

    public ListEgressProxyGatewaysRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEgressProxyGatewaysRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEgressProxyGatewaysRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListEgressProxyGatewaysRequest setSkip(Integer skip) {
        this.skip = skip;
        return this;
    }
    public Integer getSkip() {
        return this.skip;
    }

    public ListEgressProxyGatewaysRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListEgressProxyGatewaysRequest setTag(java.util.List<ListEgressProxyGatewaysRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<ListEgressProxyGatewaysRequestTag> getTag() {
        return this.tag;
    }

    public ListEgressProxyGatewaysRequest setVpcIds(java.util.List<String> vpcIds) {
        this.vpcIds = vpcIds;
        return this;
    }
    public java.util.List<String> getVpcIds() {
        return this.vpcIds;
    }

    public static class ListEgressProxyGatewaysRequestTag extends TeaModel {
        /**
         * <p>The tag key. The key can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. The value can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListEgressProxyGatewaysRequestTag build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyGatewaysRequestTag self = new ListEgressProxyGatewaysRequestTag();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyGatewaysRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListEgressProxyGatewaysRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
