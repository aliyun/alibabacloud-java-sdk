// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class ListIpamDiscoveredIpAddressesResponseBody extends TeaModel {
    /**
     * <p>The number of entries returned on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Count")
    public Integer count;

    /**
     * <p>Details of the used IP addresses.</p>
     */
    @NameInMap("IpamDiscoveredIpAddresses")
    public java.util.List<ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses> ipamDiscoveredIpAddresses;

    /**
     * <p>The maximum number of entries to return per page. Valid values: 1 to 200. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Use this token in a subsequent request to retrieve the next page of results. Valid values:</p>
     * <ul>
     * <li><p>Empty: All results have been returned.</p>
     * </li>
     * <li><p>If <strong>NextToken</strong> has a value, it is the token for the next page of results.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9F8315CB-560E-5F1E-B069-6E44B440CAF8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries that match the query.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListIpamDiscoveredIpAddressesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIpamDiscoveredIpAddressesResponseBody self = new ListIpamDiscoveredIpAddressesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIpamDiscoveredIpAddressesResponseBody setCount(Integer count) {
        this.count = count;
        return this;
    }
    public Integer getCount() {
        return this.count;
    }

    public ListIpamDiscoveredIpAddressesResponseBody setIpamDiscoveredIpAddresses(java.util.List<ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses> ipamDiscoveredIpAddresses) {
        this.ipamDiscoveredIpAddresses = ipamDiscoveredIpAddresses;
        return this;
    }
    public java.util.List<ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses> getIpamDiscoveredIpAddresses() {
        return this.ipamDiscoveredIpAddresses;
    }

    public ListIpamDiscoveredIpAddressesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIpamDiscoveredIpAddressesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIpamDiscoveredIpAddressesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIpamDiscoveredIpAddressesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses extends TeaModel {
        /**
         * <p>The IP address in use.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.10.40/32</p>
         */
        @NameInMap("IpAddress")
        public String ipAddress;

        /**
         * <p>The IP version. Valid value:</p>
         * <ul>
         * <li><strong>IPv4</strong>: Indicates the IPv4 protocol.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IPv4</p>
         */
        @NameInMap("IpVersion")
        public String ipVersion;

        /**
         * <p>The resource ID.</p>
         * 
         * <strong>example:</strong>
         * <p>eni-bp1001jpjhzmgc5m****</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The ID of the region in which the resource resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shenzhen</p>
         */
        @NameInMap("ResourceRegionId")
        public String resourceRegionId;

        /**
         * <p>The cloud service to which the resource belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>ENI</p>
         */
        @NameInMap("ResourceServiceType")
        public String resourceServiceType;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1bmwg5u07e1l3q0is4w</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1fjfnrg3av6zb9e****</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses build(java.util.Map<String, ?> map) throws Exception {
            ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses self = new ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses();
            return TeaModel.build(map, self);
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }
        public String getIpAddress() {
            return this.ipAddress;
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setIpVersion(String ipVersion) {
            this.ipVersion = ipVersion;
            return this;
        }
        public String getIpVersion() {
            return this.ipVersion;
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setResourceRegionId(String resourceRegionId) {
            this.resourceRegionId = resourceRegionId;
            return this;
        }
        public String getResourceRegionId() {
            return this.resourceRegionId;
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setResourceServiceType(String resourceServiceType) {
            this.resourceServiceType = resourceServiceType;
            return this;
        }
        public String getResourceServiceType() {
            return this.resourceServiceType;
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public ListIpamDiscoveredIpAddressesResponseBodyIpamDiscoveredIpAddresses setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

}
