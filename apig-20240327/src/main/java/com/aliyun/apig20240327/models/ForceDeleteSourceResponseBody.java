// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ForceDeleteSourceResponseBody extends TeaModel {
    /**
     * <p>The business status code. Ok is returned when the request is successful. When the preview is successful, you must also check data.blocker.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The impact preview for a force delete. This field is empty when the confirmation is successful.</p>
     */
    @NameInMap("data")
    public ForceDeleteSourceResponseBodyData data;

    /**
     * <p>The error message returned when the request fails. This field can be omitted when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>preview the current impact and confirm it before force deleting the ACK source.</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A28C95D0-073A-4E5E-A601-82283F4DB922</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ForceDeleteSourceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ForceDeleteSourceResponseBody self = new ForceDeleteSourceResponseBody();
        return TeaModel.build(map, self);
    }

    public ForceDeleteSourceResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ForceDeleteSourceResponseBody setData(ForceDeleteSourceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ForceDeleteSourceResponseBodyData getData() {
        return this.data;
    }

    public ForceDeleteSourceResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ForceDeleteSourceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ForceDeleteSourceResponseBodyDataRemainingSources extends TeaModel {
        /**
         * <p>The ID of the ACK cluster to which the target service source belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>c00000000000000000000000000000001</p>
         */
        @NameInMap("clusterId")
        public String clusterId;

        /**
         * <p>The name of the target ACK service source in the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>ack-source-a</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The ID of the target ACK service source.</p>
         * 
         * <strong>example:</strong>
         * <p>src-dc000000000000000001</p>
         */
        @NameInMap("sourceId")
        public String sourceId;

        public static ForceDeleteSourceResponseBodyDataRemainingSources build(java.util.Map<String, ?> map) throws Exception {
            ForceDeleteSourceResponseBodyDataRemainingSources self = new ForceDeleteSourceResponseBodyDataRemainingSources();
            return TeaModel.build(map, self);
        }

        public ForceDeleteSourceResponseBodyDataRemainingSources setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public ForceDeleteSourceResponseBodyDataRemainingSources setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ForceDeleteSourceResponseBodyDataRemainingSources setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

    }

    public static class ForceDeleteSourceResponseBodyDataRoutes extends TeaModel {
        /**
         * <p>The deployment status. Valid values: NotDeployed, Deploying, Deployed, and DeployFailed.</p>
         * 
         * <strong>example:</strong>
         * <p>Deployed</p>
         */
        @NameInMap("deployStatus")
        public String deployStatus;

        /**
         * <p>The ID of the environment where the route resides. This field is not returned when kind is GatewayRoute.</p>
         * 
         * <strong>example:</strong>
         * <p>env-xxx</p>
         */
        @NameInMap("environmentId")
        public String environmentId;

        /**
         * <p>The ID of the HTTP API to which the route belongs. This field is not returned when kind is GatewayRoute.</p>
         * 
         * <strong>example:</strong>
         * <p>api-xxx</p>
         */
        @NameInMap("httpApiId")
        public String httpApiId;

        /**
         * <p>The route type. Valid values: GatewayRoute, HttpApiRoute, HttpApiOperation, and HttpApiEnvironment.</p>
         * 
         * <strong>example:</strong>
         * <p>GatewayRoute</p>
         */
        @NameInMap("kind")
        public String kind;

        /**
         * <p>The name of the affected route.</p>
         * 
         * <strong>example:</strong>
         * <p>httpbin</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The ID of the affected route or HTTP API published route. The specific type is indicated by the kind field.</p>
         * 
         * <strong>example:</strong>
         * <p>gr-dc000000000000000001</p>
         */
        @NameInMap("routeId")
        public String routeId;

        /**
         * <p>The list of IDs of the affected services referenced by the route.</p>
         */
        @NameInMap("serviceIds")
        public java.util.List<String> serviceIds;

        public static ForceDeleteSourceResponseBodyDataRoutes build(java.util.Map<String, ?> map) throws Exception {
            ForceDeleteSourceResponseBodyDataRoutes self = new ForceDeleteSourceResponseBodyDataRoutes();
            return TeaModel.build(map, self);
        }

        public ForceDeleteSourceResponseBodyDataRoutes setDeployStatus(String deployStatus) {
            this.deployStatus = deployStatus;
            return this;
        }
        public String getDeployStatus() {
            return this.deployStatus;
        }

        public ForceDeleteSourceResponseBodyDataRoutes setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

        public ForceDeleteSourceResponseBodyDataRoutes setHttpApiId(String httpApiId) {
            this.httpApiId = httpApiId;
            return this;
        }
        public String getHttpApiId() {
            return this.httpApiId;
        }

        public ForceDeleteSourceResponseBodyDataRoutes setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public ForceDeleteSourceResponseBodyDataRoutes setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ForceDeleteSourceResponseBodyDataRoutes setRouteId(String routeId) {
            this.routeId = routeId;
            return this;
        }
        public String getRouteId() {
            return this.routeId;
        }

        public ForceDeleteSourceResponseBodyDataRoutes setServiceIds(java.util.List<String> serviceIds) {
            this.serviceIds = serviceIds;
            return this;
        }
        public java.util.List<String> getServiceIds() {
            return this.serviceIds;
        }

    }

    public static class ForceDeleteSourceResponseBodyDataServicesPorts extends TeaModel {
        /**
         * <p>The name of the service port, such as http.</p>
         * 
         * <strong>example:</strong>
         * <p>http</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The port number listened to by the service.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The service protocol. Valid values: HTTP, HTTPS, TCP, UDP, GRPC, and DUBBO.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        public static ForceDeleteSourceResponseBodyDataServicesPorts build(java.util.Map<String, ?> map) throws Exception {
            ForceDeleteSourceResponseBodyDataServicesPorts self = new ForceDeleteSourceResponseBodyDataServicesPorts();
            return TeaModel.build(map, self);
        }

        public ForceDeleteSourceResponseBodyDataServicesPorts setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ForceDeleteSourceResponseBodyDataServicesPorts setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public ForceDeleteSourceResponseBodyDataServicesPorts setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

    }

    public static class ForceDeleteSourceResponseBodyDataServices extends TeaModel {
        /**
         * <p>The name of the Kubernetes service.</p>
         * 
         * <strong>example:</strong>
         * <p>httpbin</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The namespace of the Kubernetes service.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The list of ports listened to by the service.</p>
         */
        @NameInMap("ports")
        public java.util.List<ForceDeleteSourceResponseBodyDataServicesPorts> ports;

        /**
         * <p>Indicates whether a reference to the target source is recorded. A value of false indicates that the service may be affected.</p>
         */
        @NameInMap("referencesSource")
        public Boolean referencesSource;

        /**
         * <p>The ID of the gateway service, which corresponds to the affected service to be verified.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-dc000000000000000001</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        public static ForceDeleteSourceResponseBodyDataServices build(java.util.Map<String, ?> map) throws Exception {
            ForceDeleteSourceResponseBodyDataServices self = new ForceDeleteSourceResponseBodyDataServices();
            return TeaModel.build(map, self);
        }

        public ForceDeleteSourceResponseBodyDataServices setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ForceDeleteSourceResponseBodyDataServices setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public ForceDeleteSourceResponseBodyDataServices setPorts(java.util.List<ForceDeleteSourceResponseBodyDataServicesPorts> ports) {
            this.ports = ports;
            return this;
        }
        public java.util.List<ForceDeleteSourceResponseBodyDataServicesPorts> getPorts() {
            return this.ports;
        }

        public ForceDeleteSourceResponseBodyDataServices setReferencesSource(Boolean referencesSource) {
            this.referencesSource = referencesSource;
            return this;
        }
        public Boolean getReferencesSource() {
            return this.referencesSource;
        }

        public ForceDeleteSourceResponseBodyDataServices setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

    }

    public static class ForceDeleteSourceResponseBodyDataSource extends TeaModel {
        /**
         * <p>The ID of the ACK cluster to which the target service source belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>c00000000000000000000000000000001</p>
         */
        @NameInMap("clusterId")
        public String clusterId;

        /**
         * <p>The name of the target ACK service source in the gateway.</p>
         * 
         * <strong>example:</strong>
         * <p>ack-source-a</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The ID of the target ACK service source.</p>
         * 
         * <strong>example:</strong>
         * <p>src-dc000000000000000001</p>
         */
        @NameInMap("sourceId")
        public String sourceId;

        public static ForceDeleteSourceResponseBodyDataSource build(java.util.Map<String, ?> map) throws Exception {
            ForceDeleteSourceResponseBodyDataSource self = new ForceDeleteSourceResponseBodyDataSource();
            return TeaModel.build(map, self);
        }

        public ForceDeleteSourceResponseBodyDataSource setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public ForceDeleteSourceResponseBodyDataSource setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ForceDeleteSourceResponseBodyDataSource setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

    }

    public static class ForceDeleteSourceResponseBodyData extends TeaModel {
        /**
         * <p>The business reason that prevents a force delete. The confirmation token is not returned when a blocker exists.</p>
         * 
         * <strong>example:</strong>
         * <p>LastMountedACKSource</p>
         */
        @NameInMap("blocker")
        public String blocker;

        /**
         * <p>The short-lived confirmation token for the user, source, and impact list.</p>
         * 
         * <strong>example:</strong>
         * <p>Zm9yY2UgZGVsZXRlIGRvY3VtZW50YXRpb24gdG9rZW4</p>
         */
        @NameInMap("confirmationToken")
        public String confirmationToken;

        /**
         * <p>Other mounted ACK sources on the same gateway. A maximum of one item is returned for each cluster. You must verify whether these clusters can provide services with the same name, namespace, and port, and whether the backend instances are available.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;sourceId&quot;:&quot;src-dc000000000000000002&quot;,&quot;name&quot;:&quot;ack-source-b&quot;,&quot;clusterId&quot;:&quot;c00000000000000000000000000000002&quot;}]</p>
         */
        @NameInMap("remainingSources")
        public java.util.List<ForceDeleteSourceResponseBodyDataRemainingSources> remainingSources;

        /**
         * <p>The routes or HTTP API publishing environments that reference the affected services, including saved or published backend references. The serviceIds field lists the IDs of the associated affected services.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;routeId&quot;:&quot;gr-dc000000000000000001&quot;,&quot;name&quot;:&quot;httpbin&quot;,&quot;kind&quot;:&quot;GatewayRoute&quot;,&quot;serviceIds&quot;:[&quot;svc-dc000000000000000001&quot;]}]</p>
         */
        @NameInMap("routes")
        public java.util.List<ForceDeleteSourceResponseBodyDataRoutes> routes;

        /**
         * <p>The gateway services to be verified, including services that have recorded references to the target source and Kubernetes services that may be affected in the same gateway. The referencesSource field indicates whether a reference to the target source is recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;serviceId&quot;:&quot;svc-dc000000000000000001&quot;,&quot;name&quot;:&quot;httpbin&quot;,&quot;namespace&quot;:&quot;default&quot;,&quot;ports&quot;:[{&quot;name&quot;:&quot;http&quot;,&quot;port&quot;:80,&quot;protocol&quot;:&quot;HTTP&quot;}],&quot;referencesSource&quot;:true}]</p>
         */
        @NameInMap("services")
        public java.util.List<ForceDeleteSourceResponseBodyDataServices> services;

        /**
         * <p>The target ACK source.</p>
         */
        @NameInMap("source")
        public ForceDeleteSourceResponseBodyDataSource source;

        /**
         * <p>The traffic interruption risks and the items to be verified by the user.</p>
         * 
         * <strong>example:</strong>
         * <p>The gateway services and routes will be retained. Verify the remaining ACK clusters provide Services with the same names, namespaces, and ports and have available backends. Affected routes may lose traffic or return 503.</p>
         */
        @NameInMap("warning")
        public String warning;

        public static ForceDeleteSourceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ForceDeleteSourceResponseBodyData self = new ForceDeleteSourceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ForceDeleteSourceResponseBodyData setBlocker(String blocker) {
            this.blocker = blocker;
            return this;
        }
        public String getBlocker() {
            return this.blocker;
        }

        public ForceDeleteSourceResponseBodyData setConfirmationToken(String confirmationToken) {
            this.confirmationToken = confirmationToken;
            return this;
        }
        public String getConfirmationToken() {
            return this.confirmationToken;
        }

        public ForceDeleteSourceResponseBodyData setRemainingSources(java.util.List<ForceDeleteSourceResponseBodyDataRemainingSources> remainingSources) {
            this.remainingSources = remainingSources;
            return this;
        }
        public java.util.List<ForceDeleteSourceResponseBodyDataRemainingSources> getRemainingSources() {
            return this.remainingSources;
        }

        public ForceDeleteSourceResponseBodyData setRoutes(java.util.List<ForceDeleteSourceResponseBodyDataRoutes> routes) {
            this.routes = routes;
            return this;
        }
        public java.util.List<ForceDeleteSourceResponseBodyDataRoutes> getRoutes() {
            return this.routes;
        }

        public ForceDeleteSourceResponseBodyData setServices(java.util.List<ForceDeleteSourceResponseBodyDataServices> services) {
            this.services = services;
            return this;
        }
        public java.util.List<ForceDeleteSourceResponseBodyDataServices> getServices() {
            return this.services;
        }

        public ForceDeleteSourceResponseBodyData setSource(ForceDeleteSourceResponseBodyDataSource source) {
            this.source = source;
            return this;
        }
        public ForceDeleteSourceResponseBodyDataSource getSource() {
            return this.source;
        }

        public ForceDeleteSourceResponseBodyData setWarning(String warning) {
            this.warning = warning;
            return this;
        }
        public String getWarning() {
            return this.warning;
        }

    }

}
