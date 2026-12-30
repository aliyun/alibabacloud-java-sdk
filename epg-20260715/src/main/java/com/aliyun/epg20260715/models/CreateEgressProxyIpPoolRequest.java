// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.epg20260715.models;

import com.aliyun.tea.*;

public class CreateEgressProxyIpPoolRequest extends TeaModel {
    /**
     * <p>The address type of the egress proxy IP pool. The address type cannot be modified after creation. Valid values:</p>
     * <ul>
     * <li><p><strong>Intranet</strong>: private network address. Only private network IPv4 addresses (PrivateIpv4Address) in a vSwitch are supported.</p>
     * </li>
     * <li><p><strong>Internet</strong>: public IP address. Only elastic IP addresses (EipAllocationId) are supported.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Intranet</p>
     */
    @NameInMap("AddressType")
    public String addressType;

    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The ClientToken parameter supports only ASCII characters.</p>
     * <blockquote>
     * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request is different.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The description of the egress proxy address pool. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, commas (,), periods (.), semicolons (;), forward slashes (/), at signs (@), underscores (_), and hyphens (-).</p>
     * 
     * <strong>example:</strong>
     * <p>testIpPool</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: performs a dry run and does not create the egress proxy IP pool. The system checks whether the required parameters are specified, the request format is valid, and the service limits are met. If the request fails the dry run, an error message is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): performs a dry run and sends the request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The ID of the egress proxy gateway to which the egress proxy IP pool belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>epg-gw80bb6a94f835db****</p>
     */
    @NameInMap("EgressProxyGatewayId")
    public String egressProxyGatewayId;

    /**
     * <p>The name of the egress proxy address pool. The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and can contain digits, periods (.), underscores (_), and hyphens (-).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testIpPool</p>
     */
    @NameInMap("EgressProxyIpPoolName")
    public String egressProxyIpPoolName;

    /**
     * <p>The hash factor used for consistent hash scheduling. This parameter is required when the Scheduler parameter is set to ConsistentHash. Valid values:</p>
     * <ul>
     * <li><p><strong>SourceIP</strong>: source IP address.</p>
     * </li>
     * <li><p><strong>FiveTuple</strong>: 5-tuple.</p>
     * </li>
     * <li><p><strong>HttpHeader</strong>: HTTP request header. If this value is used, you must also specify the corresponding HTTP request header name.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SourceIP</p>
     */
    @NameInMap("HashFactor")
    public String hashFactor;

    /**
     * <p>The name of the custom hash request header. This parameter is required when the HashFactor parameter is set to HttpHeader. The name must be 1 to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>X-Forwarded-For</p>
     */
    @NameInMap("HashHeaderName")
    public String hashHeaderName;

    /**
     * <p>The scheduling algorithm for egress IP addresses, which specifies how an egress IP address is selected from the IP pool. Valid values:</p>
     * <ul>
     * <li><p><strong>Random</strong> (default): random scheduling.</p>
     * </li>
     * <li><p><strong>ConsistentHash</strong>: consistent hashing. If this value is used, you must specify the HashFactor parameter.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Random</p>
     */
    @NameInMap("Scheduler")
    public String scheduler;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tag")
    public java.util.List<CreateEgressProxyIpPoolRequestTag> tag;

    /**
     * <p>The mappings between zones and vSwitches, which are used to specify the zones, vSwitches, and IP addresses for the deployment of the egress proxy IP pool.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ZoneMappings")
    public java.util.List<CreateEgressProxyIpPoolRequestZoneMappings> zoneMappings;

    public static CreateEgressProxyIpPoolRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateEgressProxyIpPoolRequest self = new CreateEgressProxyIpPoolRequest();
        return TeaModel.build(map, self);
    }

    public CreateEgressProxyIpPoolRequest setAddressType(String addressType) {
        this.addressType = addressType;
        return this;
    }
    public String getAddressType() {
        return this.addressType;
    }

    public CreateEgressProxyIpPoolRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateEgressProxyIpPoolRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateEgressProxyIpPoolRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public CreateEgressProxyIpPoolRequest setEgressProxyGatewayId(String egressProxyGatewayId) {
        this.egressProxyGatewayId = egressProxyGatewayId;
        return this;
    }
    public String getEgressProxyGatewayId() {
        return this.egressProxyGatewayId;
    }

    public CreateEgressProxyIpPoolRequest setEgressProxyIpPoolName(String egressProxyIpPoolName) {
        this.egressProxyIpPoolName = egressProxyIpPoolName;
        return this;
    }
    public String getEgressProxyIpPoolName() {
        return this.egressProxyIpPoolName;
    }

    public CreateEgressProxyIpPoolRequest setHashFactor(String hashFactor) {
        this.hashFactor = hashFactor;
        return this;
    }
    public String getHashFactor() {
        return this.hashFactor;
    }

    public CreateEgressProxyIpPoolRequest setHashHeaderName(String hashHeaderName) {
        this.hashHeaderName = hashHeaderName;
        return this;
    }
    public String getHashHeaderName() {
        return this.hashHeaderName;
    }

    public CreateEgressProxyIpPoolRequest setScheduler(String scheduler) {
        this.scheduler = scheduler;
        return this;
    }
    public String getScheduler() {
        return this.scheduler;
    }

    public CreateEgressProxyIpPoolRequest setTag(java.util.List<CreateEgressProxyIpPoolRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<CreateEgressProxyIpPoolRequestTag> getTag() {
        return this.tag;
    }

    public CreateEgressProxyIpPoolRequest setZoneMappings(java.util.List<CreateEgressProxyIpPoolRequestZoneMappings> zoneMappings) {
        this.zoneMappings = zoneMappings;
        return this;
    }
    public java.util.List<CreateEgressProxyIpPoolRequestZoneMappings> getZoneMappings() {
        return this.zoneMappings;
    }

    public static class CreateEgressProxyIpPoolRequestTag extends TeaModel {
        /**
         * <p>The tag key. The key can be up to 128 characters in length. It cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>epg</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value. The value can be up to 256 characters in length, and cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateEgressProxyIpPoolRequestTag build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyIpPoolRequestTag self = new CreateEgressProxyIpPoolRequestTag();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyIpPoolRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateEgressProxyIpPoolRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses extends TeaModel {
        /**
         * <p>The ID of the elastic IP address (EIP) instance. Specify this parameter only when the AddressType parameter is set to Internet.</p>
         * 
         * <strong>example:</strong>
         * <p>eip-2zep1zbmxnvoyt1vs****</p>
         */
        @NameInMap("EipAllocationId")
        public String eipAllocationId;

        /**
         * <p>The private network IPv4 address. The address must be an active address in the vSwitch CIDR block. Specify this parameter only when the AddressType parameter is set to Intranet.</p>
         * 
         * <strong>example:</strong>
         * <p>192.168.10.1</p>
         */
        @NameInMap("PrivateIpv4Address")
        public String privateIpv4Address;

        public static CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses self = new CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses setEipAllocationId(String eipAllocationId) {
            this.eipAllocationId = eipAllocationId;
            return this;
        }
        public String getEipAllocationId() {
            return this.eipAllocationId;
        }

        public CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses setPrivateIpv4Address(String privateIpv4Address) {
            this.privateIpv4Address = privateIpv4Address;
            return this;
        }
        public String getPrivateIpv4Address() {
            return this.privateIpv4Address;
        }

    }

    public static class CreateEgressProxyIpPoolRequestZoneMappings extends TeaModel {
        /**
         * <p>The list of IP addresses. You can specify up to 100 IP addresses for each zone.</p>
         * <ul>
         * <li><p>If the AddressType parameter is set to Internet (public IP address), specify EipAllocationId.</p>
         * </li>
         * <li><p>If the AddressType parameter is set to Intranet (private network address), specify PrivateIpv4Address.</p>
         * </li>
         * </ul>
         */
        @NameInMap("IpAddresses")
        public java.util.List<CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses> ipAddresses;

        /**
         * <p>The number of private IPv4 addresses to be automatically allocated. This parameter takes effect only when the AddressType parameter is set to Intranet. The system automatically allocates the specified number of private IPv4 addresses in the vSwitch corresponding to the zone.</p>
         * <blockquote>
         * <p>Note If you specify both PrivateIpv4Address in IpAddresses and IpCount, the number of specified PrivateIpv4Address values cannot exceed the value of IpCount.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("IpCount")
        public Integer ipCount;

        /**
         * <p>The ID of the vSwitch corresponding to the zone. Private IPv4 addresses are allocated from the CIDR block of the vSwitch.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-0jl8x3ridfqbikax5o****</p>
         */
        @NameInMap("VSwitchId")
        public String vSwitchId;

        /**
         * <p>The zone ID. You can call the DescribeZones operation to query the zone information corresponding to the zone ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai-b</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static CreateEgressProxyIpPoolRequestZoneMappings build(java.util.Map<String, ?> map) throws Exception {
            CreateEgressProxyIpPoolRequestZoneMappings self = new CreateEgressProxyIpPoolRequestZoneMappings();
            return TeaModel.build(map, self);
        }

        public CreateEgressProxyIpPoolRequestZoneMappings setIpAddresses(java.util.List<CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses> ipAddresses) {
            this.ipAddresses = ipAddresses;
            return this;
        }
        public java.util.List<CreateEgressProxyIpPoolRequestZoneMappingsIpAddresses> getIpAddresses() {
            return this.ipAddresses;
        }

        public CreateEgressProxyIpPoolRequestZoneMappings setIpCount(Integer ipCount) {
            this.ipCount = ipCount;
            return this;
        }
        public Integer getIpCount() {
            return this.ipCount;
        }

        public CreateEgressProxyIpPoolRequestZoneMappings setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateEgressProxyIpPoolRequestZoneMappings setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

}
