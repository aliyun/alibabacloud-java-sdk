// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class GetEgressProxyIpPoolAttributeResponseBody extends TeaModel {
    /**
     * <p>The address type of the egress proxy IP pool. Valid values:</p>
     * <ul>
     * <li><p><strong>Intranet</strong>: private IP address. Only private IPv4 addresses (PrivateIpv4Address) within a vSwitch can be added.</p>
     * </li>
     * <li><p><strong>Internet</strong>: public IP address. Only elastic IP addresses (EipAllocationId) can be added.</p>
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
     * <p>The description of the egress proxy IP pool. The description must be 2 to 256 characters in length and can contain Chinese characters and letters. It can also contain digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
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
     * <li><p><strong>SourceIP</strong>: source IP address.</p>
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
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A05AB8-D4FC-5B68-B645-5BA513A94F36</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The scheduling algorithm for egress IP addresses, which determines how an egress IP address is selected from the IP pool. Valid values:</p>
     * <ul>
     * <li><p><strong>Random</strong>: random scheduling.</p>
     * </li>
     * <li><p><strong>ConsistentHash</strong>: consistent hashing. If this value is used, the hash factor HashFactor is also returned.</p>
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
     * <li><p><strong>Provisioning</strong>: The pool is being created.</p>
     * </li>
     * <li><p><strong>Available</strong>: The pool is available.</p>
     * </li>
     * <li><p><strong>Configuring</strong>: The pool is being reconfigured.</p>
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
    public java.util.List<GetEgressProxyIpPoolAttributeResponseBodyTags> tags;

    /**
     * <p>The list of zone and vSwitch mappings for the egress proxy IP pool, including the IP addresses in each zone.</p>
     */
    @NameInMap("ZoneMappings")
    public java.util.List<GetEgressProxyIpPoolAttributeResponseBodyZoneMappings> zoneMappings;

    public static GetEgressProxyIpPoolAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEgressProxyIpPoolAttributeResponseBody self = new GetEgressProxyIpPoolAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEgressProxyIpPoolAttributeResponseBody setAddressType(String addressType) {
        this.addressType = addressType;
        return this;
    }
    public String getAddressType() {
        return this.addressType;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setEgressProxyGatewayId(String egressProxyGatewayId) {
        this.egressProxyGatewayId = egressProxyGatewayId;
        return this;
    }
    public String getEgressProxyGatewayId() {
        return this.egressProxyGatewayId;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setEgressProxyIpPoolId(String egressProxyIpPoolId) {
        this.egressProxyIpPoolId = egressProxyIpPoolId;
        return this;
    }
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setEgressProxyIpPoolName(String egressProxyIpPoolName) {
        this.egressProxyIpPoolName = egressProxyIpPoolName;
        return this;
    }
    public String getEgressProxyIpPoolName() {
        return this.egressProxyIpPoolName;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setHashFactor(String hashFactor) {
        this.hashFactor = hashFactor;
        return this;
    }
    public String getHashFactor() {
        return this.hashFactor;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setHashHeaderName(String hashHeaderName) {
        this.hashHeaderName = hashHeaderName;
        return this;
    }
    public String getHashHeaderName() {
        return this.hashHeaderName;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setScheduler(String scheduler) {
        this.scheduler = scheduler;
        return this;
    }
    public String getScheduler() {
        return this.scheduler;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setTags(java.util.List<GetEgressProxyIpPoolAttributeResponseBodyTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<GetEgressProxyIpPoolAttributeResponseBodyTags> getTags() {
        return this.tags;
    }

    public GetEgressProxyIpPoolAttributeResponseBody setZoneMappings(java.util.List<GetEgressProxyIpPoolAttributeResponseBodyZoneMappings> zoneMappings) {
        this.zoneMappings = zoneMappings;
        return this;
    }
    public java.util.List<GetEgressProxyIpPoolAttributeResponseBodyZoneMappings> getZoneMappings() {
        return this.zoneMappings;
    }

    public static class GetEgressProxyIpPoolAttributeResponseBodyTags extends TeaModel {
        /**
         * <p>The tag key. The key can be up to 128 characters in length, cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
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

        public static GetEgressProxyIpPoolAttributeResponseBodyTags build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyIpPoolAttributeResponseBodyTags self = new GetEgressProxyIpPoolAttributeResponseBodyTags();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyIpPoolAttributeResponseBodyTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetEgressProxyIpPoolAttributeResponseBodyTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses extends TeaModel {
        /**
         * <p>The ID of the elastic IP address (EIP) instance. This parameter is returned when the AddressType parameter is set to Internet.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-2zep1zbmxnvoyt1vsj****</p>
         */
        @NameInMap("EipAllocationId")
        public String eipAllocationId;

        /**
         * <p>The private IPv4 address. When the AddressType parameter is set to Intranet, this is a private IPv4 address within the vSwitch CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.10.1</p>
         */
        @NameInMap("PrivateIpv4Address")
        public String privateIpv4Address;

        /**
         * <p>The public IPv4 address. When the AddressType parameter is set to Internet, this is the public IPv4 address that corresponds to the elastic IP address (EIP).</p>
         * 
         * <strong>example:</strong>
         * <p>48.101.2.1</p>
         */
        @NameInMap("PublicIpv4Address")
        public String publicIpv4Address;

        public static GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses self = new GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses setEipAllocationId(String eipAllocationId) {
            this.eipAllocationId = eipAllocationId;
            return this;
        }
        public String getEipAllocationId() {
            return this.eipAllocationId;
        }

        public GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses setPrivateIpv4Address(String privateIpv4Address) {
            this.privateIpv4Address = privateIpv4Address;
            return this;
        }
        public String getPrivateIpv4Address() {
            return this.privateIpv4Address;
        }

        public GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses setPublicIpv4Address(String publicIpv4Address) {
            this.publicIpv4Address = publicIpv4Address;
            return this;
        }
        public String getPublicIpv4Address() {
            return this.publicIpv4Address;
        }

    }

    public static class GetEgressProxyIpPoolAttributeResponseBodyZoneMappings extends TeaModel {
        /**
         * <p>The list of IP addresses in the zone.</p>
         */
        @NameInMap("IpAddresses")
        public java.util.List<GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses> ipAddresses;

        /**
         * <p>The ID of the vSwitch that corresponds to the zone. Private IPv4 addresses are allocated from the CIDR block of this vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-uf64h3tjn2xsd94mb****</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The zone ID. You can call the DescribeZones operation to query information about zones in a region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-guangzhou-b</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static GetEgressProxyIpPoolAttributeResponseBodyZoneMappings build(java.util.Map<String, ?> map) throws Exception {
            GetEgressProxyIpPoolAttributeResponseBodyZoneMappings self = new GetEgressProxyIpPoolAttributeResponseBodyZoneMappings();
            return TeaModel.build(map, self);
        }

        public GetEgressProxyIpPoolAttributeResponseBodyZoneMappings setIpAddresses(java.util.List<GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses> ipAddresses) {
            this.ipAddresses = ipAddresses;
            return this;
        }
        public java.util.List<GetEgressProxyIpPoolAttributeResponseBodyZoneMappingsIpAddresses> getIpAddresses() {
            return this.ipAddresses;
        }

        public GetEgressProxyIpPoolAttributeResponseBodyZoneMappings setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public GetEgressProxyIpPoolAttributeResponseBodyZoneMappings setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
