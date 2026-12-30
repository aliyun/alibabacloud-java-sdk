// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ListGatewaysResponseBody extends TeaModel {
    /**
     * <p>The response status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The gateway list query result.</p>
     */
    @NameInMap("data")
    public ListGatewaysResponseBodyData data;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5B626361-070A-56A7-B127-ADAC8F3655DB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListGatewaysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGatewaysResponseBody self = new ListGatewaysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGatewaysResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListGatewaysResponseBody setData(ListGatewaysResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListGatewaysResponseBodyData getData() {
        return this.data;
    }

    public ListGatewaysResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListGatewaysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGatewaysResponseBodyDataItemsLoadBalancersPorts extends TeaModel {
        /**
         * <p>The port number.</p>
         * 
         * <strong>example:</strong>
         * <p>443</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The protocol. Valid values:</p>
         * <ul>
         * <li>TCP</li>
         * <li>UDP</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TCP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static ListGatewaysResponseBodyDataItemsLoadBalancersPorts build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsLoadBalancersPorts self = new ListGatewaysResponseBodyDataItemsLoadBalancersPorts();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancersPorts setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancersPorts setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsLoadBalancers extends TeaModel {
        /**
         * <p>The load balancing address.</p>
         * 
         * <strong>example:</strong>
         * <p>nlb-xoh3pghr***.cn-hangzhou.nlb.aliyuncs.com</p>
         */
        @NameInMap("address")
        public String address;

        /**
         * <p>The IP version. Valid values:</p>
         * <ul>
         * <li>ipv4: IPv4</li>
         * <li>ipv6: IPv6</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ipv4</p>
         */
        @NameInMap("addressIpVersion")
        public String addressIpVersion;

        /**
         * <p>The load balancing address type. Valid values:</p>
         * <ul>
         * <li>Internet: Internet.</li>
         * <li>Intranet: Private network.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Internet</p>
         */
        @NameInMap("addressType")
        public String addressType;

        /**
         * <p>Specifies whether this is the default entry address for the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("gatewayDefault")
        public Boolean gatewayDefault;

        /**
         * <p>The list of IPv4 addresses.</p>
         */
        @NameInMap("ipv4Addresses")
        public java.util.List<String> ipv4Addresses;

        /**
         * <p>The list of IPv6 addresses.</p>
         */
        @NameInMap("ipv6Addresses")
        public java.util.List<String> ipv6Addresses;

        /**
         * <p>The load balancing ID.</p>
         * 
         * <strong>example:</strong>
         * <p>nlb-xqwioje1c91r***</p>
         */
        @NameInMap("loadBalancerId")
        public String loadBalancerId;

        /**
         * <p>The load balancing provisioning pattern of the gateway. Valid values:</p>
         * <ul>
         * <li>Managed: Managed by Cloud-native API Gateway.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Managed</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The list of listening ports.</p>
         */
        @NameInMap("ports")
        public java.util.List<ListGatewaysResponseBodyDataItemsLoadBalancersPorts> ports;

        /**
         * <p>The load balancing status. Valid values:</p>
         * <ul>
         * <li>Ready: active.</li>
         * <li>NotCreate: Not associated with an instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The load balancing type of the gateway. Valid values:</p>
         * <ul>
         * <li>NLB: Network Load Balancer (NLB).</li>
         * <li>CLB: Classic load balancing.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NLB</p>
         */
        @NameInMap("type")
        public String type;

        public static ListGatewaysResponseBodyDataItemsLoadBalancers build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsLoadBalancers self = new ListGatewaysResponseBodyDataItemsLoadBalancers();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setAddressIpVersion(String addressIpVersion) {
            this.addressIpVersion = addressIpVersion;
            return this;
        }
        public String getAddressIpVersion() {
            return this.addressIpVersion;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setAddressType(String addressType) {
            this.addressType = addressType;
            return this;
        }
        public String getAddressType() {
            return this.addressType;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setGatewayDefault(Boolean gatewayDefault) {
            this.gatewayDefault = gatewayDefault;
            return this;
        }
        public Boolean getGatewayDefault() {
            return this.gatewayDefault;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setIpv4Addresses(java.util.List<String> ipv4Addresses) {
            this.ipv4Addresses = ipv4Addresses;
            return this;
        }
        public java.util.List<String> getIpv4Addresses() {
            return this.ipv4Addresses;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setIpv6Addresses(java.util.List<String> ipv6Addresses) {
            this.ipv6Addresses = ipv6Addresses;
            return this;
        }
        public java.util.List<String> getIpv6Addresses() {
            return this.ipv6Addresses;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setLoadBalancerId(String loadBalancerId) {
            this.loadBalancerId = loadBalancerId;
            return this;
        }
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setPorts(java.util.List<ListGatewaysResponseBodyDataItemsLoadBalancersPorts> ports) {
            this.ports = ports;
            return this;
        }
        public java.util.List<ListGatewaysResponseBodyDataItemsLoadBalancersPorts> getPorts() {
            return this.ports;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListGatewaysResponseBodyDataItemsLoadBalancers setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsNetworkAccessConfig extends TeaModel {
        /**
         * <p>The ID of the security group configured for the private endpoint. The security group belongs to the VPC selected by the user and is a non-managed security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1example123456789</p>
         */
        @NameInMap("endpointSecurityGroupId")
        public String endpointSecurityGroupId;

        /**
         * <p>The access endpoint type of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>UnionSearchMCP</p>
         */
        @NameInMap("type")
        public String type;

        public static ListGatewaysResponseBodyDataItemsNetworkAccessConfig build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsNetworkAccessConfig self = new ListGatewaysResponseBodyDataItemsNetworkAccessConfig();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsNetworkAccessConfig setEndpointSecurityGroupId(String endpointSecurityGroupId) {
            this.endpointSecurityGroupId = endpointSecurityGroupId;
            return this;
        }
        public String getEndpointSecurityGroupId() {
            return this.endpointSecurityGroupId;
        }

        public ListGatewaysResponseBodyDataItemsNetworkAccessConfig setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsPrivateLinkZones extends TeaModel {
        /**
         * <p>The status of the endpoint in the zone.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static ListGatewaysResponseBodyDataItemsPrivateLinkZones build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsPrivateLinkZones self = new ListGatewaysResponseBodyDataItemsPrivateLinkZones();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsPrivateLinkZones setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLinkZones setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsPrivateLink extends TeaModel {
        /**
         * <p>The connection status between the private endpoint and the endpoint service.</p>
         * 
         * <strong>example:</strong>
         * <p>Connected</p>
         */
        @NameInMap("connectionStatus")
        public String connectionStatus;

        /**
         * <p>The endpoint domain name used for connection configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-bp1example123456789.epsrv-bp1example123456789.cn-hangzhou.privatelink.aliyuncs.com</p>
         */
        @NameInMap("endpointDomain")
        public String endpointDomain;

        /**
         * <p>The endpoint ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-bp1example123456789</p>
         */
        @NameInMap("endpointId")
        public String endpointId;

        /**
         * <p>The ID of the security group configured for the private endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1example123456789</p>
         */
        @NameInMap("endpointSecurityGroupId")
        public String endpointSecurityGroupId;

        /**
         * <p>The status of the private endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("endpointStatus")
        public String endpointStatus;

        /**
         * <p>The error code of the most recent error that occurred during the process to create or delete the private endpoint. This parameter is not returned if no error message is available.</p>
         * 
         * <strong>example:</strong>
         * <p>Forbidden.RAM</p>
         */
        @NameInMap("lastErrorCode")
        public String lastErrorCode;

        /**
         * <p>The description of the most recent error that occurred during the process to create or delete the private endpoint. You can use this description together with the error code to troubleshoot the issue. This parameter is not returned if no error message is available.</p>
         * 
         * <strong>example:</strong>
         * <p>private ingress CheckProductOpen failed (Forbidden.RAM)</p>
         */
        @NameInMap("lastErrorMessage")
        public String lastErrorMessage;

        /**
         * <p>The time when the system last obtained the status of the private endpoint. The time is in RFC 3339 format, such as 2026-11-02T10:00:00Z. This parameter is not returned if the status has not been obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-02T10:00:00Z</p>
         */
        @NameInMap("observedAt")
        public String observedAt;

        /**
         * <p>Indicates whether the private endpoint may continue to incur charges. A value of true indicates that the endpoint has been created and its release has not been confirmed. A value of false indicates that no charge prompt is currently available. The actual charges are subject to the bill.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("resourceMayBeCharged")
        public Boolean resourceMayBeCharged;

        /**
         * <p>The current processing stage of the private endpoint. A value of Ready indicates that the private endpoint is ready.</p>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The zone names.</p>
         */
        @NameInMap("zones")
        public java.util.List<ListGatewaysResponseBodyDataItemsPrivateLinkZones> zones;

        public static ListGatewaysResponseBodyDataItemsPrivateLink build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsPrivateLink self = new ListGatewaysResponseBodyDataItemsPrivateLink();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setConnectionStatus(String connectionStatus) {
            this.connectionStatus = connectionStatus;
            return this;
        }
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setEndpointDomain(String endpointDomain) {
            this.endpointDomain = endpointDomain;
            return this;
        }
        public String getEndpointDomain() {
            return this.endpointDomain;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setEndpointId(String endpointId) {
            this.endpointId = endpointId;
            return this;
        }
        public String getEndpointId() {
            return this.endpointId;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setEndpointSecurityGroupId(String endpointSecurityGroupId) {
            this.endpointSecurityGroupId = endpointSecurityGroupId;
            return this;
        }
        public String getEndpointSecurityGroupId() {
            return this.endpointSecurityGroupId;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setEndpointStatus(String endpointStatus) {
            this.endpointStatus = endpointStatus;
            return this;
        }
        public String getEndpointStatus() {
            return this.endpointStatus;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setLastErrorCode(String lastErrorCode) {
            this.lastErrorCode = lastErrorCode;
            return this;
        }
        public String getLastErrorCode() {
            return this.lastErrorCode;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setLastErrorMessage(String lastErrorMessage) {
            this.lastErrorMessage = lastErrorMessage;
            return this;
        }
        public String getLastErrorMessage() {
            return this.lastErrorMessage;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setObservedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }
        public String getObservedAt() {
            return this.observedAt;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setResourceMayBeCharged(Boolean resourceMayBeCharged) {
            this.resourceMayBeCharged = resourceMayBeCharged;
            return this;
        }
        public Boolean getResourceMayBeCharged() {
            return this.resourceMayBeCharged;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public ListGatewaysResponseBodyDataItemsPrivateLink setZones(java.util.List<ListGatewaysResponseBodyDataItemsPrivateLinkZones> zones) {
            this.zones = zones;
            return this;
        }
        public java.util.List<ListGatewaysResponseBodyDataItemsPrivateLinkZones> getZones() {
            return this.zones;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsSecurityGroup extends TeaModel {
        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1apxihjdbt3***</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        public static ListGatewaysResponseBodyDataItemsSecurityGroup build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsSecurityGroup self = new ListGatewaysResponseBodyDataItemsSecurityGroup();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsSecurityGroup setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>owner</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>zhangsan</p>
         */
        @NameInMap("value")
        public String value;

        public static ListGatewaysResponseBodyDataItemsTags build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsTags self = new ListGatewaysResponseBodyDataItemsTags();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListGatewaysResponseBodyDataItemsTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsVSwitch extends TeaModel {
        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp14efv***</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static ListGatewaysResponseBodyDataItemsVSwitch build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsVSwitch self = new ListGatewaysResponseBodyDataItemsVSwitch();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsVSwitch setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsVpc extends TeaModel {
        /**
         * <p>The VPC name. Not returned if it cannot be obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>test-vpc</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-uf664ny***</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static ListGatewaysResponseBodyDataItemsVpc build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsVpc self = new ListGatewaysResponseBodyDataItemsVpc();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsVpc setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListGatewaysResponseBodyDataItemsVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsZonesVSwitch extends TeaModel {
        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp14efvkcfbrt4***</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static ListGatewaysResponseBodyDataItemsZonesVSwitch build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsZonesVSwitch self = new ListGatewaysResponseBodyDataItemsZonesVSwitch();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsZonesVSwitch setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class ListGatewaysResponseBodyDataItemsZones extends TeaModel {
        /**
         * <p>The vSwitch.</p>
         */
        @NameInMap("vSwitch")
        public ListGatewaysResponseBodyDataItemsZonesVSwitch vSwitch;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-i</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static ListGatewaysResponseBodyDataItemsZones build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItemsZones self = new ListGatewaysResponseBodyDataItemsZones();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItemsZones setVSwitch(ListGatewaysResponseBodyDataItemsZonesVSwitch vSwitch) {
            this.vSwitch = vSwitch;
            return this;
        }
        public ListGatewaysResponseBodyDataItemsZonesVSwitch getVSwitch() {
            return this.vSwitch;
        }

        public ListGatewaysResponseBodyDataItemsZones setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class ListGatewaysResponseBodyDataItems extends TeaModel {
        /**
         * <p>The billing method. Valid values:</p>
         * <ul>
         * <li>POSTPAY: pay-as-you-go</li>
         * <li>PREPAY: subscription</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>POSTPAY</p>
         */
        @NameInMap("chargeType")
        public String chargeType;

        /**
         * <p>The source from which the gateway was created. Valid values:</p>
         * <ul>
         * <li>Console: The console.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Console</p>
         */
        @NameInMap("createFrom")
        public String createFrom;

        /**
         * <p>The creation timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1719386834548</p>
         */
        @NameInMap("createTimestamp")
        public Long createTimestamp;

        /**
         * <p>Indicates whether elastic scaling is enabled. A value of true indicates that elastic scaling is enabled. A value of false indicates that elastic scaling is disabled. A value of null or a missing value indicates that the status is unknown. This parameter is for query and display purposes only.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("elasticEnabled")
        public Boolean elasticEnabled;

        /**
         * <p>The expiration timestamp for subscription resources. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>172086834548</p>
         */
        @NameInMap("expireTimestamp")
        public Long expireTimestamp;

        /**
         * <p>The gateway instance edition. Valid values:</p>
         * <ul>
         * <li><p>Regular instance: Professional</p>
         * </li>
         * <li><p>Serverless: Serverless</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Serverless</p>
         */
        @NameInMap("gatewayEdition")
        public String gatewayEdition;

        /**
         * <p>The gateway ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cpv54p5***</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The AI MultiTenantServerless gateway mode. Valid values: ENTERPRISE (Enterprise Edition) or STANDARD (Standard Edition). Only returned for AI MultiTenantServerless gateways.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        @NameInMap("gatewayMode")
        public String gatewayMode;

        /**
         * <p>The gateway type.</p>
         * 
         * <strong>example:</strong>
         * <p>API</p>
         */
        @NameInMap("gatewayType")
        public String gatewayType;

        /**
         * <p>Specifies whether the gateway instance was created before the AI gateway was launched.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("legacy")
        public Boolean legacy;

        /**
         * <p>The list of access addresses for the gateway.</p>
         */
        @NameInMap("loadBalancers")
        public java.util.List<ListGatewaysResponseBodyDataItemsLoadBalancers> loadBalancers;

        /**
         * <p>The default reference currency for new model cards. Valid values: CNY and USD. This parameter only affects cards created after the setting is applied. This parameter is not returned when the currency cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("modelCardDefaultCurrency")
        public String modelCardDefaultCurrency;

        /**
         * <p>Indicates whether dual-currency model card pricing is enabled in the current region. When this parameter is set to true, the unit price for new cards is displayed in the instance reference currency and the currency can be modified.</p>
         */
        @NameInMap("modelCardDualCurrencyPricingEnabled")
        public Boolean modelCardDualCurrencyPricingEnabled;

        /**
         * <p>The gateway name.</p>
         * 
         * <strong>example:</strong>
         * <p>itemcenter-gateway</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network access configuration of the gateway, including the access endpoint type and the security group used by the private endpoint. This parameter is returned only when a private endpoint is configured for the gateway.</p>
         */
        @NameInMap("networkAccessConfig")
        public ListGatewaysResponseBodyDataItemsNetworkAccessConfig networkAccessConfig;

        /**
         * <p>Indicates whether new network access changes can be submitted for the current region and instance. If this parameter is not specified or is set to false, new operations are not allowed. Accepted operations can still be queried and restored to their original state.</p>
         */
        @NameInMap("networkAccessMutationEnabled")
        public Boolean networkAccessMutationEnabled;

        /**
         * <p>The summary of the current or most recent network access change. This parameter is not returned if no changes have been performed.</p>
         */
        @NameInMap("networkAccessOperation")
        public GatewayNetworkAccessOperation networkAccessOperation;

        /**
         * <p>The private connection information of the gateway, including the endpoint ID, access domain name, connection status, and zone information.</p>
         */
        @NameInMap("privateLink")
        public ListGatewaysResponseBodyDataItemsPrivateLink privateLink;

        /**
         * <p>The number of nodes in the gateway instance.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("replicas")
        public String replicas;

        /**
         * <p>The resource group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-xxxx</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The security group information for the gateway.</p>
         */
        @NameInMap("securityGroup")
        public ListGatewaysResponseBodyDataItemsSecurityGroup securityGroup;

        /**
         * <p>The gateway specifications. Valid values:</p>
         * <ul>
         * <li>apigw.small.x1: Small specifications.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>apigw.small.x1</p>
         */
        @NameInMap("spec")
        public String spec;

        /**
         * <p>The gateway status. Valid values:</p>
         * <ul>
         * <li>Running: The gateway is running.</li>
         * <li>Creating: The gateway is being created.</li>
         * <li>CreateFailed: The gateway failed to be created.</li>
         * <li>Upgrading: The gateway is being upgraded.</li>
         * <li>UpgradeFailed: The gateway failed to be upgraded.</li>
         * <li>Restarting: The gateway is being restarted.</li>
         * <li>RestartFailed: The gateway failed to be restarted.</li>
         * <li>Deleting: The gateway is being released.</li>
         * <li>DeleteFailed: The gateway failed to be released.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The list of subdomains.</p>
         */
        @NameInMap("subDomainInfos")
        public java.util.List<SubDomainInfo> subDomainInfos;

        /**
         * <p>The list of tags.</p>
         */
        @NameInMap("tags")
        public java.util.List<ListGatewaysResponseBodyDataItemsTags> tags;

        /**
         * <p>The target version of the gateway. If this value is different from the current version, you can upgrade the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0.2</p>
         */
        @NameInMap("targetVersion")
        public String targetVersion;

        /**
         * <p>The update timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1719386834548</p>
         */
        @NameInMap("updateTimestamp")
        public Long updateTimestamp;

        /**
         * <p>The vSwitch information.</p>
         */
        @NameInMap("vSwitch")
        public ListGatewaysResponseBodyDataItemsVSwitch vSwitch;

        /**
         * <p>The gateway version.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0.2</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The VPC information for the gateway.</p>
         */
        @NameInMap("vpc")
        public ListGatewaysResponseBodyDataItemsVpc vpc;

        /**
         * <p>The zone information for the gateway.</p>
         */
        @NameInMap("zones")
        public java.util.List<ListGatewaysResponseBodyDataItemsZones> zones;

        public static ListGatewaysResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyDataItems self = new ListGatewaysResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyDataItems setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public ListGatewaysResponseBodyDataItems setCreateFrom(String createFrom) {
            this.createFrom = createFrom;
            return this;
        }
        public String getCreateFrom() {
            return this.createFrom;
        }

        public ListGatewaysResponseBodyDataItems setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public ListGatewaysResponseBodyDataItems setElasticEnabled(Boolean elasticEnabled) {
            this.elasticEnabled = elasticEnabled;
            return this;
        }
        public Boolean getElasticEnabled() {
            return this.elasticEnabled;
        }

        public ListGatewaysResponseBodyDataItems setExpireTimestamp(Long expireTimestamp) {
            this.expireTimestamp = expireTimestamp;
            return this;
        }
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        public ListGatewaysResponseBodyDataItems setGatewayEdition(String gatewayEdition) {
            this.gatewayEdition = gatewayEdition;
            return this;
        }
        public String getGatewayEdition() {
            return this.gatewayEdition;
        }

        public ListGatewaysResponseBodyDataItems setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public ListGatewaysResponseBodyDataItems setGatewayMode(String gatewayMode) {
            this.gatewayMode = gatewayMode;
            return this;
        }
        public String getGatewayMode() {
            return this.gatewayMode;
        }

        public ListGatewaysResponseBodyDataItems setGatewayType(String gatewayType) {
            this.gatewayType = gatewayType;
            return this;
        }
        public String getGatewayType() {
            return this.gatewayType;
        }

        public ListGatewaysResponseBodyDataItems setLegacy(Boolean legacy) {
            this.legacy = legacy;
            return this;
        }
        public Boolean getLegacy() {
            return this.legacy;
        }

        public ListGatewaysResponseBodyDataItems setLoadBalancers(java.util.List<ListGatewaysResponseBodyDataItemsLoadBalancers> loadBalancers) {
            this.loadBalancers = loadBalancers;
            return this;
        }
        public java.util.List<ListGatewaysResponseBodyDataItemsLoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

        public ListGatewaysResponseBodyDataItems setModelCardDefaultCurrency(String modelCardDefaultCurrency) {
            this.modelCardDefaultCurrency = modelCardDefaultCurrency;
            return this;
        }
        public String getModelCardDefaultCurrency() {
            return this.modelCardDefaultCurrency;
        }

        public ListGatewaysResponseBodyDataItems setModelCardDualCurrencyPricingEnabled(Boolean modelCardDualCurrencyPricingEnabled) {
            this.modelCardDualCurrencyPricingEnabled = modelCardDualCurrencyPricingEnabled;
            return this;
        }
        public Boolean getModelCardDualCurrencyPricingEnabled() {
            return this.modelCardDualCurrencyPricingEnabled;
        }

        public ListGatewaysResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListGatewaysResponseBodyDataItems setNetworkAccessConfig(ListGatewaysResponseBodyDataItemsNetworkAccessConfig networkAccessConfig) {
            this.networkAccessConfig = networkAccessConfig;
            return this;
        }
        public ListGatewaysResponseBodyDataItemsNetworkAccessConfig getNetworkAccessConfig() {
            return this.networkAccessConfig;
        }

        public ListGatewaysResponseBodyDataItems setNetworkAccessMutationEnabled(Boolean networkAccessMutationEnabled) {
            this.networkAccessMutationEnabled = networkAccessMutationEnabled;
            return this;
        }
        public Boolean getNetworkAccessMutationEnabled() {
            return this.networkAccessMutationEnabled;
        }

        public ListGatewaysResponseBodyDataItems setNetworkAccessOperation(GatewayNetworkAccessOperation networkAccessOperation) {
            this.networkAccessOperation = networkAccessOperation;
            return this;
        }
        public GatewayNetworkAccessOperation getNetworkAccessOperation() {
            return this.networkAccessOperation;
        }

        public ListGatewaysResponseBodyDataItems setPrivateLink(ListGatewaysResponseBodyDataItemsPrivateLink privateLink) {
            this.privateLink = privateLink;
            return this;
        }
        public ListGatewaysResponseBodyDataItemsPrivateLink getPrivateLink() {
            return this.privateLink;
        }

        public ListGatewaysResponseBodyDataItems setReplicas(String replicas) {
            this.replicas = replicas;
            return this;
        }
        public String getReplicas() {
            return this.replicas;
        }

        public ListGatewaysResponseBodyDataItems setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListGatewaysResponseBodyDataItems setSecurityGroup(ListGatewaysResponseBodyDataItemsSecurityGroup securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public ListGatewaysResponseBodyDataItemsSecurityGroup getSecurityGroup() {
            return this.securityGroup;
        }

        public ListGatewaysResponseBodyDataItems setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

        public ListGatewaysResponseBodyDataItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListGatewaysResponseBodyDataItems setSubDomainInfos(java.util.List<SubDomainInfo> subDomainInfos) {
            this.subDomainInfos = subDomainInfos;
            return this;
        }
        public java.util.List<SubDomainInfo> getSubDomainInfos() {
            return this.subDomainInfos;
        }

        public ListGatewaysResponseBodyDataItems setTags(java.util.List<ListGatewaysResponseBodyDataItemsTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<ListGatewaysResponseBodyDataItemsTags> getTags() {
            return this.tags;
        }

        public ListGatewaysResponseBodyDataItems setTargetVersion(String targetVersion) {
            this.targetVersion = targetVersion;
            return this;
        }
        public String getTargetVersion() {
            return this.targetVersion;
        }

        public ListGatewaysResponseBodyDataItems setUpdateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        public ListGatewaysResponseBodyDataItems setVSwitch(ListGatewaysResponseBodyDataItemsVSwitch vSwitch) {
            this.vSwitch = vSwitch;
            return this;
        }
        public ListGatewaysResponseBodyDataItemsVSwitch getVSwitch() {
            return this.vSwitch;
        }

        public ListGatewaysResponseBodyDataItems setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public ListGatewaysResponseBodyDataItems setVpc(ListGatewaysResponseBodyDataItemsVpc vpc) {
            this.vpc = vpc;
            return this;
        }
        public ListGatewaysResponseBodyDataItemsVpc getVpc() {
            return this.vpc;
        }

        public ListGatewaysResponseBodyDataItems setZones(java.util.List<ListGatewaysResponseBodyDataItemsZones> zones) {
            this.zones = zones;
            return this;
        }
        public java.util.List<ListGatewaysResponseBodyDataItemsZones> getZones() {
            return this.zones;
        }

    }

    public static class ListGatewaysResponseBodyData extends TeaModel {
        /**
         * <p>The gateway list.</p>
         */
        @NameInMap("items")
        public java.util.List<ListGatewaysResponseBodyDataItems> items;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("pageNumber")
        public Integer pageNumber;

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("pageSize")
        public Integer pageSize;

        /**
         * <p>The total count.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("totalSize")
        public Long totalSize;

        public static ListGatewaysResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListGatewaysResponseBodyData self = new ListGatewaysResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListGatewaysResponseBodyData setItems(java.util.List<ListGatewaysResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListGatewaysResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListGatewaysResponseBodyData setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListGatewaysResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListGatewaysResponseBodyData setTotalSize(Long totalSize) {
            this.totalSize = totalSize;
            return this;
        }
        public Long getTotalSize() {
            return this.totalSize;
        }

    }

}
