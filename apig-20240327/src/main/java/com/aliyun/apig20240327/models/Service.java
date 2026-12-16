// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class Service extends TeaModel {
    /**
     * <p>The address information, such as an IP address or domain name list.</p>
     */
    @NameInMap("addresses")
    public java.util.List<String> addresses;

    /**
     * <p>The agent service configuration.</p>
     */
    @NameInMap("agentServiceConfig")
    public AgentServiceConfig agentServiceConfig;

    /**
     * <p>The AI service configuration.</p>
     */
    @NameInMap("aiServiceConfig")
    public AiServiceConfig aiServiceConfig;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>1725617840096</p>
     */
    @NameInMap("createTimestamp")
    public Long createTimestamp;

    /**
     * <p>The list of DNS servers.</p>
     */
    @NameInMap("dnsServers")
    public java.util.List<String> dnsServers;

    /**
     * <p>The CloudFlow execution method.</p>
     * 
     * <strong>example:</strong>
     * <p>StartExecution</p>
     */
    @NameInMap("expressType")
    public String expressType;

    /**
     * <p>The gateway instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-xxxx</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The service group name.</p>
     * 
     * <strong>example:</strong>
     * <p>publich</p>
     */
    @NameInMap("groupName")
    public String groupName;

    /**
     * <p>The health check configuration.</p>
     */
    @NameInMap("healthCheck")
    public ServiceHealthCheck healthCheck;

    /**
     * <p>The health check status. Valid values: Healthy and Unhealthy.</p>
     * 
     * <strong>example:</strong>
     * <p>Healthy</p>
     */
    @NameInMap("healthStatus")
    public String healthStatus;

    /**
     * <p>The healthy panic threshold.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("healthyPanicThreshold")
    public Float healthyPanicThreshold;

    /**
     * <p>The label information of the service.</p>
     */
    @NameInMap("labelDetails")
    public java.util.List<LabelDetail> labelDetails;

    /**
     * <p>The model provider resource ID.</p>
     * 
     * <strong>example:</strong>
     * <p>mp-xxxx</p>
     */
    @NameInMap("modelProviderId")
    public String modelProviderId;

    /**
     * <p>The service name.</p>
     * 
     * <strong>example:</strong>
     * <p>user-service</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The namespace.</p>
     * 
     * <strong>example:</strong>
     * <p>PUBLIC</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>The outlier instance ejection configuration.</p>
     */
    @NameInMap("outlierDetection")
    public ServiceOutlierDetection outlierDetection;

    /**
     * <p>The ejected endpoints.</p>
     */
    @NameInMap("outlierEndpoints")
    public java.util.List<String> outlierEndpoints;

    /**
     * <p>The list of port information.</p>
     */
    @NameInMap("ports")
    public java.util.List<ServicePorts> ports;

    /**
     * <p>The Terms of Service.</p>
     * 
     * <strong>example:</strong>
     * <p>HTTP</p>
     */
    @NameInMap("protocol")
    public String protocol;

    /**
     * <p>The function qualifier.</p>
     * 
     * <strong>example:</strong>
     * <p>LATEST</p>
     */
    @NameInMap("qualifier")
    public String qualifier;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-xxx</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The masked error code in the runtime details.</p>
     * 
     * <strong>example:</strong>
     * <p>RuntimeEndpointTimeout</p>
     */
    @NameInMap("runtimeDetailErrorCode")
    public String runtimeDetailErrorCode;

    /**
     * <p>The runtime detail status.</p>
     * 
     * <strong>example:</strong>
     * <p>Available</p>
     */
    @NameInMap("runtimeDetailStatus")
    public String runtimeDetailStatus;

    /**
     * <p>The fully qualified domain name (FQDN) of the service.</p>
     * 
     * <strong>example:</strong>
     * <p>order-service.default.svc.cluster.local</p>
     */
    @NameInMap("serviceFQDN")
    public String serviceFQDN;

    /**
     * <p>The unique service ID.</p>
     * 
     * <strong>example:</strong>
     * <p>svc-cr6pk4tlhtgm***</p>
     */
    @NameInMap("serviceId")
    public String serviceId;

    /**
     * <p>The ExtProc reference status in the service list. This parameter is not returned if the relationship read fails.</p>
     */
    @NameInMap("serviceMetaData")
    public ServiceServiceMetaData serviceMetaData;

    /**
     * <p>The service source type.</p>
     * 
     * <strong>example:</strong>
     * <p>MSE_NACOS</p>
     */
    @NameInMap("sourceType")
    public String sourceType;

    /**
     * <p>The unhealthy endpoints.</p>
     */
    @NameInMap("unhealthyEndpoints")
    public java.util.List<String> unhealthyEndpoints;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>1725868548440</p>
     */
    @NameInMap("updateTimestamp")
    public Long updateTimestamp;

    /**
     * <p>Specifies whether to access backend services through a VPC. If this parameter is not returned, the historical egress rules are used.</p>
     */
    @NameInMap("useSocks5Proxy")
    public Boolean useSocks5Proxy;

    /**
     * <p>The list of service versions.</p>
     */
    @NameInMap("versions")
    public java.util.List<ServiceVersions> versions;

    public static Service build(java.util.Map<String, ?> map) throws Exception {
        Service self = new Service();
        return TeaModel.build(map, self);
    }

    public Service setAddresses(java.util.List<String> addresses) {
        this.addresses = addresses;
        return this;
    }
    public java.util.List<String> getAddresses() {
        return this.addresses;
    }

    public Service setAgentServiceConfig(AgentServiceConfig agentServiceConfig) {
        this.agentServiceConfig = agentServiceConfig;
        return this;
    }
    public AgentServiceConfig getAgentServiceConfig() {
        return this.agentServiceConfig;
    }

    public Service setAiServiceConfig(AiServiceConfig aiServiceConfig) {
        this.aiServiceConfig = aiServiceConfig;
        return this;
    }
    public AiServiceConfig getAiServiceConfig() {
        return this.aiServiceConfig;
    }

    public Service setCreateTimestamp(Long createTimestamp) {
        this.createTimestamp = createTimestamp;
        return this;
    }
    public Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public Service setDnsServers(java.util.List<String> dnsServers) {
        this.dnsServers = dnsServers;
        return this;
    }
    public java.util.List<String> getDnsServers() {
        return this.dnsServers;
    }

    public Service setExpressType(String expressType) {
        this.expressType = expressType;
        return this;
    }
    public String getExpressType() {
        return this.expressType;
    }

    public Service setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public Service setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public Service setHealthCheck(ServiceHealthCheck healthCheck) {
        this.healthCheck = healthCheck;
        return this;
    }
    public ServiceHealthCheck getHealthCheck() {
        return this.healthCheck;
    }

    public Service setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }
    public String getHealthStatus() {
        return this.healthStatus;
    }

    public Service setHealthyPanicThreshold(Float healthyPanicThreshold) {
        this.healthyPanicThreshold = healthyPanicThreshold;
        return this;
    }
    public Float getHealthyPanicThreshold() {
        return this.healthyPanicThreshold;
    }

    public Service setLabelDetails(java.util.List<LabelDetail> labelDetails) {
        this.labelDetails = labelDetails;
        return this;
    }
    public java.util.List<LabelDetail> getLabelDetails() {
        return this.labelDetails;
    }

    public Service setModelProviderId(String modelProviderId) {
        this.modelProviderId = modelProviderId;
        return this;
    }
    public String getModelProviderId() {
        return this.modelProviderId;
    }

    public Service setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public Service setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public Service setOutlierDetection(ServiceOutlierDetection outlierDetection) {
        this.outlierDetection = outlierDetection;
        return this;
    }
    public ServiceOutlierDetection getOutlierDetection() {
        return this.outlierDetection;
    }

    public Service setOutlierEndpoints(java.util.List<String> outlierEndpoints) {
        this.outlierEndpoints = outlierEndpoints;
        return this;
    }
    public java.util.List<String> getOutlierEndpoints() {
        return this.outlierEndpoints;
    }

    public Service setPorts(java.util.List<ServicePorts> ports) {
        this.ports = ports;
        return this;
    }
    public java.util.List<ServicePorts> getPorts() {
        return this.ports;
    }

    public Service setProtocol(String protocol) {
        this.protocol = protocol;
        return this;
    }
    public String getProtocol() {
        return this.protocol;
    }

    public Service setQualifier(String qualifier) {
        this.qualifier = qualifier;
        return this;
    }
    public String getQualifier() {
        return this.qualifier;
    }

    public Service setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public Service setRuntimeDetailErrorCode(String runtimeDetailErrorCode) {
        this.runtimeDetailErrorCode = runtimeDetailErrorCode;
        return this;
    }
    public String getRuntimeDetailErrorCode() {
        return this.runtimeDetailErrorCode;
    }

    public Service setRuntimeDetailStatus(String runtimeDetailStatus) {
        this.runtimeDetailStatus = runtimeDetailStatus;
        return this;
    }
    public String getRuntimeDetailStatus() {
        return this.runtimeDetailStatus;
    }

    public Service setServiceFQDN(String serviceFQDN) {
        this.serviceFQDN = serviceFQDN;
        return this;
    }
    public String getServiceFQDN() {
        return this.serviceFQDN;
    }

    public Service setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

    public Service setServiceMetaData(ServiceServiceMetaData serviceMetaData) {
        this.serviceMetaData = serviceMetaData;
        return this;
    }
    public ServiceServiceMetaData getServiceMetaData() {
        return this.serviceMetaData;
    }

    public Service setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public Service setUnhealthyEndpoints(java.util.List<String> unhealthyEndpoints) {
        this.unhealthyEndpoints = unhealthyEndpoints;
        return this;
    }
    public java.util.List<String> getUnhealthyEndpoints() {
        return this.unhealthyEndpoints;
    }

    public Service setUpdateTimestamp(Long updateTimestamp) {
        this.updateTimestamp = updateTimestamp;
        return this;
    }
    public Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public Service setUseSocks5Proxy(Boolean useSocks5Proxy) {
        this.useSocks5Proxy = useSocks5Proxy;
        return this;
    }
    public Boolean getUseSocks5Proxy() {
        return this.useSocks5Proxy;
    }

    public Service setVersions(java.util.List<ServiceVersions> versions) {
        this.versions = versions;
        return this;
    }
    public java.util.List<ServiceVersions> getVersions() {
        return this.versions;
    }

    public static class ServiceOutlierDetection extends TeaModel {
        /**
         * <p>The base ejection time in seconds. Valid values: 1 to 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("baseEjectionTime")
        public Integer baseEjectionTime;

        /**
         * <p>Specifies whether to enable the feature.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>The minimum number of hosts. The value must be greater than or equal to 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("failurePercentageMinimumHosts")
        public Integer failurePercentageMinimumHosts;

        /**
         * <p>The failure percentage threshold. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("failurePercentageThreshold")
        public Integer failurePercentageThreshold;

        /**
         * <p>The detection interval in seconds. Valid values: 1 to 3600.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("interval")
        public Integer interval;

        public static ServiceOutlierDetection build(java.util.Map<String, ?> map) throws Exception {
            ServiceOutlierDetection self = new ServiceOutlierDetection();
            return TeaModel.build(map, self);
        }

        public ServiceOutlierDetection setBaseEjectionTime(Integer baseEjectionTime) {
            this.baseEjectionTime = baseEjectionTime;
            return this;
        }
        public Integer getBaseEjectionTime() {
            return this.baseEjectionTime;
        }

        public ServiceOutlierDetection setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        public ServiceOutlierDetection setFailurePercentageMinimumHosts(Integer failurePercentageMinimumHosts) {
            this.failurePercentageMinimumHosts = failurePercentageMinimumHosts;
            return this;
        }
        public Integer getFailurePercentageMinimumHosts() {
            return this.failurePercentageMinimumHosts;
        }

        public ServiceOutlierDetection setFailurePercentageThreshold(Integer failurePercentageThreshold) {
            this.failurePercentageThreshold = failurePercentageThreshold;
            return this;
        }
        public Integer getFailurePercentageThreshold() {
            return this.failurePercentageThreshold;
        }

        public ServiceOutlierDetection setInterval(Integer interval) {
            this.interval = interval;
            return this;
        }
        public Integer getInterval() {
            return this.interval;
        }

    }

    public static class ServicePorts extends TeaModel {
        /**
         * <p>The port name.</p>
         * 
         * <strong>example:</strong>
         * <p>user-service</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The port number.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The protocol. Valid values: TCP and UDP.</p>
         * 
         * <strong>example:</strong>
         * <p>TCP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static ServicePorts build(java.util.Map<String, ?> map) throws Exception {
            ServicePorts self = new ServicePorts();
            return TeaModel.build(map, self);
        }

        public ServicePorts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ServicePorts setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public ServicePorts setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class ServiceServiceMetaData extends TeaModel {
        /**
         * <p>Specifies whether the current service is referenced by the explicit DFP ExtProc binding of the gateway.</p>
         */
        @NameInMap("dfpReferenced")
        public Boolean dfpReferenced;

        /**
         * <p>Specifies whether the current service is referenced by the ExtProc configuration of the same user and gateway.</p>
         */
        @NameInMap("extProc")
        public Boolean extProc;

        public static ServiceServiceMetaData build(java.util.Map<String, ?> map) throws Exception {
            ServiceServiceMetaData self = new ServiceServiceMetaData();
            return TeaModel.build(map, self);
        }

        public ServiceServiceMetaData setDfpReferenced(Boolean dfpReferenced) {
            this.dfpReferenced = dfpReferenced;
            return this;
        }
        public Boolean getDfpReferenced() {
            return this.dfpReferenced;
        }

        public ServiceServiceMetaData setExtProc(Boolean extProc) {
            this.extProc = extProc;
            return this;
        }
        public Boolean getExtProc() {
            return this.extProc;
        }

    }

    public static class ServiceVersionsLabels extends TeaModel {
        /**
         * <p>The label key.</p>
         * 
         * <strong>example:</strong>
         * <p>version</p>
         */
        @NameInMap("key")
        public String key;

        /**
         * <p>The label value.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("value")
        public String value;

        public static ServiceVersionsLabels build(java.util.Map<String, ?> map) throws Exception {
            ServiceVersionsLabels self = new ServiceVersionsLabels();
            return TeaModel.build(map, self);
        }

        public ServiceVersionsLabels setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ServiceVersionsLabels setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ServiceVersions extends TeaModel {
        /**
         * <p>The list of version labels.</p>
         */
        @NameInMap("labels")
        public java.util.List<ServiceVersionsLabels> labels;

        /**
         * <p>The version name.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("name")
        public String name;

        public static ServiceVersions build(java.util.Map<String, ?> map) throws Exception {
            ServiceVersions self = new ServiceVersions();
            return TeaModel.build(map, self);
        }

        public ServiceVersions setLabels(java.util.List<ServiceVersionsLabels> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.List<ServiceVersionsLabels> getLabels() {
            return this.labels;
        }

        public ServiceVersions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

}
