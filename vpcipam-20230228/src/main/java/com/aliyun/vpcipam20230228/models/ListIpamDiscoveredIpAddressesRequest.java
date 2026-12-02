// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.vpcipam20230228.models;

import com.aliyun.tea.*;

public class ListIpamDiscoveredIpAddressesRequest extends TeaModel {
    /**
     * <p>The CIDR block to search for used IP addresses in a VPC or vSwitch. To query a specific IP address, use a /32 prefix length.</p>
     * <blockquote>
     * <p>Only IPv4 CIDR blocks are supported.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>192.168.1.0/24</p>
     */
    @NameInMap("Cidr")
    public String cidr;

    /**
     * <p>The IP protocol version. Valid value:</p>
     * <ul>
     * <li><strong>IPv4</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>IPv4</p>
     */
    @NameInMap("IpVersion")
    public String ipVersion;

    /**
     * <p>The ID of the resource discovery instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ipam-res-disco-jt5f2af2u6nk2z321****</p>
     */
    @NameInMap("IpamResourceDiscoveryId")
    public String ipamResourceDiscoveryId;

    /**
     * <p>The maximum number of entries to return per page. Valid values: 1 to 200. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to retrieve the next page of results. Valid values:</p>
     * <ul>
     * <li><p>Do not specify this parameter for your first request.</p>
     * </li>
     * <li><p>If a next page exists, set this parameter to the value of <strong>NextToken</strong> returned in the previous response.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXGKPd****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the region where the resource discovery instance is hosted.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of a discovered VSwitch.</p>
     * <blockquote>
     * <p>You must specify at least one of VpcId and VSwitchId.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vsw-bp1bmwg5u07e1l3q0is4w</p>
     */
    @NameInMap("VSwitchId")
    public String vSwitchId;

    /**
     * <p>The ID of a discovered VPC.</p>
     * <blockquote>
     * <p>You must specify at least one of VpcId and VSwitchId.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>vpc-bp1fjfnrg3av6zb9e****</p>
     */
    @NameInMap("VpcId")
    public String vpcId;

    public static ListIpamDiscoveredIpAddressesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIpamDiscoveredIpAddressesRequest self = new ListIpamDiscoveredIpAddressesRequest();
        return TeaModel.build(map, self);
    }

    public ListIpamDiscoveredIpAddressesRequest setCidr(String cidr) {
        this.cidr = cidr;
        return this;
    }
    public String getCidr() {
        return this.cidr;
    }

    public ListIpamDiscoveredIpAddressesRequest setIpVersion(String ipVersion) {
        this.ipVersion = ipVersion;
        return this;
    }
    public String getIpVersion() {
        return this.ipVersion;
    }

    public ListIpamDiscoveredIpAddressesRequest setIpamResourceDiscoveryId(String ipamResourceDiscoveryId) {
        this.ipamResourceDiscoveryId = ipamResourceDiscoveryId;
        return this;
    }
    public String getIpamResourceDiscoveryId() {
        return this.ipamResourceDiscoveryId;
    }

    public ListIpamDiscoveredIpAddressesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIpamDiscoveredIpAddressesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIpamDiscoveredIpAddressesRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListIpamDiscoveredIpAddressesRequest setVSwitchId(String vSwitchId) {
        this.vSwitchId = vSwitchId;
        return this;
    }
    public String getVSwitchId() {
        return this.vSwitchId;
    }

    public ListIpamDiscoveredIpAddressesRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

}
