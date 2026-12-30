// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class ListEgressProxyRuleGroupsRequest extends TeaModel {
    /**
     * <p>The list of egress proxy rule group IDs.</p>
     */
    @NameInMap("EgressProxyRuleGroupIds")
    public java.util.List<String> egressProxyRuleGroupIds;

    /**
     * <p>The list of egress proxy rule group names.</p>
     */
    @NameInMap("EgressProxyRuleGroupNames")
    public java.util.List<String> egressProxyRuleGroupNames;

    /**
     * <p>The maximum number of entries per page. Valid values: 0 to 1000. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query. Valid values:</p>
     * <ul>
     * <li>Leave this parameter empty for the first query or when no next query is required.</li>
     * <li>If a next query is required, set the value to the NextToken value returned by the previous API call.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmwk2r5tq****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The number of entries to skip. The value must be greater than or equal to 0. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Skip")
    public Integer skip;

    /**
     * <p>Filters the results by the status of the egress proxy rule group. Valid values:</p>
     * <ul>
     * <li><p><strong>Provisioning</strong>: being created</p>
     * </li>
     * <li><p><strong>Available</strong>: available</p>
     * </li>
     * <li><p><strong>Configuring</strong>: being modified</p>
     * </li>
     * <li><p><strong>Attaching</strong>: being associated</p>
     * </li>
     * <li><p><strong>Detaching</strong>: being disassociated</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The list of tags used to filter the results.</p>
     */
    @NameInMap("Tag")
    public java.util.List<ListEgressProxyRuleGroupsRequestTag> tag;

    public static ListEgressProxyRuleGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEgressProxyRuleGroupsRequest self = new ListEgressProxyRuleGroupsRequest();
        return TeaModel.build(map, self);
    }

    public ListEgressProxyRuleGroupsRequest setEgressProxyRuleGroupIds(java.util.List<String> egressProxyRuleGroupIds) {
        this.egressProxyRuleGroupIds = egressProxyRuleGroupIds;
        return this;
    }
    public java.util.List<String> getEgressProxyRuleGroupIds() {
        return this.egressProxyRuleGroupIds;
    }

    public ListEgressProxyRuleGroupsRequest setEgressProxyRuleGroupNames(java.util.List<String> egressProxyRuleGroupNames) {
        this.egressProxyRuleGroupNames = egressProxyRuleGroupNames;
        return this;
    }
    public java.util.List<String> getEgressProxyRuleGroupNames() {
        return this.egressProxyRuleGroupNames;
    }

    public ListEgressProxyRuleGroupsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEgressProxyRuleGroupsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEgressProxyRuleGroupsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ListEgressProxyRuleGroupsRequest setSkip(Integer skip) {
        this.skip = skip;
        return this;
    }
    public Integer getSkip() {
        return this.skip;
    }

    public ListEgressProxyRuleGroupsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListEgressProxyRuleGroupsRequest setTag(java.util.List<ListEgressProxyRuleGroupsRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<ListEgressProxyRuleGroupsRequestTag> getTag() {
        return this.tag;
    }

    public static class ListEgressProxyRuleGroupsRequestTag extends TeaModel {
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

        public static ListEgressProxyRuleGroupsRequestTag build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyRuleGroupsRequestTag self = new ListEgressProxyRuleGroupsRequestTag();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyRuleGroupsRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListEgressProxyRuleGroupsRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
