// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ModelApiApiInfo extends TeaModel {
    /**
     * <p>The collection of agent protocols for the model API.</p>
     */
    @NameInMap("agentProtocols")
    public java.util.List<String> agentProtocols;

    /**
     * <p>The API base path.</p>
     * 
     * <strong>example:</strong>
     * <p>/v1</p>
     */
    @NameInMap("basePath")
    public String basePath;

    /**
     * <p>The read-only association identifier for creation requests. Returned only within approximately 24 hours after the first persistence upon successful authentication and when uniquely associated with the same instance. Omitted for historical, expired, or ambiguous cases. Do not use this to determine whether publishing or authorization succeeded, and it does not replace idempotent creation records.</p>
     * 
     * <strong>example:</strong>
     * <p>b1907ca4-952c-4c5f-8d1f-0aa6ae339c96</p>
     */
    @NameInMap("creationClientToken")
    public String creationClientToken;

    /**
     * <p>The read-only and optional deletion status of the new model API. Deleting indicates that the deletion request is accepted but not yet completed. DeleteFailed indicates that the background deletion failed, and you can retry the DeleteModelApi operation with the original clientToken. This field is not returned for normal publishing and historical offlining. The absence of this field does not indicate that the deletion is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>Deleting</p>
     */
    @NameInMap("deleteStatus")
    public String deleteStatus;

    /**
     * <p>The publication status of the API operation.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;example-scope&quot;:{&quot;deployedCnt&quot;:1,&quot;cnt&quot;:1}}</p>
     */
    @NameInMap("deployCntMap")
    public java.util.Map<String, ModelApiApiInfoDeployCntMapValue> deployCntMap;

    /**
     * <p>The read-only reason for publishing or deletion failure.</p>
     * 
     * <strong>example:</strong>
     * <p>The model configuration is unavailable</p>
     */
    @NameInMap("deployErrorMessage")
    public String deployErrorMessage;

    /**
     * <p>The API description.</p>
     * 
     * <strong>example:</strong>
     * <p>Model API for business integration</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The selected domain IDs.</p>
     */
    @NameInMap("domainIds")
    public java.util.List<String> domainIds;

    /**
     * <p>The read-only domain name details and default domain name flag.</p>
     */
    @NameInMap("domainInfos")
    public java.util.List<ModelApiDomainInfo> domainInfos;

    /**
     * <p>Specifies whether to enable authentication.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("enableAuth")
    public Boolean enableAuth;

    /**
     * <p>The read-only default environment ID of the bound instance.</p>
     * 
     * <strong>example:</strong>
     * <p>env-d00000000000000000000</p>
     */
    @NameInMap("environmentId")
    public String environmentId;

    /**
     * <p>The ID of the gateway instance to which the API belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-d00000000000000000000</p>
     */
    @NameInMap("gatewayId")
    public String gatewayId;

    /**
     * <p>The read-only information of the bound instance.</p>
     */
    @NameInMap("gatewayInfo")
    public GatewayInfo gatewayInfo;

    /**
     * <p>The model API ID.</p>
     * 
     * <strong>example:</strong>
     * <p>api-xxx</p>
     */
    @NameInMap("httpApiId")
    public String httpApiId;

    /**
     * <p>The HTTP ingress API information.</p>
     */
    @NameInMap("ingressInfo")
    public ModelApiApiInfoIngressInfo ingressInfo;

    /**
     * <p>The public selection information of the model API.</p>
     */
    @NameInMap("modelApiInfo")
    public ModelApiApiInfoModelApiInfo modelApiInfo;

    /**
     * <p>The read-only runtime diagnostics information of the model card, derived from the original markers of the deployment configuration. This is used only for the readability and diagnosability of abnormal drafts.</p>
     */
    @NameInMap("modelCardRuntimeDiagnostics")
    public java.util.List<ModelApiApiInfoModelCardRuntimeDiagnostics> modelCardRuntimeDiagnostics;

    /**
     * <p>The model category of the model API.</p>
     * 
     * <strong>example:</strong>
     * <p>Text</p>
     */
    @NameInMap("modelCategory")
    public String modelCategory;

    /**
     * <p>The API name.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The inline configurations for AI request logs and AI security protection.</p>
     */
    @NameInMap("policyConfigs")
    public java.util.List<ModelApiPolicyConfig> policyConfigs;

    /**
     * <p>The list of API protocols.</p>
     */
    @NameInMap("protocols")
    public java.util.List<String> protocols;

    /**
     * <p>The read-only collection of successfully published path-specific executable models. This collection is empty when the snapshot is missing and does not represent consumer permissions.</p>
     */
    @NameInMap("publishedEndpoints")
    public java.util.List<ModelApiApiInfoPublishedEndpoints> publishedEndpoints;

    /**
     * <p>The read-only execution rules of the most recent successful publishing. Fallback order is not inferred when historical evidence is missing.</p>
     */
    @NameInMap("publishedExecution")
    public ModelApiApiInfoPublishedExecution publishedExecution;

    /**
     * <p>The resource group ID.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-xxx</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The publishing status on the bound instance. In the new version, Undeploying indicates that deletion is in progress, and UndeployFailed indicates that deletion failed. Refer to deleteStatus to determine whether the operation is a deletion.</p>
     * 
     * <strong>example:</strong>
     * <p>Deployed</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The API type.</p>
     * 
     * <strong>example:</strong>
     * <p>LLM</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The API versioning information.</p>
     */
    @NameInMap("versionInfo")
    public HttpApiVersionInfo versionInfo;

    public static ModelApiApiInfo build(java.util.Map<String, ?> map) throws Exception {
        ModelApiApiInfo self = new ModelApiApiInfo();
        return TeaModel.build(map, self);
    }

    public ModelApiApiInfo setAgentProtocols(java.util.List<String> agentProtocols) {
        this.agentProtocols = agentProtocols;
        return this;
    }
    public java.util.List<String> getAgentProtocols() {
        return this.agentProtocols;
    }

    public ModelApiApiInfo setBasePath(String basePath) {
        this.basePath = basePath;
        return this;
    }
    public String getBasePath() {
        return this.basePath;
    }

    public ModelApiApiInfo setCreationClientToken(String creationClientToken) {
        this.creationClientToken = creationClientToken;
        return this;
    }
    public String getCreationClientToken() {
        return this.creationClientToken;
    }

    public ModelApiApiInfo setDeleteStatus(String deleteStatus) {
        this.deleteStatus = deleteStatus;
        return this;
    }
    public String getDeleteStatus() {
        return this.deleteStatus;
    }

    public ModelApiApiInfo setDeployCntMap(java.util.Map<String, ModelApiApiInfoDeployCntMapValue> deployCntMap) {
        this.deployCntMap = deployCntMap;
        return this;
    }
    public java.util.Map<String, ModelApiApiInfoDeployCntMapValue> getDeployCntMap() {
        return this.deployCntMap;
    }

    public ModelApiApiInfo setDeployErrorMessage(String deployErrorMessage) {
        this.deployErrorMessage = deployErrorMessage;
        return this;
    }
    public String getDeployErrorMessage() {
        return this.deployErrorMessage;
    }

    public ModelApiApiInfo setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModelApiApiInfo setDomainIds(java.util.List<String> domainIds) {
        this.domainIds = domainIds;
        return this;
    }
    public java.util.List<String> getDomainIds() {
        return this.domainIds;
    }

    public ModelApiApiInfo setDomainInfos(java.util.List<ModelApiDomainInfo> domainInfos) {
        this.domainInfos = domainInfos;
        return this;
    }
    public java.util.List<ModelApiDomainInfo> getDomainInfos() {
        return this.domainInfos;
    }

    public ModelApiApiInfo setEnableAuth(Boolean enableAuth) {
        this.enableAuth = enableAuth;
        return this;
    }
    public Boolean getEnableAuth() {
        return this.enableAuth;
    }

    public ModelApiApiInfo setEnvironmentId(String environmentId) {
        this.environmentId = environmentId;
        return this;
    }
    public String getEnvironmentId() {
        return this.environmentId;
    }

    public ModelApiApiInfo setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ModelApiApiInfo setGatewayInfo(GatewayInfo gatewayInfo) {
        this.gatewayInfo = gatewayInfo;
        return this;
    }
    public GatewayInfo getGatewayInfo() {
        return this.gatewayInfo;
    }

    public ModelApiApiInfo setHttpApiId(String httpApiId) {
        this.httpApiId = httpApiId;
        return this;
    }
    public String getHttpApiId() {
        return this.httpApiId;
    }

    public ModelApiApiInfo setIngressInfo(ModelApiApiInfoIngressInfo ingressInfo) {
        this.ingressInfo = ingressInfo;
        return this;
    }
    public ModelApiApiInfoIngressInfo getIngressInfo() {
        return this.ingressInfo;
    }

    public ModelApiApiInfo setModelApiInfo(ModelApiApiInfoModelApiInfo modelApiInfo) {
        this.modelApiInfo = modelApiInfo;
        return this;
    }
    public ModelApiApiInfoModelApiInfo getModelApiInfo() {
        return this.modelApiInfo;
    }

    public ModelApiApiInfo setModelCardRuntimeDiagnostics(java.util.List<ModelApiApiInfoModelCardRuntimeDiagnostics> modelCardRuntimeDiagnostics) {
        this.modelCardRuntimeDiagnostics = modelCardRuntimeDiagnostics;
        return this;
    }
    public java.util.List<ModelApiApiInfoModelCardRuntimeDiagnostics> getModelCardRuntimeDiagnostics() {
        return this.modelCardRuntimeDiagnostics;
    }

    public ModelApiApiInfo setModelCategory(String modelCategory) {
        this.modelCategory = modelCategory;
        return this;
    }
    public String getModelCategory() {
        return this.modelCategory;
    }

    public ModelApiApiInfo setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModelApiApiInfo setPolicyConfigs(java.util.List<ModelApiPolicyConfig> policyConfigs) {
        this.policyConfigs = policyConfigs;
        return this;
    }
    public java.util.List<ModelApiPolicyConfig> getPolicyConfigs() {
        return this.policyConfigs;
    }

    public ModelApiApiInfo setProtocols(java.util.List<String> protocols) {
        this.protocols = protocols;
        return this;
    }
    public java.util.List<String> getProtocols() {
        return this.protocols;
    }

    public ModelApiApiInfo setPublishedEndpoints(java.util.List<ModelApiApiInfoPublishedEndpoints> publishedEndpoints) {
        this.publishedEndpoints = publishedEndpoints;
        return this;
    }
    public java.util.List<ModelApiApiInfoPublishedEndpoints> getPublishedEndpoints() {
        return this.publishedEndpoints;
    }

    public ModelApiApiInfo setPublishedExecution(ModelApiApiInfoPublishedExecution publishedExecution) {
        this.publishedExecution = publishedExecution;
        return this;
    }
    public ModelApiApiInfoPublishedExecution getPublishedExecution() {
        return this.publishedExecution;
    }

    public ModelApiApiInfo setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public ModelApiApiInfo setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ModelApiApiInfo setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public ModelApiApiInfo setVersionInfo(HttpApiVersionInfo versionInfo) {
        this.versionInfo = versionInfo;
        return this;
    }
    public HttpApiVersionInfo getVersionInfo() {
        return this.versionInfo;
    }

    public static class ModelApiApiInfoIngressInfoEnvironmentInfo extends TeaModel {
        /**
         * <p>The environment ID.</p>
         * 
         * <strong>example:</strong>
         * <p>env-d00000000000000000000</p>
         */
        @NameInMap("environmentId")
        public String environmentId;

        public static ModelApiApiInfoIngressInfoEnvironmentInfo build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoIngressInfoEnvironmentInfo self = new ModelApiApiInfoIngressInfoEnvironmentInfo();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoIngressInfoEnvironmentInfo setEnvironmentId(String environmentId) {
            this.environmentId = environmentId;
            return this;
        }
        public String getEnvironmentId() {
            return this.environmentId;
        }

    }

    public static class ModelApiApiInfoIngressInfoK8sClusterInfo extends TeaModel {
        /**
         * <p>The cluster ID.</p>
         * 
         * <strong>example:</strong>
         * <p>c00000000000000000000000000000001</p>
         */
        @NameInMap("clusterId")
        public String clusterId;

        public static ModelApiApiInfoIngressInfoK8sClusterInfo build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoIngressInfoK8sClusterInfo self = new ModelApiApiInfoIngressInfoK8sClusterInfo();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoIngressInfoK8sClusterInfo setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

    }

    public static class ModelApiApiInfoIngressInfo extends TeaModel {
        /**
         * <p>The environment context.</p>
         */
        @NameInMap("environmentInfo")
        public ModelApiApiInfoIngressInfoEnvironmentInfo environmentInfo;

        /**
         * <p>The ingress class to listen on.</p>
         * 
         * <strong>example:</strong>
         * <p>apig</p>
         */
        @NameInMap("ingressClass")
        public String ingressClass;

        /**
         * <p>The Kubernetes cluster information.</p>
         */
        @NameInMap("k8sClusterInfo")
        public ModelApiApiInfoIngressInfoK8sClusterInfo k8sClusterInfo;

        /**
         * <p>Specifies whether to update the IP address in the ingress status.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overrideIngressIp")
        public Boolean overrideIngressIp;

        /**
         * <p>The source ID.</p>
         * 
         * <strong>example:</strong>
         * <p>src-d00000000000000000000</p>
         */
        @NameInMap("sourceId")
        public String sourceId;

        /**
         * <p>The namespace to watch.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("watchNamespace")
        public String watchNamespace;

        public static ModelApiApiInfoIngressInfo build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoIngressInfo self = new ModelApiApiInfoIngressInfo();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoIngressInfo setEnvironmentInfo(ModelApiApiInfoIngressInfoEnvironmentInfo environmentInfo) {
            this.environmentInfo = environmentInfo;
            return this;
        }
        public ModelApiApiInfoIngressInfoEnvironmentInfo getEnvironmentInfo() {
            return this.environmentInfo;
        }

        public ModelApiApiInfoIngressInfo setIngressClass(String ingressClass) {
            this.ingressClass = ingressClass;
            return this;
        }
        public String getIngressClass() {
            return this.ingressClass;
        }

        public ModelApiApiInfoIngressInfo setK8sClusterInfo(ModelApiApiInfoIngressInfoK8sClusterInfo k8sClusterInfo) {
            this.k8sClusterInfo = k8sClusterInfo;
            return this;
        }
        public ModelApiApiInfoIngressInfoK8sClusterInfo getK8sClusterInfo() {
            return this.k8sClusterInfo;
        }

        public ModelApiApiInfoIngressInfo setOverrideIngressIp(Boolean overrideIngressIp) {
            this.overrideIngressIp = overrideIngressIp;
            return this;
        }
        public Boolean getOverrideIngressIp() {
            return this.overrideIngressIp;
        }

        public ModelApiApiInfoIngressInfo setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public ModelApiApiInfoIngressInfo setWatchNamespace(String watchNamespace) {
            this.watchNamespace = watchNamespace;
            return this;
        }
        public String getWatchNamespace() {
            return this.watchNamespace;
        }

    }

    public static class ModelApiApiInfoModelApiInfoResolvedModelSelection extends TeaModel {
        /**
         * <p>Specifies whether the group expansion collection of the current configuration is completely read. The value is true and the array is empty for a completely empty group. The value is false for missing, illegal groups, or read failures. This does not represent the online publication or consumer permission status.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("complete")
        public Boolean complete;

        /**
         * <p>The model identities publicly selected in the current configuration, stably sorted and deduplicated. Logical models retain their own IDs and do not include fallback-only targets or underlying execution cards of logical models. This is an empty array when complete is false, which cannot be interpreted as zero models.</p>
         */
        @NameInMap("modelCardIds")
        public java.util.List<String> modelCardIds;

        public static ModelApiApiInfoModelApiInfoResolvedModelSelection build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoModelApiInfoResolvedModelSelection self = new ModelApiApiInfoModelApiInfoResolvedModelSelection();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoModelApiInfoResolvedModelSelection setComplete(Boolean complete) {
            this.complete = complete;
            return this;
        }
        public Boolean getComplete() {
            return this.complete;
        }

        public ModelApiApiInfoModelApiInfoResolvedModelSelection setModelCardIds(java.util.List<String> modelCardIds) {
            this.modelCardIds = modelCardIds;
            return this;
        }
        public java.util.List<String> getModelCardIds() {
            return this.modelCardIds;
        }

    }

    public static class ModelApiApiInfoModelApiInfo extends TeaModel {
        /**
         * <p>The save state of the direct supply fallback. A value of false indicates that it is disabled. This only reflects the saved configuration and does not indicate successful publication or activation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("directSupplyFallbackEnabled")
        public Boolean directSupplyFallbackEnabled;

        /**
         * <p>The model exposure mode. Only SELECTED is supported in the first phase.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECTED</p>
         */
        @NameInMap("exposureMode")
        public String exposureMode;

        /**
         * <p>The model selection configuration.</p>
         */
        @NameInMap("modelSelection")
        public ModelSelection modelSelection;

        /**
         * <p>The read-only collection of public models in the current configuration. The edit source of modelSelection is retained, and the successful online collection is still subject to publishedEndpoints.</p>
         */
        @NameInMap("resolvedModelSelection")
        public ModelApiApiInfoModelApiInfoResolvedModelSelection resolvedModelSelection;

        /**
         * <p>The routing mode. Only Direct is supported in the first phase.</p>
         * 
         * <strong>example:</strong>
         * <p>Direct</p>
         */
        @NameInMap("routingMode")
        public String routingMode;

        public static ModelApiApiInfoModelApiInfo build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoModelApiInfo self = new ModelApiApiInfoModelApiInfo();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoModelApiInfo setDirectSupplyFallbackEnabled(Boolean directSupplyFallbackEnabled) {
            this.directSupplyFallbackEnabled = directSupplyFallbackEnabled;
            return this;
        }
        public Boolean getDirectSupplyFallbackEnabled() {
            return this.directSupplyFallbackEnabled;
        }

        public ModelApiApiInfoModelApiInfo setExposureMode(String exposureMode) {
            this.exposureMode = exposureMode;
            return this;
        }
        public String getExposureMode() {
            return this.exposureMode;
        }

        public ModelApiApiInfoModelApiInfo setModelSelection(ModelSelection modelSelection) {
            this.modelSelection = modelSelection;
            return this;
        }
        public ModelSelection getModelSelection() {
            return this.modelSelection;
        }

        public ModelApiApiInfoModelApiInfo setResolvedModelSelection(ModelApiApiInfoModelApiInfoResolvedModelSelection resolvedModelSelection) {
            this.resolvedModelSelection = resolvedModelSelection;
            return this;
        }
        public ModelApiApiInfoModelApiInfoResolvedModelSelection getResolvedModelSelection() {
            return this.resolvedModelSelection;
        }

        public ModelApiApiInfoModelApiInfo setRoutingMode(String routingMode) {
            this.routingMode = routingMode;
            return this;
        }
        public String getRoutingMode() {
            return this.routingMode;
        }

    }

    public static class ModelApiApiInfoModelCardRuntimeDiagnostics extends TeaModel {
        /**
         * <p>The index of the corresponding deployment configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("deployConfigIndex")
        public Integer deployConfigIndex;

        /**
         * <p>The gateway instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>gw-d00000000000000000000</p>
         */
        @NameInMap("gatewayId")
        public String gatewayId;

        /**
         * <p>Specifies whether the marker of the deployment configuration is an invalid configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("invalidConfiguration")
        public Boolean invalidConfiguration;

        /**
         * <p>The list of invalidity reasons.</p>
         */
        @NameInMap("reasons")
        public java.util.List<String> reasons;

        public static ModelApiApiInfoModelCardRuntimeDiagnostics build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoModelCardRuntimeDiagnostics self = new ModelApiApiInfoModelCardRuntimeDiagnostics();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoModelCardRuntimeDiagnostics setDeployConfigIndex(Integer deployConfigIndex) {
            this.deployConfigIndex = deployConfigIndex;
            return this;
        }
        public Integer getDeployConfigIndex() {
            return this.deployConfigIndex;
        }

        public ModelApiApiInfoModelCardRuntimeDiagnostics setGatewayId(String gatewayId) {
            this.gatewayId = gatewayId;
            return this;
        }
        public String getGatewayId() {
            return this.gatewayId;
        }

        public ModelApiApiInfoModelCardRuntimeDiagnostics setInvalidConfiguration(Boolean invalidConfiguration) {
            this.invalidConfiguration = invalidConfiguration;
            return this;
        }
        public Boolean getInvalidConfiguration() {
            return this.invalidConfiguration;
        }

        public ModelApiApiInfoModelCardRuntimeDiagnostics setReasons(java.util.List<String> reasons) {
            this.reasons = reasons;
            return this;
        }
        public java.util.List<String> getReasons() {
            return this.reasons;
        }

    }

    public static class ModelApiApiInfoPublishedEndpoints extends TeaModel {
        /**
         * <p>The name of the successfully published built-in endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>model-responses</p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The collection of executable ModelCard IDs successfully published for the path.</p>
         */
        @NameInMap("modelCardIds")
        public java.util.List<String> modelCardIds;

        public static ModelApiApiInfoPublishedEndpoints build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedEndpoints self = new ModelApiApiInfoPublishedEndpoints();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedEndpoints setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ModelApiApiInfoPublishedEndpoints setModelCardIds(java.util.List<String> modelCardIds) {
            this.modelCardIds = modelCardIds;
            return this;
        }
        public java.util.List<String> getModelCardIds() {
            return this.modelCardIds;
        }

    }

    public static class ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks extends TeaModel {
        /**
         * <p>The target path, which is set to /v1/chat/completions only when converting new Messages.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("convertTo")
        public String convertTo;

        /**
         * <p>The display name of the target.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The invocation mode of the last successful publication. Valid values: native, convert. Omitted for legacy targets.</p>
         * 
         * <strong>example:</strong>
         * <p>convert</p>
         */
        @NameInMap("protocolMode")
        public String protocolMode;

        /**
         * <p>The source of the fallback target. Valid values: Explicit, Logical, or Platform.</p>
         * 
         * <strong>example:</strong>
         * <p>Explicit</p>
         */
        @NameInMap("source")
        public String source;

        public static ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks self = new ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks setConvertTo(String convertTo) {
            this.convertTo = convertTo;
            return this;
        }
        public String getConvertTo() {
            return this.convertTo;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks setProtocolMode(String protocolMode) {
            this.protocolMode = protocolMode;
            return this;
        }
        public String getProtocolMode() {
            return this.protocolMode;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

    }

    public static class ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets extends TeaModel {
        /**
         * <p>The target path, which is set to /v1/chat/completions only when converting new Messages.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("convertTo")
        public String convertTo;

        /**
         * <p>The display name of the target.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The invocation mode of the last successful publication. Valid values: native, convert. Omitted for legacy targets.</p>
         * 
         * <strong>example:</strong>
         * <p>convert</p>
         */
        @NameInMap("protocolMode")
        public String protocolMode;

        /**
         * <p>The Auto slot.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("slot")
        public String slot;

        /**
         * <p>The weight of the positive weight target.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        @NameInMap("weight")
        public Integer weight;

        public static ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets self = new ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets setConvertTo(String convertTo) {
            this.convertTo = convertTo;
            return this;
        }
        public String getConvertTo() {
            return this.convertTo;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets setProtocolMode(String protocolMode) {
            this.protocolMode = protocolMode;
            return this;
        }
        public String getProtocolMode() {
            return this.protocolMode;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets setSlot(String slot) {
            this.slot = slot;
            return this;
        }
        public String getSlot() {
            return this.slot;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets setWeight(Integer weight) {
            this.weight = weight;
            return this;
        }
        public Integer getWeight() {
            return this.weight;
        }

    }

    public static class ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons extends TeaModel {
        /**
         * <p>The reason code. Valid values: NotConfigured, BackupFiltered, PrimaryUnavailable, or PolicyUnsupported.</p>
         * 
         * <strong>example:</strong>
         * <p>BackupFiltered</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The display name of the filtered fallback.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-plus</p>
         */
        @NameInMap("name")
        public String name;

        public static ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons self = new ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class ModelApiApiInfoPublishedExecutionEndpointsEntries extends TeaModel {
        /**
         * <p>The platform tail status. Valid values: Disabled, Unsupported, Appended, or Deduplicated.</p>
         * 
         * <strong>example:</strong>
         * <p>Appended</p>
         */
        @NameInMap("directSupply")
        public String directSupply;

        /**
         * <p>The public platform tier selected in the last successful publication.</p>
         * 
         * <strong>example:</strong>
         * <p>aigw/pro</p>
         */
        @NameInMap("directSupplyModel")
        public String directSupplyModel;

        /**
         * <p>The fallback targets ordered by attempt sequence. The platform tail is deduplicated based on existing execution rules.</p>
         */
        @NameInMap("fallbacks")
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks> fallbacks;

        /**
         * <p>The ID of the selected entry model. Do not use this to infer consumer permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-d00000000000000000000</p>
         */
        @NameInMap("modelCardId")
        public String modelCardId;

        /**
         * <p>The display name of the entry model.</p>
         * 
         * <strong>example:</strong>
         * <p>my-model</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The entry policy. Valid values: Direct, Mapping, Weighted, or Auto.</p>
         * 
         * <strong>example:</strong>
         * <p>Direct</p>
         */
        @NameInMap("policy")
        public String policy;

        /**
         * <p>The primary targets or policy candidates, which do not represent the actual hit result of a specific request.</p>
         */
        @NameInMap("primaryTargets")
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets> primaryTargets;

        /**
         * <p>The reasons for being inactive or unconfigured.</p>
         */
        @NameInMap("reasons")
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons> reasons;

        public static ModelApiApiInfoPublishedExecutionEndpointsEntries build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedExecutionEndpointsEntries self = new ModelApiApiInfoPublishedExecutionEndpointsEntries();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setDirectSupply(String directSupply) {
            this.directSupply = directSupply;
            return this;
        }
        public String getDirectSupply() {
            return this.directSupply;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setDirectSupplyModel(String directSupplyModel) {
            this.directSupplyModel = directSupplyModel;
            return this;
        }
        public String getDirectSupplyModel() {
            return this.directSupplyModel;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setFallbacks(java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks> fallbacks) {
            this.fallbacks = fallbacks;
            return this;
        }
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesFallbacks> getFallbacks() {
            return this.fallbacks;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setModelCardId(String modelCardId) {
            this.modelCardId = modelCardId;
            return this;
        }
        public String getModelCardId() {
            return this.modelCardId;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setPrimaryTargets(java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets> primaryTargets) {
            this.primaryTargets = primaryTargets;
            return this;
        }
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesPrimaryTargets> getPrimaryTargets() {
            return this.primaryTargets;
        }

        public ModelApiApiInfoPublishedExecutionEndpointsEntries setReasons(java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons> reasons) {
            this.reasons = reasons;
            return this;
        }
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntriesReasons> getReasons() {
            return this.reasons;
        }

    }

    public static class ModelApiApiInfoPublishedExecutionEndpoints extends TeaModel {
        /**
         * <p>The endpoint type. Valid values: standard and passthrough.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("deliveryMode")
        public String deliveryMode;

        /**
         * <p>The name of the built-in endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>create-chat-completion</p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The entry models and exclusions under the endpoint.</p>
         */
        @NameInMap("entries")
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntries> entries;

        public static ModelApiApiInfoPublishedExecutionEndpoints build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedExecutionEndpoints self = new ModelApiApiInfoPublishedExecutionEndpoints();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedExecutionEndpoints setDeliveryMode(String deliveryMode) {
            this.deliveryMode = deliveryMode;
            return this;
        }
        public String getDeliveryMode() {
            return this.deliveryMode;
        }

        public ModelApiApiInfoPublishedExecutionEndpoints setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ModelApiApiInfoPublishedExecutionEndpoints setEntries(java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntries> entries) {
            this.entries = entries;
            return this;
        }
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpointsEntries> getEntries() {
            return this.entries;
        }

    }

    public static class ModelApiApiInfoPublishedExecution extends TeaModel {
        /**
         * <p>The published endpoints.</p>
         */
        @NameInMap("endpoints")
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpoints> endpoints;

        /**
         * <p>The availability status of the most recent successful publishing result. Valid values: Available, NeverPublished, Offline, and Unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        @NameInMap("state")
        public String state;

        public static ModelApiApiInfoPublishedExecution build(java.util.Map<String, ?> map) throws Exception {
            ModelApiApiInfoPublishedExecution self = new ModelApiApiInfoPublishedExecution();
            return TeaModel.build(map, self);
        }

        public ModelApiApiInfoPublishedExecution setEndpoints(java.util.List<ModelApiApiInfoPublishedExecutionEndpoints> endpoints) {
            this.endpoints = endpoints;
            return this;
        }
        public java.util.List<ModelApiApiInfoPublishedExecutionEndpoints> getEndpoints() {
            return this.endpoints;
        }

        public ModelApiApiInfoPublishedExecution setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

}
