// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210220.models;

import com.aliyun.tea.*;

public class FindIdpListByLoginIdentifierResponseBody extends TeaModel {
    /**
     * <p>The identity provider information.</p>
     */
    @NameInMap("IdpInfos")
    public java.util.List<FindIdpListByLoginIdentifierResponseBodyIdpInfos> idpInfos;

    /**
     * <p>The queried office network information.</p>
     */
    @NameInMap("OfficeSiteInfo")
    public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo officeSiteInfo;

    /**
     * <p>The central service request URL, used for service high availability scenarios.</p>
     */
    @NameInMap("PopRegionConfig")
    public java.util.Map<String, String> popRegionConfig;

    /**
     * <p>The site to which the account belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>cn_hangzhou</p>
     */
    @NameInMap("ProfileRegion")
    public String profileRegion;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>AD2D0761-1FE5-549D-B169-D3F8D19C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The enterprise identifier information.</p>
     */
    @NameInMap("TenantAliasInfo")
    public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo tenantAliasInfo;

    public static FindIdpListByLoginIdentifierResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FindIdpListByLoginIdentifierResponseBody self = new FindIdpListByLoginIdentifierResponseBody();
        return TeaModel.build(map, self);
    }

    public FindIdpListByLoginIdentifierResponseBody setIdpInfos(java.util.List<FindIdpListByLoginIdentifierResponseBodyIdpInfos> idpInfos) {
        this.idpInfos = idpInfos;
        return this;
    }
    public java.util.List<FindIdpListByLoginIdentifierResponseBodyIdpInfos> getIdpInfos() {
        return this.idpInfos;
    }

    public FindIdpListByLoginIdentifierResponseBody setOfficeSiteInfo(FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo officeSiteInfo) {
        this.officeSiteInfo = officeSiteInfo;
        return this;
    }
    public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo getOfficeSiteInfo() {
        return this.officeSiteInfo;
    }

    public FindIdpListByLoginIdentifierResponseBody setPopRegionConfig(java.util.Map<String, String> popRegionConfig) {
        this.popRegionConfig = popRegionConfig;
        return this;
    }
    public java.util.Map<String, String> getPopRegionConfig() {
        return this.popRegionConfig;
    }

    public FindIdpListByLoginIdentifierResponseBody setProfileRegion(String profileRegion) {
        this.profileRegion = profileRegion;
        return this;
    }
    public String getProfileRegion() {
        return this.profileRegion;
    }

    public FindIdpListByLoginIdentifierResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FindIdpListByLoginIdentifierResponseBody setTenantAliasInfo(FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo tenantAliasInfo) {
        this.tenantAliasInfo = tenantAliasInfo;
        return this;
    }
    public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo getTenantAliasInfo() {
        return this.tenantAliasInfo;
    }

    public static class FindIdpListByLoginIdentifierResponseBodyIdpInfos extends TeaModel {
        /**
         * <p>The account type.</p>
         * 
         * <strong>example:</strong>
         * <p>simple</p>
         */
        @NameInMap("AccountType")
        public String accountType;

        /**
         * <p>The cookies that the client needs to write to the application to implement in-app single sign-on by using cookies.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        @NameInMap("Cookies")
        public String cookies;

        /**
         * <p>The configuration ID of the identity provider to which the user belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>idp-hlyexfvwert9m8****</p>
         */
        @NameInMap("IdpId")
        public String idpId;

        /**
         * <p>The name of the user identity provider.</p>
         * 
         * <strong>example:</strong>
         * <p>DingTalk</p>
         */
        @NameInMap("IdpName")
        public String idpName;

        /**
         * <p>The English name.</p>
         * 
         * <strong>example:</strong>
         * <p>wy-simple</p>
         */
        @NameInMap("IdpNameEN")
        public String idpNameEN;

        /**
         * <p>The resource provider to which the application belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>DingTalk</p>
         */
        @NameInMap("IdpProvider")
        public String idpProvider;

        /**
         * <p>Specifies whether to redirect to the browser for logon.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("JumpSwitch")
        public String jumpSwitch;

        /**
         * <p>The SSO protocol type.</p>
         * 
         * <strong>example:</strong>
         * <p>SAML</p>
         */
        @NameInMap("SsoProtocol")
        public String ssoProtocol;

        /**
         * <p>The SSO service URL.</p>
         */
        @NameInMap("SsoServiceUrl")
        public String ssoServiceUrl;

        public static FindIdpListByLoginIdentifierResponseBodyIdpInfos build(java.util.Map<String, ?> map) throws Exception {
            FindIdpListByLoginIdentifierResponseBodyIdpInfos self = new FindIdpListByLoginIdentifierResponseBodyIdpInfos();
            return TeaModel.build(map, self);
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setCookies(String cookies) {
            this.cookies = cookies;
            return this;
        }
        public String getCookies() {
            return this.cookies;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setIdpId(String idpId) {
            this.idpId = idpId;
            return this;
        }
        public String getIdpId() {
            return this.idpId;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setIdpName(String idpName) {
            this.idpName = idpName;
            return this;
        }
        public String getIdpName() {
            return this.idpName;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setIdpNameEN(String idpNameEN) {
            this.idpNameEN = idpNameEN;
            return this;
        }
        public String getIdpNameEN() {
            return this.idpNameEN;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setIdpProvider(String idpProvider) {
            this.idpProvider = idpProvider;
            return this;
        }
        public String getIdpProvider() {
            return this.idpProvider;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setJumpSwitch(String jumpSwitch) {
            this.jumpSwitch = jumpSwitch;
            return this;
        }
        public String getJumpSwitch() {
            return this.jumpSwitch;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setSsoProtocol(String ssoProtocol) {
            this.ssoProtocol = ssoProtocol;
            return this;
        }
        public String getSsoProtocol() {
            return this.ssoProtocol;
        }

        public FindIdpListByLoginIdentifierResponseBodyIdpInfos setSsoServiceUrl(String ssoServiceUrl) {
            this.ssoServiceUrl = ssoServiceUrl;
            return this;
        }
        public String getSsoServiceUrl() {
            return this.ssoServiceUrl;
        }

    }

    public static class FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo extends TeaModel {
        /**
         * <p>The allowed network connectivity for the client.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERNET</p>
         */
        @NameInMap("AccessType")
        public String accessType;

        /**
         * <p>The office network ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai+dir-448204****</p>
         */
        @NameInMap("OfficeSiteId")
        public String officeSiteId;

        /**
         * <p>Specifies whether to prefer VPC access.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PreferVpcAccess")
        public Boolean preferVpcAccess;

        /**
         * <p>The BID of the account to which the office network belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>26842</p>
         */
        @NameInMap("ProviderId")
        public String providerId;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The SSO service URL.</p>
         */
        @NameInMap("SsoServiceUrl")
        public String ssoServiceUrl;

        /**
         * <p>The VPC access address.</p>
         * 
         * <strong>example:</strong>
         * <p>db.example.com</p>
         */
        @NameInMap("VpcAccessAddress")
        public String vpcAccessAddress;

        public static FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo build(java.util.Map<String, ?> map) throws Exception {
            FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo self = new FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo();
            return TeaModel.build(map, self);
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setAccessType(String accessType) {
            this.accessType = accessType;
            return this;
        }
        public String getAccessType() {
            return this.accessType;
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setOfficeSiteId(String officeSiteId) {
            this.officeSiteId = officeSiteId;
            return this;
        }
        public String getOfficeSiteId() {
            return this.officeSiteId;
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setPreferVpcAccess(Boolean preferVpcAccess) {
            this.preferVpcAccess = preferVpcAccess;
            return this;
        }
        public Boolean getPreferVpcAccess() {
            return this.preferVpcAccess;
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setProviderId(String providerId) {
            this.providerId = providerId;
            return this;
        }
        public String getProviderId() {
            return this.providerId;
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setSsoServiceUrl(String ssoServiceUrl) {
            this.ssoServiceUrl = ssoServiceUrl;
            return this;
        }
        public String getSsoServiceUrl() {
            return this.ssoServiceUrl;
        }

        public FindIdpListByLoginIdentifierResponseBodyOfficeSiteInfo setVpcAccessAddress(String vpcAccessAddress) {
            this.vpcAccessAddress = vpcAccessAddress;
            return this;
        }
        public String getVpcAccessAddress() {
            return this.vpcAccessAddress;
        }

    }

    public static class FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo extends TeaModel {
        /**
         * <p>The allowed network connectivity for the client.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERNET</p>
         */
        @NameInMap("AccessType")
        public String accessType;

        /**
         * <p>Specifies whether to use ciphertext parameters for logon.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("IsLoginByCipherParam")
        public String isLoginByCipherParam;

        /**
         * <p>Specifies whether to prefer VPC access.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("PreferVpcAccess")
        public Boolean preferVpcAccess;

        /**
         * <p>The enterprise identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>Or09****</p>
         */
        @NameInMap("TenantAlias")
        public String tenantAlias;

        /**
         * <p>The VPC access address.</p>
         * 
         * <strong>example:</strong>
         * <p>client.example.com</p>
         */
        @NameInMap("VpcAccessAddress")
        public String vpcAccessAddress;

        public static FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo build(java.util.Map<String, ?> map) throws Exception {
            FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo self = new FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo();
            return TeaModel.build(map, self);
        }

        public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo setAccessType(String accessType) {
            this.accessType = accessType;
            return this;
        }
        public String getAccessType() {
            return this.accessType;
        }

        public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo setIsLoginByCipherParam(String isLoginByCipherParam) {
            this.isLoginByCipherParam = isLoginByCipherParam;
            return this;
        }
        public String getIsLoginByCipherParam() {
            return this.isLoginByCipherParam;
        }

        public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo setPreferVpcAccess(Boolean preferVpcAccess) {
            this.preferVpcAccess = preferVpcAccess;
            return this;
        }
        public Boolean getPreferVpcAccess() {
            return this.preferVpcAccess;
        }

        public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo setTenantAlias(String tenantAlias) {
            this.tenantAlias = tenantAlias;
            return this;
        }
        public String getTenantAlias() {
            return this.tenantAlias;
        }

        public FindIdpListByLoginIdentifierResponseBodyTenantAliasInfo setVpcAccessAddress(String vpcAccessAddress) {
            this.vpcAccessAddress = vpcAccessAddress;
            return this;
        }
        public String getVpcAccessAddress() {
            return this.vpcAccessAddress;
        }

    }

}
