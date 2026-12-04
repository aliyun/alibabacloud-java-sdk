// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.privatelink20200415.models;

import com.aliyun.tea.*;

public class GetVpcEndpointServiceAttributeResponseBody extends TeaModel {
    /**
     * <p>The IP version. Valid values:</p>
     * <ul>
     * <li><strong>IPv4</strong>: IPv4.</li>
     * <li><strong>DualStack</strong>: Dual-stack.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>IPv4</p>
     */
    @NameInMap("AddressIpVersion")
    public String addressIpVersion;

    /**
     * <p>Specifies whether to automatically accept endpoint connections. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: Automatically accepts endpoint connections.</p>
     * </li>
     * <li><p><strong>false</strong>: Does not automatically accept endpoint connections.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AutoAcceptEnabled")
    public Boolean autoAcceptEnabled;

    /**
     * <p>The default connection bandwidth. Unit: Mbps. Valid values: <strong>100 to 10240</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>3072</p>
     */
    @NameInMap("ConnectBandwidth")
    public Integer connectBandwidth;

    /**
     * <p>The time when the endpoint service was created. The time is displayed in UTC and follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-01-02T19:11:12Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    /**
     * <p>The maximum bandwidth of the endpoint connection. Unit: Mbps.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("MaxBandwidth")
    public Integer maxBandwidth;

    /**
     * <p>The minimum bandwidth of the endpoint connection. Unit: Mbps.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MinBandwidth")
    public Integer minBandwidth;

    /**
     * <p>The payer. Valid values:</p>
     * <ul>
     * <li><strong>Endpoint</strong>: The service consumer.</li>
     * <li><strong>EndpointService</strong>: The service provider.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Endpoint</p>
     */
    @NameInMap("Payer")
    public String payer;

    /**
     * <p>The region to which the endpoint service belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-huhehaote</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>8D8992C1-6712-423C-BAC5-E5E817484C6B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmy*****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The business status of the endpoint service. Valid values:</p>
     * <ul>
     * <li><p><strong>Normal</strong>: Normal.</p>
     * </li>
     * <li><p><strong>FinancialLocked</strong>: Locked due to overdue payments.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Normal</p>
     */
    @NameInMap("ServiceBusinessStatus")
    public String serviceBusinessStatus;

    /**
     * <p>The description of the endpoint service.</p>
     * 
     * <strong>example:</strong>
     * <p>This is my EndpointService.</p>
     */
    @NameInMap("ServiceDescription")
    public String serviceDescription;

    /**
     * <p>The service domain name of the endpoint service.</p>
     * 
     * <strong>example:</strong>
     * <p>epsrv-hp3vpx8yqxblby3i****.cn-huhehaote.privatelink.aliyuncs.com</p>
     */
    @NameInMap("ServiceDomain")
    public String serviceDomain;

    /**
     * <p>The ID of the endpoint service.</p>
     * 
     * <strong>example:</strong>
     * <p>epsrv-hp3vpx8yqxblby3i****</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    /**
     * <p>The name of the endpoint service.</p>
     * 
     * <strong>example:</strong>
     * <p>com.aliyuncs.privatelink.cn-huhehaote.epsrv-hp3vpx8yqxblby3i****</p>
     */
    @NameInMap("ServiceName")
    public String serviceName;

    /**
     * <p>The service resource type. Valid values:</p>
     * <ul>
     * <li><strong>slb</strong>: The service resource type is Classic Load Balancer (CLB).</li>
     * <li><strong>alb</strong>: The service resource type is Application Load Balancer (ALB).</li>
     * <li><strong>nlb</strong>: The service resource type is Network Load Balancer (NLB).</li>
     * <li><strong>gwlb</strong>: The service resource type is Gateway Load Balancer (GWLB).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>slb</p>
     */
    @NameInMap("ServiceResourceType")
    public String serviceResourceType;

    /**
     * <p>The status of the endpoint service. Valid values:</p>
     * <ul>
     * <li><p><strong>Creating</strong>: Creating.</p>
     * </li>
     * <li><p><strong>Pending</strong>: Updating.</p>
     * </li>
     * <li><p><strong>Active</strong>: Active.</p>
     * </li>
     * <li><p><strong>Deleting</strong>: Deleting.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("ServiceStatus")
    public String serviceStatus;

    /**
     * <p>Specifies whether the endpoint service supports IPv6. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Yes.</li>
     * <li><strong>false</strong> (default): No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ServiceSupportIPv6")
    @Deprecated
    public Boolean serviceSupportIPv6;

    /**
     * <p>The endpoint type. Valid values:</p>
     * <ul>
     * <li><strong>Interface</strong>: Interface endpoint. You can add service resource types such as Classic Load Balancer (CLB), Application Load Balancer (ALB), and Network Load Balancer (NLB).</li>
     * <li><strong>GatewayLoadBalancer</strong>: Gateway Load Balancer endpoint (GWLBe). You can add Gateway Load Balancer (GWLB) as a service resource.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Interface</p>
     */
    @NameInMap("ServiceType")
    public String serviceType;

    /**
     * <p>The list of regions supported by the endpoint service. Service consumers can initiate endpoint connections from the regions in the list.</p>
     */
    @NameInMap("SupportedRegionSet")
    public java.util.List<GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet> supportedRegionSet;

    /**
     * <p>Specifies whether zone affinity is enabled for the endpoint domain name. Valid values:</p>
     * <ul>
     * <li><strong>true</strong> (default): Yes.</li>
     * <li><strong>false</strong>: No.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ZoneAffinityEnabled")
    public Boolean zoneAffinityEnabled;

    /**
     * <p>The list of zones to which the service resources belong.</p>
     */
    @NameInMap("Zones")
    public java.util.List<String> zones;

    public static GetVpcEndpointServiceAttributeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetVpcEndpointServiceAttributeResponseBody self = new GetVpcEndpointServiceAttributeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetVpcEndpointServiceAttributeResponseBody setAddressIpVersion(String addressIpVersion) {
        this.addressIpVersion = addressIpVersion;
        return this;
    }
    public String getAddressIpVersion() {
        return this.addressIpVersion;
    }

    public GetVpcEndpointServiceAttributeResponseBody setAutoAcceptEnabled(Boolean autoAcceptEnabled) {
        this.autoAcceptEnabled = autoAcceptEnabled;
        return this;
    }
    public Boolean getAutoAcceptEnabled() {
        return this.autoAcceptEnabled;
    }

    public GetVpcEndpointServiceAttributeResponseBody setConnectBandwidth(Integer connectBandwidth) {
        this.connectBandwidth = connectBandwidth;
        return this;
    }
    public Integer getConnectBandwidth() {
        return this.connectBandwidth;
    }

    public GetVpcEndpointServiceAttributeResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetVpcEndpointServiceAttributeResponseBody setMaxBandwidth(Integer maxBandwidth) {
        this.maxBandwidth = maxBandwidth;
        return this;
    }
    public Integer getMaxBandwidth() {
        return this.maxBandwidth;
    }

    public GetVpcEndpointServiceAttributeResponseBody setMinBandwidth(Integer minBandwidth) {
        this.minBandwidth = minBandwidth;
        return this;
    }
    public Integer getMinBandwidth() {
        return this.minBandwidth;
    }

    public GetVpcEndpointServiceAttributeResponseBody setPayer(String payer) {
        this.payer = payer;
        return this;
    }
    public String getPayer() {
        return this.payer;
    }

    public GetVpcEndpointServiceAttributeResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetVpcEndpointServiceAttributeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetVpcEndpointServiceAttributeResponseBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceBusinessStatus(String serviceBusinessStatus) {
        this.serviceBusinessStatus = serviceBusinessStatus;
        return this;
    }
    public String getServiceBusinessStatus() {
        return this.serviceBusinessStatus;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
        return this;
    }
    public String getServiceDescription() {
        return this.serviceDescription;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceDomain(String serviceDomain) {
        this.serviceDomain = serviceDomain;
        return this;
    }
    public String getServiceDomain() {
        return this.serviceDomain;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceName(String serviceName) {
        this.serviceName = serviceName;
        return this;
    }
    public String getServiceName() {
        return this.serviceName;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceResourceType(String serviceResourceType) {
        this.serviceResourceType = serviceResourceType;
        return this;
    }
    public String getServiceResourceType() {
        return this.serviceResourceType;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceStatus(String serviceStatus) {
        this.serviceStatus = serviceStatus;
        return this;
    }
    public String getServiceStatus() {
        return this.serviceStatus;
    }

    @Deprecated
    public GetVpcEndpointServiceAttributeResponseBody setServiceSupportIPv6(Boolean serviceSupportIPv6) {
        this.serviceSupportIPv6 = serviceSupportIPv6;
        return this;
    }
    public Boolean getServiceSupportIPv6() {
        return this.serviceSupportIPv6;
    }

    public GetVpcEndpointServiceAttributeResponseBody setServiceType(String serviceType) {
        this.serviceType = serviceType;
        return this;
    }
    public String getServiceType() {
        return this.serviceType;
    }

    public GetVpcEndpointServiceAttributeResponseBody setSupportedRegionSet(java.util.List<GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet> supportedRegionSet) {
        this.supportedRegionSet = supportedRegionSet;
        return this;
    }
    public java.util.List<GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet> getSupportedRegionSet() {
        return this.supportedRegionSet;
    }

    public GetVpcEndpointServiceAttributeResponseBody setZoneAffinityEnabled(Boolean zoneAffinityEnabled) {
        this.zoneAffinityEnabled = zoneAffinityEnabled;
        return this;
    }
    public Boolean getZoneAffinityEnabled() {
        return this.zoneAffinityEnabled;
    }

    public GetVpcEndpointServiceAttributeResponseBody setZones(java.util.List<String> zones) {
        this.zones = zones;
        return this;
    }
    public java.util.List<String> getZones() {
        return this.zones;
    }

    public static class GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet extends TeaModel {
        /**
         * <p>The business status of the region supported by the endpoint service. Valid values:</p>
         * <ul>
         * <li><strong>Normal</strong>: Normal.</li>
         * <li><strong>FinancialLocked</strong>: Locked due to overdue payments.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        @NameInMap("RegionBusinessStatus")
        public String regionBusinessStatus;

        /**
         * <p>The status of the region supported by the endpoint service. Valid values:</p>
         * <ul>
         * <li><strong>Pending</strong>: Updating.</li>
         * <li><strong>Available</strong>: Available.</li>
         * <li><strong>Deleting</strong>: Deleting.</li>
         * <li><strong>Failed</strong>: Failed.</li>
         * <li><strong>Closed</strong>: Closed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        @NameInMap("RegionServiceStatus")
        public String regionServiceStatus;

        /**
         * <p><strong>[Deprecated]</strong> This field is deprecated. To obtain the ID of the region supported by the endpoint service, refer to SupportedRegionId.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-wulanchabu</p>
         */
        @NameInMap("ServiceRegionId")
        @Deprecated
        public String serviceRegionId;

        /**
         * <p>The ID of the region supported by the endpoint service.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("SupportedRegionId")
        public String supportedRegionId;

        public static GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet build(java.util.Map<String, ?> map) throws Exception {
            GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet self = new GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet();
            return TeaModel.build(map, self);
        }

        public GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet setRegionBusinessStatus(String regionBusinessStatus) {
            this.regionBusinessStatus = regionBusinessStatus;
            return this;
        }
        public String getRegionBusinessStatus() {
            return this.regionBusinessStatus;
        }

        public GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet setRegionServiceStatus(String regionServiceStatus) {
            this.regionServiceStatus = regionServiceStatus;
            return this;
        }
        public String getRegionServiceStatus() {
            return this.regionServiceStatus;
        }

        @Deprecated
        public GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet setServiceRegionId(String serviceRegionId) {
            this.serviceRegionId = serviceRegionId;
            return this;
        }
        public String getServiceRegionId() {
            return this.serviceRegionId;
        }

        public GetVpcEndpointServiceAttributeResponseBodySupportedRegionSet setSupportedRegionId(String supportedRegionId) {
            this.supportedRegionId = supportedRegionId;
            return this;
        }
        public String getSupportedRegionId() {
            return this.supportedRegionId;
        }

    }

}
