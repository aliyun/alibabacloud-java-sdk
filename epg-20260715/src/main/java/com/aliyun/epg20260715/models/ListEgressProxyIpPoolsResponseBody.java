// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class ListEgressProxyIpPoolsResponseBody extends TeaModel {
    /**
     * <p>The list of egress proxy IP pools.</p>
     */
    @NameInMap("EgressProxyIpPools")
    public java.util.List<ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools> egressProxyIpPools;

    /**
     * <p>The maximum number of entries returned per page in the current query.</p>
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
     * <li>If NextToken has a value, the value is the token for the next query.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f8****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>C79118A9-CA6D-5359-B53E-111BE8A03DCF</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of egress proxy IP pools that meet the conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListEgressProxyIpPoolsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEgressProxyIpPoolsResponseBody self = new ListEgressProxyIpPoolsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEgressProxyIpPoolsResponseBody setEgressProxyIpPools(java.util.List<ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools> egressProxyIpPools) {
        this.egressProxyIpPools = egressProxyIpPools;
        return this;
    }
    public java.util.List<ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools> getEgressProxyIpPools() {
        return this.egressProxyIpPools;
    }

    public ListEgressProxyIpPoolsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEgressProxyIpPoolsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEgressProxyIpPoolsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListEgressProxyIpPoolsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags extends TeaModel {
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

        public static ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags self = new ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools extends TeaModel {
        /**
         * <p>The address type of the egress proxy IP pool. Valid values:</p>
         * <ul>
         * <li><p><strong>Intranet</strong>: Private network address. Only private network IPv4 addresses (PrivateIpv4Address) in a vSwitch can be added.</p>
         * </li>
         * <li><p><strong>Internet</strong>: Public IP address. Only elastic IP addresses (EipAllocationId) can be added.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Intranet</p>
         */
        @NameInMap("AddressType")
        public String addressType;

        /**
         * <p>The time when the egress proxy IP pool was created. The time is displayed in UTC in the <code>YYYY-MM-DDThh:mm:ssZ</code> format.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-07-02T02:49:05Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description of the egress proxy IP pool. The description must be 2 to 256 characters in length and can contain letters and Chinese characters. It can also contain digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The ID of the egress proxy gateway to which the egress proxy IP pool belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>epg-gw80bb6a94f835db****</p>
         */
        @NameInMap("EgressProxyGatewayId")
        public String egressProxyGatewayId;

        /**
         * <p>The ID of the egress proxy IP pool.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-gw80d96a96ca0b00****</p>
         */
        @NameInMap("EgressProxyIpPoolId")
        public String egressProxyIpPoolId;

        /**
         * <p>The name of the egress proxy IP pool. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        @NameInMap("EgressProxyIpPoolName")
        public String egressProxyIpPoolName;

        /**
         * <p>The hash factor used for consistent hashing scheduling. This parameter is returned only when the Scheduler parameter is set to ConsistentHash. Valid values:</p>
         * <ul>
         * <li><p><strong>SourceIP</strong>: Source IP address.</p>
         * </li>
         * <li><p><strong>FiveTuple</strong>: 5-tuple.</p>
         * </li>
         * <li><p><strong>HttpHeader</strong>: HTTP request header.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SourceIP</p>
         */
        @NameInMap("HashFactor")
        public String hashFactor;

        /**
         * <p>The name of the custom hash request header. This parameter is returned only when the HashFactor parameter is set to HttpHeader.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Forwarded-For</p>
         */
        @NameInMap("HashHeaderName")
        public String hashHeaderName;

        /**
         * <p>The scheduling algorithm for egress IP addresses, which determines how an egress IP address is selected from the IP pool. Valid values:</p>
         * <ul>
         * <li><p><strong>Random</strong>: Random scheduling.</p>
         * </li>
         * <li><p><strong>ConsistentHash</strong>: Consistent hashing. If this value is used, the HashFactor parameter is also returned.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Random</p>
         */
        @NameInMap("Scheduler")
        public String scheduler;

        /**
         * <p>The status of the egress proxy IP pool. Valid values:</p>
         * <ul>
         * <li><p><strong>Provisioning</strong>: The IP pool is being created.</p>
         * </li>
         * <li><p><strong>Available</strong>: The IP pool is available.</p>
         * </li>
         * <li><p><strong>Configuring</strong>: The IP pool is being modified.</p>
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
        public java.util.List<ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags> tags;

        public static ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools build(java.util.Map<String, ?> map) throws Exception {
            ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools self = new ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools();
            return TeaModel.build(map, self);
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setAddressType(String addressType) {
            this.addressType = addressType;
            return this;
        }
        public String getAddressType() {
            return this.addressType;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setEgressProxyGatewayId(String egressProxyGatewayId) {
            this.egressProxyGatewayId = egressProxyGatewayId;
            return this;
        }
        public String getEgressProxyGatewayId() {
            return this.egressProxyGatewayId;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setEgressProxyIpPoolId(String egressProxyIpPoolId) {
            this.egressProxyIpPoolId = egressProxyIpPoolId;
            return this;
        }
        public String getEgressProxyIpPoolId() {
            return this.egressProxyIpPoolId;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setEgressProxyIpPoolName(String egressProxyIpPoolName) {
            this.egressProxyIpPoolName = egressProxyIpPoolName;
            return this;
        }
        public String getEgressProxyIpPoolName() {
            return this.egressProxyIpPoolName;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setHashFactor(String hashFactor) {
            this.hashFactor = hashFactor;
            return this;
        }
        public String getHashFactor() {
            return this.hashFactor;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setHashHeaderName(String hashHeaderName) {
            this.hashHeaderName = hashHeaderName;
            return this;
        }
        public String getHashHeaderName() {
            return this.hashHeaderName;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setScheduler(String scheduler) {
            this.scheduler = scheduler;
            return this;
        }
        public String getScheduler() {
            return this.scheduler;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListEgressProxyIpPoolsResponseBodyEgressProxyIpPools setTags(java.util.List<ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListEgressProxyIpPoolsResponseBodyEgressProxyIpPoolsTags> getTags() {
            return this.tags;
        }

    }

}
