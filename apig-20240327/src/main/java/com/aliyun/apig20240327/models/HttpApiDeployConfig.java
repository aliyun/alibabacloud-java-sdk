// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class HttpApiDeployConfig extends TeaModel {
    /**
     * <p>The intelligent routing subtype. TaskDifficulty routes by task difficulty, and TaskScenario routes by task scenario. If this field is omitted during creation, task difficulty is used. If omitted during an update to an existing API, the saved value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>TaskScenario</p>
     */
    @NameInMap("aiAutoRouterSubtype")
    public String aiAutoRouterSubtype;

    /**
     * <p>Specifies whether to deploy automatically.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("autoDeploy")
    public Boolean autoDeploy;

    /**
     * <p>The publish scenario.</p>
     * 
     * <strong>example:</strong>
     * <p>SingleService</p>
     */
    @NameInMap("backendScene")
    public String backendScene;

    /**
     * <p>The list of built-in route names.</p>
     */
    @NameInMap("builtinRouteNames")
    public java.util.List<String> builtinRouteNames;

    /**
     * <p>The list of custom domain IDs.</p>
     */
    @NameInMap("customDomainIds")
    public java.util.List<String> customDomainIds;

    /**
     * <p>The list of custom domain content.</p>
     */
    @NameInMap("customDomainInfos")
    public java.util.List<HttpApiDeployConfigCustomDomainInfos> customDomainInfos;

    /**
     * <p>The combination of fixed dynamic forwarding and ExtProc. For REST APIs, this is submitted in the deployConfigs of the operation. For ModelAPIs, this is submitted in the deployConfigs of the API. When creating either, both gatewayId and dfpConfig.serviceId must be submitted in the same configuration item. The server verifies that the gateway and service belong to the same entity and determines the default environment and backend. GetHttpApiOperation, ListHttpApiOperations, GetHttpApi, and ListHttpApis return the entire object only when the corresponding resource is precisely mounted with the plugin bound to the current gateway. API-level configurations for standard HTTP APIs do not support this field.</p>
     */
    @NameInMap("dfpConfig")
    public HttpApiDeployConfigDfpConfig dfpConfig;

    /**
     * <p>Specifies whether to enable gateway system models. This takes effect only when the publish scenario is AiAutoRouter. Default value: false. This field is used for backward compatibility with older clients. If systemModelTiers is not submitted, true indicates that all three tiers of system models are enabled, and false indicates that none are enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enableSystemModels")
    public Boolean enableSystemModels;

    /**
     * <p>The list of environment domain IDs. If not provided, all environment domains are bound. An empty array indicates that no environment domains are bound.</p>
     */
    @NameInMap("envDomainIds")
    public java.util.List<String> envDomainIds;

    /**
     * <p>The list of environment domain names.</p>
     */
    @NameInMap("envDomainInfos")
    public java.util.List<HttpApiDeployConfigEnvDomainInfos> envDomainInfos;

    /**
     * <p>The environment ID.</p>
     * 
     * <strong>example:</strong>
     * <p>env-xxx</p>
     */
    @NameInMap("environmentId")
    @Deprecated
    public String environmentId;

    /**
     * <p>The gateway instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-xx</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The gateway information.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("gatewayInfo")
    public GatewayInfo gatewayInfo;

    /**
     * <p>The gateway type.</p>
     * 
     * <strong>example:</strong>
     * <p>API</p>
     */
    @NameInMap("gatewayType")
    public String gatewayType;

    /**
     * <p>The mock configuration.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("mock")
    public HttpApiMockContract mock;

    /**
     * <p>The list of policy configurations.</p>
     */
    @NameInMap("policyConfigs")
    public java.util.List<HttpApiPolicyConfigs> policyConfigs;

    /**
     * <p>The current online routing mode for REST APIs. ordinary indicates operation-by-operation routing, and compressed indicates single-prefix routing for the API. This field is not returned for non-REST APIs.</p>
     * 
     * <strong>example:</strong>
     * <p>ordinary</p>
     */
    @NameInMap("restApiRouteMode")
    public String restApiRouteMode;

    /**
     * <p>The backend service information.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("routeBackend")
    public Backend routeBackend;

    /**
     * <p>The list of service configurations.</p>
     */
    @NameInMap("serviceConfigs")
    public java.util.List<HttpApiDeployConfigServiceConfigs> serviceConfigs;

    /**
     * <p>The list of subdomains.</p>
     */
    @NameInMap("subDomains")
    public java.util.List<HttpApiDeployConfigSubDomains> subDomains;

    /**
     * <p>The collection of explicitly enabled gateway system model capability tiers. This takes effect only when the publish scenario is AiAutoRouter. Valid values: economy, standard, and premium. An explicitly empty array indicates that no system models are enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;economy&quot;,&quot;standard&quot;,&quot;premium&quot;]</p>
     */
    @NameInMap("systemModelTiers")
    public java.util.List<String> systemModelTiers;

    /**
     * <p>The three-tier target configuration by task difficulty. This applies only to dedicated instances that support this capability and have only Chat enabled. If the entire item is omitted during an update, the original configuration is retained.</p>
     */
    @NameInMap("taskDifficultyRouting")
    public TaskDifficultyRouting taskDifficultyRouting;

    /**
     * <p>The routing configuration by task scenario. This includes up to 10 customer categories and one required fallback model.</p>
     */
    @NameInMap("taskScenarioRouting")
    public TaskScenarioRouting taskScenarioRouting;

    public static HttpApiDeployConfig build(java.util.Map<String, ?> map) throws Exception {
        HttpApiDeployConfig self = new HttpApiDeployConfig();
        return TeaModel.build(map, self);
    }

    public HttpApiDeployConfig setAiAutoRouterSubtype(String aiAutoRouterSubtype) {
        this.aiAutoRouterSubtype = aiAutoRouterSubtype;
        return this;
    }
    public String getAiAutoRouterSubtype() {
        return this.aiAutoRouterSubtype;
    }

    public HttpApiDeployConfig setAutoDeploy(Boolean autoDeploy) {
        this.autoDeploy = autoDeploy;
        return this;
    }
    public Boolean getAutoDeploy() {
        return this.autoDeploy;
    }

    public HttpApiDeployConfig setBackendScene(String backendScene) {
        this.backendScene = backendScene;
        return this;
    }
    public String getBackendScene() {
        return this.backendScene;
    }

    public HttpApiDeployConfig setBuiltinRouteNames(java.util.List<String> builtinRouteNames) {
        this.builtinRouteNames = builtinRouteNames;
        return this;
    }
    public java.util.List<String> getBuiltinRouteNames() {
        return this.builtinRouteNames;
    }

    public HttpApiDeployConfig setCustomDomainIds(java.util.List<String> customDomainIds) {
        this.customDomainIds = customDomainIds;
        return this;
    }
    public java.util.List<String> getCustomDomainIds() {
        return this.customDomainIds;
    }

    public HttpApiDeployConfig setCustomDomainInfos(java.util.List<HttpApiDeployConfigCustomDomainInfos> customDomainInfos) {
        this.customDomainInfos = customDomainInfos;
        return this;
    }
    public java.util.List<HttpApiDeployConfigCustomDomainInfos> getCustomDomainInfos() {
        return this.customDomainInfos;
    }

    public HttpApiDeployConfig setDfpConfig(HttpApiDeployConfigDfpConfig dfpConfig) {
        this.dfpConfig = dfpConfig;
        return this;
    }
    public HttpApiDeployConfigDfpConfig getDfpConfig() {
        return this.dfpConfig;
    }

    public HttpApiDeployConfig setEnableSystemModels(Boolean enableSystemModels) {
        this.enableSystemModels = enableSystemModels;
        return this;
    }
    public Boolean getEnableSystemModels() {
        return this.enableSystemModels;
    }

    public HttpApiDeployConfig setEnvDomainIds(java.util.List<String> envDomainIds) {
        this.envDomainIds = envDomainIds;
        return this;
    }
    public java.util.List<String> getEnvDomainIds() {
        return this.envDomainIds;
    }

    public HttpApiDeployConfig setEnvDomainInfos(java.util.List<HttpApiDeployConfigEnvDomainInfos> envDomainInfos) {
        this.envDomainInfos = envDomainInfos;
        return this;
    }
    public java.util.List<HttpApiDeployConfigEnvDomainInfos> getEnvDomainInfos() {
        return this.envDomainInfos;
    }

    @Deprecated
    public HttpApiDeployConfig setEnvironmentId(String environmentId) {
        this.environmentId = environmentId;
        return this;
    }
    public String getEnvironmentId() {
        return this.environmentId;
    }

    public HttpApiDeployConfig setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public HttpApiDeployConfig setGatewayInfo(GatewayInfo gatewayInfo) {
        this.gatewayInfo = gatewayInfo;
        return this;
    }
    public GatewayInfo getGatewayInfo() {
        return this.gatewayInfo;
    }

    public HttpApiDeployConfig setGatewayType(String gatewayType) {
        this.gatewayType = gatewayType;
        return this;
    }
    public String getGatewayType() {
        return this.gatewayType;
    }

    public HttpApiDeployConfig setMock(HttpApiMockContract mock) {
        this.mock = mock;
        return this;
    }
    public HttpApiMockContract getMock() {
        return this.mock;
    }

    public HttpApiDeployConfig setPolicyConfigs(java.util.List<HttpApiPolicyConfigs> policyConfigs) {
        this.policyConfigs = policyConfigs;
        return this;
    }
    public java.util.List<HttpApiPolicyConfigs> getPolicyConfigs() {
        return this.policyConfigs;
    }

    public HttpApiDeployConfig setRestApiRouteMode(String restApiRouteMode) {
        this.restApiRouteMode = restApiRouteMode;
        return this;
    }
    public String getRestApiRouteMode() {
        return this.restApiRouteMode;
    }

    public HttpApiDeployConfig setRouteBackend(Backend routeBackend) {
        this.routeBackend = routeBackend;
        return this;
    }
    public Backend getRouteBackend() {
        return this.routeBackend;
    }

    public HttpApiDeployConfig setServiceConfigs(java.util.List<HttpApiDeployConfigServiceConfigs> serviceConfigs) {
        this.serviceConfigs = serviceConfigs;
        return this;
    }
    public java.util.List<HttpApiDeployConfigServiceConfigs> getServiceConfigs() {
        return this.serviceConfigs;
    }

    public HttpApiDeployConfig setSubDomains(java.util.List<HttpApiDeployConfigSubDomains> subDomains) {
        this.subDomains = subDomains;
        return this;
    }
    public java.util.List<HttpApiDeployConfigSubDomains> getSubDomains() {
        return this.subDomains;
    }

    public HttpApiDeployConfig setSystemModelTiers(java.util.List<String> systemModelTiers) {
        this.systemModelTiers = systemModelTiers;
        return this;
    }
    public java.util.List<String> getSystemModelTiers() {
        return this.systemModelTiers;
    }

    public HttpApiDeployConfig setTaskDifficultyRouting(TaskDifficultyRouting taskDifficultyRouting) {
        this.taskDifficultyRouting = taskDifficultyRouting;
        return this;
    }
    public TaskDifficultyRouting getTaskDifficultyRouting() {
        return this.taskDifficultyRouting;
    }

    public HttpApiDeployConfig setTaskScenarioRouting(TaskScenarioRouting taskScenarioRouting) {
        this.taskScenarioRouting = taskScenarioRouting;
        return this;
    }
    public TaskScenarioRouting getTaskScenarioRouting() {
        return this.taskScenarioRouting;
    }

    public static class HttpApiDeployConfigCustomDomainInfos extends TeaModel {
        /**
         * <p>The domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-cshee6dlhtgk******</p>
         */
        @NameInMap("domainId")
        public String domainId;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>hello-server.com</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static HttpApiDeployConfigCustomDomainInfos build(java.util.Map<String, ?> map) throws Exception {
            HttpApiDeployConfigCustomDomainInfos self = new HttpApiDeployConfigCustomDomainInfos();
            return TeaModel.build(map, self);
        }

        public HttpApiDeployConfigCustomDomainInfos setDomainId(String domainId) {
            this.domainId = domainId;
            return this;
        }
        public String getDomainId() {
            return this.domainId;
        }

        public HttpApiDeployConfigCustomDomainInfos setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public HttpApiDeployConfigCustomDomainInfos setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class HttpApiDeployConfigDfpConfig extends TeaModel {
        /**
         * <p>The imported ExtProc gRPC service ID. This is required when creating a REST operation or ModelAPI. During an update, it must match the service currently bound to the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-cr8k0udlhtgt80sh7png</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        public static HttpApiDeployConfigDfpConfig build(java.util.Map<String, ?> map) throws Exception {
            HttpApiDeployConfigDfpConfig self = new HttpApiDeployConfigDfpConfig();
            return TeaModel.build(map, self);
        }

        public HttpApiDeployConfigDfpConfig setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

    }

    public static class HttpApiDeployConfigEnvDomainInfos extends TeaModel {
        /**
         * <p>The domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-env-xxx</p>
         */
        @NameInMap("domainId")
        public String domainId;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>api.example.com</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTPS</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static HttpApiDeployConfigEnvDomainInfos build(java.util.Map<String, ?> map) throws Exception {
            HttpApiDeployConfigEnvDomainInfos self = new HttpApiDeployConfigEnvDomainInfos();
            return TeaModel.build(map, self);
        }

        public HttpApiDeployConfigEnvDomainInfos setDomainId(String domainId) {
            this.domainId = domainId;
            return this;
        }
        public String getDomainId() {
            return this.domainId;
        }

        public HttpApiDeployConfigEnvDomainInfos setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public HttpApiDeployConfigEnvDomainInfos setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class HttpApiDeployConfigServiceConfigsObservabilityRouteConfig extends TeaModel {
        /**
         * <p>The routing mode.</p>
         * 
         * <strong>example:</strong>
         * <p>LeastBusy</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The queue size.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("queueSize")
        public Integer queueSize;

        /**
         * <p>The maximum traffic proportion for a single service.</p>
         * 
         * <strong>example:</strong>
         * <p>0.8</p>
         */
        @NameInMap("rateLimit")
        public Float rateLimit;

        public static HttpApiDeployConfigServiceConfigsObservabilityRouteConfig build(java.util.Map<String, ?> map) throws Exception {
            HttpApiDeployConfigServiceConfigsObservabilityRouteConfig self = new HttpApiDeployConfigServiceConfigsObservabilityRouteConfig();
            return TeaModel.build(map, self);
        }

        public HttpApiDeployConfigServiceConfigsObservabilityRouteConfig setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public HttpApiDeployConfigServiceConfigsObservabilityRouteConfig setQueueSize(Integer queueSize) {
            this.queueSize = queueSize;
            return this;
        }
        public Integer getQueueSize() {
            return this.queueSize;
        }

        public HttpApiDeployConfigServiceConfigsObservabilityRouteConfig setRateLimit(Float rateLimit) {
            this.rateLimit = rateLimit;
            return this;
        }
        public Float getRateLimit() {
            return this.rateLimit;
        }

    }

    public static class HttpApiDeployConfigServiceConfigs extends TeaModel {
        /**
         * <p>The capability tier for intelligent routing candidates. Specify this only when the publish scenario is AiAutoRouter. Valid values: economy, standard, and premium.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("capabilityTier")
        public String capabilityTier;

        /**
         * <p>The gateway service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-svc-abc123</p>
         */
        @NameInMap("gatewayServiceId")
        public String gatewayServiceId;

        /**
         * <p>The intent code.</p>
         * 
         * <strong>example:</strong>
         * <p>INQUIRY</p>
         */
        @NameInMap("intentCode")
        public String intentCode;

        /**
         * <p>The matching conditions.</p>
         */
        @NameInMap("match")
        public HttpApiBackendMatchConditions match;

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-max</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The model name matching rule.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-*</p>
         */
        @NameInMap("modelNamePattern")
        public String modelNamePattern;

        /**
         * <p>The multi-service routing strategy type.</p>
         * 
         * <strong>example:</strong>
         * <p>ByWeight</p>
         */
        @NameInMap("multiServiceRouteStrategy")
        public String multiServiceRouteStrategy;

        /**
         * <p>The service display name.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen-Max-Service</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The observability metric routing configuration.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("observabilityRouteConfig")
        public HttpApiDeployConfigServiceConfigsObservabilityRouteConfig observabilityRouteConfig;

        /**
         * <p>The service port number.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The service protocol (HTTP/HTTPS).</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-xxx</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        /**
         * <p>The service version tag.</p>
         * 
         * <strong>example:</strong>
         * <p>V2</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The service weight.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("weight")
        public Long weight;

        public static HttpApiDeployConfigServiceConfigs build(java.util.Map<String, ?> map) throws Exception {
            HttpApiDeployConfigServiceConfigs self = new HttpApiDeployConfigServiceConfigs();
            return TeaModel.build(map, self);
        }

        public HttpApiDeployConfigServiceConfigs setCapabilityTier(String capabilityTier) {
            this.capabilityTier = capabilityTier;
            return this;
        }
        public String getCapabilityTier() {
            return this.capabilityTier;
        }

        public HttpApiDeployConfigServiceConfigs setGatewayServiceId(String gatewayServiceId) {
            this.gatewayServiceId = gatewayServiceId;
            return this;
        }
        public String getGatewayServiceId() {
            return this.gatewayServiceId;
        }

        public HttpApiDeployConfigServiceConfigs setIntentCode(String intentCode) {
            this.intentCode = intentCode;
            return this;
        }
        public String getIntentCode() {
            return this.intentCode;
        }

        public HttpApiDeployConfigServiceConfigs setMatch(HttpApiBackendMatchConditions match) {
            this.match = match;
            return this;
        }
        public HttpApiBackendMatchConditions getMatch() {
            return this.match;
        }

        public HttpApiDeployConfigServiceConfigs setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public HttpApiDeployConfigServiceConfigs setModelNamePattern(String modelNamePattern) {
            this.modelNamePattern = modelNamePattern;
            return this;
        }
        public String getModelNamePattern() {
            return this.modelNamePattern;
        }

        public HttpApiDeployConfigServiceConfigs setMultiServiceRouteStrategy(String multiServiceRouteStrategy) {
            this.multiServiceRouteStrategy = multiServiceRouteStrategy;
            return this;
        }
        public String getMultiServiceRouteStrategy() {
            return this.multiServiceRouteStrategy;
        }

        public HttpApiDeployConfigServiceConfigs setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public HttpApiDeployConfigServiceConfigs setObservabilityRouteConfig(HttpApiDeployConfigServiceConfigsObservabilityRouteConfig observabilityRouteConfig) {
            this.observabilityRouteConfig = observabilityRouteConfig;
            return this;
        }
        public HttpApiDeployConfigServiceConfigsObservabilityRouteConfig getObservabilityRouteConfig() {
            return this.observabilityRouteConfig;
        }

        public HttpApiDeployConfigServiceConfigs setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public HttpApiDeployConfigServiceConfigs setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public HttpApiDeployConfigServiceConfigs setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

        public HttpApiDeployConfigServiceConfigs setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public HttpApiDeployConfigServiceConfigs setWeight(Long weight) {
            this.weight = weight;
            return this;
        }
        public Long getWeight() {
            return this.weight;
        }

    }

    public static class HttpApiDeployConfigSubDomains extends TeaModel {
        /**
         * <p>The domain ID.</p>
         * 
         * <strong>example:</strong>
         * <p>d-csmn42um******</p>
         */
        @NameInMap("domainId")
        public String domainId;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network type.</p>
         * 
         * <strong>example:</strong>
         * <p>Intranet</p>
         */
        @NameInMap("networkType")
        public String networkType;

        /**
         * <p>The protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static HttpApiDeployConfigSubDomains build(java.util.Map<String, ?> map) throws Exception {
            HttpApiDeployConfigSubDomains self = new HttpApiDeployConfigSubDomains();
            return TeaModel.build(map, self);
        }

        public HttpApiDeployConfigSubDomains setDomainId(String domainId) {
            this.domainId = domainId;
            return this;
        }
        public String getDomainId() {
            return this.domainId;
        }

        public HttpApiDeployConfigSubDomains setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public HttpApiDeployConfigSubDomains setNetworkType(String networkType) {
            this.networkType = networkType;
            return this;
        }
        public String getNetworkType() {
            return this.networkType;
        }

        public HttpApiDeployConfigSubDomains setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

}
