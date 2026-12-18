// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class UpdateHttpApiRouteRequest extends TeaModel {
    /**
     * <p>The backend service configurations of the route.</p>
     */
    @NameInMap("backendConfig")
    public UpdateHttpApiRouteRequestBackendConfig backendConfig;

    /**
     * <p>The description of the route.</p>
     * 
     * <strong>example:</strong>
     * <p>Product center service route</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The current ExtProc service selection for fixed DFP routes. Only mounted routes can be edited. This parameter cannot be submitted together with backendConfig, mcpRouteConfig, or policyConfigs.</p>
     */
    @NameInMap("dfpConfig")
    public UpdateHttpApiRouteRequestDfpConfig dfpConfig;

    /**
     * <p>The list of domain name IDs bound to the route.</p>
     */
    @NameInMap("domainIds")
    public java.util.List<String> domainIds;

    /**
     * <p>The deprecated ID of the release environment. Use gatewayId to verify or maintain route ownership. This parameter is retained for compatibility with legacy calls. If only the environment ID is specified and it belongs to another gateway, the historical explicit rebinding semantics are still applied.</p>
     * 
     * <strong>example:</strong>
     * <p>env-cquqsollhtgid***</p>
     */
    @NameInMap("environmentId")
    @Deprecated
    public String environmentId;

    /**
     * <p>The conditional update version of the route policy. This parameter is optional. If it is not specified, compatibility with legacy calls is maintained. If you specify the policyRevision returned by GetHttpApiRoute and the policy has changed, Conflict.RoutePolicyChanged is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>4f53cda18c2baa0c0354bb5f9a3ecbe5ed12ab4d8e11ba873c2f11161202b945</p>
     */
    @NameInMap("expectedPolicyRevision")
    public String expectedPolicyRevision;

    /**
     * <p>The ID of the gateway. This parameter replaces the deprecated environment ID to verify the gateway to which the route belongs. If the gateway ID does not match the gateway to which the route record belongs, the request is rejected. If the environment ID is omitted, the route ownership remains unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-xxx</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The match rules of the route.</p>
     */
    @NameInMap("match")
    public HttpRouteMatch match;

    /**
     * <p>The MCP route configuration.</p>
     */
    @NameInMap("mcpRouteConfig")
    public UpdateHttpApiRouteRequestMcpRouteConfig mcpRouteConfig;

    /**
     * <p>The route-level policy configurations.</p>
     */
    @NameInMap("policyConfigs")
    public java.util.List<HttpApiPolicyConfigs> policyConfigs;

    public static UpdateHttpApiRouteRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateHttpApiRouteRequest self = new UpdateHttpApiRouteRequest();
        return TeaModel.build(map, self);
    }

    public UpdateHttpApiRouteRequest setBackendConfig(UpdateHttpApiRouteRequestBackendConfig backendConfig) {
        this.backendConfig = backendConfig;
        return this;
    }
    public UpdateHttpApiRouteRequestBackendConfig getBackendConfig() {
        return this.backendConfig;
    }

    public UpdateHttpApiRouteRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateHttpApiRouteRequest setDfpConfig(UpdateHttpApiRouteRequestDfpConfig dfpConfig) {
        this.dfpConfig = dfpConfig;
        return this;
    }
    public UpdateHttpApiRouteRequestDfpConfig getDfpConfig() {
        return this.dfpConfig;
    }

    public UpdateHttpApiRouteRequest setDomainIds(java.util.List<String> domainIds) {
        this.domainIds = domainIds;
        return this;
    }
    public java.util.List<String> getDomainIds() {
        return this.domainIds;
    }

    @Deprecated
    public UpdateHttpApiRouteRequest setEnvironmentId(String environmentId) {
        this.environmentId = environmentId;
        return this;
    }
    public String getEnvironmentId() {
        return this.environmentId;
    }

    public UpdateHttpApiRouteRequest setExpectedPolicyRevision(String expectedPolicyRevision) {
        this.expectedPolicyRevision = expectedPolicyRevision;
        return this;
    }
    public String getExpectedPolicyRevision() {
        return this.expectedPolicyRevision;
    }

    public UpdateHttpApiRouteRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public UpdateHttpApiRouteRequest setMatch(HttpRouteMatch match) {
        this.match = match;
        return this;
    }
    public HttpRouteMatch getMatch() {
        return this.match;
    }

    public UpdateHttpApiRouteRequest setMcpRouteConfig(UpdateHttpApiRouteRequestMcpRouteConfig mcpRouteConfig) {
        this.mcpRouteConfig = mcpRouteConfig;
        return this;
    }
    public UpdateHttpApiRouteRequestMcpRouteConfig getMcpRouteConfig() {
        return this.mcpRouteConfig;
    }

    public UpdateHttpApiRouteRequest setPolicyConfigs(java.util.List<HttpApiPolicyConfigs> policyConfigs) {
        this.policyConfigs = policyConfigs;
        return this;
    }
    public java.util.List<HttpApiPolicyConfigs> getPolicyConfigs() {
        return this.policyConfigs;
    }

    public static class UpdateHttpApiRouteRequestBackendConfigServices extends TeaModel {
        /**
         * <p>The group of the service. This is used for HTTP-to-Dubbo conversion scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>DEFAULT_GROUP</p>
         */
        @NameInMap("groupName")
        public String groupName;

        /**
         * <p>The HTTP-to-Dubbo protocol conversion configuration. This is only supported for SingleService MSE_NACOS DUBBO backends of HTTP APIs.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;dubboServiceName&quot;:&quot;com.alibaba.nacos.example.dubbo.service.DemoService&quot;,&quot;dubboServiceVersion&quot;:&quot;1.0.0&quot;,&quot;dubboServiceGroup&quot;:&quot;DEV&quot;,&quot;methodMapList&quot;:[{&quot;dubboMethodName&quot;:&quot;sayName&quot;,&quot;httpMethod&quot;:&quot;ALL_GET&quot;,&quot;methodPath&quot;:&quot;/dubbo/sayName&quot;,&quot;passThroughAllHeaders&quot;:&quot;PASS_ALL&quot;}]}</p>
         */
        @NameInMap("httpDubboTranscoder")
        public HttpDubboTranscoder httpDubboTranscoder;

        /**
         * <p>The name of the target model. This field is shared by multiple existing model backend scenarios. The specific routing or model rewriting semantics are determined by backendConfig.scene. This field is required for the SemanticRouter scenario. If this field is not specified for the AiAutoRouter scenario, the default model of the AI service is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The namespace of the service. This is used for HTTP-to-Dubbo conversion scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The service port. Do not specify this parameter for dynamic ports.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The service protocol:</p>
         * <ul>
         * <li>HTTP.</li>
         * <li>HTTPS.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The ID of the backend service.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-cr6pk4tlhtgm58e***</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        /**
         * <p>The source type of the service. MSE_NACOS is used for HTTP-to-Dubbo conversion scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>MSE_NACOS</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The version of the backend service, such as v1.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The percentage value of the traffic ratio.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        @NameInMap("weight")
        public Integer weight;

        public static UpdateHttpApiRouteRequestBackendConfigServices build(java.util.Map<String, ?> map) throws Exception {
            UpdateHttpApiRouteRequestBackendConfigServices self = new UpdateHttpApiRouteRequestBackendConfigServices();
            return TeaModel.build(map, self);
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setGroupName(String groupName) {
            this.groupName = groupName;
            return this;
        }
        public String getGroupName() {
            return this.groupName;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setHttpDubboTranscoder(HttpDubboTranscoder httpDubboTranscoder) {
            this.httpDubboTranscoder = httpDubboTranscoder;
            return this;
        }
        public HttpDubboTranscoder getHttpDubboTranscoder() {
            return this.httpDubboTranscoder;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public UpdateHttpApiRouteRequestBackendConfigServices setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class UpdateHttpApiRouteRequestBackendConfig extends TeaModel {
        /**
         * <p>The backend service scenario, such as SingleService.</p>
         * 
         * <strong>example:</strong>
         * <p>SingleService</p>
         */
        @NameInMap("scene")
        public String scene;

        /**
         * <p>The list of backend services for the route.</p>
         */
        @NameInMap("services")
        public java.util.List<UpdateHttpApiRouteRequestBackendConfigServices> services;

        public static UpdateHttpApiRouteRequestBackendConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateHttpApiRouteRequestBackendConfig self = new UpdateHttpApiRouteRequestBackendConfig();
            return TeaModel.build(map, self);
        }

        public UpdateHttpApiRouteRequestBackendConfig setScene(String scene) {
            this.scene = scene;
            return this;
        }
        public String getScene() {
            return this.scene;
        }

        public UpdateHttpApiRouteRequestBackendConfig setServices(java.util.List<UpdateHttpApiRouteRequestBackendConfigServices> services) {
            this.services = services;
            return this;
        }
        public java.util.List<UpdateHttpApiRouteRequestBackendConfigServices> getServices() {
            return this.services;
        }

    }

    public static class UpdateHttpApiRouteRequestDfpConfig extends TeaModel {
        /**
         * <p>The ID of the ExtProc service mounted to the current route. When you update a fixed DFP route, this value must be consistent with the existing service. Service switching is not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-cr8k0udlhtgt80sh7png</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        public static UpdateHttpApiRouteRequestDfpConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateHttpApiRouteRequestDfpConfig self = new UpdateHttpApiRouteRequestDfpConfig();
            return TeaModel.build(map, self);
        }

        public UpdateHttpApiRouteRequestDfpConfig setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

    }

    public static class UpdateHttpApiRouteRequestMcpRouteConfig extends TeaModel {
        /**
         * <p>The exposed URI path.</p>
         * 
         * <strong>example:</strong>
         * <p>/mcp/chat</p>
         */
        @NameInMap("exposedUriPath")
        public String exposedUriPath;

        /**
         * <p>Specifies whether to enable MCP statistics.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("mcpStatisticsEnable")
        public Boolean mcpStatisticsEnable;

        /**
         * <p>The MCP routing protocol, such as SSE.</p>
         * 
         * <strong>example:</strong>
         * <p>SSE</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static UpdateHttpApiRouteRequestMcpRouteConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateHttpApiRouteRequestMcpRouteConfig self = new UpdateHttpApiRouteRequestMcpRouteConfig();
            return TeaModel.build(map, self);
        }

        public UpdateHttpApiRouteRequestMcpRouteConfig setExposedUriPath(String exposedUriPath) {
            this.exposedUriPath = exposedUriPath;
            return this;
        }
        public String getExposedUriPath() {
            return this.exposedUriPath;
        }

        public UpdateHttpApiRouteRequestMcpRouteConfig setMcpStatisticsEnable(Boolean mcpStatisticsEnable) {
            this.mcpStatisticsEnable = mcpStatisticsEnable;
            return this;
        }
        public Boolean getMcpStatisticsEnable() {
            return this.mcpStatisticsEnable;
        }

        public UpdateHttpApiRouteRequestMcpRouteConfig setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

}
