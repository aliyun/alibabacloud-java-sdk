// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class DetectHttpApiConflictsRequest extends TeaModel {
    /**
     * <p>The conflict detection configuration before a REST API is published. When checking the current version, you can use gatewayId to specify the target gateway.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gatewayId&quot;:&quot;gw-cr68g1dlhtgm31f***&quot;}</p>
     */
    @NameInMap("restApiConfig")
    public DetectHttpApiConflictsRequestRestApiConfig restApiConfig;

    /**
     * <p>The ID of the route to be checked. Specify this parameter when checking an HTTP or WebSocket route. The route must belong to the API specified by the httpApiId path parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>hr-cr82undlhtgrlejg***</p>
     */
    @NameInMap("routeId")
    public String routeId;

    public static DetectHttpApiConflictsRequest build(java.util.Map<String, ?> map) throws Exception {
        DetectHttpApiConflictsRequest self = new DetectHttpApiConflictsRequest();
        return TeaModel.build(map, self);
    }

    public DetectHttpApiConflictsRequest setRestApiConfig(DetectHttpApiConflictsRequestRestApiConfig restApiConfig) {
        this.restApiConfig = restApiConfig;
        return this;
    }
    public DetectHttpApiConflictsRequestRestApiConfig getRestApiConfig() {
        return this.restApiConfig;
    }

    public DetectHttpApiConflictsRequest setRouteId(String routeId) {
        this.routeId = routeId;
        return this;
    }
    public String getRouteId() {
        return this.routeId;
    }

    public static class DetectHttpApiConflictsRequestRestApiConfigServiceConfigs extends TeaModel {
        /**
         * <p>The matching condition used to select the backend when traffic is distributed based on request content. For example, <code>{&quot;default&quot;:true}</code> indicates that this backend is used when no other conditions are met.</p>
         */
        @NameInMap("match")
        public HttpApiBackendMatchConditions match;

        /**
         * <p>The port number of the backend service. Omit this parameter when the service uses a dynamic port.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The protocol used to access the backend service. Valid values: HTTP and HTTPS.</p>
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
         * <p>The version identifier of the backend service.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The weight of the service when traffic is distributed by ratio. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        @NameInMap("weight")
        public Integer weight;

        public static DetectHttpApiConflictsRequestRestApiConfigServiceConfigs build(java.util.Map<String, ?> map) throws Exception {
            DetectHttpApiConflictsRequestRestApiConfigServiceConfigs self = new DetectHttpApiConflictsRequestRestApiConfigServiceConfigs();
            return TeaModel.build(map, self);
        }

        public DetectHttpApiConflictsRequestRestApiConfigServiceConfigs setMatch(HttpApiBackendMatchConditions match) {
            this.match = match;
            return this;
        }
        public HttpApiBackendMatchConditions getMatch() {
            return this.match;
        }

        public DetectHttpApiConflictsRequestRestApiConfigServiceConfigs setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public DetectHttpApiConflictsRequestRestApiConfigServiceConfigs setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public DetectHttpApiConflictsRequestRestApiConfigServiceConfigs setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

        public DetectHttpApiConflictsRequestRestApiConfigServiceConfigs setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public DetectHttpApiConflictsRequestRestApiConfigServiceConfigs setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class DetectHttpApiConflictsRequestRestApiConfig extends TeaModel {
        /**
         * <p>The backend service scenario. For example, SingleService indicates a single service. Route conflict dry runs are performed based on route matching rules. You do not need to pass the backend service scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>SingleService</p>
         */
        @NameInMap("backendScene")
        public String backendScene;

        /**
         * <p>The list of custom domain name IDs. When using gatewayId for a dry run, you can omit this field. The server reads the domain name configuration saved for the API in the target environment.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;d-cr62ts5lhtglnum***&quot;]</p>
         */
        @NameInMap("customDomainIds")
        public java.util.List<String> customDomainIds;

        /**
         * <p>The environment ID. When checking the current version, use gatewayId to locate the default environment of the gateway. Specifying only this environmentId cannot locate the detection target.</p>
         * 
         * <strong>example:</strong>
         * <p>env-cquqsollhtg***</p>
         */
        @NameInMap("environmentId")
        public String environmentId;

        /**
         * <p>The ID of the target gateway instance. If only the gateway ID is provided, the server uses the only valid default environment of the gateway. If the default environment cannot be found or multiple default environments exist, the request fails.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-cr68g1dlhtgm31f***</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>The list of backend service configurations. You do not need to specify this list for a conflict dry run, and the backend services of the API are not modified through this list.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;serviceId&quot;:&quot;svc-cr6pk4tlhtgm58e***&quot;,&quot;protocol&quot;:&quot;HTTP&quot;,&quot;port&quot;:8080,&quot;match&quot;:{&quot;default&quot;:true}}]</p>
         */
        @NameInMap("serviceConfigs")
        public java.util.List<DetectHttpApiConflictsRequestRestApiConfigServiceConfigs> serviceConfigs;

        public static DetectHttpApiConflictsRequestRestApiConfig build(java.util.Map<String, ?> map) throws Exception {
            DetectHttpApiConflictsRequestRestApiConfig self = new DetectHttpApiConflictsRequestRestApiConfig();
            return TeaModel.build(map, self);
        }

        public DetectHttpApiConflictsRequestRestApiConfig setBackendScene(String backendScene) {
            this.backendScene = backendScene;
            return this;
        }
        public String getBackendScene() {
            return this.backendScene;
        }

        public DetectHttpApiConflictsRequestRestApiConfig setCustomDomainIds(java.util.List<String> customDomainIds) {
            this.customDomainIds = customDomainIds;
            return this;
        }
        public java.util.List<String> getCustomDomainIds() {
            return this.customDomainIds;
        }

        public DetectHttpApiConflictsRequestRestApiConfig setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public DetectHttpApiConflictsRequestRestApiConfig setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public DetectHttpApiConflictsRequestRestApiConfig setServiceConfigs(java.util.List<DetectHttpApiConflictsRequestRestApiConfigServiceConfigs> serviceConfigs) {
            this.serviceConfigs = serviceConfigs;
            return this;
        }
        public java.util.List<DetectHttpApiConflictsRequestRestApiConfigServiceConfigs> getServiceConfigs() {
            return this.serviceConfigs;
        }

    }

}
