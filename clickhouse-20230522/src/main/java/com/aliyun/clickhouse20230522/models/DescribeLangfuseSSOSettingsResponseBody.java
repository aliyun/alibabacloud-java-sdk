// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class DescribeLangfuseSSOSettingsResponseBody extends TeaModel {
    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public DescribeLangfuseSSOSettingsResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>F5178C10-1407-4987-9133-DE4DC9119F75</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeLangfuseSSOSettingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeLangfuseSSOSettingsResponseBody self = new DescribeLangfuseSSOSettingsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeLangfuseSSOSettingsResponseBody setData(DescribeLangfuseSSOSettingsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DescribeLangfuseSSOSettingsResponseBodyData getData() {
        return this.data;
    }

    public DescribeLangfuseSSOSettingsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs extends TeaModel {
        /**
         * <p>Indicates whether accounts registered with the same email address through different methods can be merged into a single account.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("AuthAllowAccountLinking")
        public String authAllowAccountLinking;

        /**
         * <p>The authentication check parameter of the SSO configuration. Valid values: pkce, state, nonce, and none. Separate multiple values with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>pkce,state</p>
         */
        @NameInMap("AuthChecks")
        public String authChecks;

        /**
         * <p>The email address domains that require SSO logon. Separate multiple domains with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>company1.com,company2.com</p>
         */
        @NameInMap("AuthDomainsWithSSOEnforcement")
        public String authDomainsWithSSOEnforcement;

        /**
         * <p>The SSO authentication type. Valid values:</p>
         * <ul>
         * <li><strong>OIDC</strong></li>
         * <li><strong>OAUTH</strong></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OIDC</p>
         */
        @NameInMap("AuthType")
        public String authType;

        /**
         * <p>The Auth URL parameter of the SSO configuration.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://0pmkjn****.com/authorize">https://0pmkjn****.com/authorize</a></p>
         */
        @NameInMap("AuthUrl")
        public String authUrl;

        /**
         * <p>The client authentication method parameter of the SSO configuration. Valid values: client_secret_basic and client_secret_post.</p>
         * 
         * <strong>example:</strong>
         * <p>client_secret_basic</p>
         */
        @NameInMap("ClientAuthMethod")
        public String clientAuthMethod;

        /**
         * <p>The Client ID parameter of the SSO configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>24cf6d23*****</p>
         */
        @NameInMap("ClientID")
        public String clientID;

        /**
         * <p>The parameter in the response from the SSO endpoint used to retrieve the user&quot;s email address.</p>
         * 
         * <strong>example:</strong>
         * <p>email</p>
         */
        @NameInMap("EmailClaim")
        public String emailClaim;

        /**
         * <p>Indicates whether logon through this SSO configuration is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableSSOAuth")
        public String enableSSOAuth;

        /**
         * <p>Indicates whether the ID token is used. This parameter must be set to true for OIDC SSO logon.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IdToken")
        public String idToken;

        /**
         * <p>The Issuer URL parameter of the SSO configuration.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://0pmkjn****.com">https://0pmkjn****.com</a></p>
         */
        @NameInMap("Issuer")
        public String issuer;

        /**
         * <p>The parameter in the response from the SSO endpoint used to retrieve the username.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("NameClaim")
        public String nameClaim;

        /**
         * <p>The scope parameter of the SSO configuration. Separate multiple values with spaces.</p>
         * 
         * <strong>example:</strong>
         * <p>openid email profile</p>
         */
        @NameInMap("Scope")
        public String scope;

        /**
         * <p>The ID of the SSO configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>sso_id</p>
         */
        @NameInMap("SsoConfigId")
        public String ssoConfigId;

        /**
         * <p>The name of the SSO configuration. This name is displayed on the Langfuse UI logon page.</p>
         * 
         * <strong>example:</strong>
         * <p>SSO_Config_name</p>
         */
        @NameInMap("SsoConfigName")
        public String ssoConfigName;

        /**
         * <p>The parameter in the response from the SSO endpoint used to retrieve the unique ID of the user.</p>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        @NameInMap("SubClaim")
        public String subClaim;

        /**
         * <p>The Token URL parameter of the SSO configuration.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://0pmkjn****.com/token">https://0pmkjn****.com/token</a></p>
         */
        @NameInMap("TokenUrl")
        public String tokenUrl;

        /**
         * <p>The User Info URL parameter of the SSO configuration.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://0pmkjn****.com/userinfo">https://0pmkjn****.com/userinfo</a></p>
         */
        @NameInMap("UserInfoUrl")
        public String userInfoUrl;

        public static DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs build(java.util.Map<String, ?> map) throws Exception {
            DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs self = new DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs();
            return TeaModel.build(map, self);
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setAuthAllowAccountLinking(String authAllowAccountLinking) {
            this.authAllowAccountLinking = authAllowAccountLinking;
            return this;
        }
        public String getAuthAllowAccountLinking() {
            return this.authAllowAccountLinking;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setAuthChecks(String authChecks) {
            this.authChecks = authChecks;
            return this;
        }
        public String getAuthChecks() {
            return this.authChecks;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setAuthDomainsWithSSOEnforcement(String authDomainsWithSSOEnforcement) {
            this.authDomainsWithSSOEnforcement = authDomainsWithSSOEnforcement;
            return this;
        }
        public String getAuthDomainsWithSSOEnforcement() {
            return this.authDomainsWithSSOEnforcement;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setAuthType(String authType) {
            this.authType = authType;
            return this;
        }
        public String getAuthType() {
            return this.authType;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setAuthUrl(String authUrl) {
            this.authUrl = authUrl;
            return this;
        }
        public String getAuthUrl() {
            return this.authUrl;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setClientAuthMethod(String clientAuthMethod) {
            this.clientAuthMethod = clientAuthMethod;
            return this;
        }
        public String getClientAuthMethod() {
            return this.clientAuthMethod;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setClientID(String clientID) {
            this.clientID = clientID;
            return this;
        }
        public String getClientID() {
            return this.clientID;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setEmailClaim(String emailClaim) {
            this.emailClaim = emailClaim;
            return this;
        }
        public String getEmailClaim() {
            return this.emailClaim;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setEnableSSOAuth(String enableSSOAuth) {
            this.enableSSOAuth = enableSSOAuth;
            return this;
        }
        public String getEnableSSOAuth() {
            return this.enableSSOAuth;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setIdToken(String idToken) {
            this.idToken = idToken;
            return this;
        }
        public String getIdToken() {
            return this.idToken;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setIssuer(String issuer) {
            this.issuer = issuer;
            return this;
        }
        public String getIssuer() {
            return this.issuer;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setNameClaim(String nameClaim) {
            this.nameClaim = nameClaim;
            return this;
        }
        public String getNameClaim() {
            return this.nameClaim;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setScope(String scope) {
            this.scope = scope;
            return this;
        }
        public String getScope() {
            return this.scope;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setSsoConfigId(String ssoConfigId) {
            this.ssoConfigId = ssoConfigId;
            return this;
        }
        public String getSsoConfigId() {
            return this.ssoConfigId;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setSsoConfigName(String ssoConfigName) {
            this.ssoConfigName = ssoConfigName;
            return this;
        }
        public String getSsoConfigName() {
            return this.ssoConfigName;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setSubClaim(String subClaim) {
            this.subClaim = subClaim;
            return this;
        }
        public String getSubClaim() {
            return this.subClaim;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setTokenUrl(String tokenUrl) {
            this.tokenUrl = tokenUrl;
            return this;
        }
        public String getTokenUrl() {
            return this.tokenUrl;
        }

        public DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs setUserInfoUrl(String userInfoUrl) {
            this.userInfoUrl = userInfoUrl;
            return this;
        }
        public String getUserInfoUrl() {
            return this.userInfoUrl;
        }

    }

    public static class DescribeLangfuseSSOSettingsResponseBodyData extends TeaModel {
        /**
         * <p>The list of SSO configurations.</p>
         */
        @NameInMap("SsoConfigs")
        public java.util.List<DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs> ssoConfigs;

        public static DescribeLangfuseSSOSettingsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DescribeLangfuseSSOSettingsResponseBodyData self = new DescribeLangfuseSSOSettingsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DescribeLangfuseSSOSettingsResponseBodyData setSsoConfigs(java.util.List<DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs> ssoConfigs) {
            this.ssoConfigs = ssoConfigs;
            return this;
        }
        public java.util.List<DescribeLangfuseSSOSettingsResponseBodyDataSsoConfigs> getSsoConfigs() {
            return this.ssoConfigs;
        }

    }

}
