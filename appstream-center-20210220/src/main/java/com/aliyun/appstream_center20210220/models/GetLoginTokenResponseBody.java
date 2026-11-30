// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210220.models;

import com.aliyun.tea.*;

public class GetLoginTokenResponseBody extends TeaModel {
    /**
     * <p>The network connectivity type of the client.</p>
     * 
     * <strong>example:</strong>
     * <p>INTERNET</p>
     */
    @NameInMap("AccessType")
    public String accessType;

    /**
     * <p>The account type, which can be a convenience account or an AD domain account.</p>
     * 
     * <strong>example:</strong>
     * <p>ad</p>
     */
    @NameInMap("AccountType")
    public String accountType;

    /**
     * <p>The AD office network address.</p>
     * 
     * <strong>example:</strong>
     * <p>easthp***.com</p>
     */
    @NameInMap("AdDomain")
    public String adDomain;

    /**
     * <p>The email address of the user. It is returned along with the LoginToken after logon.</p>
     * <ul>
     * <li>If the account is a convenience account, the email address specified when the convenience account was created is returned.</li>
     * <li>If the account is an AD domain account, the email address is returned in the following format: username@AD domain name.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>alice***@example.com</p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The username of the convenience account or the AD username.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("EndUserId")
    public String endUserId;

    /**
     * <p>The configuration ID of the identity source to which the user belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>idp-7ttvs4ove8bo5***</p>
     */
    @NameInMap("IdpId")
    public String idpId;

    /**
     * <blockquote>
     * <p>This parameter is not publicly available.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>edu</p>
     */
    @NameInMap("Industry")
    public String industry;

    /**
     * <p>The token used to keep the user logged on. If the logon is successful and the user enables the keep logged on option, the operation returns the <code>KeepAliveToken</code>. If the keep logged on option is not enabled, an empty value is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>006YwvYMsesWWsDBZnVB+Wq9AvJDVIqOY3YCktvtb7+KxMb3ClnNlV8+l/knhZYrXUmeP06IzkjF+IgcZ3vZKOyMprDyFHjCy1r27FRE/U7+geWCl8iQ+yF8GaCRHfJEkC2+ROs93HkT4tfHxyY1J8W7O7ZQGUC/cdCvm+cCP6FIy73IUuPuVR6PcKYXIp***</p>
     */
    @NameInMap("KeepAliveToken")
    public String keepAliveToken;

    /**
     * <p>The properties of the convenience account. If the account is an AD domain account, an empty value is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>test:wuying</p>
     */
    @NameInMap("Label")
    public String label;

    /**
     * <p>The logon token.</p>
     * 
     * <strong>example:</strong>
     * <p>v185fdd7f6d39fa7861981639366085772e150a390a5bb7b43c4e62440d94fc392b945770e1596cebe90085ce0af4d****</p>
     */
    @NameInMap("LoginToken")
    public String loginToken;

    /**
     * <p>The available MFA verification types when MFA verification is triggered.</p>
     */
    @NameInMap("MfaTypeList")
    public java.util.List<GetLoginTokenResponseBodyMfaTypeList> mfaTypeList;

    /**
     * <p>The expected next stage. For example, if the administrator enables MFA authentication in the Wuying Workspace Enterprise Edition console, after the username and password authentication is passed (that is, after the <code>ADPassword</code> stage), this parameter returns <code>MFAVerify</code>, indicating that MFA authentication is required.</p>
     * <blockquote>
     * <p>For more information about each authentication stage, see the metric description of the <code>CurrentStage</code> request parameter in this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>MFABind</p>
     */
    @NameInMap("NextStage")
    public String nextStage;

    /**
     * <p>The nickname of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("NickName")
    public String nickName;

    /**
     * <p>The office network information corresponding to the AD after AD logon.</p>
     */
    @NameInMap("OfficeSites")
    public java.util.List<String> officeSites;

    /**
     * <p>The password policy.</p>
     */
    @NameInMap("PasswordStrategy")
    public GetLoginTokenResponseBodyPasswordStrategy passwordStrategy;

    /**
     * <p>The mobile phone number of the convenience account. If the account is an AD domain account, an empty value is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1826717****</p>
     */
    @NameInMap("Phone")
    public String phone;

    /**
     * <blockquote>
     * <p>This parameter is not publicly available.</p>
     * </blockquote>
     */
    @NameInMap("Props")
    public java.util.Map<String, String> props;

    /**
     * <p>The QR code of the secret key used to attach a virtual MFA device. Base64 encoding is used. This parameter can be empty and is used in the <code>MFABind</code> stage.</p>
     * <blockquote>
     * <p>For more information about each authentication stage, see the metric description of the <code>CurrentStage</code> request parameter in this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>5OCLLKKOJU5HPBX66H3QCTWY******</p>
     */
    @NameInMap("QrCodePng")
    public String qrCodePng;

    /**
     * <p>The reason for logon failure.</p>
     * 
     * <strong>example:</strong>
     * <p>PasswordExpired</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>EEA72491-B731-53D6-83ED-209769D6****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The information related to logon risk identification. If a risk is detected, identity verification is required through the returned email address or mobile phone number.
     * Call the <code>SendVerifyCode</code> operation to send a verification code to the returned mobile phone number or email address, and then call the <code>GetLoginToken</code> operation with the <code>CurrentStage</code> parameter set to <code>VerifyForRisk</code> to verify the identity.</p>
     */
    @NameInMap("RiskVerifyInfo")
    public GetLoginTokenResponseBodyRiskVerifyInfo riskVerifyInfo;

    /**
     * <p>The secret key used to attach a virtual MFA device. This parameter is used in the <code>MFABind</code> stage.</p>
     * <blockquote>
     * <p>For more information about each authentication stage, see the metric description of the <code>CurrentStage</code> request parameter in this operation.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>4JZNSDHDM3T6AZ4G2O5OWXBLLE4P****</p>
     */
    @NameInMap("Secret")
    public String secret;

    /**
     * <p>The session ID. This parameter is returned only when the GetLoginToken operation is called for the first time in the same session. If multiple authentications are required, this parameter must be passed in subsequent stages.</p>
     * 
     * <strong>example:</strong>
     * <p>cc15c91c-821b-4edd-9af2-6df66cc****</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    /**
     * <p>The name of the enterprise identifier for logon.</p>
     * 
     * <strong>example:</strong>
     * <p>Rq201***</p>
     */
    @NameInMap("TenantAlias")
    public String tenantAlias;

    /**
     * <p>The Alibaba Cloud account ID. This parameter is used for hardware terminal identification.</p>
     * 
     * <strong>example:</strong>
     * <p>13747924304****</p>
     */
    @NameInMap("TenantId")
    public Long tenantId;

    /**
     * <p>The enterprise ID information. In the mobile phone number logon scenario, a single mobile phone number may be authorized to log on to multiple enterprise IDs. In this case, you must pass <code>CurrentState:PhoneVerifyTenantSelect</code> to select one of the enterprise IDs for logon.</p>
     */
    @NameInMap("TenantInfos")
    public java.util.List<GetLoginTokenResponseBodyTenantInfos> tenantInfos;

    /**
     * <p>The VPC region ID. This parameter is used for private network logon.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("VpcRegionId")
    public String vpcRegionId;

    /**
     * <blockquote>
     * <p>This parameter is not publicly available.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Windowed</p>
     */
    @NameInMap("WindowDisplayMode")
    public String windowDisplayMode;

    /**
     * <p>The globally unique ID of the user.</p>
     * 
     * <strong>example:</strong>
     * <p>0aba1403b337a***</p>
     */
    @NameInMap("WyId")
    public String wyId;

    public static GetLoginTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLoginTokenResponseBody self = new GetLoginTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLoginTokenResponseBody setAccessType(String accessType) {
        this.accessType = accessType;
        return this;
    }
    public String getAccessType() {
        return this.accessType;
    }

    public GetLoginTokenResponseBody setAccountType(String accountType) {
        this.accountType = accountType;
        return this;
    }
    public String getAccountType() {
        return this.accountType;
    }

    public GetLoginTokenResponseBody setAdDomain(String adDomain) {
        this.adDomain = adDomain;
        return this;
    }
    public String getAdDomain() {
        return this.adDomain;
    }

    public GetLoginTokenResponseBody setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public GetLoginTokenResponseBody setEndUserId(String endUserId) {
        this.endUserId = endUserId;
        return this;
    }
    public String getEndUserId() {
        return this.endUserId;
    }

    public GetLoginTokenResponseBody setIdpId(String idpId) {
        this.idpId = idpId;
        return this;
    }
    public String getIdpId() {
        return this.idpId;
    }

    public GetLoginTokenResponseBody setIndustry(String industry) {
        this.industry = industry;
        return this;
    }
    public String getIndustry() {
        return this.industry;
    }

    public GetLoginTokenResponseBody setKeepAliveToken(String keepAliveToken) {
        this.keepAliveToken = keepAliveToken;
        return this;
    }
    public String getKeepAliveToken() {
        return this.keepAliveToken;
    }

    public GetLoginTokenResponseBody setLabel(String label) {
        this.label = label;
        return this;
    }
    public String getLabel() {
        return this.label;
    }

    public GetLoginTokenResponseBody setLoginToken(String loginToken) {
        this.loginToken = loginToken;
        return this;
    }
    public String getLoginToken() {
        return this.loginToken;
    }

    public GetLoginTokenResponseBody setMfaTypeList(java.util.List<GetLoginTokenResponseBodyMfaTypeList> mfaTypeList) {
        this.mfaTypeList = mfaTypeList;
        return this;
    }
    public java.util.List<GetLoginTokenResponseBodyMfaTypeList> getMfaTypeList() {
        return this.mfaTypeList;
    }

    public GetLoginTokenResponseBody setNextStage(String nextStage) {
        this.nextStage = nextStage;
        return this;
    }
    public String getNextStage() {
        return this.nextStage;
    }

    public GetLoginTokenResponseBody setNickName(String nickName) {
        this.nickName = nickName;
        return this;
    }
    public String getNickName() {
        return this.nickName;
    }

    public GetLoginTokenResponseBody setOfficeSites(java.util.List<String> officeSites) {
        this.officeSites = officeSites;
        return this;
    }
    public java.util.List<String> getOfficeSites() {
        return this.officeSites;
    }

    public GetLoginTokenResponseBody setPasswordStrategy(GetLoginTokenResponseBodyPasswordStrategy passwordStrategy) {
        this.passwordStrategy = passwordStrategy;
        return this;
    }
    public GetLoginTokenResponseBodyPasswordStrategy getPasswordStrategy() {
        return this.passwordStrategy;
    }

    public GetLoginTokenResponseBody setPhone(String phone) {
        this.phone = phone;
        return this;
    }
    public String getPhone() {
        return this.phone;
    }

    public GetLoginTokenResponseBody setProps(java.util.Map<String, String> props) {
        this.props = props;
        return this;
    }
    public java.util.Map<String, String> getProps() {
        return this.props;
    }

    public GetLoginTokenResponseBody setQrCodePng(String qrCodePng) {
        this.qrCodePng = qrCodePng;
        return this;
    }
    public String getQrCodePng() {
        return this.qrCodePng;
    }

    public GetLoginTokenResponseBody setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public GetLoginTokenResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLoginTokenResponseBody setRiskVerifyInfo(GetLoginTokenResponseBodyRiskVerifyInfo riskVerifyInfo) {
        this.riskVerifyInfo = riskVerifyInfo;
        return this;
    }
    public GetLoginTokenResponseBodyRiskVerifyInfo getRiskVerifyInfo() {
        return this.riskVerifyInfo;
    }

    public GetLoginTokenResponseBody setSecret(String secret) {
        this.secret = secret;
        return this;
    }
    public String getSecret() {
        return this.secret;
    }

    public GetLoginTokenResponseBody setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public GetLoginTokenResponseBody setTenantAlias(String tenantAlias) {
        this.tenantAlias = tenantAlias;
        return this;
    }
    public String getTenantAlias() {
        return this.tenantAlias;
    }

    public GetLoginTokenResponseBody setTenantId(Long tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public Long getTenantId() {
        return this.tenantId;
    }

    public GetLoginTokenResponseBody setTenantInfos(java.util.List<GetLoginTokenResponseBodyTenantInfos> tenantInfos) {
        this.tenantInfos = tenantInfos;
        return this;
    }
    public java.util.List<GetLoginTokenResponseBodyTenantInfos> getTenantInfos() {
        return this.tenantInfos;
    }

    public GetLoginTokenResponseBody setVpcRegionId(String vpcRegionId) {
        this.vpcRegionId = vpcRegionId;
        return this;
    }
    public String getVpcRegionId() {
        return this.vpcRegionId;
    }

    public GetLoginTokenResponseBody setWindowDisplayMode(String windowDisplayMode) {
        this.windowDisplayMode = windowDisplayMode;
        return this;
    }
    public String getWindowDisplayMode() {
        return this.windowDisplayMode;
    }

    public GetLoginTokenResponseBody setWyId(String wyId) {
        this.wyId = wyId;
        return this;
    }
    public String getWyId() {
        return this.wyId;
    }

    public static class GetLoginTokenResponseBodyMfaTypeList extends TeaModel {
        /**
         * <p>The MFA verification type.</p>
         * 
         * <strong>example:</strong>
         * <p>PHONE</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The value of the CurrentStage parameter after the MFA type is selected.</p>
         * 
         * <strong>example:</strong>
         * <p>MFABindV1</p>
         */
        @NameInMap("Stage")
        public String stage;

        public static GetLoginTokenResponseBodyMfaTypeList build(java.util.Map<String, ?> map) throws Exception {
            GetLoginTokenResponseBodyMfaTypeList self = new GetLoginTokenResponseBodyMfaTypeList();
            return TeaModel.build(map, self);
        }

        public GetLoginTokenResponseBodyMfaTypeList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetLoginTokenResponseBodyMfaTypeList setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

    }

    public static class GetLoginTokenResponseBodyPasswordStrategy extends TeaModel {
        /**
         * <p>The required password content.</p>
         */
        @NameInMap("TenantAlternativeChars")
        public java.util.List<String> tenantAlternativeChars;

        /**
         * <p>The required password length.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("TenantPasswordLength")
        public Integer tenantPasswordLength;

        public static GetLoginTokenResponseBodyPasswordStrategy build(java.util.Map<String, ?> map) throws Exception {
            GetLoginTokenResponseBodyPasswordStrategy self = new GetLoginTokenResponseBodyPasswordStrategy();
            return TeaModel.build(map, self);
        }

        public GetLoginTokenResponseBodyPasswordStrategy setTenantAlternativeChars(java.util.List<String> tenantAlternativeChars) {
            this.tenantAlternativeChars = tenantAlternativeChars;
            return this;
        }
        public java.util.List<String> getTenantAlternativeChars() {
            return this.tenantAlternativeChars;
        }

        public GetLoginTokenResponseBodyPasswordStrategy setTenantPasswordLength(Integer tenantPasswordLength) {
            this.tenantPasswordLength = tenantPasswordLength;
            return this;
        }
        public Integer getTenantPasswordLength() {
            return this.tenantPasswordLength;
        }

    }

    public static class GetLoginTokenResponseBodyRiskVerifyInfo extends TeaModel {
        /**
         * <p>The email address used for identity verification.</p>
         * 
         * <strong>example:</strong>
         * <p>ppas***@aliyun.com</p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The lock duration. Unit: seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>12000</p>
         */
        @NameInMap("LastLockDuration")
        public Long lastLockDuration;

        /**
         * <p>Indicates whether the user is locked.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Locked")
        public Boolean locked;

        /**
         * <p>The mobile phone number used for identity verification.</p>
         * 
         * <strong>example:</strong>
         * <p>138****1111</p>
         */
        @NameInMap("Phone")
        public String phone;

        public static GetLoginTokenResponseBodyRiskVerifyInfo build(java.util.Map<String, ?> map) throws Exception {
            GetLoginTokenResponseBodyRiskVerifyInfo self = new GetLoginTokenResponseBodyRiskVerifyInfo();
            return TeaModel.build(map, self);
        }

        public GetLoginTokenResponseBodyRiskVerifyInfo setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public GetLoginTokenResponseBodyRiskVerifyInfo setLastLockDuration(Long lastLockDuration) {
            this.lastLockDuration = lastLockDuration;
            return this;
        }
        public Long getLastLockDuration() {
            return this.lastLockDuration;
        }

        public GetLoginTokenResponseBodyRiskVerifyInfo setLocked(Boolean locked) {
            this.locked = locked;
            return this;
        }
        public Boolean getLocked() {
            return this.locked;
        }

        public GetLoginTokenResponseBodyRiskVerifyInfo setPhone(String phone) {
            this.phone = phone;
            return this;
        }
        public String getPhone() {
            return this.phone;
        }

    }

    public static class GetLoginTokenResponseBodyTenantInfos extends TeaModel {
        /**
         * <p>The network connectivity type of the client.</p>
         * 
         * <strong>example:</strong>
         * <p>INTERNET</p>
         */
        @NameInMap("AccessType")
        public String accessType;

        /**
         * <p>The enterprise ID.</p>
         * 
         * <strong>example:</strong>
         * <p>Up830***</p>
         */
        @NameInMap("TenantAlias")
        public String tenantAlias;

        public static GetLoginTokenResponseBodyTenantInfos build(java.util.Map<String, ?> map) throws Exception {
            GetLoginTokenResponseBodyTenantInfos self = new GetLoginTokenResponseBodyTenantInfos();
            return TeaModel.build(map, self);
        }

        public GetLoginTokenResponseBodyTenantInfos setAccessType(String accessType) {
            this.accessType = accessType;
            return this;
        }
        public String getAccessType() {
            return this.accessType;
        }

        public GetLoginTokenResponseBodyTenantInfos setTenantAlias(String tenantAlias) {
            this.tenantAlias = tenantAlias;
            return this;
        }
        public String getTenantAlias() {
            return this.tenantAlias;
        }

    }

}
