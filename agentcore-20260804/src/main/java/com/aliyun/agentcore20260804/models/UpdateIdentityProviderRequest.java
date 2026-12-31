// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateIdentityProviderRequest extends TeaModel {
    /**
     * <p>Submit business parameters as described in this operation. The body parameters of public APIs are mapped to the backend wrapper by the gateway. Do not mix them with the backend direct connection body wrapper.</p>
     */
    @NameInMap("body")
    public UpdateIdentityProviderRequestBody body;

    public static UpdateIdentityProviderRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateIdentityProviderRequest self = new UpdateIdentityProviderRequest();
        return TeaModel.build(map, self);
    }

    public UpdateIdentityProviderRequest setBody(UpdateIdentityProviderRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateIdentityProviderRequestBody getBody() {
        return this.body;
    }

    public static class UpdateIdentityProviderRequestBodyMetadata extends TeaModel {
        /**
         * <p>The AgentId on the details page of the WeCom self-built application. Pass it as a string. If omitted, the saved value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1000001</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The Lark App ID. You can omit it during an update to retain the saved value. The merged Lark configuration of the old and new values must contain this item.</p>
         * 
         * <strong>example:</strong>
         * <p>cli_exampleappid01</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>The DingTalk AppKey. You can omit it during an update to retain the saved value. The merged DingTalk configuration of the old and new values must contain this item.</p>
         * 
         * <strong>example:</strong>
         * <p>dingexampleappkey01</p>
         */
        @NameInMap("appKey")
        public String appKey;

        /**
         * <p>The vendor application secret. If omitted during an update, the saved value is retained. You can submit this field separately to update the secret. The explicit value must not be empty. It is sensitive input and is not echoed in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>example-app-secret</p>
         */
        @NameInMap("appSecret")
        public String appSecret;

        /**
         * <p>When you configure incremental synchronization, enter the token of the WeCom directory event receiving server to verify the callback signature. If omitted, the saved value is used. It is not echoed in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>example-callback-token</p>
         */
        @NameInMap("callbackToken")
        public String callbackToken;

        /**
         * <p>The secret in &quot;Management Tools &gt; Directory Synchronization&quot; of WeCom. Configure it separately from the secret of the self-built application. If omitted, the saved value is used. It is not echoed in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>example-contact-sync-secret</p>
         */
        @NameInMap("contactSyncSecret")
        public String contactSyncSecret;

        /**
         * <p>The enterprise ID for DingTalk or WeCom. If omitted, the saved value is used. The merged configuration must contain this item.</p>
         * 
         * <strong>example:</strong>
         * <p>dingexamplecorpid01</p>
         */
        @NameInMap("corpId")
        public String corpId;

        /**
         * <p>When you configure incremental synchronization, enter the 43-character EncodingAESKey in the same server configuration to decrypt callback messages. If omitted, the saved value is used. It is not echoed in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopq</p>
         */
        @NameInMap("encodingAesKey")
        public String encodingAesKey;

        /**
         * <p>Required when synchronization is enabled for DingTalk and Lark. It is sensitive input and is unrelated to the SCIM token.</p>
         * 
         * <strong>example:</strong>
         * <p>example-encrypt-key</p>
         */
        @NameInMap("encryptKey")
        public String encryptKey;

        /**
         * <p>The HTTP or HTTPS base URL used to proxy WeCom API requests. We recommend that you use HTTPS, such as <code>https://proxy.example.com</code>. Do not enter the directory callback path. If omitted, the saved value is used.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://proxy.example.com">https://proxy.example.com</a></p>
         */
        @NameInMap("proxyUrl")
        public String proxyUrl;

        /**
         * <p>Required when synchronization is enabled for DingTalk and Lark. It is sensitive input and is unrelated to the SCIM token.</p>
         * 
         * <strong>example:</strong>
         * <p>example-verification-token</p>
         */
        @NameInMap("verificationToken")
        public String verificationToken;

        public static UpdateIdentityProviderRequestBodyMetadata build(java.util.Map<String, ?> map) throws Exception {
            UpdateIdentityProviderRequestBodyMetadata self = new UpdateIdentityProviderRequestBodyMetadata();
            return TeaModel.build(map, self);
        }

        public UpdateIdentityProviderRequestBodyMetadata setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public UpdateIdentityProviderRequestBodyMetadata setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public UpdateIdentityProviderRequestBodyMetadata setAppKey(String appKey) {
            this.appKey = appKey;
            return this;
        }
        public String getAppKey() {
            return this.appKey;
        }

        public UpdateIdentityProviderRequestBodyMetadata setAppSecret(String appSecret) {
            this.appSecret = appSecret;
            return this;
        }
        public String getAppSecret() {
            return this.appSecret;
        }

        public UpdateIdentityProviderRequestBodyMetadata setCallbackToken(String callbackToken) {
            this.callbackToken = callbackToken;
            return this;
        }
        public String getCallbackToken() {
            return this.callbackToken;
        }

        public UpdateIdentityProviderRequestBodyMetadata setContactSyncSecret(String contactSyncSecret) {
            this.contactSyncSecret = contactSyncSecret;
            return this;
        }
        public String getContactSyncSecret() {
            return this.contactSyncSecret;
        }

        public UpdateIdentityProviderRequestBodyMetadata setCorpId(String corpId) {
            this.corpId = corpId;
            return this;
        }
        public String getCorpId() {
            return this.corpId;
        }

        public UpdateIdentityProviderRequestBodyMetadata setEncodingAesKey(String encodingAesKey) {
            this.encodingAesKey = encodingAesKey;
            return this;
        }
        public String getEncodingAesKey() {
            return this.encodingAesKey;
        }

        public UpdateIdentityProviderRequestBodyMetadata setEncryptKey(String encryptKey) {
            this.encryptKey = encryptKey;
            return this;
        }
        public String getEncryptKey() {
            return this.encryptKey;
        }

        public UpdateIdentityProviderRequestBodyMetadata setProxyUrl(String proxyUrl) {
            this.proxyUrl = proxyUrl;
            return this;
        }
        public String getProxyUrl() {
            return this.proxyUrl;
        }

        public UpdateIdentityProviderRequestBodyMetadata setVerificationToken(String verificationToken) {
            this.verificationToken = verificationToken;
            return this;
        }
        public String getVerificationToken() {
            return this.verificationToken;
        }

    }

    public static class UpdateIdentityProviderRequestBodyOidc extends TeaModel {
        /**
         * <p>The authorization endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/authorize">https://idp.example.com/authorize</a></p>
         */
        @NameInMap("authorizationEndpoint")
        public String authorizationEndpoint;

        /**
         * <p>The client authentication method.</p>
         * 
         * <strong>example:</strong>
         * <p>client_secret_post</p>
         */
        @NameInMap("clientAuthMethod")
        public String clientAuthMethod;

        /**
         * <p>The client ID of the external IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>example-client</p>
         */
        @NameInMap("clientId")
        public String clientId;

        /**
         * <p>The client private key of the external IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>-----BEGIN PRIVATE KEY-----\\nEXAMPLE_ONLY_REPLACE_WITH_YOUR_PKCS8_PRIVATE_KEY\\n-----END PRIVATE KEY-----</p>
         */
        @NameInMap("clientPrivateKey")
        public String clientPrivateKey;

        /**
         * <p>The client secret of the external IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>example-client-secret-not-for-production</p>
         */
        @NameInMap("clientSecret")
        public String clientSecret;

        /**
         * <p>The OIDC discovery endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/.well-known/openid-configuration">https://idp.example.com/.well-known/openid-configuration</a></p>
         */
        @NameInMap("discoveryEndpoint")
        public String discoveryEndpoint;

        /**
         * <p>The issuer identifier of the OIDC identity provider. This value must match the iss claim in the ID token.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com">https://idp.example.com</a></p>
         */
        @NameInMap("issuer")
        public String issuer;

        /**
         * <p>Specifies whether to enable the automatic creation of a user upon the first OIDC logon (JIT). Valid values: true (enabled) and false (shutdown). Default value: false. If you do not specify this parameter during the initial configuration, the default value is used. If you do not specify this parameter during an update, the original value is retained. JIT is mutually exclusive with SCIM synchronization. JIT shutdown retains the users that have already been created.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("jitProvisionEnabled")
        public Boolean jitProvisionEnabled;

        /**
         * <p>The JWKS URI.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/jwks">https://idp.example.com/jwks</a></p>
         */
        @NameInMap("jwksUri")
        public String jwksUri;

        /**
         * <p>Specifies whether to enable Proof Key for Code Exchange (PKCE).</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("pkceRequired")
        public Boolean pkceRequired;

        /**
         * <p>The list of scopes for the OIDC logon request. The list must include openid. You can add profile and email as needed.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;openid&quot;,&quot;profile&quot;,&quot;email&quot;]</p>
         */
        @NameInMap("scopes")
        public java.util.List<String> scopes;

        /**
         * <p>The name of the ID token claim used to associate the OIDC logon user with an existing synchronized user. The value of this claim must match the externalId of the SCIM user. For example, for Microsoft Entra ID, you can use oid and map the SCIM externalId to the objectId of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>oid</p>
         */
        @NameInMap("ssoMappingClaim")
        public String ssoMappingClaim;

        /**
         * <p>The token endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/token">https://idp.example.com/token</a></p>
         */
        @NameInMap("tokenEndpoint")
        public String tokenEndpoint;

        /**
         * <p>The UserInfo endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/userinfo">https://idp.example.com/userinfo</a></p>
         */
        @NameInMap("userinfoEndpoint")
        public String userinfoEndpoint;

        public static UpdateIdentityProviderRequestBodyOidc build(java.util.Map<String, ?> map) throws Exception {
            UpdateIdentityProviderRequestBodyOidc self = new UpdateIdentityProviderRequestBodyOidc();
            return TeaModel.build(map, self);
        }

        public UpdateIdentityProviderRequestBodyOidc setAuthorizationEndpoint(String authorizationEndpoint) {
            this.authorizationEndpoint = authorizationEndpoint;
            return this;
        }
        public String getAuthorizationEndpoint() {
            return this.authorizationEndpoint;
        }

        public UpdateIdentityProviderRequestBodyOidc setClientAuthMethod(String clientAuthMethod) {
            this.clientAuthMethod = clientAuthMethod;
            return this;
        }
        public String getClientAuthMethod() {
            return this.clientAuthMethod;
        }

        public UpdateIdentityProviderRequestBodyOidc setClientId(String clientId) {
            this.clientId = clientId;
            return this;
        }
        public String getClientId() {
            return this.clientId;
        }

        public UpdateIdentityProviderRequestBodyOidc setClientPrivateKey(String clientPrivateKey) {
            this.clientPrivateKey = clientPrivateKey;
            return this;
        }
        public String getClientPrivateKey() {
            return this.clientPrivateKey;
        }

        public UpdateIdentityProviderRequestBodyOidc setClientSecret(String clientSecret) {
            this.clientSecret = clientSecret;
            return this;
        }
        public String getClientSecret() {
            return this.clientSecret;
        }

        public UpdateIdentityProviderRequestBodyOidc setDiscoveryEndpoint(String discoveryEndpoint) {
            this.discoveryEndpoint = discoveryEndpoint;
            return this;
        }
        public String getDiscoveryEndpoint() {
            return this.discoveryEndpoint;
        }

        public UpdateIdentityProviderRequestBodyOidc setIssuer(String issuer) {
            this.issuer = issuer;
            return this;
        }
        public String getIssuer() {
            return this.issuer;
        }

        public UpdateIdentityProviderRequestBodyOidc setJitProvisionEnabled(Boolean jitProvisionEnabled) {
            this.jitProvisionEnabled = jitProvisionEnabled;
            return this;
        }
        public Boolean getJitProvisionEnabled() {
            return this.jitProvisionEnabled;
        }

        public UpdateIdentityProviderRequestBodyOidc setJwksUri(String jwksUri) {
            this.jwksUri = jwksUri;
            return this;
        }
        public String getJwksUri() {
            return this.jwksUri;
        }

        public UpdateIdentityProviderRequestBodyOidc setPkceRequired(Boolean pkceRequired) {
            this.pkceRequired = pkceRequired;
            return this;
        }
        public Boolean getPkceRequired() {
            return this.pkceRequired;
        }

        public UpdateIdentityProviderRequestBodyOidc setScopes(java.util.List<String> scopes) {
            this.scopes = scopes;
            return this;
        }
        public java.util.List<String> getScopes() {
            return this.scopes;
        }

        public UpdateIdentityProviderRequestBodyOidc setSsoMappingClaim(String ssoMappingClaim) {
            this.ssoMappingClaim = ssoMappingClaim;
            return this;
        }
        public String getSsoMappingClaim() {
            return this.ssoMappingClaim;
        }

        public UpdateIdentityProviderRequestBodyOidc setTokenEndpoint(String tokenEndpoint) {
            this.tokenEndpoint = tokenEndpoint;
            return this;
        }
        public String getTokenEndpoint() {
            return this.tokenEndpoint;
        }

        public UpdateIdentityProviderRequestBodyOidc setUserinfoEndpoint(String userinfoEndpoint) {
            this.userinfoEndpoint = userinfoEndpoint;
            return this;
        }
        public String getUserinfoEndpoint() {
            return this.userinfoEndpoint;
        }

    }

    public static class UpdateIdentityProviderRequestBodySaml extends TeaModel {
        /**
         * <p>HTTP-Redirect or HTTP-POST. Required for manual entry. The query returns the short name.</p>
         * 
         * <strong>example:</strong>
         * <p>HTTP-Redirect</p>
         */
        @NameInMap("bindingType")
        public String bindingType;

        /**
         * <p>Required for manual entry. It must be non-empty and up to 2,048 characters in length. The existing configuration does not support replacement. It is different from our Entity ID queried by the SP.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/entity">https://idp.example.com/entity</a></p>
         */
        @NameInMap("entityId")
        public String entityId;

        /**
         * <p>Specifies whether to trigger automatic creation of a user when the user performs logon through SAML for the first time (JIT). A value of true enables the feature, and a value of false triggers shutdown. You can enable it directly during the initial configuration. If omitted, the default value is false. If omitted during an update, the original value is retained. JIT and SCIM synchronization are mutually exclusive. The shutdown of JIT retains the created users.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("jitProvisionEnabled")
        public Boolean jitProvisionEnabled;

        /**
         * <p>Required for manual entry. It must be an absolute HTTPS URL and must not contain user credentials or fragments.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://idp.example.com/sso">https://idp.example.com/sso</a></p>
         */
        @NameInMap("loginUrl")
        public String loginUrl;

        /**
         * <p>The input is the XML text of a single IdP EntityDescriptor, up to 1 MiB in size. It is not a URL or file path. It is mutually exclusive with the four manual entry fields. DTD and external entities are prohibited. If both SSO bindings are declared at the same time, HTTP-POST takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p><EntityDescriptor xmlns="urn:oasis:names:tc:SAML:2.0:metadata" entityID="https://idp.example.com/entity"><IDPSSODescriptor protocolSupportEnumeration="urn:oasis:names:tc:SAML:2.0:protocol"><KeyDescriptor use="signing"><KeyInfo xmlns="http://www.w3.org/2000/09/xmldsig#"><X509Data><X509Certificate>MIICwDCCAaigAwIBAgIULlsHLfcADyBax5ZtFlj+YGzZVo0wDQYJKoZIhvcNAQELBQAwGjEYMBYGA1UEAwwPaWRwLmV4YW1wbGUuY29tMB4XDTI2MDEwMTAwMDAwMFoXDTM2MDEwMTAwMDAwMFowGjEYMBYGA1UEAwwPaWRwLmV4YW1wbGUuY29tMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAto0DN0W1CrPRzK9QZ9A1aApb4Lg8oGlp2c0PbN3LokXe/HzwxCMXx65IDnrenttxzTwp9BgUnUN/3LRzWaOL2UQ/vNYNW9LFLkI1T64UPyI7eyi28YlALhb41xkYhEp7rz+MjqifBzVZeTDUxBYtbK2hAhbYEL1+udwsXEx0KB7xuQ/rbI2OKeqAEAD1tfYg7T/SM2wrXNYhx+o1HtchM4/0I8Okkk27JQ4y3ofzC5sTySmFF1Y7XcpSd+5WSyazedhkAieo8AB01DkJV6nnKfH8sH0EBsnH3FP8FhqCLrIeEkjX9B9OcIRLGjiZqx4u/ryW1QhMldnv+pFfNjWy/wIDAQABMA0GCSqGSIb3DQEBCwUAA4IBAQC1hSQG8AwtGOoX2gKBK4Hi5XBrBreij8WlLTUWld0FINQ0Rg84f/27CjDthywj6wgxCesCuOVFhpxQa1UacsP/Gcai1aKABtLWImcaWECRYK5gDkwhTMFKM9mXA26hH1l4v/UR2iTpEK9H78egC4W7bs2LDTpPryuaNKTqP2O0tMbNkAHB8yecz5LxHXnxadL9Egow25g2RClvpifWqDnuS9TSbKkIWLcPLjocJj2K9ILpBwhXiXi/BiSgyYTLiYvVvih9vX4s+hKGZNJc0j92YLiOHDF0XH1oxgdVjfTmRiedeb2VZJZElptD92z0AqFR7z2d5B+OqpPA2gjuMLV5</X509Certificate></X509Data></KeyInfo></KeyDescriptor><SingleSignOnService Binding="urn:oasis:names:tc:SAML:2.0:bindings:HTTP-Redirect" Location="https://idp.example.com/sso"/></IDPSSODescriptor></EntityDescriptor></p>
         */
        @NameInMap("metadataXml")
        public String metadataXml;

        /**
         * <p>Required for manual entry. It must be a non-empty array using PEM X.509 certificate text. The current validity period is verified. Up to two certificates are allowed after deduplication.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;-----BEGIN CERTIFICATE-----\\nMIICwDCCAaigAwIBAgIULlsHLfcADyBax5ZtFlj+YGzZVo0wDQYJKoZIhvcNAQEL\\nBQAwGjEYMBYGA1UEAwwPaWRwLmV4YW1wbGUuY29tMB4XDTI2MDEwMTAwMDAwMFoX\\nDTM2MDEwMTAwMDAwMFowGjEYMBYGA1UEAwwPaWRwLmV4YW1wbGUuY29tMIIBIjAN\\nBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAto0DN0W1CrPRzK9QZ9A1aApb4Lg8\\noGlp2c0PbN3LokXe/HzwxCMXx65IDnrenttxzTwp9BgUnUN/3LRzWaOL2UQ/vNYN\\nW9LFLkI1T64UPyI7eyi28YlALhb41xkYhEp7rz+MjqifBzVZeTDUxBYtbK2hAhbY\\nEL1+udwsXEx0KB7xuQ/rbI2OKeqAEAD1tfYg7T/SM2wrXNYhx+o1HtchM4/0I8Ok\\nkk27JQ4y3ofzC5sTySmFF1Y7XcpSd+5WSyazedhkAieo8AB01DkJV6nnKfH8sH0E\\nBsnH3FP8FhqCLrIeEkjX9B9OcIRLGjiZqx4u/ryW1QhMldnv+pFfNjWy/wIDAQAB\\nMA0GCSqGSIb3DQEBCwUAA4IBAQC1hSQG8AwtGOoX2gKBK4Hi5XBrBreij8WlLTUW\\nld0FINQ0Rg84f/27CjDthywj6wgxCesCuOVFhpxQa1UacsP/Gcai1aKABtLWImca\\nWECRYK5gDkwhTMFKM9mXA26hH1l4v/UR2iTpEK9H78egC4W7bs2LDTpPryuaNKTq\\nP2O0tMbNkAHB8yecz5LxHXnxadL9Egow25g2RClvpifWqDnuS9TSbKkIWLcPLjoc\\nJj2K9ILpBwhXiXi/BiSgyYTLiYvVvih9vX4s+hKGZNJc0j92YLiOHDF0XH1oxgdV\\njfTmRiedeb2VZJZElptD92z0AqFR7z2d5B+OqpPA2gjuMLV5\\n-----END CERTIFICATE-----&quot;]</p>
         */
        @NameInMap("x509Certificates")
        public java.util.List<String> x509Certificates;

        public static UpdateIdentityProviderRequestBodySaml build(java.util.Map<String, ?> map) throws Exception {
            UpdateIdentityProviderRequestBodySaml self = new UpdateIdentityProviderRequestBodySaml();
            return TeaModel.build(map, self);
        }

        public UpdateIdentityProviderRequestBodySaml setBindingType(String bindingType) {
            this.bindingType = bindingType;
            return this;
        }
        public String getBindingType() {
            return this.bindingType;
        }

        public UpdateIdentityProviderRequestBodySaml setEntityId(String entityId) {
            this.entityId = entityId;
            return this;
        }
        public String getEntityId() {
            return this.entityId;
        }

        public UpdateIdentityProviderRequestBodySaml setJitProvisionEnabled(Boolean jitProvisionEnabled) {
            this.jitProvisionEnabled = jitProvisionEnabled;
            return this;
        }
        public Boolean getJitProvisionEnabled() {
            return this.jitProvisionEnabled;
        }

        public UpdateIdentityProviderRequestBodySaml setLoginUrl(String loginUrl) {
            this.loginUrl = loginUrl;
            return this;
        }
        public String getLoginUrl() {
            return this.loginUrl;
        }

        public UpdateIdentityProviderRequestBodySaml setMetadataXml(String metadataXml) {
            this.metadataXml = metadataXml;
            return this;
        }
        public String getMetadataXml() {
            return this.metadataXml;
        }

        public UpdateIdentityProviderRequestBodySaml setX509Certificates(java.util.List<String> x509Certificates) {
            this.x509Certificates = x509Certificates;
            return this;
        }
        public java.util.List<String> getX509Certificates() {
            return this.x509Certificates;
        }

    }

    public static class UpdateIdentityProviderRequestBodySyncScope extends TeaModel {
        /**
         * <p>For SelectedDepartments, it must contain at least one non-empty department ID, which should be obtained from ListIdentityProviderDepartments. For AllAuthorized, pass an empty array or omit it.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;10001&quot;]</p>
         */
        @NameInMap("departmentIds")
        public java.util.List<String> departmentIds;

        /**
         * <p>AllAuthorized: the full authorization scope, subject to the application directory authorization limits. SelectedDepartments: the selected departments and all their sub-departments. When you explicitly submit syncScope, you must provide a valid mode, which is verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>SelectedDepartments</p>
         */
        @NameInMap("mode")
        public String mode;

        public static UpdateIdentityProviderRequestBodySyncScope build(java.util.Map<String, ?> map) throws Exception {
            UpdateIdentityProviderRequestBodySyncScope self = new UpdateIdentityProviderRequestBodySyncScope();
            return TeaModel.build(map, self);
        }

        public UpdateIdentityProviderRequestBodySyncScope setDepartmentIds(java.util.List<String> departmentIds) {
            this.departmentIds = departmentIds;
            return this;
        }
        public java.util.List<String> getDepartmentIds() {
            return this.departmentIds;
        }

        public UpdateIdentityProviderRequestBodySyncScope setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class UpdateIdentityProviderRequestBody extends TeaModel {
        /**
         * <p>Specifies whether to allow members to log on through the configured identity provider. Before CustomSSO is enabled, a valid SAML or OIDC configuration must be saved. Disabling logon retains the existing configuration, which is not equivalent to disabling SCIM synchronization. In the event of an asynchronous failure, this expected value does not indicate that it has taken effect upstream.</p>
         */
        @NameInMap("loginEnabled")
        public Boolean loginEnabled;

        /**
         * <p>The vendor configurations for DingTalk, Lark, and WeCom support partial updates: omitted fields retain the saved values, and the submitted values must not be null, empty strings, or blank strings. The complete configuration is verified after merging. CustomSSO updates use the protocol and the corresponding saml or oidc configuration, and do not accept this field. The returned value does not contain vendor keys.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;appSecret&quot;:&quot;example-app-secret&quot;}</p>
         */
        @NameInMap("metadata")
        public UpdateIdentityProviderRequestBodyMetadata metadata;

        /**
         * <p>The OIDC logon configuration for CustomSSO. This configuration is mutually exclusive with the SAML configuration. It is used to configure an external IdP and does not support SCIM-based user synchronization. The client secret and private key are used only as sensitive inputs and are not returned in the response.</p>
         */
        @NameInMap("oidc")
        public UpdateIdentityProviderRequestBodyOidc oidc;

        /**
         * <p>The logon protocol for CustomSSO. SAML and OIDC are supported. When you submit the protocol configuration, use the protocol value corresponding to saml or oidc. You can omit this parameter if you only modify loginEnabled. DingTalk and Lark do not accept this field.</p>
         * 
         * <strong>example:</strong>
         * <p>SAML</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The SAML configuration for CustomSSO. Choose either metadataXml or the four manual entry fields: entityId, loginUrl, bindingType, and x509Certificates. If not submitted, the existing configuration is retained. DingTalk and Lark do not accept this field.</p>
         */
        @NameInMap("saml")
        public UpdateIdentityProviderRequestBodySaml saml;

        /**
         * <p>Specifies whether to enable directory synchronization. If omitted, the original value is retained. For DingTalk and Lark, this switch controls the incremental synchronization of subsequent directory change events. For WeCom, enabling it for the first time triggers a full synchronization. To receive subsequent incremental events, you must configure directory callbacks. CustomSSO does not accept this field. You must use UpdateIdentityProviderSCIM.</p>
         */
        @NameInMap("syncEnabled")
        public Boolean syncEnabled;

        /**
         * <p>Only DingTalk and Lark support setting the synchronization scope. Omit this field for WeCom. If omitted or set to null during an update, the original scope is retained. Saving the scope does not automatically execute a full synchronization.</p>
         */
        @NameInMap("syncScope")
        public UpdateIdentityProviderRequestBodySyncScope syncScope;

        public static UpdateIdentityProviderRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateIdentityProviderRequestBody self = new UpdateIdentityProviderRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateIdentityProviderRequestBody setLoginEnabled(Boolean loginEnabled) {
            this.loginEnabled = loginEnabled;
            return this;
        }
        public Boolean getLoginEnabled() {
            return this.loginEnabled;
        }

        public UpdateIdentityProviderRequestBody setMetadata(UpdateIdentityProviderRequestBodyMetadata metadata) {
            this.metadata = metadata;
            return this;
        }
        public UpdateIdentityProviderRequestBodyMetadata getMetadata() {
            return this.metadata;
        }

        public UpdateIdentityProviderRequestBody setOidc(UpdateIdentityProviderRequestBodyOidc oidc) {
            this.oidc = oidc;
            return this;
        }
        public UpdateIdentityProviderRequestBodyOidc getOidc() {
            return this.oidc;
        }

        public UpdateIdentityProviderRequestBody setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public UpdateIdentityProviderRequestBody setSaml(UpdateIdentityProviderRequestBodySaml saml) {
            this.saml = saml;
            return this;
        }
        public UpdateIdentityProviderRequestBodySaml getSaml() {
            return this.saml;
        }

        public UpdateIdentityProviderRequestBody setSyncEnabled(Boolean syncEnabled) {
            this.syncEnabled = syncEnabled;
            return this;
        }
        public Boolean getSyncEnabled() {
            return this.syncEnabled;
        }

        public UpdateIdentityProviderRequestBody setSyncScope(UpdateIdentityProviderRequestBodySyncScope syncScope) {
            this.syncScope = syncScope;
            return this;
        }
        public UpdateIdentityProviderRequestBodySyncScope getSyncScope() {
            return this.syncScope;
        }

    }

}
