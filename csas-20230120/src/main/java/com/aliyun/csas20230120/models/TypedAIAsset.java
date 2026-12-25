// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.csas20230120.models;

import com.aliyun.tea.*;

public class TypedAIAsset extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>local_process</p>
     */
    @NameInMap("AccessType")
    public String accessType;

    /**
     * <strong>example:</strong>
     * <p>1234567890123456789</p>
     */
    @NameInMap("AgentId")
    public String agentId;

    /**
     * <strong>example:</strong>
     * <p>/home/example/.config/example-agent/config.json</p>
     */
    @NameInMap("ConfigPath")
    public String configPath;

    /**
     * <strong>example:</strong>
     * <p>读取并整理指定目录中的文档。</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <strong>example:</strong>
     * <p><a href="https://api.example.com/v1">https://api.example.com/v1</a></p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <strong>example:</strong>
     * <p>official</p>
     */
    @NameInMap("EndpointType")
    public String endpointType;

    /**
     * <strong>example:</strong>
     * <p>2026-10-16 10:30:00.000000</p>
     */
    @NameInMap("FirstSeen")
    public String firstSeen;

    /**
     * <strong>example:</strong>
     * <p>cli</p>
     */
    @NameInMap("Form")
    public String form;

    /**
     * <strong>example:</strong>
     * <p>1234567890123456789</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <strong>example:</strong>
     * <p>{&quot;macos_bundle_id&quot;:[&quot;com.example.agent&quot;],&quot;npm_package&quot;:[&quot;@example/agent-cli&quot;]}</p>
     */
    @NameInMap("IdentityIdentifiers")
    public TypedAIAssetIdentityIdentifiers identityIdentifiers;

    /**
     * <strong>example:</strong>
     * <p>/opt/example-agent</p>
     */
    @NameInMap("InstallPath")
    public String installPath;

    /**
     * <strong>example:</strong>
     * <p>sha256:70e28ce51d55863f2ac5bb81efcee54026ff9fdde9b52346c659f4e24017e7f6</p>
     */
    @NameInMap("InstanceLocalId")
    public String instanceLocalId;

    /**
     * <strong>example:</strong>
     * <p>2026-10-16 10:30:00.000000</p>
     */
    @NameInMap("LastCheckTime")
    public String lastCheckTime;

    /**
     * <strong>example:</strong>
     * <p>1234567890123456791</p>
     */
    @NameInMap("LastDetectTaskId")
    public String lastDetectTaskId;

    /**
     * <strong>example:</strong>
     * <p>2026-10-16 11:30:00.000000</p>
     */
    @NameInMap("LastSeen")
    public String lastSeen;

    /**
     * <strong>example:</strong>
     * <p>[&quot;model_call&quot;,&quot;tool_call&quot;]</p>
     */
    @NameInMap("MatchedRules")
    public java.util.List<String> matchedRules;

    /**
     * <strong>example:</strong>
     * <p>1234567890123456790</p>
     */
    @NameInMap("McpId")
    public String mcpId;

    /**
     * <strong>example:</strong>
     * <p>example_agent</p>
     */
    @NameInMap("ProductCode")
    public String productCode;

    /**
     * <strong>example:</strong>
     * <p>example_provider</p>
     */
    @NameInMap("ProviderId")
    public String providerId;

    /**
     * <strong>example:</strong>
     * <p>Example MCP</p>
     */
    @NameInMap("ProviderName")
    public String providerName;

    /**
     * <strong>example:</strong>
     * <p>示例模型服务商</p>
     */
    @NameInMap("ProviderNameCn")
    public String providerNameCn;

    /**
     * <strong>example:</strong>
     * <p>Example Model Provider</p>
     */
    @NameInMap("ProviderNameEn")
    public String providerNameEn;

    /**
     * <strong>example:</strong>
     * <p>mcp</p>
     */
    @NameInMap("ProviderType")
    public String providerType;

    /**
     * <strong>example:</strong>
     * <p>{&quot;model_call&quot;:[{&quot;source_path&quot;:&quot;/opt/example-agent/model.py&quot;}]}</p>
     */
    @NameInMap("RecognitionEvidence")
    public TypedAIAssetRecognitionEvidence recognitionEvidence;

    /**
     * <strong>example:</strong>
     * <p>identified</p>
     */
    @NameInMap("RecognitionStatus")
    public String recognitionStatus;

    /**
     * <strong>example:</strong>
     * <p>{&quot;highRiskCnt&quot;:1,&quot;mediumRiskCnt&quot;:0,&quot;lowRiskCnt&quot;:0}</p>
     */
    @NameInMap("RiskInfo")
    public TypedAIAssetRiskInfo riskInfo;

    /**
     * <strong>example:</strong>
     * <p>high</p>
     */
    @NameInMap("RiskLevel")
    public String riskLevel;

    /**
     * <strong>example:</strong>
     * <p>scan-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("ScanId")
    public String scanId;

    /**
     * <strong>example:</strong>
     * <p>unknown</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    /**
     * <strong>example:</strong>
     * <p>60d3292dd23fe7d2760d6a228123d1e4eb3d91bdb511089015e854d68ea9e460</p>
     */
    @NameInMap("StandardSha256")
    public String standardSha256;

    /**
     * <strong>example:</strong>
     * <p>stdio</p>
     */
    @NameInMap("Transport")
    public String transport;

    /**
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("Vendor")
    public Integer vendor;

    /**
     * <strong>example:</strong>
     * <p>1.2.3</p>
     */
    @NameInMap("Version")
    public String version;

    public static TypedAIAsset build(java.util.Map<String, ?> map) throws Exception {
        TypedAIAsset self = new TypedAIAsset();
        return TeaModel.build(map, self);
    }

    public TypedAIAsset setAccessType(String accessType) {
        this.accessType = accessType;
        return this;
    }
    public String getAccessType() {
        return this.accessType;
    }

    public TypedAIAsset setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public TypedAIAsset setConfigPath(String configPath) {
        this.configPath = configPath;
        return this;
    }
    public String getConfigPath() {
        return this.configPath;
    }

    public TypedAIAsset setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public TypedAIAsset setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public TypedAIAsset setEndpointType(String endpointType) {
        this.endpointType = endpointType;
        return this;
    }
    public String getEndpointType() {
        return this.endpointType;
    }

    public TypedAIAsset setFirstSeen(String firstSeen) {
        this.firstSeen = firstSeen;
        return this;
    }
    public String getFirstSeen() {
        return this.firstSeen;
    }

    public TypedAIAsset setForm(String form) {
        this.form = form;
        return this;
    }
    public String getForm() {
        return this.form;
    }

    public TypedAIAsset setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public TypedAIAsset setIdentityIdentifiers(TypedAIAssetIdentityIdentifiers identityIdentifiers) {
        this.identityIdentifiers = identityIdentifiers;
        return this;
    }
    public TypedAIAssetIdentityIdentifiers getIdentityIdentifiers() {
        return this.identityIdentifiers;
    }

    public TypedAIAsset setInstallPath(String installPath) {
        this.installPath = installPath;
        return this;
    }
    public String getInstallPath() {
        return this.installPath;
    }

    public TypedAIAsset setInstanceLocalId(String instanceLocalId) {
        this.instanceLocalId = instanceLocalId;
        return this;
    }
    public String getInstanceLocalId() {
        return this.instanceLocalId;
    }

    public TypedAIAsset setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
        return this;
    }
    public String getLastCheckTime() {
        return this.lastCheckTime;
    }

    public TypedAIAsset setLastDetectTaskId(String lastDetectTaskId) {
        this.lastDetectTaskId = lastDetectTaskId;
        return this;
    }
    public String getLastDetectTaskId() {
        return this.lastDetectTaskId;
    }

    public TypedAIAsset setLastSeen(String lastSeen) {
        this.lastSeen = lastSeen;
        return this;
    }
    public String getLastSeen() {
        return this.lastSeen;
    }

    public TypedAIAsset setMatchedRules(java.util.List<String> matchedRules) {
        this.matchedRules = matchedRules;
        return this;
    }
    public java.util.List<String> getMatchedRules() {
        return this.matchedRules;
    }

    public TypedAIAsset setMcpId(String mcpId) {
        this.mcpId = mcpId;
        return this;
    }
    public String getMcpId() {
        return this.mcpId;
    }

    public TypedAIAsset setProductCode(String productCode) {
        this.productCode = productCode;
        return this;
    }
    public String getProductCode() {
        return this.productCode;
    }

    public TypedAIAsset setProviderId(String providerId) {
        this.providerId = providerId;
        return this;
    }
    public String getProviderId() {
        return this.providerId;
    }

    public TypedAIAsset setProviderName(String providerName) {
        this.providerName = providerName;
        return this;
    }
    public String getProviderName() {
        return this.providerName;
    }

    public TypedAIAsset setProviderNameCn(String providerNameCn) {
        this.providerNameCn = providerNameCn;
        return this;
    }
    public String getProviderNameCn() {
        return this.providerNameCn;
    }

    public TypedAIAsset setProviderNameEn(String providerNameEn) {
        this.providerNameEn = providerNameEn;
        return this;
    }
    public String getProviderNameEn() {
        return this.providerNameEn;
    }

    public TypedAIAsset setProviderType(String providerType) {
        this.providerType = providerType;
        return this;
    }
    public String getProviderType() {
        return this.providerType;
    }

    public TypedAIAsset setRecognitionEvidence(TypedAIAssetRecognitionEvidence recognitionEvidence) {
        this.recognitionEvidence = recognitionEvidence;
        return this;
    }
    public TypedAIAssetRecognitionEvidence getRecognitionEvidence() {
        return this.recognitionEvidence;
    }

    public TypedAIAsset setRecognitionStatus(String recognitionStatus) {
        this.recognitionStatus = recognitionStatus;
        return this;
    }
    public String getRecognitionStatus() {
        return this.recognitionStatus;
    }

    public TypedAIAsset setRiskInfo(TypedAIAssetRiskInfo riskInfo) {
        this.riskInfo = riskInfo;
        return this;
    }
    public TypedAIAssetRiskInfo getRiskInfo() {
        return this.riskInfo;
    }

    public TypedAIAsset setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public String getRiskLevel() {
        return this.riskLevel;
    }

    public TypedAIAsset setScanId(String scanId) {
        this.scanId = scanId;
        return this;
    }
    public String getScanId() {
        return this.scanId;
    }

    public TypedAIAsset setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public TypedAIAsset setStandardSha256(String standardSha256) {
        this.standardSha256 = standardSha256;
        return this;
    }
    public String getStandardSha256() {
        return this.standardSha256;
    }

    public TypedAIAsset setTransport(String transport) {
        this.transport = transport;
        return this;
    }
    public String getTransport() {
        return this.transport;
    }

    public TypedAIAsset setVendor(Integer vendor) {
        this.vendor = vendor;
        return this;
    }
    public Integer getVendor() {
        return this.vendor;
    }

    public TypedAIAsset setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

    public static class TypedAIAssetIdentityIdentifiersPeProductIdentity extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>Example Corp</p>
         */
        @NameInMap("company_name")
        public String companyName;

        /**
         * <strong>example:</strong>
         * <p>Example Agent</p>
         */
        @NameInMap("product_name")
        public String productName;

        public static TypedAIAssetIdentityIdentifiersPeProductIdentity build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetIdentityIdentifiersPeProductIdentity self = new TypedAIAssetIdentityIdentifiersPeProductIdentity();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetIdentityIdentifiersPeProductIdentity setCompanyName(String companyName) {
            this.companyName = companyName;
            return this;
        }
        public String getCompanyName() {
            return this.companyName;
        }

        public TypedAIAssetIdentityIdentifiersPeProductIdentity setProductName(String productName) {
            this.productName = productName;
            return this;
        }
        public String getProductName() {
            return this.productName;
        }

    }

    public static class TypedAIAssetIdentityIdentifiersWindowsAppxIdentity extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>Example.Agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <strong>example:</strong>
         * <p>CN=Example Corp, O=Example Corp, C=US</p>
         */
        @NameInMap("publisher")
        public String publisher;

        public static TypedAIAssetIdentityIdentifiersWindowsAppxIdentity build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetIdentityIdentifiersWindowsAppxIdentity self = new TypedAIAssetIdentityIdentifiersWindowsAppxIdentity();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetIdentityIdentifiersWindowsAppxIdentity setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public TypedAIAssetIdentityIdentifiersWindowsAppxIdentity setPublisher(String publisher) {
            this.publisher = publisher;
            return this;
        }
        public String getPublisher() {
            return this.publisher;
        }

    }

    public static class TypedAIAssetIdentityIdentifiers extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>[&quot;Example Agent&quot;]</p>
         */
        @NameInMap("desktop_manifest_name")
        public java.util.List<String> desktopManifestName;

        /**
         * <strong>example:</strong>
         * <p>[&quot;com.example.agent.plugin&quot;]</p>
         */
        @NameInMap("jetbrains_plugin_id")
        public java.util.List<String> jetbrainsPluginId;

        /**
         * <strong>example:</strong>
         * <p>[&quot;com.example.agent&quot;]</p>
         */
        @NameInMap("macos_bundle_id")
        public java.util.List<String> macosBundleId;

        /**
         * <strong>example:</strong>
         * <p>[&quot;@example/agent-cli&quot;]</p>
         */
        @NameInMap("npm_package")
        public java.util.List<String> npmPackage;

        /**
         * <strong>example:</strong>
         * <p>[{&quot;product_name&quot;:&quot;Example Agent&quot;,&quot;company_name&quot;:&quot;Example Corp&quot;}]</p>
         */
        @NameInMap("pe_product_identity")
        public java.util.List<TypedAIAssetIdentityIdentifiersPeProductIdentity> peProductIdentity;

        /**
         * <strong>example:</strong>
         * <p>[&quot;example-agent-sdk&quot;]</p>
         */
        @NameInMap("pypi_package")
        public java.util.List<String> pypiPackage;

        /**
         * <strong>example:</strong>
         * <p>[&quot;example.agent-assistant&quot;]</p>
         */
        @NameInMap("vscode_extension_id")
        public java.util.List<String> vscodeExtensionId;

        /**
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;Example.Agent&quot;,&quot;publisher&quot;:&quot;CN=Example Corp, O=Example Corp, C=US&quot;}]</p>
         */
        @NameInMap("windows_appx_identity")
        public java.util.List<TypedAIAssetIdentityIdentifiersWindowsAppxIdentity> windowsAppxIdentity;

        /**
         * <strong>example:</strong>
         * <p>[&quot;Example.Agent_123456789abcd&quot;]</p>
         */
        @NameInMap("windows_package_family_name")
        public java.util.List<String> windowsPackageFamilyName;

        public static TypedAIAssetIdentityIdentifiers build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetIdentityIdentifiers self = new TypedAIAssetIdentityIdentifiers();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetIdentityIdentifiers setDesktopManifestName(java.util.List<String> desktopManifestName) {
            this.desktopManifestName = desktopManifestName;
            return this;
        }
        public java.util.List<String> getDesktopManifestName() {
            return this.desktopManifestName;
        }

        public TypedAIAssetIdentityIdentifiers setJetbrainsPluginId(java.util.List<String> jetbrainsPluginId) {
            this.jetbrainsPluginId = jetbrainsPluginId;
            return this;
        }
        public java.util.List<String> getJetbrainsPluginId() {
            return this.jetbrainsPluginId;
        }

        public TypedAIAssetIdentityIdentifiers setMacosBundleId(java.util.List<String> macosBundleId) {
            this.macosBundleId = macosBundleId;
            return this;
        }
        public java.util.List<String> getMacosBundleId() {
            return this.macosBundleId;
        }

        public TypedAIAssetIdentityIdentifiers setNpmPackage(java.util.List<String> npmPackage) {
            this.npmPackage = npmPackage;
            return this;
        }
        public java.util.List<String> getNpmPackage() {
            return this.npmPackage;
        }

        public TypedAIAssetIdentityIdentifiers setPeProductIdentity(java.util.List<TypedAIAssetIdentityIdentifiersPeProductIdentity> peProductIdentity) {
            this.peProductIdentity = peProductIdentity;
            return this;
        }
        public java.util.List<TypedAIAssetIdentityIdentifiersPeProductIdentity> getPeProductIdentity() {
            return this.peProductIdentity;
        }

        public TypedAIAssetIdentityIdentifiers setPypiPackage(java.util.List<String> pypiPackage) {
            this.pypiPackage = pypiPackage;
            return this;
        }
        public java.util.List<String> getPypiPackage() {
            return this.pypiPackage;
        }

        public TypedAIAssetIdentityIdentifiers setVscodeExtensionId(java.util.List<String> vscodeExtensionId) {
            this.vscodeExtensionId = vscodeExtensionId;
            return this;
        }
        public java.util.List<String> getVscodeExtensionId() {
            return this.vscodeExtensionId;
        }

        public TypedAIAssetIdentityIdentifiers setWindowsAppxIdentity(java.util.List<TypedAIAssetIdentityIdentifiersWindowsAppxIdentity> windowsAppxIdentity) {
            this.windowsAppxIdentity = windowsAppxIdentity;
            return this;
        }
        public java.util.List<TypedAIAssetIdentityIdentifiersWindowsAppxIdentity> getWindowsAppxIdentity() {
            return this.windowsAppxIdentity;
        }

        public TypedAIAssetIdentityIdentifiers setWindowsPackageFamilyName(java.util.List<String> windowsPackageFamilyName) {
            this.windowsPackageFamilyName = windowsPackageFamilyName;
            return this;
        }
        public java.util.List<String> getWindowsPackageFamilyName() {
            return this.windowsPackageFamilyName;
        }

    }

    public static class TypedAIAssetRecognitionEvidenceAgentDeclaration extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>An AI agent that plans tasks and uses configured tools.</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <strong>example:</strong>
         * <p>/opt/example-agent/package.json</p>
         */
        @NameInMap("source_path")
        public String sourcePath;

        public static TypedAIAssetRecognitionEvidenceAgentDeclaration build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRecognitionEvidenceAgentDeclaration self = new TypedAIAssetRecognitionEvidenceAgentDeclaration();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRecognitionEvidenceAgentDeclaration setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public TypedAIAssetRecognitionEvidenceAgentDeclaration setSourcePath(String sourcePath) {
            this.sourcePath = sourcePath;
            return this;
        }
        public String getSourcePath() {
            return this.sourcePath;
        }

    }

    public static class TypedAIAssetRecognitionEvidenceAutonomousExecution extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>An AI agent that plans tasks and uses configured tools.</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <strong>example:</strong>
         * <p>/opt/example-agent/package.json</p>
         */
        @NameInMap("source_path")
        public String sourcePath;

        public static TypedAIAssetRecognitionEvidenceAutonomousExecution build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRecognitionEvidenceAutonomousExecution self = new TypedAIAssetRecognitionEvidenceAutonomousExecution();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRecognitionEvidenceAutonomousExecution setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public TypedAIAssetRecognitionEvidenceAutonomousExecution setSourcePath(String sourcePath) {
            this.sourcePath = sourcePath;
            return this;
        }
        public String getSourcePath() {
            return this.sourcePath;
        }

    }

    public static class TypedAIAssetRecognitionEvidenceModelCall extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>An AI agent that plans tasks and uses configured tools.</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <strong>example:</strong>
         * <p>/opt/example-agent/package.json</p>
         */
        @NameInMap("source_path")
        public String sourcePath;

        public static TypedAIAssetRecognitionEvidenceModelCall build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRecognitionEvidenceModelCall self = new TypedAIAssetRecognitionEvidenceModelCall();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRecognitionEvidenceModelCall setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public TypedAIAssetRecognitionEvidenceModelCall setSourcePath(String sourcePath) {
            this.sourcePath = sourcePath;
            return this;
        }
        public String getSourcePath() {
            return this.sourcePath;
        }

    }

    public static class TypedAIAssetRecognitionEvidenceStateManagement extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>An AI agent that plans tasks and uses configured tools.</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <strong>example:</strong>
         * <p>/opt/example-agent/package.json</p>
         */
        @NameInMap("source_path")
        public String sourcePath;

        public static TypedAIAssetRecognitionEvidenceStateManagement build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRecognitionEvidenceStateManagement self = new TypedAIAssetRecognitionEvidenceStateManagement();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRecognitionEvidenceStateManagement setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public TypedAIAssetRecognitionEvidenceStateManagement setSourcePath(String sourcePath) {
            this.sourcePath = sourcePath;
            return this;
        }
        public String getSourcePath() {
            return this.sourcePath;
        }

    }

    public static class TypedAIAssetRecognitionEvidenceToolCall extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>An AI agent that plans tasks and uses configured tools.</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <strong>example:</strong>
         * <p>/opt/example-agent/package.json</p>
         */
        @NameInMap("source_path")
        public String sourcePath;

        public static TypedAIAssetRecognitionEvidenceToolCall build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRecognitionEvidenceToolCall self = new TypedAIAssetRecognitionEvidenceToolCall();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRecognitionEvidenceToolCall setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public TypedAIAssetRecognitionEvidenceToolCall setSourcePath(String sourcePath) {
            this.sourcePath = sourcePath;
            return this;
        }
        public String getSourcePath() {
            return this.sourcePath;
        }

    }

    public static class TypedAIAssetRecognitionEvidence extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>[{&quot;source_path&quot;:&quot;/opt/example-agent/package.json&quot;,&quot;content&quot;:&quot;An AI agent that plans tasks and uses configured tools.&quot;}]</p>
         */
        @NameInMap("agent_declaration")
        public java.util.List<TypedAIAssetRecognitionEvidenceAgentDeclaration> agentDeclaration;

        /**
         * <strong>example:</strong>
         * <p>[{&quot;source_path&quot;:&quot;/opt/example-agent/agent.py&quot;}]</p>
         */
        @NameInMap("autonomous_execution")
        public java.util.List<TypedAIAssetRecognitionEvidenceAutonomousExecution> autonomousExecution;

        /**
         * <strong>example:</strong>
         * <p>[{&quot;source_path&quot;:&quot;/opt/example-agent/model.py&quot;}]</p>
         */
        @NameInMap("model_call")
        public java.util.List<TypedAIAssetRecognitionEvidenceModelCall> modelCall;

        /**
         * <strong>example:</strong>
         * <p>[{&quot;source_path&quot;:&quot;/opt/example-agent/session.py&quot;}]</p>
         */
        @NameInMap("state_management")
        public java.util.List<TypedAIAssetRecognitionEvidenceStateManagement> stateManagement;

        /**
         * <strong>example:</strong>
         * <p>[{&quot;source_path&quot;:&quot;/opt/example-agent/tools.py&quot;}]</p>
         */
        @NameInMap("tool_call")
        public java.util.List<TypedAIAssetRecognitionEvidenceToolCall> toolCall;

        public static TypedAIAssetRecognitionEvidence build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRecognitionEvidence self = new TypedAIAssetRecognitionEvidence();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRecognitionEvidence setAgentDeclaration(java.util.List<TypedAIAssetRecognitionEvidenceAgentDeclaration> agentDeclaration) {
            this.agentDeclaration = agentDeclaration;
            return this;
        }
        public java.util.List<TypedAIAssetRecognitionEvidenceAgentDeclaration> getAgentDeclaration() {
            return this.agentDeclaration;
        }

        public TypedAIAssetRecognitionEvidence setAutonomousExecution(java.util.List<TypedAIAssetRecognitionEvidenceAutonomousExecution> autonomousExecution) {
            this.autonomousExecution = autonomousExecution;
            return this;
        }
        public java.util.List<TypedAIAssetRecognitionEvidenceAutonomousExecution> getAutonomousExecution() {
            return this.autonomousExecution;
        }

        public TypedAIAssetRecognitionEvidence setModelCall(java.util.List<TypedAIAssetRecognitionEvidenceModelCall> modelCall) {
            this.modelCall = modelCall;
            return this;
        }
        public java.util.List<TypedAIAssetRecognitionEvidenceModelCall> getModelCall() {
            return this.modelCall;
        }

        public TypedAIAssetRecognitionEvidence setStateManagement(java.util.List<TypedAIAssetRecognitionEvidenceStateManagement> stateManagement) {
            this.stateManagement = stateManagement;
            return this;
        }
        public java.util.List<TypedAIAssetRecognitionEvidenceStateManagement> getStateManagement() {
            return this.stateManagement;
        }

        public TypedAIAssetRecognitionEvidence setToolCall(java.util.List<TypedAIAssetRecognitionEvidenceToolCall> toolCall) {
            this.toolCall = toolCall;
            return this;
        }
        public java.util.List<TypedAIAssetRecognitionEvidenceToolCall> getToolCall() {
            return this.toolCall;
        }

    }

    public static class TypedAIAssetRiskInfo extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("highRiskCnt")
        public Long highRiskCnt;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("lowRiskCnt")
        public Long lowRiskCnt;

        /**
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("mediumRiskCnt")
        public Long mediumRiskCnt;

        public static TypedAIAssetRiskInfo build(java.util.Map<String, ?> map) throws Exception {
            TypedAIAssetRiskInfo self = new TypedAIAssetRiskInfo();
            return TeaModel.build(map, self);
        }

        public TypedAIAssetRiskInfo setHighRiskCnt(Long highRiskCnt) {
            this.highRiskCnt = highRiskCnt;
            return this;
        }
        public Long getHighRiskCnt() {
            return this.highRiskCnt;
        }

        public TypedAIAssetRiskInfo setLowRiskCnt(Long lowRiskCnt) {
            this.lowRiskCnt = lowRiskCnt;
            return this;
        }
        public Long getLowRiskCnt() {
            return this.lowRiskCnt;
        }

        public TypedAIAssetRiskInfo setMediumRiskCnt(Long mediumRiskCnt) {
            this.mediumRiskCnt = mediumRiskCnt;
            return this;
        }
        public Long getMediumRiskCnt() {
            return this.mediumRiskCnt;
        }

    }

}
