// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateMcpResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("data")
    public CreateMcpResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response message.</p>
     * 
     * <strong>example:</strong>
     * <p>Request processed successfully</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-47A8-90AB-CDEF12345678</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static CreateMcpResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateMcpResponseBody self = new CreateMcpResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateMcpResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateMcpResponseBody setData(CreateMcpResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateMcpResponseBodyData getData() {
        return this.data;
    }

    public CreateMcpResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateMcpResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateMcpResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateMcpResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools extends TeaModel {
        /**
         * <p>Required for virtual MCP. The definition digest obtained from the ListMcpTools operation or validation result of the source MCP. The client passes this value back as-is without calculating it. This value is used only as a baseline for manual update validation and does not freeze the runtime schema.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("expectedDigest")
        public String expectedDigest;

        /**
         * <p>Required for virtual MCP. The name of the source tool.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        public static CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools self = new CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools setExpectedDigest(String expectedDigest) {
            this.expectedDigest = expectedDigest;
            return this;
        }
        public String getExpectedDigest() {
            return this.expectedDigest;
        }

        public CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class CreateMcpResponseBodyDataAppliedVirtualConfigSources extends TeaModel {
        /**
         * <p>Required for virtual MCP. The ID of the source MCP in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-source-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>Required for virtual MCP. The manually selected tools. Specify at least one tool for each source, and up to 100 tools in total across all sources.</p>
         */
        @NameInMap("tools")
        public java.util.List<CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools> tools;

        public static CreateMcpResponseBodyDataAppliedVirtualConfigSources build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAppliedVirtualConfigSources self = new CreateMcpResponseBodyDataAppliedVirtualConfigSources();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAppliedVirtualConfigSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public CreateMcpResponseBodyDataAppliedVirtualConfigSources setTools(java.util.List<CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataAppliedVirtualConfigSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class CreateMcpResponseBodyDataAppliedVirtualConfig extends TeaModel {
        /**
         * <p>Required for virtual MCP. Specify 1 to 10 different source MCPs.</p>
         */
        @NameInMap("sources")
        public java.util.List<CreateMcpResponseBodyDataAppliedVirtualConfigSources> sources;

        public static CreateMcpResponseBodyDataAppliedVirtualConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAppliedVirtualConfig self = new CreateMcpResponseBodyDataAppliedVirtualConfig();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAppliedVirtualConfig setSources(java.util.List<CreateMcpResponseBodyDataAppliedVirtualConfigSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataAppliedVirtualConfigSources> getSources() {
            return this.sources;
        }

    }

    public static class CreateMcpResponseBodyDataAuthCodePackage extends TeaModel {
        /**
         * <p>The API key used to validate the MCP caller.</p>
         * 
         * <strong>example:</strong>
         * <p>example-api-key</p>
         */
        @NameInMap("apiKey")
        public String apiKey;

        /**
         * <p>The name of the request header that carries the API key.</p>
         * 
         * <strong>example:</strong>
         * <p>X-API-Key</p>
         */
        @NameInMap("headerName")
        public String headerName;

        public static CreateMcpResponseBodyDataAuthCodePackage build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAuthCodePackage self = new CreateMcpResponseBodyDataAuthCodePackage();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAuthCodePackage setApiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }
        public String getApiKey() {
            return this.apiKey;
        }

        public CreateMcpResponseBodyDataAuthCodePackage setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

    }

    public static class CreateMcpResponseBodyDataAuthDirectProxy extends TeaModel {
        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-example</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The value of the authentication parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>example-credential</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateMcpResponseBodyDataAuthDirectProxy build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAuthDirectProxy self = new CreateMcpResponseBodyDataAuthDirectProxy();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAuthDirectProxy setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateMcpResponseBodyDataAuthDirectProxy setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateMcpResponseBodyDataAuthHttpToMcp extends TeaModel {
        /**
         * <p>The authentication credential.</p>
         * 
         * <strong>example:</strong>
         * <p>example-credential</p>
         */
        @NameInMap("credential")
        public String credential;

        /**
         * <p>The ID of the authentication scheme.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-1234567890abcdef</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-example</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The position of the credential.</p>
         * 
         * <strong>example:</strong>
         * <p>header</p>
         */
        @NameInMap("position")
        public String position;

        /**
         * <p>The type.</p>
         * 
         * <strong>example:</strong>
         * <p>basic</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateMcpResponseBodyDataAuthHttpToMcp build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAuthHttpToMcp self = new CreateMcpResponseBodyDataAuthHttpToMcp();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAuthHttpToMcp setCredential(String credential) {
            this.credential = credential;
            return this;
        }
        public String getCredential() {
            return this.credential;
        }

        public CreateMcpResponseBodyDataAuthHttpToMcp setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public CreateMcpResponseBodyDataAuthHttpToMcp setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateMcpResponseBodyDataAuthHttpToMcp setPosition(String position) {
            this.position = position;
            return this;
        }
        public String getPosition() {
            return this.position;
        }

        public CreateMcpResponseBodyDataAuthHttpToMcp setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateMcpResponseBodyDataAuth extends TeaModel {
        /**
         * <p>The caller API key authentication configuration for the code package MCP.</p>
         */
        @NameInMap("codePackage")
        public CreateMcpResponseBodyDataAuthCodePackage codePackage;

        /**
         * <p>The authentication configuration for the direct proxy.</p>
         */
        @NameInMap("directProxy")
        public CreateMcpResponseBodyDataAuthDirectProxy directProxy;

        /**
         * <p>Specifies whether to enable the configuration.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The list of authentication configurations for HTTP_TO_MCP.</p>
         */
        @NameInMap("httpToMcp")
        public java.util.List<CreateMcpResponseBodyDataAuthHttpToMcp> httpToMcp;

        public static CreateMcpResponseBodyDataAuth build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataAuth self = new CreateMcpResponseBodyDataAuth();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataAuth setCodePackage(CreateMcpResponseBodyDataAuthCodePackage codePackage) {
            this.codePackage = codePackage;
            return this;
        }
        public CreateMcpResponseBodyDataAuthCodePackage getCodePackage() {
            return this.codePackage;
        }

        public CreateMcpResponseBodyDataAuth setDirectProxy(CreateMcpResponseBodyDataAuthDirectProxy directProxy) {
            this.directProxy = directProxy;
            return this;
        }
        public CreateMcpResponseBodyDataAuthDirectProxy getDirectProxy() {
            return this.directProxy;
        }

        public CreateMcpResponseBodyDataAuth setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateMcpResponseBodyDataAuth setHttpToMcp(java.util.List<CreateMcpResponseBodyDataAuthHttpToMcp> httpToMcp) {
            this.httpToMcp = httpToMcp;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataAuthHttpToMcp> getHttpToMcp() {
            return this.httpToMcp;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigAccessControl extends TeaModel {
        /**
         * <p>The AgentCore credential referenced when mode is CREDENTIAL.</p>
         * 
         * <strong>example:</strong>
         * <p>credential-id</p>
         */
        @NameInMap("credentialId")
        @Deprecated
        public String credentialId;

        /**
         * <p>Specifies whether to enable entry access control.</p>
         */
        @NameInMap("enabled")
        @Deprecated
        public Boolean enabled;

        /**
         * <p>The access control mode. ANONYMOUS indicates anonymous access, and CREDENTIAL indicates the use of AgentCore access credentials.</p>
         * 
         * <strong>example:</strong>
         * <p>CREDENTIAL</p>
         */
        @NameInMap("mode")
        @Deprecated
        public String mode;

        public static CreateMcpResponseBodyDataDeploymentConfigAccessControl build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigAccessControl self = new CreateMcpResponseBodyDataDeploymentConfigAccessControl();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public CreateMcpResponseBodyDataDeploymentConfigAccessControl setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

        @Deprecated
        public CreateMcpResponseBodyDataDeploymentConfigAccessControl setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        @Deprecated
        public CreateMcpResponseBodyDataDeploymentConfigAccessControl setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to enable authorization.</p>
         */
        @NameInMap("authorizationEnabled")
        public Boolean authorizationEnabled;

        /**
         * <p>The ARN of the credential provider.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:agentidentity:cn-hangzhou:1234567890123456:provider/example</p>
         */
        @NameInMap("credentialProviderArn")
        public String credentialProviderArn;

        /**
         * <p>The type of the credential provider.</p>
         * 
         * <strong>example:</strong>
         * <p>oauth2</p>
         */
        @NameInMap("credentialProviderType")
        public String credentialProviderType;

        /**
         * <p>Specifies whether to enable Agent Identity.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setAuthorizationEnabled(Boolean authorizationEnabled) {
            this.authorizationEnabled = authorizationEnabled;
            return this;
        }
        public Boolean getAuthorizationEnabled() {
            return this.authorizationEnabled;
        }

        public CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setCredentialProviderArn(String credentialProviderArn) {
            this.credentialProviderArn = credentialProviderArn;
            return this;
        }
        public String getCredentialProviderArn() {
            return this.credentialProviderArn;
        }

        public CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setCredentialProviderType(String credentialProviderType) {
            this.credentialProviderType = credentialProviderType;
            return this;
        }
        public String getCredentialProviderType() {
            return this.credentialProviderType;
        }

        public CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration extends TeaModel {
        /**
         * <p>The temporary code package token returned by GetMcpCodePackageUploadUrl. It is used to create or update a code deployment after the presigned upload is complete.</p>
         * 
         * <strong>example:</strong>
         * <p>upload-token</p>
         */
        @NameInMap("codePackageToken")
        public String codePackageToken;

        /**
         * <p>The complete startup command, passed sequentially by parameter boundaries. For example, when using supergateway to start a stdio MCP, pass supergateway, --stdio, the complete subcommand, and the remaining parameters.</p>
         */
        @NameInMap("command")
        public java.util.List<String> command;

        /**
         * <p>The runtime of the code package. Valid values: python3.13, nodejs22, and java17.</p>
         * 
         * <strong>example:</strong>
         * <p>python3.13</p>
         */
        @NameInMap("language")
        public String language;

        /**
         * <p>The name of the OSS bucket that belongs to the current Alibaba Cloud account, is in the same region as the workspace, and starts with agentcore-. This matches the default oss:GetObject authorization scope of AliyunServiceRoleForAgentCore. This parameter must be provided in pairs with ossObjectName and is mutually exclusive with codePackageToken. Explicitly passing this parameter during an update triggers a new deployment generation. The original value is returned as is during a query, and the platform does not retain a copy.</p>
         * 
         * <strong>example:</strong>
         * <p>agentcore-my-bucket-hz</p>
         */
        @NameInMap("ossBucketName")
        public String ossBucketName;

        /**
         * <p>The relative object key of the ZIP code package in the customer-owned same-region OSS bucket. The key must end with .zip and cannot start with / or . This parameter must be provided in pairs with ossBucketName. Explicitly passing this parameter during an update triggers a new deployment generation, and the original value is returned as is during a query.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp/releases/server-v1.zip</p>
         */
        @NameInMap("ossObjectName")
        public String ossObjectName;

        public static CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration setCodePackageToken(String codePackageToken) {
            this.codePackageToken = codePackageToken;
            return this;
        }
        public String getCodePackageToken() {
            return this.codePackageToken;
        }

        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration setCommand(java.util.List<String> command) {
            this.command = command;
            return this;
        }
        public java.util.List<String> getCommand() {
            return this.command;
        }

        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration setOssBucketName(String ossBucketName) {
            this.ossBucketName = ossBucketName;
            return this;
        }
        public String getOssBucketName() {
            return this.ossBucketName;
        }

        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration setOssObjectName(String ossObjectName) {
            this.ossObjectName = ossObjectName;
            return this;
        }
        public String getOssObjectName() {
            return this.ossObjectName;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig extends TeaModel {
        /**
         * <p>The password for the image registry. The password is encrypted and stored on the server, and is not returned in query responses. If you omit this parameter during an update, the existing password is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>example-password</p>
         */
        @NameInMap("password")
        public String password;

        /**
         * <p>The username for the image registry.</p>
         * 
         * <strong>example:</strong>
         * <p>puller</p>
         */
        @NameInMap("userName")
        public String userName;

        public static CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig self = new CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig extends TeaModel {
        /**
         * <p>Specifies whether to skip the verification of the TLS certificate of the image registry. A value of true indicates that the verification is skipped. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("insecure")
        public Boolean insecure;

        /**
         * <p>The Base64-encoded root CA certificate of the image registry, which is used to verify self-signed certificates.</p>
         * 
         * <strong>example:</strong>
         * <p>LS0tLS1CRUdJTi...</p>
         */
        @NameInMap("rootCaCertBase64")
        public String rootCaCertBase64;

        public static CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig self = new CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig setInsecure(Boolean insecure) {
            this.insecure = insecure;
            return this;
        }
        public Boolean getInsecure() {
            return this.insecure;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig setRootCaCertBase64(String rootCaCertBase64) {
            this.rootCaCertBase64 = rootCaCertBase64;
            return this;
        }
        public String getRootCaCertBase64() {
            return this.rootCaCertBase64;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig extends TeaModel {
        /**
         * <p>The ID of the security group used to pull images.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The ID of the vSwitch used to pull images.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>The ID of the VPC where the image registry resides.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig self = new CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig extends TeaModel {
        /**
         * <p>The authentication configuration of the image registry. Specify this parameter when the image registry requires username and password authentication.</p>
         */
        @NameInMap("authConfig")
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig authConfig;

        /**
         * <p>The TLS certificate verification configuration of the image registry.</p>
         */
        @NameInMap("certConfig")
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig certConfig;

        /**
         * <p>The network configuration for image pulling. Specify this parameter when the image registry is accessible only within a VPC. Function Compute pulls images through this network.</p>
         */
        @NameInMap("networkConfig")
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig networkConfig;

        public static CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig self = new CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig setAuthConfig(CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig authConfig) {
            this.authConfig = authConfig;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig getAuthConfig() {
            return this.authConfig;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig setCertConfig(CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig certConfig) {
            this.certConfig = certConfig;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig getCertConfig() {
            return this.certConfig;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig setNetworkConfig(CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig networkConfig) {
            this.networkConfig = networkConfig;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig getNetworkConfig() {
            return this.networkConfig;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration extends TeaModel {
        /**
         * <p>The ID of the ACR instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-example</p>
         */
        @NameInMap("acrInstanceId")
        public String acrInstanceId;

        /**
         * <p>The startup command.</p>
         */
        @NameInMap("command")
        public java.util.List<String> command;

        /**
         * <p>The entrypoint parameters of the container.</p>
         */
        @NameInMap("entrypoint")
        public java.util.List<String> entrypoint;

        /**
         * <p>The URL of the container image.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.cn-hangzhou.aliyuncs.com/example/mcp:1.0.0</p>
         */
        @NameInMap("image")
        public String image;

        /**
         * <p>The type of the image registry.</p>
         * 
         * <strong>example:</strong>
         * <p>ACR</p>
         */
        @NameInMap("imageRegistryType")
        public String imageRegistryType;

        /**
         * <p>The MCP runtime mode. Custom containers must expose the standard MCP by themselves. Set the value to SELF_HOSTED.</p>
         * 
         * <strong>example:</strong>
         * <p>SELF_HOSTED</p>
         */
        @NameInMap("mcpRuntimeMode")
        public String mcpRuntimeMode;

        /**
         * <p>The custom image registry configuration. This parameter takes effect only when ImageRegistryType is set to CUSTOM. It is used to configure image pull authentication, TLS certificate verification, and the private network for image pulling.</p>
         */
        @NameInMap("registryConfig")
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig registryConfig;

        /**
         * <p>The source type of the container. This parameter is fixed to CONTAINER_IMAGE.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTAINER_IMAGE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        public static CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setAcrInstanceId(String acrInstanceId) {
            this.acrInstanceId = acrInstanceId;
            return this;
        }
        public String getAcrInstanceId() {
            return this.acrInstanceId;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setCommand(java.util.List<String> command) {
            this.command = command;
            return this;
        }
        public java.util.List<String> getCommand() {
            return this.command;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setEntrypoint(java.util.List<String> entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public java.util.List<String> getEntrypoint() {
            return this.entrypoint;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setImageRegistryType(String imageRegistryType) {
            this.imageRegistryType = imageRegistryType;
            return this;
        }
        public String getImageRegistryType() {
            return this.imageRegistryType;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setMcpRuntimeMode(String mcpRuntimeMode) {
            this.mcpRuntimeMode = mcpRuntimeMode;
            return this;
        }
        public String getMcpRuntimeMode() {
            return this.mcpRuntimeMode;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setRegistryConfig(CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig registryConfig) {
            this.registryConfig = registryConfig;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig getRegistryConfig() {
            return this.registryConfig;
        }

        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks extends TeaModel {
        /**
         * <p>The API version of the hook.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("apiVersion")
        public String apiVersion;

        /**
         * <p>The description of the hook.</p>
         * 
         * <strong>example:</strong>
         * <p>Records MCP tool invocation</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Specifies whether to enable the hook.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The hook event.</p>
         * 
         * <strong>example:</strong>
         * <p>PRE_CALL_TOOL</p>
         */
        @NameInMap("event")
        public String event;

        /**
         * <p>The request headers of the hook.</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The timeout period in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        @NameInMap("timeout")
        public Integer timeout;

        /**
         * <p>The callback URL of the hook.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/mcp-hook">https://example.com/mcp-hook</a></p>
         */
        @NameInMap("url")
        public String url;

        public static CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks self = new CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setEvent(String event) {
            this.event = event;
            return this;
        }
        public String getEvent() {
            return this.event;
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setTimeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }
        public Integer getTimeout() {
            return this.timeout;
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigHookConfiguration extends TeaModel {
        /**
         * <p>The list of hooks executed in array order, including PRE_LIST_TOOLS, PRE_CALL_TOOL, POST_LIST_TOOLS, and POST_CALL_TOOL hooks.</p>
         */
        @NameInMap("hooks")
        public java.util.List<CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks> hooks;

        public static CreateMcpResponseBodyDataDeploymentConfigHookConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigHookConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigHookConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigHookConfiguration setHooks(java.util.List<CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks> hooks) {
            this.hooks = hooks;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataDeploymentConfigHookConfigurationHooks> getHooks() {
            return this.hooks;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigLogConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to collect instance metrics.</p>
         */
        @NameInMap("enableInstanceMetrics")
        public Boolean enableInstanceMetrics;

        /**
         * <p>Specifies whether to collect request metrics.</p>
         */
        @NameInMap("enableRequestMetrics")
        public Boolean enableRequestMetrics;

        /**
         * <p>The start rule for Function Compute log segmentation.</p>
         * 
         * <strong>example:</strong>
         * <p>DefaultRegex</p>
         */
        @NameInMap("logBeginRule")
        public String logBeginRule;

        /**
         * <p>The name of the Logstore.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-logs</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The name of the Simple Log Service project.</p>
         * 
         * <strong>example:</strong>
         * <p>agentcore-mcp-logs</p>
         */
        @NameInMap("project")
        public String project;

        public static CreateMcpResponseBodyDataDeploymentConfigLogConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigLogConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigLogConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration setEnableInstanceMetrics(Boolean enableInstanceMetrics) {
            this.enableInstanceMetrics = enableInstanceMetrics;
            return this;
        }
        public Boolean getEnableInstanceMetrics() {
            return this.enableInstanceMetrics;
        }

        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration setEnableRequestMetrics(Boolean enableRequestMetrics) {
            this.enableRequestMetrics = enableRequestMetrics;
            return this;
        }
        public Boolean getEnableRequestMetrics() {
            return this.enableRequestMetrics;
        }

        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration setLogBeginRule(String logBeginRule) {
            this.logBeginRule = logBeginRule;
            return this;
        }
        public String getLogBeginRule() {
            return this.logBeginRule;
        }

        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration extends TeaModel {
        /**
         * <p>Example: /mcp or /sse.</p>
         * 
         * <strong>example:</strong>
         * <p>/mcp</p>
         */
        @NameInMap("endpointPath")
        public String endpointPath;

        /**
         * <p>Currently fixed at 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("sessionConcurrencyPerInstance")
        public Integer sessionConcurrencyPerInstance;

        /**
         * <p>Unit: seconds. Default value: 1800.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("sessionIdleTimeoutSeconds")
        public Integer sessionIdleTimeoutSeconds;

        /**
         * <p>Unit: seconds. Default value: 21600.</p>
         * 
         * <strong>example:</strong>
         * <p>21600</p>
         */
        @NameInMap("sessionMaxLifetimeSeconds")
        public Integer sessionMaxLifetimeSeconds;

        /**
         * <p>Applicable only to StreamableHTTP. The default value is STATEFUL when created. If omitted during an update, the original value is retained. STATELESS disables Function Compute session affinity, and the stdio gateway does not enable stateful mode. Native HTTP services must support stateless MCP themselves.</p>
         * 
         * <strong>example:</strong>
         * <p>STATEFUL</p>
         */
        @NameInMap("sessionMode")
        public String sessionMode;

        public static CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration setEndpointPath(String endpointPath) {
            this.endpointPath = endpointPath;
            return this;
        }
        public String getEndpointPath() {
            return this.endpointPath;
        }

        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionConcurrencyPerInstance(Integer sessionConcurrencyPerInstance) {
            this.sessionConcurrencyPerInstance = sessionConcurrencyPerInstance;
            return this;
        }
        public Integer getSessionConcurrencyPerInstance() {
            return this.sessionConcurrencyPerInstance;
        }

        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionIdleTimeoutSeconds(Integer sessionIdleTimeoutSeconds) {
            this.sessionIdleTimeoutSeconds = sessionIdleTimeoutSeconds;
            return this;
        }
        public Integer getSessionIdleTimeoutSeconds() {
            return this.sessionIdleTimeoutSeconds;
        }

        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionMaxLifetimeSeconds(Integer sessionMaxLifetimeSeconds) {
            this.sessionMaxLifetimeSeconds = sessionMaxLifetimeSeconds;
            return this;
        }
        public Integer getSessionMaxLifetimeSeconds() {
            return this.sessionMaxLifetimeSeconds;
        }

        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionMode(String sessionMode) {
            this.sessionMode = sessionMode;
            return this;
        }
        public String getSessionMode() {
            return this.sessionMode;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints extends TeaModel {
        /**
         * <p>Specifies whether to enable TLS.</p>
         */
        @NameInMap("enableTls")
        public Boolean enableTls;

        /**
         * <p>The local mount directory.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/data</p>
         */
        @NameInMap("mountDir")
        public String mountDir;

        /**
         * <p>The service address of the NAS file system.</p>
         * 
         * <strong>example:</strong>
         * <p>example.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("serverAddr")
        public String serverAddr;

        public static CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints self = new CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints setEnableTls(Boolean enableTls) {
            this.enableTls = enableTls;
            return this;
        }
        public Boolean getEnableTls() {
            return this.enableTls;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints setMountDir(String mountDir) {
            this.mountDir = mountDir;
            return this;
        }
        public String getMountDir() {
            return this.mountDir;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints setServerAddr(String serverAddr) {
            this.serverAddr = serverAddr;
            return this;
        }
        public String getServerAddr() {
            return this.serverAddr;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigNasConfiguration extends TeaModel {
        /**
         * <p>The group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("groupId")
        public Integer groupId;

        /**
         * <p>The list of NAS mount targets.</p>
         */
        @NameInMap("mountPoints")
        public java.util.List<CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints> mountPoints;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("userId")
        public Integer userId;

        public static CreateMcpResponseBodyDataDeploymentConfigNasConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigNasConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigNasConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigNasConfiguration setGroupId(Integer groupId) {
            this.groupId = groupId;
            return this;
        }
        public Integer getGroupId() {
            return this.groupId;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNasConfiguration setMountPoints(java.util.List<CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints> mountPoints) {
            this.mountPoints = mountPoints;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints> getMountPoints() {
            return this.mountPoints;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNasConfiguration setUserId(Integer userId) {
            this.userId = userId;
            return this;
        }
        public Integer getUserId() {
            return this.userId;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration extends TeaModel {
        /**
         * <p>The network mode.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        @NameInMap("networkMode")
        public String networkMode;

        /**
         * <p>The ID of the security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The list of vSwitch IDs.</p>
         */
        @NameInMap("vSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The ID of the virtual private cloud (VPC).</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration setNetworkMode(String networkMode) {
            this.networkMode = networkMode;
            return this;
        }
        public String getNetworkMode() {
            return this.networkMode;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints extends TeaModel {
        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The path in the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>/data</p>
         */
        @NameInMap("bucketPath")
        public String bucketPath;

        /**
         * <p>The endpoint of the OSS service.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://oss-cn-hangzhou.aliyuncs.com">https://oss-cn-hangzhou.aliyuncs.com</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The local mount directory.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/data</p>
         */
        @NameInMap("mountDir")
        public String mountDir;

        /**
         * <p>Specifies whether the mount target is read-only.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints self = new CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setBucketPath(String bucketPath) {
            this.bucketPath = bucketPath;
            return this;
        }
        public String getBucketPath() {
            return this.bucketPath;
        }

        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setMountDir(String mountDir) {
            this.mountDir = mountDir;
            return this;
        }
        public String getMountDir() {
            return this.mountDir;
        }

        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration extends TeaModel {
        /**
         * <p>The list of OSS mount targets.</p>
         */
        @NameInMap("mountPoints")
        public java.util.List<CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints> mountPoints;

        public static CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration setMountPoints(java.util.List<CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints> mountPoints) {
            this.mountPoints = mountPoints;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints> getMountPoints() {
            return this.mountPoints;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to enable parameter transformation and result augmentation.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The reference to the reserved parameter transformation and result augmentation rule set.</p>
         * 
         * <strong>example:</strong>
         * <p>rules-1</p>
         */
        @NameInMap("ruleSetId")
        public String ruleSetId;

        /**
         * <p>The version of the transformation rule.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("version")
        public String version;

        public static CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration setRuleSetId(String ruleSetId) {
            this.ruleSetId = ruleSetId;
            return this;
        }
        public String getRuleSetId() {
            return this.ruleSetId;
        }

        public CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to enable the MCP proxy.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration extends TeaModel {
        /**
         * <p>The CPU specification. Unit: cores. Default value: 0.25.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("cpu")
        public Double cpu;

        /**
         * <p>The size of the ephemeral disk. Unit: MB. Valid values: 512 and 10240.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("diskSize")
        public Integer diskSize;

        /**
         * <p>The environment variables.</p>
         */
        @NameInMap("environmentVariables")
        public java.util.Map<String, String> environmentVariables;

        /**
         * <p>The ARN of the RAM role used when user code accesses downstream Alibaba Cloud resources.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/agentcore-mcp-execution</p>
         */
        @NameInMap("executionRoleArn")
        public String executionRoleArn;

        /**
         * <p>The maximum number of concurrent requests per instance. Default value: 200.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        @NameInMap("instanceConcurrency")
        public Integer instanceConcurrency;

        /**
         * <p>The memory specification. Unit: MB. Default value: 512.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("memory")
        public Integer memory;

        /**
         * <p>Default value: 9000.</p>
         * 
         * <strong>example:</strong>
         * <p>9000</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The timeout period of the function. Unit: seconds. Default value: 300.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("timeout")
        public Integer timeout;

        public static CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration self = new CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setCpu(Double cpu) {
            this.cpu = cpu;
            return this;
        }
        public Double getCpu() {
            return this.cpu;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setDiskSize(Integer diskSize) {
            this.diskSize = diskSize;
            return this;
        }
        public Integer getDiskSize() {
            return this.diskSize;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setEnvironmentVariables(java.util.Map<String, String> environmentVariables) {
            this.environmentVariables = environmentVariables;
            return this;
        }
        public java.util.Map<String, String> getEnvironmentVariables() {
            return this.environmentVariables;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setExecutionRoleArn(String executionRoleArn) {
            this.executionRoleArn = executionRoleArn;
            return this;
        }
        public String getExecutionRoleArn() {
            return this.executionRoleArn;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setInstanceConcurrency(Integer instanceConcurrency) {
            this.instanceConcurrency = instanceConcurrency;
            return this;
        }
        public Integer getInstanceConcurrency() {
            return this.instanceConcurrency;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setMemory(Integer memory) {
            this.memory = memory;
            return this;
        }
        public Integer getMemory() {
            return this.memory;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setTimeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }
        public Integer getTimeout() {
            return this.timeout;
        }

    }

    public static class CreateMcpResponseBodyDataDeploymentConfig extends TeaModel {
        /**
         * <p>The MCP entry access control.</p>
         */
        @NameInMap("accessControl")
        @Deprecated
        public CreateMcpResponseBodyDataDeploymentConfigAccessControl accessControl;

        /**
         * <p>The Agent Identity configuration.</p>
         */
        @NameInMap("agentIdentityConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration agentIdentityConfiguration;

        /**
         * <p>The artifact type. A value of Code indicates a ZIP code package, and a value of Container indicates a custom container.</p>
         * 
         * <strong>example:</strong>
         * <p>Code</p>
         */
        @NameInMap("artifactType")
        public String artifactType;

        /**
         * <p>The code package configuration.</p>
         */
        @NameInMap("codeConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration codeConfiguration;

        /**
         * <p>The custom container configuration.</p>
         */
        @NameInMap("containerConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration containerConfiguration;

        /**
         * <p>The hook configuration.</p>
         */
        @NameInMap("hookConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigHookConfiguration hookConfiguration;

        /**
         * <p>The log configuration.</p>
         */
        @NameInMap("logConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration logConfiguration;

        /**
         * <p>The MCP session configuration.</p>
         */
        @NameInMap("mcpConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration mcpConfiguration;

        /**
         * <p>The NAS storage configuration.</p>
         */
        @NameInMap("nasConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigNasConfiguration nasConfiguration;

        /**
         * <p>The network configuration.</p>
         */
        @NameInMap("networkConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration networkConfiguration;

        /**
         * <p>The OSS mount configuration.</p>
         */
        @NameInMap("ossMountConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration ossMountConfiguration;

        /**
         * <p>The configuration for parameter transformation and result augmentation.</p>
         */
        @NameInMap("parameterTransformConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration parameterTransformConfiguration;

        /**
         * <p>The MCP proxy configuration.</p>
         */
        @NameInMap("proxyConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration proxyConfiguration;

        /**
         * <p>The runtime and resource configuration.</p>
         */
        @NameInMap("runtimeConfiguration")
        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration runtimeConfiguration;

        public static CreateMcpResponseBodyDataDeploymentConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataDeploymentConfig self = new CreateMcpResponseBodyDataDeploymentConfig();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public CreateMcpResponseBodyDataDeploymentConfig setAccessControl(CreateMcpResponseBodyDataDeploymentConfigAccessControl accessControl) {
            this.accessControl = accessControl;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigAccessControl getAccessControl() {
            return this.accessControl;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setAgentIdentityConfiguration(CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration agentIdentityConfiguration) {
            this.agentIdentityConfiguration = agentIdentityConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration getAgentIdentityConfiguration() {
            return this.agentIdentityConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setArtifactType(String artifactType) {
            this.artifactType = artifactType;
            return this;
        }
        public String getArtifactType() {
            return this.artifactType;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setCodeConfiguration(CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration codeConfiguration) {
            this.codeConfiguration = codeConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigCodeConfiguration getCodeConfiguration() {
            return this.codeConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setContainerConfiguration(CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration containerConfiguration) {
            this.containerConfiguration = containerConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigContainerConfiguration getContainerConfiguration() {
            return this.containerConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setHookConfiguration(CreateMcpResponseBodyDataDeploymentConfigHookConfiguration hookConfiguration) {
            this.hookConfiguration = hookConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigHookConfiguration getHookConfiguration() {
            return this.hookConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setLogConfiguration(CreateMcpResponseBodyDataDeploymentConfigLogConfiguration logConfiguration) {
            this.logConfiguration = logConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigLogConfiguration getLogConfiguration() {
            return this.logConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setMcpConfiguration(CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration mcpConfiguration) {
            this.mcpConfiguration = mcpConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigMcpConfiguration getMcpConfiguration() {
            return this.mcpConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setNasConfiguration(CreateMcpResponseBodyDataDeploymentConfigNasConfiguration nasConfiguration) {
            this.nasConfiguration = nasConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigNasConfiguration getNasConfiguration() {
            return this.nasConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setNetworkConfiguration(CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration networkConfiguration) {
            this.networkConfiguration = networkConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigNetworkConfiguration getNetworkConfiguration() {
            return this.networkConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setOssMountConfiguration(CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration ossMountConfiguration) {
            this.ossMountConfiguration = ossMountConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigOssMountConfiguration getOssMountConfiguration() {
            return this.ossMountConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setParameterTransformConfiguration(CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration parameterTransformConfiguration) {
            this.parameterTransformConfiguration = parameterTransformConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration getParameterTransformConfiguration() {
            return this.parameterTransformConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setProxyConfiguration(CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration proxyConfiguration) {
            this.proxyConfiguration = proxyConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigProxyConfiguration getProxyConfiguration() {
            return this.proxyConfiguration;
        }

        public CreateMcpResponseBodyDataDeploymentConfig setRuntimeConfiguration(CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration runtimeConfiguration) {
            this.runtimeConfiguration = runtimeConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfigRuntimeConfiguration getRuntimeConfiguration() {
            return this.runtimeConfiguration;
        }

    }

    public static class CreateMcpResponseBodyDataMarketSource extends TeaModel {
        /**
         * <p>The MCP marketplace template ID.</p>
         * 
         * <strong>example:</strong>
         * <p>market-1</p>
         */
        @NameInMap("marketItemId")
        public String marketItemId;

        public static CreateMcpResponseBodyDataMarketSource build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataMarketSource self = new CreateMcpResponseBodyDataMarketSource();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataMarketSource setMarketItemId(String marketItemId) {
            this.marketItemId = marketItemId;
            return this;
        }
        public String getMarketItemId() {
            return this.marketItemId;
        }

    }

    public static class CreateMcpResponseBodyDataOperationError extends TeaModel {
        /**
         * <p>The bounded diagnostic code. Only bounded diagnostic codes are returned, and the original error body from the origin is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>PROBE_TIMEOUT</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The necessary diagnostics that are trimmed and desensitized. This message does not contain credentials or original responses.</p>
         * 
         * <strong>example:</strong>
         * <p>The probe deadline was exceeded.</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the operation is suitable for retry based on a restricted policy. This field does not trigger automatic retries.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        /**
         * <p>The source of the error. Valid values: MAGIC, ROUTER, NETWORK, ORIGIN, and UNKNOWN. The value is determined only based on actual evidence.</p>
         * 
         * <strong>example:</strong>
         * <p>UNKNOWN</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The detection or deployment stage where the error occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>INITIALIZE</p>
         */
        @NameInMap("stage")
        public String stage;

        public static CreateMcpResponseBodyDataOperationError build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataOperationError self = new CreateMcpResponseBodyDataOperationError();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataOperationError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CreateMcpResponseBodyDataOperationError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public CreateMcpResponseBodyDataOperationError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public CreateMcpResponseBodyDataOperationError setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public CreateMcpResponseBodyDataOperationError setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

    }

    public static class CreateMcpResponseBodyDataOperation extends TeaModel {
        /**
         * <p>The sanitized error for the current deployment operation. This field indicates failures in the gateway or production pipeline after the origin server validation passes.</p>
         */
        @NameInMap("error")
        public CreateMcpResponseBodyDataOperationError error;

        /**
         * <p>The identifier of the current or most recent deployment operation.</p>
         * 
         * <strong>example:</strong>
         * <p>3541f1af-87cc-45d1-a28e-94ec5633b931</p>
         */
        @NameInMap("operationId")
        public String operationId;

        /**
         * <p>The deployment stage. Valid values: compute deployment, origin verification, summary saving, gateway deployment, ingress credential synchronization, formal link verification, and deployment submission. Old tasks retain their original stage semantics.</p>
         * 
         * <strong>example:</strong>
         * <p>VALIDATE_ORIGIN</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The status of the operation. Valid values: PENDING, RUNNING, SUCCEEDED, and FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The type of the operation. The current valid value is PUBLISH.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISH</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The time in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-19T08:30:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static CreateMcpResponseBodyDataOperation build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataOperation self = new CreateMcpResponseBodyDataOperation();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataOperation setError(CreateMcpResponseBodyDataOperationError error) {
            this.error = error;
            return this;
        }
        public CreateMcpResponseBodyDataOperationError getError() {
            return this.error;
        }

        public CreateMcpResponseBodyDataOperation setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public CreateMcpResponseBodyDataOperation setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public CreateMcpResponseBodyDataOperation setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateMcpResponseBodyDataOperation setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateMcpResponseBodyDataOperation setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration extends TeaModel {
        /**
         * <p>The verified legacy or modern backend MCP protocol policy. This field is empty if the policy is not confirmed.</p>
         * 
         * <strong>example:</strong>
         * <p>modern</p>
         */
        @NameInMap("backendMcpProtocol")
        public String backendMcpProtocol;

        /**
         * <p>The verified SSE or StreamableHTTP transport. This field is empty if the transport is not confirmed.</p>
         * 
         * <strong>example:</strong>
         * <p>StreamableHTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The actual date version negotiated or selected and verified. This field is empty if the version is not confirmed.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-03-26</p>
         */
        @NameInMap("protocolVersion")
        public String protocolVersion;

        /**
         * <p>The actual session mode. Valid values: STATEFUL, STATELESS, and NOT_APPLICABLE. This field is empty if the mode is not confirmed.</p>
         * 
         * <strong>example:</strong>
         * <p>STATELESS</p>
         */
        @NameInMap("sessionMode")
        public String sessionMode;

        public static CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration self = new CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration setBackendMcpProtocol(String backendMcpProtocol) {
            this.backendMcpProtocol = backendMcpProtocol;
            return this;
        }
        public String getBackendMcpProtocol() {
            return this.backendMcpProtocol;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration setSessionMode(String sessionMode) {
            this.sessionMode = sessionMode;
            return this;
        }
        public String getSessionMode() {
            return this.sessionMode;
        }

    }

    public static class CreateMcpResponseBodyDataOriginProbeLastResultError extends TeaModel {
        /**
         * <p>The bounded diagnostic code. Only bounded diagnostic codes are returned, and the original error body from the origin is not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>PROBE_TIMEOUT</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The necessary diagnostics that are trimmed and desensitized. This message does not contain credentials or original responses.</p>
         * 
         * <strong>example:</strong>
         * <p>The probe deadline was exceeded.</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the operation is suitable for retry based on a restricted policy. This field does not trigger automatic retries.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        /**
         * <p>The source of the error. Valid values: MAGIC, ROUTER, NETWORK, ORIGIN, and UNKNOWN. The value is determined only based on actual evidence.</p>
         * 
         * <strong>example:</strong>
         * <p>UNKNOWN</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The detection or deployment stage where the error occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>INITIALIZE</p>
         */
        @NameInMap("stage")
        public String stage;

        public static CreateMcpResponseBodyDataOriginProbeLastResultError build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataOriginProbeLastResultError self = new CreateMcpResponseBodyDataOriginProbeLastResultError();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultError setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResultError setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

    }

    public static class CreateMcpResponseBodyDataOriginProbeLastResult extends TeaModel {
        /**
         * <p>The actual configuration confirmed by evidence in the current verification. This field is empty if no confirmed information is available and is not inferred from the expected configuration.</p>
         */
        @NameInMap("actualConfiguration")
        public CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration actualConfiguration;

        /**
         * <p>The verification error. This field is empty if the verification is successful. It saves only the desensitized diagnostics required for the current verification.</p>
         */
        @NameInMap("error")
        public CreateMcpResponseBodyDataOriginProbeLastResultError error;

        /**
         * <p>The time of the current origin verification, in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-19T08:30:00Z</p>
         */
        @NameInMap("probedAt")
        public String probedAt;

        /**
         * <p>The verification stage. Valid values: CONNECT, DISCOVER, INITIALIZE, SESSION_CHECK, CLEANUP, and COMPLETE.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The verification result. Valid values: SUCCESS and FAILED. A value of SUCCESS indicates that the protocol and applicable session checks have passed. Not declaring any capabilities does not affect the passing status.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        public static CreateMcpResponseBodyDataOriginProbeLastResult build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataOriginProbeLastResult self = new CreateMcpResponseBodyDataOriginProbeLastResult();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataOriginProbeLastResult setActualConfiguration(CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration actualConfiguration) {
            this.actualConfiguration = actualConfiguration;
            return this;
        }
        public CreateMcpResponseBodyDataOriginProbeLastResultActualConfiguration getActualConfiguration() {
            return this.actualConfiguration;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResult setError(CreateMcpResponseBodyDataOriginProbeLastResultError error) {
            this.error = error;
            return this;
        }
        public CreateMcpResponseBodyDataOriginProbeLastResultError getError() {
            return this.error;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResult setProbedAt(String probedAt) {
            this.probedAt = probedAt;
            return this;
        }
        public String getProbedAt() {
            return this.probedAt;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResult setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public CreateMcpResponseBodyDataOriginProbeLastResult setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class CreateMcpResponseBodyDataOriginProbe extends TeaModel {
        /**
         * <p>The result returned only for CODE_PACKAGE resources. This field is cleared when a new task starts and is empty if no verification has been performed or if an old task did not perform verification. If a subsequent deployment fails, this summary is retained, but it does not indicate real-time health or the active version status.</p>
         */
        @NameInMap("lastResult")
        public CreateMcpResponseBodyDataOriginProbeLastResult lastResult;

        public static CreateMcpResponseBodyDataOriginProbe build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataOriginProbe self = new CreateMcpResponseBodyDataOriginProbe();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataOriginProbe setLastResult(CreateMcpResponseBodyDataOriginProbeLastResult lastResult) {
            this.lastResult = lastResult;
            return this;
        }
        public CreateMcpResponseBodyDataOriginProbeLastResult getLastResult() {
            return this.lastResult;
        }

    }

    public static class CreateMcpResponseBodyDataTemplate extends TeaModel {
        /**
         * <p>The template version currently applied to the MCP.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("appliedTemplateVersion")
        public String appliedTemplateVersion;

        /**
         * <p>The latest template version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.1.0</p>
         */
        @NameInMap("latestTemplateVersion")
        public String latestTemplateVersion;

        /**
         * <p>The template schema version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("schemaVersion")
        public String schemaVersion;

        /**
         * <p>The template input schema, represented as a JSON Schema string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;addresses&quot;:{&quot;type&quot;:&quot;array&quot;,&quot;items&quot;:{&quot;type&quot;:&quot;string&quot;}}}}</p>
         */
        @NameInMap("templateInputSchema")
        public String templateInputSchema;

        /**
         * <p>Indicates whether an updated template version is available.</p>
         */
        @NameInMap("updateAvailable")
        public Boolean updateAvailable;

        public static CreateMcpResponseBodyDataTemplate build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataTemplate self = new CreateMcpResponseBodyDataTemplate();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataTemplate setAppliedTemplateVersion(String appliedTemplateVersion) {
            this.appliedTemplateVersion = appliedTemplateVersion;
            return this;
        }
        public String getAppliedTemplateVersion() {
            return this.appliedTemplateVersion;
        }

        public CreateMcpResponseBodyDataTemplate setLatestTemplateVersion(String latestTemplateVersion) {
            this.latestTemplateVersion = latestTemplateVersion;
            return this;
        }
        public String getLatestTemplateVersion() {
            return this.latestTemplateVersion;
        }

        public CreateMcpResponseBodyDataTemplate setSchemaVersion(String schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }
        public String getSchemaVersion() {
            return this.schemaVersion;
        }

        public CreateMcpResponseBodyDataTemplate setTemplateInputSchema(String templateInputSchema) {
            this.templateInputSchema = templateInputSchema;
            return this;
        }
        public String getTemplateInputSchema() {
            return this.templateInputSchema;
        }

        public CreateMcpResponseBodyDataTemplate setUpdateAvailable(Boolean updateAvailable) {
            this.updateAvailable = updateAvailable;
            return this;
        }
        public Boolean getUpdateAvailable() {
            return this.updateAvailable;
        }

    }

    public static class CreateMcpResponseBodyDataVirtualConfigSourcesTools extends TeaModel {
        /**
         * <p>Required for virtual MCP. The definition digest obtained from the ListMcpTools operation or validation result of the source MCP. The client passes this value back as-is without calculating it. This value is used only as a baseline for manual update validation and does not freeze the runtime schema.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("expectedDigest")
        public String expectedDigest;

        /**
         * <p>Required for virtual MCP. The name of the source tool.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        public static CreateMcpResponseBodyDataVirtualConfigSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataVirtualConfigSourcesTools self = new CreateMcpResponseBodyDataVirtualConfigSourcesTools();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataVirtualConfigSourcesTools setExpectedDigest(String expectedDigest) {
            this.expectedDigest = expectedDigest;
            return this;
        }
        public String getExpectedDigest() {
            return this.expectedDigest;
        }

        public CreateMcpResponseBodyDataVirtualConfigSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class CreateMcpResponseBodyDataVirtualConfigSources extends TeaModel {
        /**
         * <p>Required for virtual MCP. The ID of the source MCP in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-source-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>Required for virtual MCP. The manually selected tools. Specify at least one tool for each source, and up to 100 tools in total across all sources.</p>
         */
        @NameInMap("tools")
        public java.util.List<CreateMcpResponseBodyDataVirtualConfigSourcesTools> tools;

        public static CreateMcpResponseBodyDataVirtualConfigSources build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataVirtualConfigSources self = new CreateMcpResponseBodyDataVirtualConfigSources();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataVirtualConfigSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public CreateMcpResponseBodyDataVirtualConfigSources setTools(java.util.List<CreateMcpResponseBodyDataVirtualConfigSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataVirtualConfigSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class CreateMcpResponseBodyDataVirtualConfig extends TeaModel {
        /**
         * <p>Required for virtual MCP. Specify 1 to 10 different source MCPs.</p>
         */
        @NameInMap("sources")
        public java.util.List<CreateMcpResponseBodyDataVirtualConfigSources> sources;

        public static CreateMcpResponseBodyDataVirtualConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyDataVirtualConfig self = new CreateMcpResponseBodyDataVirtualConfig();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyDataVirtualConfig setSources(java.util.List<CreateMcpResponseBodyDataVirtualConfigSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<CreateMcpResponseBodyDataVirtualConfigSources> getSources() {
            return this.sources;
        }

    }

    public static class CreateMcpResponseBodyData extends TeaModel {
        /**
         * <p>The list of MCP service addresses.</p>
         */
        @NameInMap("addresses")
        public java.util.List<String> addresses;

        /**
         * <p>The applied revision.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("appliedRevision")
        public Long appliedRevision;

        /**
         * <p>The applied source and tool selection.</p>
         */
        @NameInMap("appliedVirtualConfig")
        public CreateMcpResponseBodyDataAppliedVirtualConfig appliedVirtualConfig;

        /**
         * <p>The backend authentication configuration. The enabled field indicates whether it is enabled. The directProxy field specifies custom authentication headers for the direct proxy. The httpToMcp field specifies the list of OpenAPI credentials for HTTP_TO_MCP.</p>
         */
        @NameInMap("auth")
        public CreateMcpResponseBodyDataAuth auth;

        /**
         * <p>The saved legacy or modern backend policy. This policy is separate from the transport indicated by the protocol field and does not indicate verification. This field is not saved for newly created CODE_PACKAGE resources. For historical CODE_PACKAGE resources, the saved value does not control Function Compute session affinity or the gateway protocol. For the actual protocol, refer to OriginProbe.LastResult.ActualConfiguration.BackendMcpProtocol. This field returns null for historically unspecified values and HTTP_TO_MCP scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>modern</p>
         */
        @NameInMap("backendMcpProtocol")
        public String backendMcpProtocol;

        /**
         * <p>The custom tags. Multiple tags are supported.</p>
         */
        @NameInMap("customTags")
        public java.util.List<String> customTags;

        /**
         * <p>The deployment configuration for the code deployment MCP.</p>
         */
        @NameInMap("deploymentConfig")
        public CreateMcpResponseBodyDataDeploymentConfig deploymentConfig;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>A sample description to illustrate the purpose of the resource</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The MCP endpoint that can be invoked by users or agents. This field is empty before deployment is complete.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/mcp">https://example.com/mcp</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The name of the Function Compute function corresponding to the CODE_PACKAGE MCP. This field is empty before deployment is complete or for other types.</p>
         * 
         * <strong>example:</strong>
         * <p>agentcore-mcp-example</p>
         */
        @NameInMap("functionName")
        public String functionName;

        /**
         * <p>The MCP source marketplace template.</p>
         */
        @NameInMap("marketSource")
        public CreateMcpResponseBodyDataMarketSource marketSource;

        /**
         * <p>The MCP server configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;}</p>
         */
        @NameInMap("mcpServerConfig")
        public String mcpServerConfig;

        /**
         * <p>The MCP service ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-1234567890abcdef</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>The name.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-example</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The official purpose tag managed by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("officialTag")
        public String officialTag;

        /**
         * <p>The read-only progress that reuses an existing deployment task. This field does not change the primary status of the resource and is empty if no historical operation information is available.</p>
         */
        @NameInMap("operation")
        public CreateMcpResponseBodyDataOperation operation;

        /**
         * <p>The ID of the most recent virtual MCP publish task, which can be used to query and locate asynchronous publish results.</p>
         * 
         * <strong>example:</strong>
         * <p>task-1234567890</p>
         */
        @NameInMap("operationTaskId")
        public String operationTaskId;

        /**
         * <p>The minimal origin verification summary of the most recent task, returned only for code deployments. This field is empty for direct connections and HTTP-to-MCP scenarios. Querying this field does not trigger probing.</p>
         */
        @NameInMap("originProbe")
        public CreateMcpResponseBodyDataOriginProbe originProbe;

        /**
         * <p>The optional saved display metadata for the origin MCP protocol date, in YYYY-MM-DD format. You can specify this field during creation and modify it during updates. If omitted during an update, the current value is retained. This field is used only for saving and displaying information. It is not a software version, does not restrict the external gateway protocol, does not control backend requests, and does not indicate that real-time verification has passed. This field returns null if it is omitted during creation and never updated, missing historically, or used in HTTP_TO_MCP scenarios. No default value is provided.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-03-26</p>
         */
        @NameInMap("originProtocolVersion")
        public String originProtocolVersion;

        /**
         * <p>The access permission mode. PUBLIC indicates public access, and CONTROLLED indicates that access is controlled based on permission rules.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTROLLED</p>
         */
        @NameInMap("permissionMode")
        public String permissionMode;

        /**
         * <p>The MCP protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>SSE</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>Read-only. Records the image URI and digest read from Function Compute for the current active deployment. The deployment still uses the tag in deploymentConfig.containerConfiguration.image. This field is not used as a deployment input parameter. It is empty when the deployment is not yet active or the image digest is not obtained.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/mcp@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("resolvedImageUri")
        public String resolvedImageUri;

        /**
         * <p>The target revision.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("revision")
        public Long revision;

        /**
         * <p>The number of selected sources.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("sourceCount")
        public Integer sourceCount;

        /**
         * <p>The status.</p>
         * 
         * <strong>example:</strong>
         * <p>CREATING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The status reason.</p>
         * 
         * <strong>example:</strong>
         * <p>Resource processing completed</p>
         */
        @NameInMap("statusReason")
        public String statusReason;

        /**
         * <p>The security reason code for the virtual MCP publish failure.</p>
         * 
         * <strong>example:</strong>
         * <p>PublishFailed</p>
         */
        @NameInMap("statusReasonCode")
        public String statusReasonCode;

        /**
         * <p>The Swagger configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;}</p>
         */
        @NameInMap("swaggerConfig")
        public String swaggerConfig;

        /**
         * <p>The template version and input schema bound to the MCP.</p>
         */
        @NameInMap("template")
        public CreateMcpResponseBodyDataTemplate template;

        /**
         * <p>The number of selected tools.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("toolCount")
        public Integer toolCount;

        /**
         * <p>The type.</p>
         * 
         * <strong>example:</strong>
         * <p>file</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>Indicates whether the MCP is still subject to the usage constraints of the official template.</p>
         */
        @NameInMap("usageActive")
        public Boolean usageActive;

        /**
         * <p>The target source and tool selection.</p>
         */
        @NameInMap("virtualConfig")
        public CreateMcpResponseBodyDataVirtualConfig virtualConfig;

        public static CreateMcpResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateMcpResponseBodyData self = new CreateMcpResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateMcpResponseBodyData setAddresses(java.util.List<String> addresses) {
            this.addresses = addresses;
            return this;
        }
        public java.util.List<String> getAddresses() {
            return this.addresses;
        }

        public CreateMcpResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public CreateMcpResponseBodyData setAppliedVirtualConfig(CreateMcpResponseBodyDataAppliedVirtualConfig appliedVirtualConfig) {
            this.appliedVirtualConfig = appliedVirtualConfig;
            return this;
        }
        public CreateMcpResponseBodyDataAppliedVirtualConfig getAppliedVirtualConfig() {
            return this.appliedVirtualConfig;
        }

        public CreateMcpResponseBodyData setAuth(CreateMcpResponseBodyDataAuth auth) {
            this.auth = auth;
            return this;
        }
        public CreateMcpResponseBodyDataAuth getAuth() {
            return this.auth;
        }

        public CreateMcpResponseBodyData setBackendMcpProtocol(String backendMcpProtocol) {
            this.backendMcpProtocol = backendMcpProtocol;
            return this;
        }
        public String getBackendMcpProtocol() {
            return this.backendMcpProtocol;
        }

        public CreateMcpResponseBodyData setCustomTags(java.util.List<String> customTags) {
            this.customTags = customTags;
            return this;
        }
        public java.util.List<String> getCustomTags() {
            return this.customTags;
        }

        public CreateMcpResponseBodyData setDeploymentConfig(CreateMcpResponseBodyDataDeploymentConfig deploymentConfig) {
            this.deploymentConfig = deploymentConfig;
            return this;
        }
        public CreateMcpResponseBodyDataDeploymentConfig getDeploymentConfig() {
            return this.deploymentConfig;
        }

        public CreateMcpResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMcpResponseBodyData setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateMcpResponseBodyData setFunctionName(String functionName) {
            this.functionName = functionName;
            return this;
        }
        public String getFunctionName() {
            return this.functionName;
        }

        public CreateMcpResponseBodyData setMarketSource(CreateMcpResponseBodyDataMarketSource marketSource) {
            this.marketSource = marketSource;
            return this;
        }
        public CreateMcpResponseBodyDataMarketSource getMarketSource() {
            return this.marketSource;
        }

        public CreateMcpResponseBodyData setMcpServerConfig(String mcpServerConfig) {
            this.mcpServerConfig = mcpServerConfig;
            return this;
        }
        public String getMcpServerConfig() {
            return this.mcpServerConfig;
        }

        public CreateMcpResponseBodyData setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public CreateMcpResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateMcpResponseBodyData setOfficialTag(String officialTag) {
            this.officialTag = officialTag;
            return this;
        }
        public String getOfficialTag() {
            return this.officialTag;
        }

        public CreateMcpResponseBodyData setOperation(CreateMcpResponseBodyDataOperation operation) {
            this.operation = operation;
            return this;
        }
        public CreateMcpResponseBodyDataOperation getOperation() {
            return this.operation;
        }

        public CreateMcpResponseBodyData setOperationTaskId(String operationTaskId) {
            this.operationTaskId = operationTaskId;
            return this;
        }
        public String getOperationTaskId() {
            return this.operationTaskId;
        }

        public CreateMcpResponseBodyData setOriginProbe(CreateMcpResponseBodyDataOriginProbe originProbe) {
            this.originProbe = originProbe;
            return this;
        }
        public CreateMcpResponseBodyDataOriginProbe getOriginProbe() {
            return this.originProbe;
        }

        public CreateMcpResponseBodyData setOriginProtocolVersion(String originProtocolVersion) {
            this.originProtocolVersion = originProtocolVersion;
            return this;
        }
        public String getOriginProtocolVersion() {
            return this.originProtocolVersion;
        }

        public CreateMcpResponseBodyData setPermissionMode(String permissionMode) {
            this.permissionMode = permissionMode;
            return this;
        }
        public String getPermissionMode() {
            return this.permissionMode;
        }

        public CreateMcpResponseBodyData setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public CreateMcpResponseBodyData setResolvedImageUri(String resolvedImageUri) {
            this.resolvedImageUri = resolvedImageUri;
            return this;
        }
        public String getResolvedImageUri() {
            return this.resolvedImageUri;
        }

        public CreateMcpResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public CreateMcpResponseBodyData setSourceCount(Integer sourceCount) {
            this.sourceCount = sourceCount;
            return this;
        }
        public Integer getSourceCount() {
            return this.sourceCount;
        }

        public CreateMcpResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CreateMcpResponseBodyData setStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }
        public String getStatusReason() {
            return this.statusReason;
        }

        public CreateMcpResponseBodyData setStatusReasonCode(String statusReasonCode) {
            this.statusReasonCode = statusReasonCode;
            return this;
        }
        public String getStatusReasonCode() {
            return this.statusReasonCode;
        }

        public CreateMcpResponseBodyData setSwaggerConfig(String swaggerConfig) {
            this.swaggerConfig = swaggerConfig;
            return this;
        }
        public String getSwaggerConfig() {
            return this.swaggerConfig;
        }

        public CreateMcpResponseBodyData setTemplate(CreateMcpResponseBodyDataTemplate template) {
            this.template = template;
            return this;
        }
        public CreateMcpResponseBodyDataTemplate getTemplate() {
            return this.template;
        }

        public CreateMcpResponseBodyData setToolCount(Integer toolCount) {
            this.toolCount = toolCount;
            return this;
        }
        public Integer getToolCount() {
            return this.toolCount;
        }

        public CreateMcpResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateMcpResponseBodyData setUsageActive(Boolean usageActive) {
            this.usageActive = usageActive;
            return this;
        }
        public Boolean getUsageActive() {
            return this.usageActive;
        }

        public CreateMcpResponseBodyData setVirtualConfig(CreateMcpResponseBodyDataVirtualConfig virtualConfig) {
            this.virtualConfig = virtualConfig;
            return this;
        }
        public CreateMcpResponseBodyDataVirtualConfig getVirtualConfig() {
            return this.virtualConfig;
        }

    }

}
