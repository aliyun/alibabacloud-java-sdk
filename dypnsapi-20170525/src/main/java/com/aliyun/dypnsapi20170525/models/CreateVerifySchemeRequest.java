// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class CreateVerifySchemeRequest extends TeaModel {
    /**
     * <p>The name of the app.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Communication</p>
     */
    @NameInMap("AppName")
    public String appName;

    /**
     * <p>The authentication type. By default, this parameter is left empty. You can specify multiple values separated by commas (,) only when phone number authentication is supported. Valid values:</p>
     * <ul>
     * <li><p><strong>1</strong>: Phone number authentication.</p>
     * </li>
     * <li><p><strong>2</strong>: SMS authentication.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1,2</p>
     */
    @NameInMap("AuthType")
    public String authType;

    /**
     * <p>The bundle ID. This parameter is required when OsType is set to iOS. The value must be 1 to 128 characters in length and can contain digits, letters, hyphens (-), underscores (_), and periods (.).</p>
     * 
     * <strong>example:</strong>
     * <p>example.aliyundoc.com</p>
     */
    @NameInMap("BundleId")
    public String bundleId;

    /**
     * <p>The code for the China Mobile channel. By default, this parameter is left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CmApiCode")
    public Long cmApiCode;

    /**
     * <p>The code for the China Telecom channel. By default, this parameter is left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("CtApiCode")
    public Long ctApiCode;

    /**
     * <p>The code for the China Unicom channel. By default, this parameter is left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CuApiCode")
    public Long cuApiCode;

    /**
     * <p>The email address used to receive the key. By default, this parameter is left empty.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:username@aliyundoc.com">username@aliyundoc.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The app ID. This parameter is required when OsType is set to <code>Harmony</code>. The value must be a 19-digit number.</p>
     * 
     * <strong>example:</strong>
     * <p>57658*********34905</p>
     */
    @NameInMap("HmAppIdentifier")
    public String hmAppIdentifier;

    /**
     * <p>The package name. This parameter is required when OsType is set to <code>Harmony</code>. The value must be 7 to 127 characters in length, start with a letter, and can contain digits, letters, underscores (_), and periods (.).</p>
     * 
     * <strong>example:</strong>
     * <p>com.aliyun.harmonydemo</p>
     */
    @NameInMap("HmPackageName")
    public String hmPackageName;

    /**
     * <p>The package signature. This parameter is required when OsType is set to <code>Harmony</code>. The value must be 64 characters in length and can contain digits and letters.</p>
     * 
     * <strong>example:</strong>
     * <p>65C0B**********D4E80A135636F9A17AFFB540E4E9D2520DC095B68120EA812</p>
     */
    @NameInMap("HmSignName")
    public String hmSignName;

    /**
     * <p>The IP address whitelist. By default, this parameter is left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>139.9.xx.xx
     * 122.112.xx.xx
     * 139.9.xx.xx/24</p>
     */
    @NameInMap("IpWhiteList")
    public String ipWhiteList;

    /**
     * <p>The origin address of the H5 scheme page. We recommend that you specify a domain name.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://h5.minexiot.com">https://h5.minexiot.com</a></p>
     */
    @NameInMap("Origin")
    public String origin;

    /**
     * <p>The type of the terminal operating system. Valid values:</p>
     * <ul>
     * <li>iOS</li>
     * <li>Android</li>
     * <li>Harmony</li>
     * <li>Web</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>iOS</p>
     */
    @NameInMap("OsType")
    public String osType;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The package name. This parameter is required when OsType is set to Android. The value must be 1 to 128 characters in length and can contain digits, letters, hyphens (-), underscores (_), and periods (.).</p>
     * 
     * <strong>example:</strong>
     * <p>com.aliyun</p>
     */
    @NameInMap("PackName")
    public String packName;

    /**
     * <p>The package signature. This parameter is required when OsType is set to Android. The value must be 32 characters in length and can contain digits and letters.</p>
     * 
     * <strong>example:</strong>
     * <p>ecf65**********8ea68eda4c4a084cb</p>
     */
    @NameInMap("PackSign")
    public String packSign;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The scheme type. By default, this parameter is left empty.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SceneType")
    public String sceneType;

    /**
     * <p>The name of the scheme.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>One-tap logon authentication scheme</p>
     */
    @NameInMap("SchemeName")
    public String schemeName;

    /**
     * <p>The bound SMS signature. This parameter takes effect only when AuthType includes 2 (SMS authentication). The signature must be created under the Phone Number Authentication product and approved.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud SMS test dedicated</p>
     */
    @NameInMap("SmsSignName")
    public String smsSignName;

    /**
     * <p>The URL of the page used for the H5 scheme.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://h5.minexiot.com/">https://h5.minexiot.com/</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static CreateVerifySchemeRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVerifySchemeRequest self = new CreateVerifySchemeRequest();
        return TeaModel.build(map, self);
    }

    public CreateVerifySchemeRequest setAppName(String appName) {
        this.appName = appName;
        return this;
    }
    public String getAppName() {
        return this.appName;
    }

    public CreateVerifySchemeRequest setAuthType(String authType) {
        this.authType = authType;
        return this;
    }
    public String getAuthType() {
        return this.authType;
    }

    public CreateVerifySchemeRequest setBundleId(String bundleId) {
        this.bundleId = bundleId;
        return this;
    }
    public String getBundleId() {
        return this.bundleId;
    }

    public CreateVerifySchemeRequest setCmApiCode(Long cmApiCode) {
        this.cmApiCode = cmApiCode;
        return this;
    }
    public Long getCmApiCode() {
        return this.cmApiCode;
    }

    public CreateVerifySchemeRequest setCtApiCode(Long ctApiCode) {
        this.ctApiCode = ctApiCode;
        return this;
    }
    public Long getCtApiCode() {
        return this.ctApiCode;
    }

    public CreateVerifySchemeRequest setCuApiCode(Long cuApiCode) {
        this.cuApiCode = cuApiCode;
        return this;
    }
    public Long getCuApiCode() {
        return this.cuApiCode;
    }

    public CreateVerifySchemeRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public CreateVerifySchemeRequest setHmAppIdentifier(String hmAppIdentifier) {
        this.hmAppIdentifier = hmAppIdentifier;
        return this;
    }
    public String getHmAppIdentifier() {
        return this.hmAppIdentifier;
    }

    public CreateVerifySchemeRequest setHmPackageName(String hmPackageName) {
        this.hmPackageName = hmPackageName;
        return this;
    }
    public String getHmPackageName() {
        return this.hmPackageName;
    }

    public CreateVerifySchemeRequest setHmSignName(String hmSignName) {
        this.hmSignName = hmSignName;
        return this;
    }
    public String getHmSignName() {
        return this.hmSignName;
    }

    public CreateVerifySchemeRequest setIpWhiteList(String ipWhiteList) {
        this.ipWhiteList = ipWhiteList;
        return this;
    }
    public String getIpWhiteList() {
        return this.ipWhiteList;
    }

    public CreateVerifySchemeRequest setOrigin(String origin) {
        this.origin = origin;
        return this;
    }
    public String getOrigin() {
        return this.origin;
    }

    public CreateVerifySchemeRequest setOsType(String osType) {
        this.osType = osType;
        return this;
    }
    public String getOsType() {
        return this.osType;
    }

    public CreateVerifySchemeRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateVerifySchemeRequest setPackName(String packName) {
        this.packName = packName;
        return this;
    }
    public String getPackName() {
        return this.packName;
    }

    public CreateVerifySchemeRequest setPackSign(String packSign) {
        this.packSign = packSign;
        return this;
    }
    public String getPackSign() {
        return this.packSign;
    }

    public CreateVerifySchemeRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateVerifySchemeRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateVerifySchemeRequest setSceneType(String sceneType) {
        this.sceneType = sceneType;
        return this;
    }
    public String getSceneType() {
        return this.sceneType;
    }

    public CreateVerifySchemeRequest setSchemeName(String schemeName) {
        this.schemeName = schemeName;
        return this;
    }
    public String getSchemeName() {
        return this.schemeName;
    }

    public CreateVerifySchemeRequest setSmsSignName(String smsSignName) {
        this.smsSignName = smsSignName;
        return this;
    }
    public String getSmsSignName() {
        return this.smsSignName;
    }

    public CreateVerifySchemeRequest setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
