// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class GetGatewayResponseBody extends TeaModel {
    /**
     * <p>The response status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("data")
    public GetGatewayResponseBodyData data;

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
     * <p>0F138FFC-6E2B-56C1-9BAB-A67462E339D1</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetGatewayResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGatewayResponseBody self = new GetGatewayResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGatewayResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetGatewayResponseBody setData(GetGatewayResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetGatewayResponseBodyData getData() {
        return this.data;
    }

    public GetGatewayResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetGatewayResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetGatewayResponseBodyDataEnvironments extends TeaModel {
        /**
         * <p>The environment alias.</p>
         * 
         * <strong>example:</strong>
         * <p>Default environment</p>
         */
        @NameInMap("alias")
        public String alias;

        /**
         * <p>The environment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>env-cp9uhudlht***</p>
         */
        @NameInMap("environmentId")
        public String environmentId;

        /**
         * <p>The environment name.</p>
         * 
         * <strong>example:</strong>
         * <p>default-gw-cp9ugg5***</p>
         */
        @NameInMap("name")
        public String name;

        public static GetGatewayResponseBodyDataEnvironments build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataEnvironments self = new GetGatewayResponseBodyDataEnvironments();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataEnvironments setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public GetGatewayResponseBodyDataEnvironments setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public GetGatewayResponseBodyDataEnvironments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetGatewayResponseBodyDataGatewayOperation extends TeaModel {
        /**
         * <p>Indicates whether the Standard Edition AI gateway is being upgraded to the Enterprise Edition.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enterpriseUpgrading")
        public Boolean enterpriseUpgrading;

        public static GetGatewayResponseBodyDataGatewayOperation build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataGatewayOperation self = new GetGatewayResponseBodyDataGatewayOperation();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataGatewayOperation setEnterpriseUpgrading(Boolean enterpriseUpgrading) {
            this.enterpriseUpgrading = enterpriseUpgrading;
            return this;
        }
        public Boolean getEnterpriseUpgrading() {
            return this.enterpriseUpgrading;
        }

    }

    public static class GetGatewayResponseBodyDataLoadBalancersPorts extends TeaModel {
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

        public static GetGatewayResponseBodyDataLoadBalancersPorts build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataLoadBalancersPorts self = new GetGatewayResponseBodyDataLoadBalancersPorts();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataLoadBalancersPorts setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public GetGatewayResponseBodyDataLoadBalancersPorts setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class GetGatewayResponseBodyDataLoadBalancers extends TeaModel {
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
         * <li>ipv4: IPv4.</li>
         * <li>ipv6: IPv6.</li>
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
         * <p>Indicates whether the ingress address is the default ingress address of the gateway.</p>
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
         * <p>nlb-xoh3pghru7c***</p>
         */
        @NameInMap("loadBalancerId")
        public String loadBalancerId;

        /**
         * <p>The load balancing provision mode of the gateway. Valid values:</p>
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
         * <p>The list of listener ports.</p>
         */
        @NameInMap("ports")
        public java.util.List<GetGatewayResponseBodyDataLoadBalancersPorts> ports;

        /**
         * <p>The status of the load balancing. Valid values:</p>
         * <ul>
         * <li>Ready: Active.</li>
         * <li>NotCreate: Not associated with an instance.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Ready</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The load balancing type. Valid values:</p>
         * <ul>
         * <li>NLB: Network Load Balancer (NLB).</li>
         * <li>CLB: Classic Load Balancer (CLB).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NLB</p>
         */
        @NameInMap("type")
        public String type;

        public static GetGatewayResponseBodyDataLoadBalancers build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataLoadBalancers self = new GetGatewayResponseBodyDataLoadBalancers();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataLoadBalancers setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public GetGatewayResponseBodyDataLoadBalancers setAddressIpVersion(String addressIpVersion) {
            this.addressIpVersion = addressIpVersion;
            return this;
        }
        public String getAddressIpVersion() {
            return this.addressIpVersion;
        }

        public GetGatewayResponseBodyDataLoadBalancers setAddressType(String addressType) {
            this.addressType = addressType;
            return this;
        }
        public String getAddressType() {
            return this.addressType;
        }

        public GetGatewayResponseBodyDataLoadBalancers setGatewayDefault(Boolean gatewayDefault) {
            this.gatewayDefault = gatewayDefault;
            return this;
        }
        public Boolean getGatewayDefault() {
            return this.gatewayDefault;
        }

        public GetGatewayResponseBodyDataLoadBalancers setIpv4Addresses(java.util.List<String> ipv4Addresses) {
            this.ipv4Addresses = ipv4Addresses;
            return this;
        }
        public java.util.List<String> getIpv4Addresses() {
            return this.ipv4Addresses;
        }

        public GetGatewayResponseBodyDataLoadBalancers setIpv6Addresses(java.util.List<String> ipv6Addresses) {
            this.ipv6Addresses = ipv6Addresses;
            return this;
        }
        public java.util.List<String> getIpv6Addresses() {
            return this.ipv6Addresses;
        }

        public GetGatewayResponseBodyDataLoadBalancers setLoadBalancerId(String loadBalancerId) {
            this.loadBalancerId = loadBalancerId;
            return this;
        }
        public String getLoadBalancerId() {
            return this.loadBalancerId;
        }

        public GetGatewayResponseBodyDataLoadBalancers setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetGatewayResponseBodyDataLoadBalancers setPorts(java.util.List<GetGatewayResponseBodyDataLoadBalancersPorts> ports) {
            this.ports = ports;
            return this;
        }
        public java.util.List<GetGatewayResponseBodyDataLoadBalancersPorts> getPorts() {
            return this.ports;
        }

        public GetGatewayResponseBodyDataLoadBalancers setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetGatewayResponseBodyDataLoadBalancers setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetGatewayResponseBodyDataMaintenancePeriod extends TeaModel {
        /**
         * <p>The O&amp;M end time in the HH:mm format.</p>
         * 
         * <strong>example:</strong>
         * <p>06:00</p>
         */
        @NameInMap("endTime")
        public String endTime;

        /**
         * <p>The O&amp;M start time in the HH:mm format.</p>
         * 
         * <strong>example:</strong>
         * <p>02:00</p>
         */
        @NameInMap("startTime")
        public String startTime;

        public static GetGatewayResponseBodyDataMaintenancePeriod build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataMaintenancePeriod self = new GetGatewayResponseBodyDataMaintenancePeriod();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataMaintenancePeriod setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public GetGatewayResponseBodyDataMaintenancePeriod setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

    }

    public static class GetGatewayResponseBodyDataNetworkAccessConfig extends TeaModel {
        /**
         * <p>The ID of the security group configured for the private endpoint. The security group belongs to the VPC selected by the user and is an unmanaged security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1example123456789</p>
         */
        @NameInMap("endpointSecurityGroupId")
        public String endpointSecurityGroupId;

        /**
         * <p>The access endpoint type of the gateway. Valid values:</p>
         * <ul>
         * <li>Intranet: private endpoint only</li>
         * <li>InternetAndIntranet: public and private endpoints</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>InternetAndIntranet</p>
         */
        @NameInMap("type")
        public String type;

        public static GetGatewayResponseBodyDataNetworkAccessConfig build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataNetworkAccessConfig self = new GetGatewayResponseBodyDataNetworkAccessConfig();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataNetworkAccessConfig setEndpointSecurityGroupId(String endpointSecurityGroupId) {
            this.endpointSecurityGroupId = endpointSecurityGroupId;
            return this;
        }
        public String getEndpointSecurityGroupId() {
            return this.endpointSecurityGroupId;
        }

        public GetGatewayResponseBodyDataNetworkAccessConfig setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetGatewayResponseBodyDataPrivateLinkZones extends TeaModel {
        /**
         * <p>The connection status of the private endpoint in the zone. A value of Connected indicates that the endpoint is connected.</p>
         * 
         * <strong>example:</strong>
         * <p>Connected</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the zone where the private endpoint resides.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static GetGatewayResponseBodyDataPrivateLinkZones build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataPrivateLinkZones self = new GetGatewayResponseBodyDataPrivateLinkZones();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataPrivateLinkZones setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetGatewayResponseBodyDataPrivateLinkZones setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class GetGatewayResponseBodyDataPrivateLink extends TeaModel {
        /**
         * <p>The connection status between the private endpoint and the endpoint service. A value of Connected indicates that the endpoint is connected.</p>
         * 
         * <strong>example:</strong>
         * <p>Connected</p>
         */
        @NameInMap("connectionStatus")
        public String connectionStatus;

        /**
         * <p>The access domain name of the private endpoint, which can be used to access the gateway from the user VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>ep-bp1example123456789.epsrv-bp1example123456789.cn-hangzhou.privatelink.aliyuncs.com</p>
         */
        @NameInMap("endpointDomain")
        public String endpointDomain;

        /**
         * <p>The ID of the private endpoint.</p>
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
         * <p>The status of the private endpoint. A value of Active indicates that the endpoint is available.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("endpointStatus")
        public String endpointStatus;

        /**
         * <p>The error code of the most recent fault that occurred during the creation or delete procedure of the private network access. This parameter is not returned if no error message is available.</p>
         * 
         * <strong>example:</strong>
         * <p>Forbidden.RAM</p>
         */
        @NameInMap("lastErrorCode")
        public String lastErrorCode;

        /**
         * <p>The description of the most recent fault that occurred during the creation or delete procedure of the private network access. You can use this description together with the error code to troubleshoot the issue. This parameter is not returned if no error message is available.</p>
         * 
         * <strong>example:</strong>
         * <p>private ingress CheckProductOpen failed (Forbidden.RAM)</p>
         */
        @NameInMap("lastErrorMessage")
        public String lastErrorMessage;

        /**
         * <p>The time when the system last obtained the status of the private endpoint. The time is in RFC 3339 format. This parameter is not returned if the status has not been obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-02T10:00:00Z</p>
         */
        @NameInMap("observedAt")
        public String observedAt;

        /**
         * <p>Indicates whether the private endpoint may continue to incur charges. A value of true indicates that the endpoint has been created and its release has not been confirmed. A value of false indicates that there is no charge prompt. The actual charges are subject to the bill.</p>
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
         * <p>The list of zone information for the private endpoint.</p>
         */
        @NameInMap("zones")
        public java.util.List<GetGatewayResponseBodyDataPrivateLinkZones> zones;

        public static GetGatewayResponseBodyDataPrivateLink build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataPrivateLink self = new GetGatewayResponseBodyDataPrivateLink();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataPrivateLink setConnectionStatus(String connectionStatus) {
            this.connectionStatus = connectionStatus;
            return this;
        }
        public String getConnectionStatus() {
            return this.connectionStatus;
        }

        public GetGatewayResponseBodyDataPrivateLink setEndpointDomain(String endpointDomain) {
            this.endpointDomain = endpointDomain;
            return this;
        }
        public String getEndpointDomain() {
            return this.endpointDomain;
        }

        public GetGatewayResponseBodyDataPrivateLink setEndpointId(String endpointId) {
            this.endpointId = endpointId;
            return this;
        }
        public String getEndpointId() {
            return this.endpointId;
        }

        public GetGatewayResponseBodyDataPrivateLink setEndpointSecurityGroupId(String endpointSecurityGroupId) {
            this.endpointSecurityGroupId = endpointSecurityGroupId;
            return this;
        }
        public String getEndpointSecurityGroupId() {
            return this.endpointSecurityGroupId;
        }

        public GetGatewayResponseBodyDataPrivateLink setEndpointStatus(String endpointStatus) {
            this.endpointStatus = endpointStatus;
            return this;
        }
        public String getEndpointStatus() {
            return this.endpointStatus;
        }

        public GetGatewayResponseBodyDataPrivateLink setLastErrorCode(String lastErrorCode) {
            this.lastErrorCode = lastErrorCode;
            return this;
        }
        public String getLastErrorCode() {
            return this.lastErrorCode;
        }

        public GetGatewayResponseBodyDataPrivateLink setLastErrorMessage(String lastErrorMessage) {
            this.lastErrorMessage = lastErrorMessage;
            return this;
        }
        public String getLastErrorMessage() {
            return this.lastErrorMessage;
        }

        public GetGatewayResponseBodyDataPrivateLink setObservedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }
        public String getObservedAt() {
            return this.observedAt;
        }

        public GetGatewayResponseBodyDataPrivateLink setResourceMayBeCharged(Boolean resourceMayBeCharged) {
            this.resourceMayBeCharged = resourceMayBeCharged;
            return this;
        }
        public Boolean getResourceMayBeCharged() {
            return this.resourceMayBeCharged;
        }

        public GetGatewayResponseBodyDataPrivateLink setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetGatewayResponseBodyDataPrivateLink setZones(java.util.List<GetGatewayResponseBodyDataPrivateLinkZones> zones) {
            this.zones = zones;
            return this;
        }
        public java.util.List<GetGatewayResponseBodyDataPrivateLinkZones> getZones() {
            return this.zones;
        }

    }

    public static class GetGatewayResponseBodyDataSecurityGroup extends TeaModel {
        /**
         * <p>The security group name.</p>
         * 
         * <strong>example:</strong>
         * <p>APIG-sg-gw-cq7ke5ll***</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp16tafq9***</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        public static GetGatewayResponseBodyDataSecurityGroup build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataSecurityGroup self = new GetGatewayResponseBodyDataSecurityGroup();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataSecurityGroup setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGatewayResponseBodyDataSecurityGroup setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

    }

    public static class GetGatewayResponseBodyDataTags extends TeaModel {
        /**
         * <p>The key of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>owner</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The value of the resource tag.</p>
         * 
         * <strong>example:</strong>
         * <p>zhangsan</p>
         */
        @NameInMap("value")
        public String value;

        public static GetGatewayResponseBodyDataTags build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataTags self = new GetGatewayResponseBodyDataTags();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetGatewayResponseBodyDataTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetGatewayResponseBodyDataVSwitch extends TeaModel {
        /**
         * <p>The vSwitch name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou VPC vSwitch</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1c7ggkj***</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static GetGatewayResponseBodyDataVSwitch build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataVSwitch self = new GetGatewayResponseBodyDataVSwitch();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataVSwitch setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGatewayResponseBodyDataVSwitch setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class GetGatewayResponseBodyDataVpc extends TeaModel {
        /**
         * <p>The VPC gateway name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou VPC</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1llj52lvj6xc***</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetGatewayResponseBodyDataVpc build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataVpc self = new GetGatewayResponseBodyDataVpc();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataVpc setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGatewayResponseBodyDataVpc setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetGatewayResponseBodyDataZonesVSwitch extends TeaModel {
        /**
         * <p>The vSwitch name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou VPC vSwitch</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The vSwitch ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-bp1c7ggkj***</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        public static GetGatewayResponseBodyDataZonesVSwitch build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataZonesVSwitch self = new GetGatewayResponseBodyDataZonesVSwitch();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataZonesVSwitch setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGatewayResponseBodyDataZonesVSwitch setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

    }

    public static class GetGatewayResponseBodyDataZones extends TeaModel {
        /**
         * <p>The zone name.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou Zone E</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The vSwitch.</p>
         */
        @NameInMap("vSwitch")
        public GetGatewayResponseBodyDataZonesVSwitch vSwitch;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-e</p>
         */
        @NameInMap("zoneId")
        public String zoneId;

        public static GetGatewayResponseBodyDataZones build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyDataZones self = new GetGatewayResponseBodyDataZones();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyDataZones setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGatewayResponseBodyDataZones setVSwitch(GetGatewayResponseBodyDataZonesVSwitch vSwitch) {
            this.vSwitch = vSwitch;
            return this;
        }
        public GetGatewayResponseBodyDataZonesVSwitch getVSwitch() {
            return this.vSwitch;
        }

        public GetGatewayResponseBodyDataZones setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class GetGatewayResponseBodyData extends TeaModel {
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
         * <li>Console: Alibaba Cloud Management Console</li>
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
         * <p>The list of environments associated with the gateway.</p>
         */
        @NameInMap("environments")
        public java.util.List<GetGatewayResponseBodyDataEnvironments> environments;

        /**
         * <p>The expiration timestamp for subscription resources. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1719386834548</p>
         */
        @NameInMap("expireTimestamp")
        public Long expireTimestamp;

        /**
         * <p>The gateway instance edition:</p>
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
         * <p>The ID of the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cq2vundlhtg***</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The AI multi-tenant V2 running mode. Default value: ENTERPRISE. This parameter is only allowed for AI + MultiTenantServerless.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("gatewayMode")
        public String gatewayMode;

        /**
         * <p>The gateway operation status.</p>
         */
        @NameInMap("gatewayOperation")
        public GetGatewayResponseBodyDataGatewayOperation gatewayOperation;

        /**
         * <p>The gateway type. Valid values:</p>
         * <ul>
         * <li>API: API gateway</li>
         * <li>AI: AI gateway</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>API</p>
         */
        @NameInMap("gatewayType")
        public String gatewayType;

        /**
         * <p>The ISP type.</p>
         * 
         * <strong>example:</strong>
         * <p>BGP</p>
         */
        @NameInMap("isp")
        public String isp;

        /**
         * <p>The list of ingress addresses of the gateway.</p>
         */
        @NameInMap("loadBalancers")
        public java.util.List<GetGatewayResponseBodyDataLoadBalancers> loadBalancers;

        /**
         * <p>The O&amp;M window.</p>
         */
        @NameInMap("maintenancePeriod")
        public GetGatewayResponseBodyDataMaintenancePeriod maintenancePeriod;

        /**
         * <p>The default reference currency for new model cards. Valid values: CNY and USD. This parameter only affects cards created after the setting is applied. This parameter is not returned when the currency cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>CNY</p>
         */
        @NameInMap("modelCardDefaultCurrency")
        public String modelCardDefaultCurrency;

        /**
         * <p>Indicates whether dual-currency model card pricing is enabled in the current region. When this parameter is set to true, the unit price for new cards is displayed in the reference currency of the instance, and the currency can be modified.</p>
         */
        @NameInMap("modelCardDualCurrencyPricingEnabled")
        public Boolean modelCardDualCurrencyPricingEnabled;

        /**
         * <p>The name of the gateway.</p>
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
        public GetGatewayResponseBodyDataNetworkAccessConfig networkAccessConfig;

        /**
         * <p>Indicates whether new network access changes can be submitted for the current region and instance. If this parameter is not specified or is set to false, new operations are not allowed. Accepted operations can still be queried and restored based on the original identity.</p>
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
        public GetGatewayResponseBodyDataPrivateLink privateLink;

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
         * <p>rg-acfm2ij6pwxsvua</p>
         */
        @NameInMap("resourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The security group of the gateway.</p>
         */
        @NameInMap("securityGroup")
        public GetGatewayResponseBodyDataSecurityGroup securityGroup;

        /**
         * <p>The gateway specifications. Valid values:</p>
         * <ul>
         * <li>apigw.small.x1: small specifications</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>apigw.small.x1</p>
         */
        @NameInMap("spec")
        public String spec;

        /**
         * <p>The status of the gateway. Valid values:</p>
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
         * <p>The list of default access domain name information of the gateway. This parameter is not returned if no default domain name information is available.</p>
         */
        @NameInMap("subDomainInfos")
        public java.util.List<SubDomainInfo> subDomainInfos;

        /**
         * <p>The resource tags.</p>
         */
        @NameInMap("tags")
        public java.util.List<GetGatewayResponseBodyDataTags> tags;

        /**
         * <p>The target version of the gateway. If this value is different from the current version, you can upgrade the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0.2</p>
         */
        @NameInMap("targetVersion")
        public String targetVersion;

        /**
         * <p>The tenant ID returned in STANDARD mode.</p>
         * 
         * <strong>example:</strong>
         * <p>pt-xxx</p>
         */
        @NameInMap("tenantId")
        public String tenantId;

        /**
         * <p>The update timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1719386834548</p>
         */
        @NameInMap("updateTimestamp")
        public Long updateTimestamp;

        /**
         * <p>The vSwitch associated with the gateway.</p>
         */
        @NameInMap("vSwitch")
        public GetGatewayResponseBodyDataVSwitch vSwitch;

        /**
         * <p>The gateway version.</p>
         * 
         * <strong>example:</strong>
         * <p>2.0.2</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The VPC associated with the gateway.</p>
         */
        @NameInMap("vpc")
        public GetGatewayResponseBodyDataVpc vpc;

        /**
         * <p>The list of zones associated with the gateway.</p>
         */
        @NameInMap("zones")
        public java.util.List<GetGatewayResponseBodyDataZones> zones;

        public static GetGatewayResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetGatewayResponseBodyData self = new GetGatewayResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetGatewayResponseBodyData setChargeType(String chargeType) {
            this.chargeType = chargeType;
            return this;
        }
        public String getChargeType() {
            return this.chargeType;
        }

        public GetGatewayResponseBodyData setCreateFrom(String createFrom) {
            this.createFrom = createFrom;
            return this;
        }
        public String getCreateFrom() {
            return this.createFrom;
        }

        public GetGatewayResponseBodyData setCreateTimestamp(Long createTimestamp) {
            this.createTimestamp = createTimestamp;
            return this;
        }
        public Long getCreateTimestamp() {
            return this.createTimestamp;
        }

        public GetGatewayResponseBodyData setElasticEnabled(Boolean elasticEnabled) {
            this.elasticEnabled = elasticEnabled;
            return this;
        }
        public Boolean getElasticEnabled() {
            return this.elasticEnabled;
        }

        public GetGatewayResponseBodyData setEnvironments(java.util.List<GetGatewayResponseBodyDataEnvironments> environments) {
            this.environments = environments;
            return this;
        }
        public java.util.List<GetGatewayResponseBodyDataEnvironments> getEnvironments() {
            return this.environments;
        }

        public GetGatewayResponseBodyData setExpireTimestamp(Long expireTimestamp) {
            this.expireTimestamp = expireTimestamp;
            return this;
        }
        public Long getExpireTimestamp() {
            return this.expireTimestamp;
        }

        public GetGatewayResponseBodyData setGatewayEdition(String gatewayEdition) {
            this.gatewayEdition = gatewayEdition;
            return this;
        }
        public String getGatewayEdition() {
            return this.gatewayEdition;
        }

        public GetGatewayResponseBodyData setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public GetGatewayResponseBodyData setGatewayMode(String gatewayMode) {
            this.gatewayMode = gatewayMode;
            return this;
        }
        public String getGatewayMode() {
            return this.gatewayMode;
        }

        public GetGatewayResponseBodyData setGatewayOperation(GetGatewayResponseBodyDataGatewayOperation gatewayOperation) {
            this.gatewayOperation = gatewayOperation;
            return this;
        }
        public GetGatewayResponseBodyDataGatewayOperation getGatewayOperation() {
            return this.gatewayOperation;
        }

        public GetGatewayResponseBodyData setGatewayType(String gatewayType) {
            this.gatewayType = gatewayType;
            return this;
        }
        public String getGatewayType() {
            return this.gatewayType;
        }

        public GetGatewayResponseBodyData setIsp(String isp) {
            this.isp = isp;
            return this;
        }
        public String getIsp() {
            return this.isp;
        }

        public GetGatewayResponseBodyData setLoadBalancers(java.util.List<GetGatewayResponseBodyDataLoadBalancers> loadBalancers) {
            this.loadBalancers = loadBalancers;
            return this;
        }
        public java.util.List<GetGatewayResponseBodyDataLoadBalancers> getLoadBalancers() {
            return this.loadBalancers;
        }

        public GetGatewayResponseBodyData setMaintenancePeriod(GetGatewayResponseBodyDataMaintenancePeriod maintenancePeriod) {
            this.maintenancePeriod = maintenancePeriod;
            return this;
        }
        public GetGatewayResponseBodyDataMaintenancePeriod getMaintenancePeriod() {
            return this.maintenancePeriod;
        }

        public GetGatewayResponseBodyData setModelCardDefaultCurrency(String modelCardDefaultCurrency) {
            this.modelCardDefaultCurrency = modelCardDefaultCurrency;
            return this;
        }
        public String getModelCardDefaultCurrency() {
            return this.modelCardDefaultCurrency;
        }

        public GetGatewayResponseBodyData setModelCardDualCurrencyPricingEnabled(Boolean modelCardDualCurrencyPricingEnabled) {
            this.modelCardDualCurrencyPricingEnabled = modelCardDualCurrencyPricingEnabled;
            return this;
        }
        public Boolean getModelCardDualCurrencyPricingEnabled() {
            return this.modelCardDualCurrencyPricingEnabled;
        }

        public GetGatewayResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetGatewayResponseBodyData setNetworkAccessConfig(GetGatewayResponseBodyDataNetworkAccessConfig networkAccessConfig) {
            this.networkAccessConfig = networkAccessConfig;
            return this;
        }
        public GetGatewayResponseBodyDataNetworkAccessConfig getNetworkAccessConfig() {
            return this.networkAccessConfig;
        }

        public GetGatewayResponseBodyData setNetworkAccessMutationEnabled(Boolean networkAccessMutationEnabled) {
            this.networkAccessMutationEnabled = networkAccessMutationEnabled;
            return this;
        }
        public Boolean getNetworkAccessMutationEnabled() {
            return this.networkAccessMutationEnabled;
        }

        public GetGatewayResponseBodyData setNetworkAccessOperation(GatewayNetworkAccessOperation networkAccessOperation) {
            this.networkAccessOperation = networkAccessOperation;
            return this;
        }
        public GatewayNetworkAccessOperation getNetworkAccessOperation() {
            return this.networkAccessOperation;
        }

        public GetGatewayResponseBodyData setPrivateLink(GetGatewayResponseBodyDataPrivateLink privateLink) {
            this.privateLink = privateLink;
            return this;
        }
        public GetGatewayResponseBodyDataPrivateLink getPrivateLink() {
            return this.privateLink;
        }

        public GetGatewayResponseBodyData setReplicas(String replicas) {
            this.replicas = replicas;
            return this;
        }
        public String getReplicas() {
            return this.replicas;
        }

        public GetGatewayResponseBodyData setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public GetGatewayResponseBodyData setSecurityGroup(GetGatewayResponseBodyDataSecurityGroup securityGroup) {
            this.securityGroup = securityGroup;
            return this;
        }
        public GetGatewayResponseBodyDataSecurityGroup getSecurityGroup() {
            return this.securityGroup;
        }

        public GetGatewayResponseBodyData setSpec(String spec) {
            this.spec = spec;
            return this;
        }
        public String getSpec() {
            return this.spec;
        }

        public GetGatewayResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetGatewayResponseBodyData setSubDomainInfos(java.util.List<SubDomainInfo> subDomainInfos) {
            this.subDomainInfos = subDomainInfos;
            return this;
        }
        public java.util.List<SubDomainInfo> getSubDomainInfos() {
            return this.subDomainInfos;
        }

        public GetGatewayResponseBodyData setTags(java.util.List<GetGatewayResponseBodyDataTags> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.List<GetGatewayResponseBodyDataTags> getTags() {
            return this.tags;
        }

        public GetGatewayResponseBodyData setTargetVersion(String targetVersion) {
            this.targetVersion = targetVersion;
            return this;
        }
        public String getTargetVersion() {
            return this.targetVersion;
        }

        public GetGatewayResponseBodyData setTenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }
        public String getTenantId() {
            return this.tenantId;
        }

        public GetGatewayResponseBodyData setUpdateTimestamp(Long updateTimestamp) {
            this.updateTimestamp = updateTimestamp;
            return this;
        }
        public Long getUpdateTimestamp() {
            return this.updateTimestamp;
        }

        public GetGatewayResponseBodyData setVSwitch(GetGatewayResponseBodyDataVSwitch vSwitch) {
            this.vSwitch = vSwitch;
            return this;
        }
        public GetGatewayResponseBodyDataVSwitch getVSwitch() {
            return this.vSwitch;
        }

        public GetGatewayResponseBodyData setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public GetGatewayResponseBodyData setVpc(GetGatewayResponseBodyDataVpc vpc) {
            this.vpc = vpc;
            return this;
        }
        public GetGatewayResponseBodyDataVpc getVpc() {
            return this.vpc;
        }

        public GetGatewayResponseBodyData setZones(java.util.List<GetGatewayResponseBodyDataZones> zones) {
            this.zones = zones;
            return this;
        }
        public java.util.List<GetGatewayResponseBodyDataZones> getZones() {
            return this.zones;
        }

    }

}
