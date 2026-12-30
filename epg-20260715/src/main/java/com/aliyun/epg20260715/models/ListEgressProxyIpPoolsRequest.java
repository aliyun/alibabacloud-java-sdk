// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class ListEgressProxyIpPoolsRequest extends TeaModel {
    /**
     * <p>Filters by egress proxy gateway ID.</p>
     */
    @NameInMap("EgressProxyGatewayIds")
    public java.util.List<String> egressProxyGatewayIds;

    /**
     * <p>Filters by egress proxy IP pool ID.</p>
     */
    @NameInMap("EgressProxyIpPoolIds")
    public java.util.List<String> egressProxyIpPoolIds;

    /**
     * <p>Filters by egress proxy IP pool name.</p>
     */
    @NameInMap("EgressProxyIpPoolNames")
    public java.util.List<String> egressProxyIpPoolNames;

    /**
     * <p>The maximum number of entries to return per page during paging. Valid values: 1 to 1000. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>12</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next query. Valid values:</p>
     * <ul>
     * <li>For the first query or when no next query is required, leave this parameter empty.</li>
     * <li>If a next query is required, set this parameter to the NextToken value returned from the previous API call.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXG****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The number of entries to skip during paging. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Skip")
    public Integer skip;

    /**
     * <p>Filters by the status of the egress proxy IP pool.</p>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Filters by tag.</p>
     */
    @NameInMap("Tag")
    public java.util.List<ListEgressProxyIpPoolsRequestTag> tag;

    public static ListEgressProxyIpPoolsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEgressProxyIpPoolsRequest self = new ListEgressProxyIpPoolsRequest();
        return TeaModel.build(map, self);
    }

    public ListEgressProxyIpPoolsRequest setEgressProxyGatewayIds(java.util.List<String> egressProxyGatewayIds) {
        this.egressProxyGatewayIds = egressProxyGatewayIds;
        return this;
    }
    public java.util.List<String> getEgressProxyGatewayIds() {
        return this.egressProxyGatewayIds;
    }

    public ListEgressProxyIpPoolsRequest setEgressProxyIpPoolIds(java.util.List<String> egressProxyIpPoolIds) {
        this.egressProxyIpPoolIds = egressProxyIpPoolIds;
        return this;
    }
    public java.util.List<String> getEgressProxyIpPoolIds() {
        return this.egressProxyIpPoolIds;
    }

    public ListEgressProxyIpPoolsRequest setEgressProxyIpPoolNames(java.util.List<String> egressProxyIpPoolNames) {
        this.egressProxyIpPoolNames = egressProxyIpPoolNames;
        return this;
    }
    public java.util.List<String> getEgressProxyIpPoolNames() {
        return this.egressProxyIpPoolNames;
    }

    public ListEgressProxyIpPoolsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEgressProxyIpPoolsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEgressProxyIpPoolsRequest setSkip(Integer skip) {
        this.skip = skip;
        return this;
    }
    public Integer getSkip() {
        return this.skip;
    }

    public ListEgressProxyIpPoolsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListEgressProxyIpPoolsRequest setTag(java.util.List<ListEgressProxyIpPoolsRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<ListEgressProxyIpPoolsRequestTag> getTag() {
        return this.tag;
    }

    public static class ListEgressProxyIpPoolsRequestTag extends TeaModel {
        /**
         * <p>The tag key. The key can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. The value can be up to 256 characters in length, and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>testValue</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListEgressProxyIpPoolsRequestTag build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyIpPoolsRequestTag self = new ListEgressProxyIpPoolsRequestTag();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyIpPoolsRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListEgressProxyIpPoolsRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
