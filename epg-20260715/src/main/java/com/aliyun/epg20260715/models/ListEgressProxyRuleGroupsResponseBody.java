// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class ListEgressProxyRuleGroupsResponseBody extends TeaModel {
    /**
     * <p>The list of egress proxy rule groups.</p>
     */
    @NameInMap("EgressProxyRuleGroups")
    public java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups> egressProxyRuleGroups;

    /**
     * <p>The maximum number of entries returned for this request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query. Valid values:</p>
     * <ul>
     * <li>If NextToken is empty, no next query is required.</li>
     * <li>If NextToken has a value, the value is the token used to start the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>01A05AB5-5BED-56ED-8EE9-304FBC2F8537</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of egress proxy rule groups that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListEgressProxyRuleGroupsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEgressProxyRuleGroupsResponseBody self = new ListEgressProxyRuleGroupsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEgressProxyRuleGroupsResponseBody setEgressProxyRuleGroups(java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups> egressProxyRuleGroups) {
        this.egressProxyRuleGroups = egressProxyRuleGroups;
        return this;
    }
    public java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups> getEgressProxyRuleGroups() {
        return this.egressProxyRuleGroups;
    }

    public ListEgressProxyRuleGroupsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEgressProxyRuleGroupsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEgressProxyRuleGroupsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEgressProxyRuleGroupsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies extends TeaModel {
        /**
         * <p>The ID of the upstream proxy.</p>
         * 
         * <strong>example:</strong>
         * <p>epus-bp1ab2cd3ef4gh****</p>
         */
        @NameInMap("EgressProxyUpstreamId")
        public String egressProxyUpstreamId;

        public static ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies self = new ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies setEgressProxyUpstreamId(String egressProxyUpstreamId) {
            this.egressProxyUpstreamId = egressProxyUpstreamId;
            return this;
        }
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

    }

    public static class ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy extends TeaModel {
        /**
         * <p>The forwarding mode. Valid values: Direct (direct forwarding) and UpstreamProxy (forwarding through an upstream proxy).</p>
         * 
         * <strong>example:</strong>
         * <p>Direct</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The list of associated upstream proxies.</p>
         */
        @NameInMap("UpstreamProxies")
        public java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies> upstreamProxies;

        public static ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy self = new ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy setUpstreamProxies(java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies> upstreamProxies) {
            this.upstreamProxies = upstreamProxies;
            return this;
        }
        public java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicyUpstreamProxies> getUpstreamProxies() {
            return this.upstreamProxies;
        }

    }

    public static class ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags extends TeaModel {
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

        public static ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags self = new ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups extends TeaModel {
        /**
         * <p>The time when the egress proxy rule group was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-06T03:18:12Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the egress proxy rule group. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the egress IP pool associated with the egress proxy rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-2ze06f6a9a2067ae****</p>
         */
        @NameInMap("EgressProxyIpPoolId")
        public String egressProxyIpPoolId;

        /**
         * <p>The ID of the egress proxy rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>eprg-uf60966a9633667c****</p>
         */
        @NameInMap("EgressProxyRuleGroupId")
        public String egressProxyRuleGroupId;

        /**
         * <p>The name of the egress proxy rule group. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("EgressProxyRuleGroupName")
        public String egressProxyRuleGroupName;

        /**
         * <p>The forwarding policy. This field is not returned when the forwarding mode is Direct and no upstream proxy is associated.</p>
         */
        @NameInMap("ForwardPolicy")
        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy forwardPolicy;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmwj4y6s7***</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The status of the egress proxy rule group. Valid values:</p>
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
         * <p>The list of tags.</p>
         */
        @NameInMap("Tags")
        public java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags> tags;

        public static ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups self = new ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setEgressProxyIpPoolId(String egressProxyIpPoolId) {
            this.egressProxyIpPoolId = egressProxyIpPoolId;
            return this;
        }
        public String getEgressProxyIpPoolId() {
            return this.egressProxyIpPoolId;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setEgressProxyRuleGroupId(String egressProxyRuleGroupId) {
            this.egressProxyRuleGroupId = egressProxyRuleGroupId;
            return this;
        }
        public String getEgressProxyRuleGroupId() {
            return this.egressProxyRuleGroupId;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setEgressProxyRuleGroupName(String egressProxyRuleGroupName) {
            this.egressProxyRuleGroupName = egressProxyRuleGroupName;
            return this;
        }
        public String getEgressProxyRuleGroupName() {
            return this.egressProxyRuleGroupName;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setForwardPolicy(ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy forwardPolicy) {
            this.forwardPolicy = forwardPolicy;
            return this;
        }
        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsForwardPolicy getForwardPolicy() {
            return this.forwardPolicy;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroups setTags(java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListEgressProxyRuleGroupsResponseBodyEgressProxyRuleGroupsTags> getTags() {
            return this.tags;
        }

    }

}
