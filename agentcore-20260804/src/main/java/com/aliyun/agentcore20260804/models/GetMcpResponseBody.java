// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetMcpResponseBody extends TeaModel {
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
    public GetMcpResponseBodyData data;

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
     * <p>Indicates whether the request was successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetMcpResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMcpResponseBody self = new GetMcpResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMcpResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetMcpResponseBody setData(GetMcpResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMcpResponseBodyData getData() {
        return this.data;
    }

    public GetMcpResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetMcpResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetMcpResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMcpResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools extends TeaModel {
        /**
         * <p>Required for virtual MCP: the SHA-256 definition digest returned by ListMcpTools or validation results.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("expectedDigest")
        public String expectedDigest;

        /**
         * <p>Required for virtual MCP: the source tool name.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        public static GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools self = new GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools setExpectedDigest(String expectedDigest) {
            this.expectedDigest = expectedDigest;
            return this;
        }
        public String getExpectedDigest() {
            return this.expectedDigest;
        }

        public GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetMcpResponseBodyDataAppliedVirtualConfigSources extends TeaModel {
        /**
         * <p>Required for virtual MCP: the source MCP ID of the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-source-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>Required for virtual MCP: the manually selected tools. At least one tool must be selected per source, and up to 100 tools can be selected across all sources.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools> tools;

        public static GetMcpResponseBodyDataAppliedVirtualConfigSources build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAppliedVirtualConfigSources self = new GetMcpResponseBodyDataAppliedVirtualConfigSources();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAppliedVirtualConfigSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public GetMcpResponseBodyDataAppliedVirtualConfigSources setTools(java.util.List<GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataAppliedVirtualConfigSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class GetMcpResponseBodyDataAppliedVirtualConfig extends TeaModel {
        /**
         * <p>The source MCPs selected by the virtual MCP.</p>
         */
        @NameInMap("sources")
        public java.util.List<GetMcpResponseBodyDataAppliedVirtualConfigSources> sources;

        public static GetMcpResponseBodyDataAppliedVirtualConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAppliedVirtualConfig self = new GetMcpResponseBodyDataAppliedVirtualConfig();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAppliedVirtualConfig setSources(java.util.List<GetMcpResponseBodyDataAppliedVirtualConfigSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataAppliedVirtualConfigSources> getSources() {
            return this.sources;
        }

    }

    public static class GetMcpResponseBodyDataAuthCodePackage extends TeaModel {
        /**
         * <p>The API key used to authenticate the MCP caller.</p>
         * 
         * <strong>example:</strong>
         * <p>example-api-key</p>
         */
        @NameInMap("apiKey")
        public String apiKey;

        /**
         * <p>The name of the request header that carries the API Key.</p>
         * 
         * <strong>example:</strong>
         * <p>X-API-Key</p>
         */
        @NameInMap("headerName")
        public String headerName;

        public static GetMcpResponseBodyDataAuthCodePackage build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAuthCodePackage self = new GetMcpResponseBodyDataAuthCodePackage();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAuthCodePackage setApiKey(String apiKey) {
            this.apiKey = apiKey;
            return this;
        }
        public String getApiKey() {
            return this.apiKey;
        }

        public GetMcpResponseBodyDataAuthCodePackage setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

    }

    public static class GetMcpResponseBodyDataAuthDirectProxy extends TeaModel {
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

        public static GetMcpResponseBodyDataAuthDirectProxy build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAuthDirectProxy self = new GetMcpResponseBodyDataAuthDirectProxy();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAuthDirectProxy setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMcpResponseBodyDataAuthDirectProxy setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetMcpResponseBodyDataAuthHttpToMcp extends TeaModel {
        /**
         * <p>The authentication credential.</p>
         * 
         * <strong>example:</strong>
         * <p>example-credential</p>
         */
        @NameInMap("credential")
        public String credential;

        /**
         * <p>The authentication scheme ID.</p>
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
         * <p>The location of the credential.</p>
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

        public static GetMcpResponseBodyDataAuthHttpToMcp build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAuthHttpToMcp self = new GetMcpResponseBodyDataAuthHttpToMcp();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAuthHttpToMcp setCredential(String credential) {
            this.credential = credential;
            return this;
        }
        public String getCredential() {
            return this.credential;
        }

        public GetMcpResponseBodyDataAuthHttpToMcp setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetMcpResponseBodyDataAuthHttpToMcp setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMcpResponseBodyDataAuthHttpToMcp setPosition(String position) {
            this.position = position;
            return this;
        }
        public String getPosition() {
            return this.position;
        }

        public GetMcpResponseBodyDataAuthHttpToMcp setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetMcpResponseBodyDataAuth extends TeaModel {
        /**
         * <p>The authentication method for direct connection.</p>
         * 
         * <strong>example:</strong>
         * <p>OAUTH2</p>
         */
        @NameInMap("authenticationType")
        public String authenticationType;

        /**
         * <p>The caller API Key authentication configuration for code deployment MCP.</p>
         */
        @NameInMap("codePackage")
        public GetMcpResponseBodyDataAuthCodePackage codePackage;

        /**
         * <p>The authentication configuration for direct proxy.</p>
         */
        @NameInMap("directProxy")
        public GetMcpResponseBodyDataAuthDirectProxy directProxy;

        /**
         * <p>Specifies whether the configuration is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The list of HTTP-to-MCP authentication configurations.</p>
         */
        @NameInMap("httpToMcp")
        public java.util.List<GetMcpResponseBodyDataAuthHttpToMcp> httpToMcp;

        /**
         * <p>The ID of the OAuth2 credential.</p>
         * 
         * <strong>example:</strong>
         * <p>cred-123456789d3c4efbbc7db5677856744a</p>
         */
        @NameInMap("oauth2CredentialId")
        public String oauth2CredentialId;

        public static GetMcpResponseBodyDataAuth build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataAuth self = new GetMcpResponseBodyDataAuth();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataAuth setAuthenticationType(String authenticationType) {
            this.authenticationType = authenticationType;
            return this;
        }
        public String getAuthenticationType() {
            return this.authenticationType;
        }

        public GetMcpResponseBodyDataAuth setCodePackage(GetMcpResponseBodyDataAuthCodePackage codePackage) {
            this.codePackage = codePackage;
            return this;
        }
        public GetMcpResponseBodyDataAuthCodePackage getCodePackage() {
            return this.codePackage;
        }

        public GetMcpResponseBodyDataAuth setDirectProxy(GetMcpResponseBodyDataAuthDirectProxy directProxy) {
            this.directProxy = directProxy;
            return this;
        }
        public GetMcpResponseBodyDataAuthDirectProxy getDirectProxy() {
            return this.directProxy;
        }

        public GetMcpResponseBodyDataAuth setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMcpResponseBodyDataAuth setHttpToMcp(java.util.List<GetMcpResponseBodyDataAuthHttpToMcp> httpToMcp) {
            this.httpToMcp = httpToMcp;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataAuthHttpToMcp> getHttpToMcp() {
            return this.httpToMcp;
        }

        public GetMcpResponseBodyDataAuth setOauth2CredentialId(String oauth2CredentialId) {
            this.oauth2CredentialId = oauth2CredentialId;
            return this;
        }
        public String getOauth2CredentialId() {
            return this.oauth2CredentialId;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigAccessControl extends TeaModel {
        /**
         * <p>The AgentCore credential referenced when the mode is CREDENTIAL.</p>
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
         * <p>The access control mode. ANONYMOUS indicates anonymous access. CREDENTIAL indicates the use of AgentCore access credentials.</p>
         * 
         * <strong>example:</strong>
         * <p>CREDENTIAL</p>
         */
        @NameInMap("mode")
        @Deprecated
        public String mode;

        public static GetMcpResponseBodyDataDeploymentConfigAccessControl build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigAccessControl self = new GetMcpResponseBodyDataDeploymentConfigAccessControl();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public GetMcpResponseBodyDataDeploymentConfigAccessControl setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

        @Deprecated
        public GetMcpResponseBodyDataDeploymentConfigAccessControl setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        @Deprecated
        public GetMcpResponseBodyDataDeploymentConfigAccessControl setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to enable authorization.</p>
         */
        @NameInMap("authorizationEnabled")
        public Boolean authorizationEnabled;

        /**
         * <p>The credential provider ARN.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:agentidentity:cn-hangzhou:1234567890123456:provider/example</p>
         */
        @NameInMap("credentialProviderArn")
        public String credentialProviderArn;

        /**
         * <p>The credential provider type.</p>
         * 
         * <strong>example:</strong>
         * <p>oauth2</p>
         */
        @NameInMap("credentialProviderType")
        public String credentialProviderType;

        /**
         * <p>Specifies whether to enable agent identity.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration self = new GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setAuthorizationEnabled(Boolean authorizationEnabled) {
            this.authorizationEnabled = authorizationEnabled;
            return this;
        }
        public Boolean getAuthorizationEnabled() {
            return this.authorizationEnabled;
        }

        public GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setCredentialProviderArn(String credentialProviderArn) {
            this.credentialProviderArn = credentialProviderArn;
            return this;
        }
        public String getCredentialProviderArn() {
            return this.credentialProviderArn;
        }

        public GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setCredentialProviderType(String credentialProviderType) {
            this.credentialProviderType = credentialProviderType;
            return this;
        }
        public String getCredentialProviderType() {
            return this.credentialProviderType;
        }

        public GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigCodeConfiguration extends TeaModel {
        /**
         * <p>The temporary code package token returned by GetMcpCodePackageUploadUrl. It is used to create or update a code deployment after a presigned upload is completed.</p>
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
         * <p>The runtime environment for the code package, such as python3.13, nodejs22, or java17.</p>
         * 
         * <strong>example:</strong>
         * <p>python3.13</p>
         */
        @NameInMap("language")
        public String language;

        /**
         * <p>The name of the customer-owned OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>agentcore-my-bucket-hz</p>
         */
        @NameInMap("ossBucketName")
        public String ossBucketName;

        /**
         * <p>The object key of the code package in the customer-owned OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp/releases/server-v1.zip</p>
         */
        @NameInMap("ossObjectName")
        public String ossObjectName;

        public static GetMcpResponseBodyDataDeploymentConfigCodeConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigCodeConfiguration self = new GetMcpResponseBodyDataDeploymentConfigCodeConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration setCodePackageToken(String codePackageToken) {
            this.codePackageToken = codePackageToken;
            return this;
        }
        public String getCodePackageToken() {
            return this.codePackageToken;
        }

        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration setCommand(java.util.List<String> command) {
            this.command = command;
            return this;
        }
        public java.util.List<String> getCommand() {
            return this.command;
        }

        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration setLanguage(String language) {
            this.language = language;
            return this;
        }
        public String getLanguage() {
            return this.language;
        }

        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration setOssBucketName(String ossBucketName) {
            this.ossBucketName = ossBucketName;
            return this;
        }
        public String getOssBucketName() {
            return this.ossBucketName;
        }

        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration setOssObjectName(String ossObjectName) {
            this.ossObjectName = ossObjectName;
            return this;
        }
        public String getOssObjectName() {
            return this.ossObjectName;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig extends TeaModel {
        /**
         * <p>The password for the image registry.</p>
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

        public static GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig self = new GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig extends TeaModel {
        /**
         * <p>Specifies whether to skip certificate verification.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("insecure")
        public Boolean insecure;

        /**
         * <p>The root certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>LS0tLS1CRUdJTi...</p>
         */
        @NameInMap("rootCaCertBase64")
        public String rootCaCertBase64;

        public static GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig self = new GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig setInsecure(Boolean insecure) {
            this.insecure = insecure;
            return this;
        }
        public Boolean getInsecure() {
            return this.insecure;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig setRootCaCertBase64(String rootCaCertBase64) {
            this.rootCaCertBase64 = rootCaCertBase64;
            return this;
        }
        public String getRootCaCertBase64() {
            return this.rootCaCertBase64;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig extends TeaModel {
        /**
         * <p>The ID of the security group.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The ID of the vSwitch.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>VPC ID</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig self = new GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig extends TeaModel {
        /**
         * <p>The authentication configuration for the image registry.</p>
         */
        @NameInMap("authConfig")
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig authConfig;

        /**
         * <p>The certificate configuration for the image registry.</p>
         */
        @NameInMap("certConfig")
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig certConfig;

        /**
         * <p>The network configuration for pulling images.</p>
         */
        @NameInMap("networkConfig")
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig networkConfig;

        public static GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig self = new GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig setAuthConfig(GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig authConfig) {
            this.authConfig = authConfig;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigAuthConfig getAuthConfig() {
            return this.authConfig;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig setCertConfig(GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig certConfig) {
            this.certConfig = certConfig;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigCertConfig getCertConfig() {
            return this.certConfig;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig setNetworkConfig(GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig networkConfig) {
            this.networkConfig = networkConfig;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfigNetworkConfig getNetworkConfig() {
            return this.networkConfig;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigContainerConfiguration extends TeaModel {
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
         * <p>The entrypoint arguments for the container.</p>
         */
        @NameInMap("entrypoint")
        public java.util.List<String> entrypoint;

        /**
         * <p>The address of the container image.</p>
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
         * <p>The MCP runtime mode. Custom containers must currently expose the standard MCP themselves. The value is SELF_HOSTED.</p>
         * 
         * <strong>example:</strong>
         * <p>SELF_HOSTED</p>
         */
        @NameInMap("mcpRuntimeMode")
        public String mcpRuntimeMode;

        /**
         * <p>The configuration of the custom image registry.</p>
         */
        @NameInMap("registryConfig")
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig registryConfig;

        /**
         * <p>The container source type. Currently, this value is fixed as CONTAINER_IMAGE.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTAINER_IMAGE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        public static GetMcpResponseBodyDataDeploymentConfigContainerConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigContainerConfiguration self = new GetMcpResponseBodyDataDeploymentConfigContainerConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setAcrInstanceId(String acrInstanceId) {
            this.acrInstanceId = acrInstanceId;
            return this;
        }
        public String getAcrInstanceId() {
            return this.acrInstanceId;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setCommand(java.util.List<String> command) {
            this.command = command;
            return this;
        }
        public java.util.List<String> getCommand() {
            return this.command;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setEntrypoint(java.util.List<String> entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public java.util.List<String> getEntrypoint() {
            return this.entrypoint;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setImageRegistryType(String imageRegistryType) {
            this.imageRegistryType = imageRegistryType;
            return this;
        }
        public String getImageRegistryType() {
            return this.imageRegistryType;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setMcpRuntimeMode(String mcpRuntimeMode) {
            this.mcpRuntimeMode = mcpRuntimeMode;
            return this;
        }
        public String getMcpRuntimeMode() {
            return this.mcpRuntimeMode;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setRegistryConfig(GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig registryConfig) {
            this.registryConfig = registryConfig;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigContainerConfigurationRegistryConfig getRegistryConfig() {
            return this.registryConfig;
        }

        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks extends TeaModel {
        /**
         * <p>The hook API version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("apiVersion")
        public String apiVersion;

        /**
         * <p>The hook description.</p>
         * 
         * <strong>example:</strong>
         * <p>Log MCP tool invocation</p>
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
         * <p>The hook request headers.</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The hook timeout in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3000</p>
         */
        @NameInMap("timeout")
        public Integer timeout;

        /**
         * <p>The hook callback URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/mcp-hook">https://example.com/mcp-hook</a></p>
         */
        @NameInMap("url")
        public String url;

        public static GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks self = new GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setEvent(String event) {
            this.event = event;
            return this;
        }
        public String getEvent() {
            return this.event;
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setTimeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }
        public Integer getTimeout() {
            return this.timeout;
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigHookConfiguration extends TeaModel {
        /**
         * <p>Executes the PRE_LIST_TOOLS, PRE_CALL_TOOL, POST_LIST_TOOLS, and POST_CALL_TOOL hooks in the order of the array.</p>
         */
        @NameInMap("hooks")
        public java.util.List<GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks> hooks;

        public static GetMcpResponseBodyDataDeploymentConfigHookConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigHookConfiguration self = new GetMcpResponseBodyDataDeploymentConfigHookConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigHookConfiguration setHooks(java.util.List<GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks> hooks) {
            this.hooks = hooks;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataDeploymentConfigHookConfigurationHooks> getHooks() {
            return this.hooks;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigLogConfiguration extends TeaModel {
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
         * <p>The start rule for Function Compute log splitting.</p>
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
         * <p>The name of the Log Service project.</p>
         * 
         * <strong>example:</strong>
         * <p>agentcore-mcp-logs</p>
         */
        @NameInMap("project")
        public String project;

        public static GetMcpResponseBodyDataDeploymentConfigLogConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigLogConfiguration self = new GetMcpResponseBodyDataDeploymentConfigLogConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration setEnableInstanceMetrics(Boolean enableInstanceMetrics) {
            this.enableInstanceMetrics = enableInstanceMetrics;
            return this;
        }
        public Boolean getEnableInstanceMetrics() {
            return this.enableInstanceMetrics;
        }

        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration setEnableRequestMetrics(Boolean enableRequestMetrics) {
            this.enableRequestMetrics = enableRequestMetrics;
            return this;
        }
        public Boolean getEnableRequestMetrics() {
            return this.enableRequestMetrics;
        }

        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration setLogBeginRule(String logBeginRule) {
            this.logBeginRule = logBeginRule;
            return this;
        }
        public String getLogBeginRule() {
            return this.logBeginRule;
        }

        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigMcpConfiguration extends TeaModel {
        /**
         * <p>The MCP endpoint path, such as /mcp or /sse.</p>
         * 
         * <strong>example:</strong>
         * <p>/mcp</p>
         */
        @NameInMap("endpointPath")
        public String endpointPath;

        /**
         * <p>The maximum number of concurrent sessions per instance. Currently fixed at 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("sessionConcurrencyPerInstance")
        public Integer sessionConcurrencyPerInstance;

        /**
         * <p>The session idle timeout, in seconds. Default value: 1800.</p>
         * 
         * <strong>example:</strong>
         * <p>1800</p>
         */
        @NameInMap("sessionIdleTimeoutSeconds")
        public Integer sessionIdleTimeoutSeconds;

        /**
         * <p>The maximum session lifetime, in seconds. Default value: 21600.</p>
         * 
         * <strong>example:</strong>
         * <p>21600</p>
         */
        @NameInMap("sessionMaxLifetimeSeconds")
        public Integer sessionMaxLifetimeSeconds;

        /**
         * <p>The session mode.</p>
         * 
         * <strong>example:</strong>
         * <p>STATEFUL</p>
         */
        @NameInMap("sessionMode")
        public String sessionMode;

        public static GetMcpResponseBodyDataDeploymentConfigMcpConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigMcpConfiguration self = new GetMcpResponseBodyDataDeploymentConfigMcpConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration setEndpointPath(String endpointPath) {
            this.endpointPath = endpointPath;
            return this;
        }
        public String getEndpointPath() {
            return this.endpointPath;
        }

        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionConcurrencyPerInstance(Integer sessionConcurrencyPerInstance) {
            this.sessionConcurrencyPerInstance = sessionConcurrencyPerInstance;
            return this;
        }
        public Integer getSessionConcurrencyPerInstance() {
            return this.sessionConcurrencyPerInstance;
        }

        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionIdleTimeoutSeconds(Integer sessionIdleTimeoutSeconds) {
            this.sessionIdleTimeoutSeconds = sessionIdleTimeoutSeconds;
            return this;
        }
        public Integer getSessionIdleTimeoutSeconds() {
            return this.sessionIdleTimeoutSeconds;
        }

        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionMaxLifetimeSeconds(Integer sessionMaxLifetimeSeconds) {
            this.sessionMaxLifetimeSeconds = sessionMaxLifetimeSeconds;
            return this;
        }
        public Integer getSessionMaxLifetimeSeconds() {
            return this.sessionMaxLifetimeSeconds;
        }

        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration setSessionMode(String sessionMode) {
            this.sessionMode = sessionMode;
            return this;
        }
        public String getSessionMode() {
            return this.sessionMode;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints extends TeaModel {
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
         * <p>The NAS server address.</p>
         * 
         * <strong>example:</strong>
         * <p>example.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("serverAddr")
        public String serverAddr;

        public static GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints self = new GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints setEnableTls(Boolean enableTls) {
            this.enableTls = enableTls;
            return this;
        }
        public Boolean getEnableTls() {
            return this.enableTls;
        }

        public GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints setMountDir(String mountDir) {
            this.mountDir = mountDir;
            return this;
        }
        public String getMountDir() {
            return this.mountDir;
        }

        public GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints setServerAddr(String serverAddr) {
            this.serverAddr = serverAddr;
            return this;
        }
        public String getServerAddr() {
            return this.serverAddr;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigNasConfiguration extends TeaModel {
        /**
         * <p>The group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("groupId")
        public Integer groupId;

        /**
         * <p>The list of NAS mount points.</p>
         */
        @NameInMap("mountPoints")
        public java.util.List<GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints> mountPoints;

        /**
         * <p>The user ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        @NameInMap("userId")
        public Integer userId;

        public static GetMcpResponseBodyDataDeploymentConfigNasConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigNasConfiguration self = new GetMcpResponseBodyDataDeploymentConfigNasConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigNasConfiguration setGroupId(Integer groupId) {
            this.groupId = groupId;
            return this;
        }
        public Integer getGroupId() {
            return this.groupId;
        }

        public GetMcpResponseBodyDataDeploymentConfigNasConfiguration setMountPoints(java.util.List<GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints> mountPoints) {
            this.mountPoints = mountPoints;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataDeploymentConfigNasConfigurationMountPoints> getMountPoints() {
            return this.mountPoints;
        }

        public GetMcpResponseBodyDataDeploymentConfigNasConfiguration setUserId(Integer userId) {
            this.userId = userId;
            return this;
        }
        public Integer getUserId() {
            return this.userId;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration extends TeaModel {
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
         * <p>The VPC ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration self = new GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration setNetworkMode(String networkMode) {
            this.networkMode = networkMode;
            return this;
        }
        public String getNetworkMode() {
            return this.networkMode;
        }

        public GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints extends TeaModel {
        /**
         * <p>The name of the OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>example-bucket</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The OSS bucket path.</p>
         * 
         * <strong>example:</strong>
         * <p>/data</p>
         */
        @NameInMap("bucketPath")
        public String bucketPath;

        /**
         * <p>The OSS endpoint.</p>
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
         * <p>Specifies whether the mount point is read-only.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints self = new GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setBucketPath(String bucketPath) {
            this.bucketPath = bucketPath;
            return this;
        }
        public String getBucketPath() {
            return this.bucketPath;
        }

        public GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setMountDir(String mountDir) {
            this.mountDir = mountDir;
            return this;
        }
        public String getMountDir() {
            return this.mountDir;
        }

        public GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration extends TeaModel {
        /**
         * <p>The list of OSS mount points.</p>
         */
        @NameInMap("mountPoints")
        public java.util.List<GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints> mountPoints;

        public static GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration self = new GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration setMountPoints(java.util.List<GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints> mountPoints) {
            this.mountPoints = mountPoints;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataDeploymentConfigOssMountConfigurationMountPoints> getMountPoints() {
            return this.mountPoints;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to enable parameter transformation and result enhancement.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The reserved reference for the parameter transformation and result enhancement rule set.</p>
         * 
         * <strong>example:</strong>
         * <p>rules-1</p>
         */
        @NameInMap("ruleSetId")
        public String ruleSetId;

        /**
         * <p>The transformation rule version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("version")
        public String version;

        public static GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration self = new GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration setRuleSetId(String ruleSetId) {
            this.ruleSetId = ruleSetId;
            return this;
        }
        public String getRuleSetId() {
            return this.ruleSetId;
        }

        public GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigProxyConfiguration extends TeaModel {
        /**
         * <p>Specifies whether to enable the MCP proxy.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetMcpResponseBodyDataDeploymentConfigProxyConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigProxyConfiguration self = new GetMcpResponseBodyDataDeploymentConfigProxyConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigProxyConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration extends TeaModel {
        /**
         * <p>The CPU size, in cores. Default value: 0.25.</p>
         * 
         * <strong>example:</strong>
         * <p>0.25</p>
         */
        @NameInMap("cpu")
        public Double cpu;

        /**
         * <p>The ephemeral disk size, in MB. Valid values: 512 and 10240.</p>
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
         * <p>The ARN of the RAM role used by user code to access downstream Alibaba Cloud resources.</p>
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
         * <p>The memory size, in MB. Default value: 512.</p>
         * 
         * <strong>example:</strong>
         * <p>512</p>
         */
        @NameInMap("memory")
        public Integer memory;

        /**
         * <p>The service port. Default value: 9000.</p>
         * 
         * <strong>example:</strong>
         * <p>9000</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The function timeout period, in seconds. Default value: 300.</p>
         * 
         * <strong>example:</strong>
         * <p>300</p>
         */
        @NameInMap("timeout")
        public Integer timeout;

        public static GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration self = new GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setCpu(Double cpu) {
            this.cpu = cpu;
            return this;
        }
        public Double getCpu() {
            return this.cpu;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setDiskSize(Integer diskSize) {
            this.diskSize = diskSize;
            return this;
        }
        public Integer getDiskSize() {
            return this.diskSize;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setEnvironmentVariables(java.util.Map<String, String> environmentVariables) {
            this.environmentVariables = environmentVariables;
            return this;
        }
        public java.util.Map<String, String> getEnvironmentVariables() {
            return this.environmentVariables;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setExecutionRoleArn(String executionRoleArn) {
            this.executionRoleArn = executionRoleArn;
            return this;
        }
        public String getExecutionRoleArn() {
            return this.executionRoleArn;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setInstanceConcurrency(Integer instanceConcurrency) {
            this.instanceConcurrency = instanceConcurrency;
            return this;
        }
        public Integer getInstanceConcurrency() {
            return this.instanceConcurrency;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setMemory(Integer memory) {
            this.memory = memory;
            return this;
        }
        public Integer getMemory() {
            return this.memory;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration setTimeout(Integer timeout) {
            this.timeout = timeout;
            return this;
        }
        public Integer getTimeout() {
            return this.timeout;
        }

    }

    public static class GetMcpResponseBodyDataDeploymentConfig extends TeaModel {
        /**
         * <p>The MCP entry access control.</p>
         */
        @NameInMap("accessControl")
        @Deprecated
        public GetMcpResponseBodyDataDeploymentConfigAccessControl accessControl;

        /**
         * <p>The agent identity configuration.</p>
         */
        @NameInMap("agentIdentityConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration agentIdentityConfiguration;

        /**
         * <p>The artifact type. Code indicates a ZIP code package. Container indicates a custom container.</p>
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
        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration codeConfiguration;

        /**
         * <p>The custom container configuration.</p>
         */
        @NameInMap("containerConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration containerConfiguration;

        /**
         * <p>The hook configuration.</p>
         */
        @NameInMap("hookConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigHookConfiguration hookConfiguration;

        /**
         * <p>The log configuration.</p>
         */
        @NameInMap("logConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration logConfiguration;

        /**
         * <p>The MCP session configuration.</p>
         */
        @NameInMap("mcpConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration mcpConfiguration;

        /**
         * <p>The NAS storage configuration.</p>
         */
        @NameInMap("nasConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigNasConfiguration nasConfiguration;

        /**
         * <p>The network configuration.</p>
         */
        @NameInMap("networkConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration networkConfiguration;

        /**
         * <p>The OSS mount configuration.</p>
         */
        @NameInMap("ossMountConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration ossMountConfiguration;

        /**
         * <p>The parameter transformation and result enhancement configuration.</p>
         */
        @NameInMap("parameterTransformConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration parameterTransformConfiguration;

        /**
         * <p>The MCP proxy configuration.</p>
         */
        @NameInMap("proxyConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigProxyConfiguration proxyConfiguration;

        /**
         * <p>The runtime and resource configuration.</p>
         */
        @NameInMap("runtimeConfiguration")
        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration runtimeConfiguration;

        public static GetMcpResponseBodyDataDeploymentConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataDeploymentConfig self = new GetMcpResponseBodyDataDeploymentConfig();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public GetMcpResponseBodyDataDeploymentConfig setAccessControl(GetMcpResponseBodyDataDeploymentConfigAccessControl accessControl) {
            this.accessControl = accessControl;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigAccessControl getAccessControl() {
            return this.accessControl;
        }

        public GetMcpResponseBodyDataDeploymentConfig setAgentIdentityConfiguration(GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration agentIdentityConfiguration) {
            this.agentIdentityConfiguration = agentIdentityConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigAgentIdentityConfiguration getAgentIdentityConfiguration() {
            return this.agentIdentityConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setArtifactType(String artifactType) {
            this.artifactType = artifactType;
            return this;
        }
        public String getArtifactType() {
            return this.artifactType;
        }

        public GetMcpResponseBodyDataDeploymentConfig setCodeConfiguration(GetMcpResponseBodyDataDeploymentConfigCodeConfiguration codeConfiguration) {
            this.codeConfiguration = codeConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigCodeConfiguration getCodeConfiguration() {
            return this.codeConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setContainerConfiguration(GetMcpResponseBodyDataDeploymentConfigContainerConfiguration containerConfiguration) {
            this.containerConfiguration = containerConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigContainerConfiguration getContainerConfiguration() {
            return this.containerConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setHookConfiguration(GetMcpResponseBodyDataDeploymentConfigHookConfiguration hookConfiguration) {
            this.hookConfiguration = hookConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigHookConfiguration getHookConfiguration() {
            return this.hookConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setLogConfiguration(GetMcpResponseBodyDataDeploymentConfigLogConfiguration logConfiguration) {
            this.logConfiguration = logConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigLogConfiguration getLogConfiguration() {
            return this.logConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setMcpConfiguration(GetMcpResponseBodyDataDeploymentConfigMcpConfiguration mcpConfiguration) {
            this.mcpConfiguration = mcpConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigMcpConfiguration getMcpConfiguration() {
            return this.mcpConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setNasConfiguration(GetMcpResponseBodyDataDeploymentConfigNasConfiguration nasConfiguration) {
            this.nasConfiguration = nasConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigNasConfiguration getNasConfiguration() {
            return this.nasConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setNetworkConfiguration(GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration networkConfiguration) {
            this.networkConfiguration = networkConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigNetworkConfiguration getNetworkConfiguration() {
            return this.networkConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setOssMountConfiguration(GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration ossMountConfiguration) {
            this.ossMountConfiguration = ossMountConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigOssMountConfiguration getOssMountConfiguration() {
            return this.ossMountConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setParameterTransformConfiguration(GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration parameterTransformConfiguration) {
            this.parameterTransformConfiguration = parameterTransformConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigParameterTransformConfiguration getParameterTransformConfiguration() {
            return this.parameterTransformConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setProxyConfiguration(GetMcpResponseBodyDataDeploymentConfigProxyConfiguration proxyConfiguration) {
            this.proxyConfiguration = proxyConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigProxyConfiguration getProxyConfiguration() {
            return this.proxyConfiguration;
        }

        public GetMcpResponseBodyDataDeploymentConfig setRuntimeConfiguration(GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration runtimeConfiguration) {
            this.runtimeConfiguration = runtimeConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfigRuntimeConfiguration getRuntimeConfiguration() {
            return this.runtimeConfiguration;
        }

    }

    public static class GetMcpResponseBodyDataHeaderPassthrough extends TeaModel {
        /**
         * <p>Specifies whether to enable request header pass-through for direct connection MCP. A value of true indicates that the request headers specified in headerNames are passed through. A value of false indicates that pass-through is disabled. This switch is independent of the backend authentication switch.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The names of the headers to be passed through.</p>
         */
        @NameInMap("headerNames")
        public java.util.List<String> headerNames;

        public static GetMcpResponseBodyDataHeaderPassthrough build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataHeaderPassthrough self = new GetMcpResponseBodyDataHeaderPassthrough();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataHeaderPassthrough setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMcpResponseBodyDataHeaderPassthrough setHeaderNames(java.util.List<String> headerNames) {
            this.headerNames = headerNames;
            return this;
        }
        public java.util.List<String> getHeaderNames() {
            return this.headerNames;
        }

    }

    public static class GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition extends TeaModel {
        /**
         * <p>The JSON Schema for input parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{}}</p>
         */
        @NameInMap("inputSchema")
        public String inputSchema;

        /**
         * <p>The JSON Schema for output results.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;object&quot;,&quot;properties&quot;:{&quot;time&quot;:{&quot;type&quot;:&quot;string&quot;}}}</p>
         */
        @NameInMap("outputSchema")
        public String outputSchema;

        /**
         * <p>The description of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>Get the current time</p>
         */
        @NameInMap("toolDescription")
        public String toolDescription;

        /**
         * <p>The name of the tool.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("toolName")
        public String toolName;

        public static GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition self = new GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition setInputSchema(String inputSchema) {
            this.inputSchema = inputSchema;
            return this;
        }
        public String getInputSchema() {
            return this.inputSchema;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition setOutputSchema(String outputSchema) {
            this.outputSchema = outputSchema;
            return this;
        }
        public String getOutputSchema() {
            return this.outputSchema;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition setToolDescription(String toolDescription) {
            this.toolDescription = toolDescription;
            return this;
        }
        public String getToolDescription() {
            return this.toolDescription;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition setToolName(String toolName) {
            this.toolName = toolName;
            return this;
        }
        public String getToolName() {
            return this.toolName;
        }

    }

    public static class GetMcpResponseBodyDataLastValidationItemsSourcesTools extends TeaModel {
        /**
         * <p>The current definition. This field is not returned if reading fails or the tool does not exist.</p>
         */
        @NameInMap("currentDefinition")
        public GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition currentDefinition;

        /**
         * <p>The digest of the current definition.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("currentDigest")
        public String currentDigest;

        /**
         * <p>The name of the source tool.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The digest saved when the tool was selected.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("savedDigest")
        public String savedDigest;

        /**
         * <p>The tool status. Valid values: UNCHANGED, CHANGED, REMOVED, and UNKNOWN.</p>
         * 
         * <strong>example:</strong>
         * <p>UNCHANGED</p>
         */
        @NameInMap("status")
        public String status;

        public static GetMcpResponseBodyDataLastValidationItemsSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataLastValidationItemsSourcesTools self = new GetMcpResponseBodyDataLastValidationItemsSourcesTools();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesTools setCurrentDefinition(GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition currentDefinition) {
            this.currentDefinition = currentDefinition;
            return this;
        }
        public GetMcpResponseBodyDataLastValidationItemsSourcesToolsCurrentDefinition getCurrentDefinition() {
            return this.currentDefinition;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesTools setCurrentDigest(String currentDigest) {
            this.currentDigest = currentDigest;
            return this;
        }
        public String getCurrentDigest() {
            return this.currentDigest;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesTools setSavedDigest(String savedDigest) {
            this.savedDigest = savedDigest;
            return this;
        }
        public String getSavedDigest() {
            return this.savedDigest;
        }

        public GetMcpResponseBodyDataLastValidationItemsSourcesTools setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetMcpResponseBodyDataLastValidationItemsSources extends TeaModel {
        /**
         * <p>The IDs of the virtual MCPs that reference this source. This field is for display purposes only.</p>
         */
        @NameInMap("affectedVirtualMcps")
        public java.util.List<String> affectedVirtualMcps;

        /**
         * <p>The time when the source was checked, in UTC ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T10:00:03Z</p>
         */
        @NameInMap("checkedAt")
        public String checkedAt;

        /**
         * <p>The source MCP ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-source-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>The reason code for an unreadable source. Read failures are not treated as tool deletions.</p>
         * 
         * <strong>example:</strong>
         * <p>SourceUnavailable</p>
         */
        @NameInMap("reasonCode")
        public String reasonCode;

        /**
         * <p>The read status of the source: AVAILABLE or UNKNOWN.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The validation results of the selected tools.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetMcpResponseBodyDataLastValidationItemsSourcesTools> tools;

        public static GetMcpResponseBodyDataLastValidationItemsSources build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataLastValidationItemsSources self = new GetMcpResponseBodyDataLastValidationItemsSources();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataLastValidationItemsSources setAffectedVirtualMcps(java.util.List<String> affectedVirtualMcps) {
            this.affectedVirtualMcps = affectedVirtualMcps;
            return this;
        }
        public java.util.List<String> getAffectedVirtualMcps() {
            return this.affectedVirtualMcps;
        }

        public GetMcpResponseBodyDataLastValidationItemsSources setCheckedAt(String checkedAt) {
            this.checkedAt = checkedAt;
            return this;
        }
        public String getCheckedAt() {
            return this.checkedAt;
        }

        public GetMcpResponseBodyDataLastValidationItemsSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public GetMcpResponseBodyDataLastValidationItemsSources setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public GetMcpResponseBodyDataLastValidationItemsSources setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMcpResponseBodyDataLastValidationItemsSources setTools(java.util.List<GetMcpResponseBodyDataLastValidationItemsSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataLastValidationItemsSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class GetMcpResponseBodyDataLastValidationItems extends TeaModel {
        /**
         * <p>The revision number checked in this validation.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("checkedRevision")
        public Long checkedRevision;

        /**
         * <p>The results returned by source.</p>
         */
        @NameInMap("sources")
        public java.util.List<GetMcpResponseBodyDataLastValidationItemsSources> sources;

        /**
         * <p>The ID of the checked virtual MCP.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-virtual-1</p>
         */
        @NameInMap("virtualMcpServerId")
        public String virtualMcpServerId;

        public static GetMcpResponseBodyDataLastValidationItems build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataLastValidationItems self = new GetMcpResponseBodyDataLastValidationItems();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataLastValidationItems setCheckedRevision(Long checkedRevision) {
            this.checkedRevision = checkedRevision;
            return this;
        }
        public Long getCheckedRevision() {
            return this.checkedRevision;
        }

        public GetMcpResponseBodyDataLastValidationItems setSources(java.util.List<GetMcpResponseBodyDataLastValidationItemsSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataLastValidationItemsSources> getSources() {
            return this.sources;
        }

        public GetMcpResponseBodyDataLastValidationItems setVirtualMcpServerId(String virtualMcpServerId) {
            this.virtualMcpServerId = virtualMcpServerId;
            return this;
        }
        public String getVirtualMcpServerId() {
            return this.virtualMcpServerId;
        }

    }

    public static class GetMcpResponseBodyDataLastValidation extends TeaModel {
        /**
         * <p>The submission time of the validation, in UTC ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T10:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The reason code for the task failure.</p>
         * 
         * <strong>example:</strong>
         * <p>ValidationFailed</p>
         */
        @NameInMap("failureCode")
        public String failureCode;

        /**
         * <p>The description of the reason for the task failure.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed to validate virtual MCP tools.</p>
         */
        @NameInMap("failureMessage")
        public String failureMessage;

        /**
         * <p>The completion time of the validation, in UTC ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-25T10:00:05Z</p>
         */
        @NameInMap("finishedAt")
        public String finishedAt;

        /**
         * <p>The itemized validation report. Tool selection is not modified.</p>
         */
        @NameInMap("items")
        public java.util.List<GetMcpResponseBodyDataLastValidationItems> items;

        /**
         * <p>The status of the validation task.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the validation task.</p>
         * 
         * <strong>example:</strong>
         * <p>val-1234567890</p>
         */
        @NameInMap("validationId")
        public String validationId;

        public static GetMcpResponseBodyDataLastValidation build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataLastValidation self = new GetMcpResponseBodyDataLastValidation();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataLastValidation setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetMcpResponseBodyDataLastValidation setFailureCode(String failureCode) {
            this.failureCode = failureCode;
            return this;
        }
        public String getFailureCode() {
            return this.failureCode;
        }

        public GetMcpResponseBodyDataLastValidation setFailureMessage(String failureMessage) {
            this.failureMessage = failureMessage;
            return this;
        }
        public String getFailureMessage() {
            return this.failureMessage;
        }

        public GetMcpResponseBodyDataLastValidation setFinishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }
        public String getFinishedAt() {
            return this.finishedAt;
        }

        public GetMcpResponseBodyDataLastValidation setItems(java.util.List<GetMcpResponseBodyDataLastValidationItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataLastValidationItems> getItems() {
            return this.items;
        }

        public GetMcpResponseBodyDataLastValidation setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMcpResponseBodyDataLastValidation setValidationId(String validationId) {
            this.validationId = validationId;
            return this;
        }
        public String getValidationId() {
            return this.validationId;
        }

    }

    public static class GetMcpResponseBodyDataMarketSource extends TeaModel {
        /**
         * <p>The MCP marketplace template ID.</p>
         * 
         * <strong>example:</strong>
         * <p>market-1</p>
         */
        @NameInMap("marketItemId")
        public String marketItemId;

        public static GetMcpResponseBodyDataMarketSource build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataMarketSource self = new GetMcpResponseBodyDataMarketSource();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataMarketSource setMarketItemId(String marketItemId) {
            this.marketItemId = marketItemId;
            return this;
        }
        public String getMarketItemId() {
            return this.marketItemId;
        }

    }

    public static class GetMcpResponseBodyDataOperationError extends TeaModel {
        /**
         * <p>The diagnostic error code.</p>
         * 
         * <strong>example:</strong>
         * <p>PROBE_TIMEOUT</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>The probe deadline was exceeded.</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the error is retryable.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        /**
         * <p>The error source.</p>
         * 
         * <strong>example:</strong>
         * <p>UNKNOWN</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The error stage.</p>
         * 
         * <strong>example:</strong>
         * <p>INITIALIZE</p>
         */
        @NameInMap("stage")
        public String stage;

        public static GetMcpResponseBodyDataOperationError build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataOperationError self = new GetMcpResponseBodyDataOperationError();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataOperationError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetMcpResponseBodyDataOperationError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetMcpResponseBodyDataOperationError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public GetMcpResponseBodyDataOperationError setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetMcpResponseBodyDataOperationError setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

    }

    public static class GetMcpResponseBodyDataOperation extends TeaModel {
        /**
         * <p>The publish error.</p>
         */
        @NameInMap("error")
        public GetMcpResponseBodyDataOperationError error;

        /**
         * <p>The publish operation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3541f1af-87cc-45d1-a28e-94ec5633b931</p>
         */
        @NameInMap("operationId")
        public String operationId;

        /**
         * <p>The publish stage.</p>
         * 
         * <strong>example:</strong>
         * <p>VALIDATE_ORIGIN</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The operation status.</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The operation type.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISH</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The operation update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-19T08:30:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetMcpResponseBodyDataOperation build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataOperation self = new GetMcpResponseBodyDataOperation();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataOperation setError(GetMcpResponseBodyDataOperationError error) {
            this.error = error;
            return this;
        }
        public GetMcpResponseBodyDataOperationError getError() {
            return this.error;
        }

        public GetMcpResponseBodyDataOperation setOperationId(String operationId) {
            this.operationId = operationId;
            return this;
        }
        public String getOperationId() {
            return this.operationId;
        }

        public GetMcpResponseBodyDataOperation setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetMcpResponseBodyDataOperation setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMcpResponseBodyDataOperation setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetMcpResponseBodyDataOperation setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

    public static class GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration extends TeaModel {
        /**
         * <p>The actual backend MCP protocol strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>modern</p>
         */
        @NameInMap("backendMcpProtocol")
        public String backendMcpProtocol;

        /**
         * <p>The actual MCP transport.</p>
         * 
         * <strong>example:</strong>
         * <p>StreamableHTTP</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The actual MCP protocol version.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-03-26</p>
         */
        @NameInMap("protocolVersion")
        public String protocolVersion;

        /**
         * <p>The actual session mode.</p>
         * 
         * <strong>example:</strong>
         * <p>STATELESS</p>
         */
        @NameInMap("sessionMode")
        public String sessionMode;

        public static GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration self = new GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration setBackendMcpProtocol(String backendMcpProtocol) {
            this.backendMcpProtocol = backendMcpProtocol;
            return this;
        }
        public String getBackendMcpProtocol() {
            return this.backendMcpProtocol;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration setProtocolVersion(String protocolVersion) {
            this.protocolVersion = protocolVersion;
            return this;
        }
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration setSessionMode(String sessionMode) {
            this.sessionMode = sessionMode;
            return this;
        }
        public String getSessionMode() {
            return this.sessionMode;
        }

    }

    public static class GetMcpResponseBodyDataOriginProbeLastResultError extends TeaModel {
        /**
         * <p>The diagnostic error code.</p>
         * 
         * <strong>example:</strong>
         * <p>PROBE_TIMEOUT</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The diagnostic message.</p>
         * 
         * <strong>example:</strong>
         * <p>The probe deadline was exceeded.</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the error is retryable.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        /**
         * <p>The error source.</p>
         * 
         * <strong>example:</strong>
         * <p>UNKNOWN</p>
         */
        @NameInMap("source")
        public String source;

        /**
         * <p>The error stage.</p>
         * 
         * <strong>example:</strong>
         * <p>INITIALIZE</p>
         */
        @NameInMap("stage")
        public String stage;

        public static GetMcpResponseBodyDataOriginProbeLastResultError build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataOriginProbeLastResultError self = new GetMcpResponseBodyDataOriginProbeLastResultError();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataOriginProbeLastResultError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultError setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetMcpResponseBodyDataOriginProbeLastResultError setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

    }

    public static class GetMcpResponseBodyDataOriginProbeLastResult extends TeaModel {
        /**
         * <p>The actual protocol combination.</p>
         */
        @NameInMap("actualConfiguration")
        public GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration actualConfiguration;

        /**
         * <p>The probe error.</p>
         */
        @NameInMap("error")
        public GetMcpResponseBodyDataOriginProbeLastResultError error;

        /**
         * <p>The probe time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-19T08:30:00Z</p>
         */
        @NameInMap("probedAt")
        public String probedAt;

        /**
         * <p>The probe stage.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE</p>
         */
        @NameInMap("stage")
        public String stage;

        /**
         * <p>The probe result.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("status")
        public String status;

        public static GetMcpResponseBodyDataOriginProbeLastResult build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataOriginProbeLastResult self = new GetMcpResponseBodyDataOriginProbeLastResult();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataOriginProbeLastResult setActualConfiguration(GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration actualConfiguration) {
            this.actualConfiguration = actualConfiguration;
            return this;
        }
        public GetMcpResponseBodyDataOriginProbeLastResultActualConfiguration getActualConfiguration() {
            return this.actualConfiguration;
        }

        public GetMcpResponseBodyDataOriginProbeLastResult setError(GetMcpResponseBodyDataOriginProbeLastResultError error) {
            this.error = error;
            return this;
        }
        public GetMcpResponseBodyDataOriginProbeLastResultError getError() {
            return this.error;
        }

        public GetMcpResponseBodyDataOriginProbeLastResult setProbedAt(String probedAt) {
            this.probedAt = probedAt;
            return this;
        }
        public String getProbedAt() {
            return this.probedAt;
        }

        public GetMcpResponseBodyDataOriginProbeLastResult setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public GetMcpResponseBodyDataOriginProbeLastResult setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetMcpResponseBodyDataOriginProbe extends TeaModel {
        /**
         * <p>The latest origin server probe summary.</p>
         */
        @NameInMap("lastResult")
        public GetMcpResponseBodyDataOriginProbeLastResult lastResult;

        public static GetMcpResponseBodyDataOriginProbe build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataOriginProbe self = new GetMcpResponseBodyDataOriginProbe();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataOriginProbe setLastResult(GetMcpResponseBodyDataOriginProbeLastResult lastResult) {
            this.lastResult = lastResult;
            return this;
        }
        public GetMcpResponseBodyDataOriginProbeLastResult getLastResult() {
            return this.lastResult;
        }

    }

    public static class GetMcpResponseBodyDataTemplate extends TeaModel {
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

        public static GetMcpResponseBodyDataTemplate build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataTemplate self = new GetMcpResponseBodyDataTemplate();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataTemplate setAppliedTemplateVersion(String appliedTemplateVersion) {
            this.appliedTemplateVersion = appliedTemplateVersion;
            return this;
        }
        public String getAppliedTemplateVersion() {
            return this.appliedTemplateVersion;
        }

        public GetMcpResponseBodyDataTemplate setLatestTemplateVersion(String latestTemplateVersion) {
            this.latestTemplateVersion = latestTemplateVersion;
            return this;
        }
        public String getLatestTemplateVersion() {
            return this.latestTemplateVersion;
        }

        public GetMcpResponseBodyDataTemplate setSchemaVersion(String schemaVersion) {
            this.schemaVersion = schemaVersion;
            return this;
        }
        public String getSchemaVersion() {
            return this.schemaVersion;
        }

        public GetMcpResponseBodyDataTemplate setTemplateInputSchema(String templateInputSchema) {
            this.templateInputSchema = templateInputSchema;
            return this;
        }
        public String getTemplateInputSchema() {
            return this.templateInputSchema;
        }

        public GetMcpResponseBodyDataTemplate setUpdateAvailable(Boolean updateAvailable) {
            this.updateAvailable = updateAvailable;
            return this;
        }
        public Boolean getUpdateAvailable() {
            return this.updateAvailable;
        }

    }

    public static class GetMcpResponseBodyDataVirtualConfigSourcesTools extends TeaModel {
        /**
         * <p>Required for virtual MCP: the SHA-256 definition digest returned by ListMcpTools or validation results.</p>
         * 
         * <strong>example:</strong>
         * <p>e3b0c44298fc1c149afbf4c8996fb92427ae41e4649b934ca495991b7852b855</p>
         */
        @NameInMap("expectedDigest")
        public String expectedDigest;

        /**
         * <p>Required for virtual MCP: the source tool name.</p>
         * 
         * <strong>example:</strong>
         * <p>get-current-time</p>
         */
        @NameInMap("name")
        public String name;

        public static GetMcpResponseBodyDataVirtualConfigSourcesTools build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataVirtualConfigSourcesTools self = new GetMcpResponseBodyDataVirtualConfigSourcesTools();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataVirtualConfigSourcesTools setExpectedDigest(String expectedDigest) {
            this.expectedDigest = expectedDigest;
            return this;
        }
        public String getExpectedDigest() {
            return this.expectedDigest;
        }

        public GetMcpResponseBodyDataVirtualConfigSourcesTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetMcpResponseBodyDataVirtualConfigSources extends TeaModel {
        /**
         * <p>Required for virtual MCP: the source MCP ID of the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp-server-source-1</p>
         */
        @NameInMap("mcpServerId")
        public String mcpServerId;

        /**
         * <p>Required for virtual MCP: the manually selected tools. At least one tool must be selected per source, and up to 100 tools can be selected across all sources.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetMcpResponseBodyDataVirtualConfigSourcesTools> tools;

        public static GetMcpResponseBodyDataVirtualConfigSources build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataVirtualConfigSources self = new GetMcpResponseBodyDataVirtualConfigSources();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataVirtualConfigSources setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public GetMcpResponseBodyDataVirtualConfigSources setTools(java.util.List<GetMcpResponseBodyDataVirtualConfigSourcesTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataVirtualConfigSourcesTools> getTools() {
            return this.tools;
        }

    }

    public static class GetMcpResponseBodyDataVirtualConfig extends TeaModel {
        /**
         * <p>The source MCPs selected by the virtual MCP.</p>
         */
        @NameInMap("sources")
        public java.util.List<GetMcpResponseBodyDataVirtualConfigSources> sources;

        public static GetMcpResponseBodyDataVirtualConfig build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyDataVirtualConfig self = new GetMcpResponseBodyDataVirtualConfig();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyDataVirtualConfig setSources(java.util.List<GetMcpResponseBodyDataVirtualConfigSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<GetMcpResponseBodyDataVirtualConfigSources> getSources() {
            return this.sources;
        }

    }

    public static class GetMcpResponseBodyData extends TeaModel {
        /**
         * <p>The list of MCP service addresses.</p>
         */
        @NameInMap("addresses")
        public java.util.List<String> addresses;

        /**
         * <p>The applied revision number.</p>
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
        public GetMcpResponseBodyDataAppliedVirtualConfig appliedVirtualConfig;

        /**
         * <p>The backend authentication configuration. The enabled field specifies whether authentication is enabled. directProxy specifies custom authentication headers for direct proxy. httpToMcp specifies the list of OpenAPI credentials for HTTP_TO_MCP.</p>
         */
        @NameInMap("auth")
        public GetMcpResponseBodyDataAuth auth;

        /**
         * <p>The backend MCP protocol strategy.</p>
         * 
         * <strong>example:</strong>
         * <p>modern</p>
         */
        @NameInMap("backendMcpProtocol")
        public String backendMcpProtocol;

        /**
         * <p>The time when the MCP was created, in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-23T00:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The custom tags. Multiple tags are supported.</p>
         */
        @NameInMap("customTags")
        public java.util.List<String> customTags;

        /**
         * <p>The deployment configuration for the code-deployed MCP.</p>
         */
        @NameInMap("deploymentConfig")
        public GetMcpResponseBodyDataDeploymentConfig deploymentConfig;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>A sample description used to explain the purpose of the resource</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The MCP endpoint that can be called by users or agents. This field is empty before the deployment is completed.</p>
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
         * <p>The header pass-through configuration for direct connection MCP.</p>
         */
        @NameInMap("headerPassthrough")
        public GetMcpResponseBodyDataHeaderPassthrough headerPassthrough;

        /**
         * <p>The details of the last tool validation.</p>
         */
        @NameInMap("lastValidation")
        public GetMcpResponseBodyDataLastValidation lastValidation;

        /**
         * <p>The ID of the last tool validation.</p>
         * 
         * <strong>example:</strong>
         * <p>val-1234567890</p>
         */
        @NameInMap("lastValidationId")
        public String lastValidationId;

        /**
         * <p>The MCP source marketplace template.</p>
         */
        @NameInMap("marketSource")
        public GetMcpResponseBodyDataMarketSource marketSource;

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
         * <p>The official usage tag managed by the server.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("officialTag")
        public String officialTag;

        /**
         * <p>The publish operation progress.</p>
         */
        @NameInMap("operation")
        public GetMcpResponseBodyDataOperation operation;

        /**
         * <p>The ID of the publish task.</p>
         * 
         * <strong>example:</strong>
         * <p>task-1234567890</p>
         */
        @NameInMap("operationTaskId")
        public String operationTaskId;

        /**
         * <p>The origin server probe summary.</p>
         */
        @NameInMap("originProbe")
        public GetMcpResponseBodyDataOriginProbe originProbe;

        /**
         * <p>The origin server MCP protocol date version.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-03-26</p>
         */
        @NameInMap("originProtocolVersion")
        public String originProtocolVersion;

        /**
         * <p>The access permission mode. PUBLIC indicates public access. CONTROLLED indicates that access is controlled based on permission rules.</p>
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
         * <p>The immutable address of the current active image.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/mcp@sha256:0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("resolvedImageUri")
        public String resolvedImageUri;

        /**
         * <p>The target revision number.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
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
         * <p>The reason for the status.</p>
         * 
         * <strong>example:</strong>
         * <p>Resource processing completed</p>
         */
        @NameInMap("statusReason")
        public String statusReason;

        /**
         * <p>The reason code for the publish failure.</p>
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
         * <p>The template schema for the bound version of the usage MCP. This is not returned for regular MCPs.</p>
         */
        @NameInMap("template")
        public GetMcpResponseBodyDataTemplate template;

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
         * <p>The time when the MCP was last updated, in ISO 8601 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-23T01:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The access address of the MCP service.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/artifacts/example.zip">https://example.com/artifacts/example.zip</a></p>
         */
        @NameInMap("url")
        public String url;

        /**
         * <p>Specifies whether the MCP is still subject to the usage constraints of the official template.</p>
         */
        @NameInMap("usageActive")
        public Boolean usageActive;

        /**
         * <p>The target source and tool selection.</p>
         */
        @NameInMap("virtualConfig")
        public GetMcpResponseBodyDataVirtualConfig virtualConfig;

        public static GetMcpResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMcpResponseBodyData self = new GetMcpResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMcpResponseBodyData setAddresses(java.util.List<String> addresses) {
            this.addresses = addresses;
            return this;
        }
        public java.util.List<String> getAddresses() {
            return this.addresses;
        }

        public GetMcpResponseBodyData setAppliedRevision(Long appliedRevision) {
            this.appliedRevision = appliedRevision;
            return this;
        }
        public Long getAppliedRevision() {
            return this.appliedRevision;
        }

        public GetMcpResponseBodyData setAppliedVirtualConfig(GetMcpResponseBodyDataAppliedVirtualConfig appliedVirtualConfig) {
            this.appliedVirtualConfig = appliedVirtualConfig;
            return this;
        }
        public GetMcpResponseBodyDataAppliedVirtualConfig getAppliedVirtualConfig() {
            return this.appliedVirtualConfig;
        }

        public GetMcpResponseBodyData setAuth(GetMcpResponseBodyDataAuth auth) {
            this.auth = auth;
            return this;
        }
        public GetMcpResponseBodyDataAuth getAuth() {
            return this.auth;
        }

        public GetMcpResponseBodyData setBackendMcpProtocol(String backendMcpProtocol) {
            this.backendMcpProtocol = backendMcpProtocol;
            return this;
        }
        public String getBackendMcpProtocol() {
            return this.backendMcpProtocol;
        }

        public GetMcpResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetMcpResponseBodyData setCustomTags(java.util.List<String> customTags) {
            this.customTags = customTags;
            return this;
        }
        public java.util.List<String> getCustomTags() {
            return this.customTags;
        }

        public GetMcpResponseBodyData setDeploymentConfig(GetMcpResponseBodyDataDeploymentConfig deploymentConfig) {
            this.deploymentConfig = deploymentConfig;
            return this;
        }
        public GetMcpResponseBodyDataDeploymentConfig getDeploymentConfig() {
            return this.deploymentConfig;
        }

        public GetMcpResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMcpResponseBodyData setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public GetMcpResponseBodyData setFunctionName(String functionName) {
            this.functionName = functionName;
            return this;
        }
        public String getFunctionName() {
            return this.functionName;
        }

        public GetMcpResponseBodyData setHeaderPassthrough(GetMcpResponseBodyDataHeaderPassthrough headerPassthrough) {
            this.headerPassthrough = headerPassthrough;
            return this;
        }
        public GetMcpResponseBodyDataHeaderPassthrough getHeaderPassthrough() {
            return this.headerPassthrough;
        }

        public GetMcpResponseBodyData setLastValidation(GetMcpResponseBodyDataLastValidation lastValidation) {
            this.lastValidation = lastValidation;
            return this;
        }
        public GetMcpResponseBodyDataLastValidation getLastValidation() {
            return this.lastValidation;
        }

        public GetMcpResponseBodyData setLastValidationId(String lastValidationId) {
            this.lastValidationId = lastValidationId;
            return this;
        }
        public String getLastValidationId() {
            return this.lastValidationId;
        }

        public GetMcpResponseBodyData setMarketSource(GetMcpResponseBodyDataMarketSource marketSource) {
            this.marketSource = marketSource;
            return this;
        }
        public GetMcpResponseBodyDataMarketSource getMarketSource() {
            return this.marketSource;
        }

        public GetMcpResponseBodyData setMcpServerConfig(String mcpServerConfig) {
            this.mcpServerConfig = mcpServerConfig;
            return this;
        }
        public String getMcpServerConfig() {
            return this.mcpServerConfig;
        }

        public GetMcpResponseBodyData setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        public GetMcpResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMcpResponseBodyData setOfficialTag(String officialTag) {
            this.officialTag = officialTag;
            return this;
        }
        public String getOfficialTag() {
            return this.officialTag;
        }

        public GetMcpResponseBodyData setOperation(GetMcpResponseBodyDataOperation operation) {
            this.operation = operation;
            return this;
        }
        public GetMcpResponseBodyDataOperation getOperation() {
            return this.operation;
        }

        public GetMcpResponseBodyData setOperationTaskId(String operationTaskId) {
            this.operationTaskId = operationTaskId;
            return this;
        }
        public String getOperationTaskId() {
            return this.operationTaskId;
        }

        public GetMcpResponseBodyData setOriginProbe(GetMcpResponseBodyDataOriginProbe originProbe) {
            this.originProbe = originProbe;
            return this;
        }
        public GetMcpResponseBodyDataOriginProbe getOriginProbe() {
            return this.originProbe;
        }

        public GetMcpResponseBodyData setOriginProtocolVersion(String originProtocolVersion) {
            this.originProtocolVersion = originProtocolVersion;
            return this;
        }
        public String getOriginProtocolVersion() {
            return this.originProtocolVersion;
        }

        public GetMcpResponseBodyData setPermissionMode(String permissionMode) {
            this.permissionMode = permissionMode;
            return this;
        }
        public String getPermissionMode() {
            return this.permissionMode;
        }

        public GetMcpResponseBodyData setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public GetMcpResponseBodyData setResolvedImageUri(String resolvedImageUri) {
            this.resolvedImageUri = resolvedImageUri;
            return this;
        }
        public String getResolvedImageUri() {
            return this.resolvedImageUri;
        }

        public GetMcpResponseBodyData setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public GetMcpResponseBodyData setSourceCount(Integer sourceCount) {
            this.sourceCount = sourceCount;
            return this;
        }
        public Integer getSourceCount() {
            return this.sourceCount;
        }

        public GetMcpResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetMcpResponseBodyData setStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }
        public String getStatusReason() {
            return this.statusReason;
        }

        public GetMcpResponseBodyData setStatusReasonCode(String statusReasonCode) {
            this.statusReasonCode = statusReasonCode;
            return this;
        }
        public String getStatusReasonCode() {
            return this.statusReasonCode;
        }

        public GetMcpResponseBodyData setSwaggerConfig(String swaggerConfig) {
            this.swaggerConfig = swaggerConfig;
            return this;
        }
        public String getSwaggerConfig() {
            return this.swaggerConfig;
        }

        public GetMcpResponseBodyData setTemplate(GetMcpResponseBodyDataTemplate template) {
            this.template = template;
            return this;
        }
        public GetMcpResponseBodyDataTemplate getTemplate() {
            return this.template;
        }

        public GetMcpResponseBodyData setToolCount(Integer toolCount) {
            this.toolCount = toolCount;
            return this;
        }
        public Integer getToolCount() {
            return this.toolCount;
        }

        public GetMcpResponseBodyData setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetMcpResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetMcpResponseBodyData setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public GetMcpResponseBodyData setUsageActive(Boolean usageActive) {
            this.usageActive = usageActive;
            return this;
        }
        public Boolean getUsageActive() {
            return this.usageActive;
        }

        public GetMcpResponseBodyData setVirtualConfig(GetMcpResponseBodyDataVirtualConfig virtualConfig) {
            this.virtualConfig = virtualConfig;
            return this;
        }
        public GetMcpResponseBodyDataVirtualConfig getVirtualConfig() {
            return this.virtualConfig;
        }

    }

}
