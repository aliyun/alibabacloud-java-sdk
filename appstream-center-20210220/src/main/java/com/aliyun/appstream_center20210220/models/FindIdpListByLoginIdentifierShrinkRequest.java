// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210220.models;

import com.aliyun.tea.*;

public class FindIdpListByLoginIdentifierShrinkRequest extends TeaModel {
    /**
     * <p>The features supported by the client.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Business&quot;:&quot;1&quot;}</p>
     */
    @NameInMap("AvailableFeatures")
    public String availableFeaturesShrink;

    /**
     * <p>The custom client identifier used to distinguish different applications.</p>
     * 
     * <strong>example:</strong>
     * <p>pc</p>
     */
    @NameInMap("ClientChannel")
    public String clientChannel;

    /**
     * <p>The custom unique ID of the client.</p>
     * 
     * <strong>example:</strong>
     * <p>370b56f8-2812-4b6c-bfa6-2560791c****</p>
     */
    @NameInMap("ClientId")
    public String clientId;

    /**
     * <p>The IP address of the client.</p>
     * 
     * <strong>example:</strong>
     * <p>22.21.XX.XX</p>
     */
    @NameInMap("ClientIp")
    public String clientIp;

    /**
     * <p>The operating system of the client.</p>
     * 
     * <strong>example:</strong>
     * <p>windows_&quot;Windows 10 Enterprise&quot; 10.0 (Build 14393)</p>
     */
    @NameInMap("ClientOS")
    public String clientOS;

    /**
     * <p>The client version of the application.</p>
     * 
     * <strong>example:</strong>
     * <p>2.0.1-D-20211008.101607</p>
     */
    @NameInMap("ClientVersion")
    public String clientVersion;

    /**
     * <p>The enterprise identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Aliyun123***</p>
     */
    @NameInMap("LoginIdentifier")
    public String loginIdentifier;

    /**
     * <p>The supported logon types.</p>
     */
    @NameInMap("SupportTypes")
    public java.util.List<String> supportTypes;

    /**
     * <p>The unique identifier of the client. If you use the Wuying client, you can view this parameter in the About dialog box on the client logon page.</p>
     * 
     * <strong>example:</strong>
     * <p>2943802884B27030B6759F9132B2****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static FindIdpListByLoginIdentifierShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        FindIdpListByLoginIdentifierShrinkRequest self = new FindIdpListByLoginIdentifierShrinkRequest();
        return TeaModel.build(map, self);
    }

    public FindIdpListByLoginIdentifierShrinkRequest setAvailableFeaturesShrink(String availableFeaturesShrink) {
        this.availableFeaturesShrink = availableFeaturesShrink;
        return this;
    }
    public String getAvailableFeaturesShrink() {
        return this.availableFeaturesShrink;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setClientChannel(String clientChannel) {
        this.clientChannel = clientChannel;
        return this;
    }
    public String getClientChannel() {
        return this.clientChannel;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setClientId(String clientId) {
        this.clientId = clientId;
        return this;
    }
    public String getClientId() {
        return this.clientId;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setClientIp(String clientIp) {
        this.clientIp = clientIp;
        return this;
    }
    public String getClientIp() {
        return this.clientIp;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setClientOS(String clientOS) {
        this.clientOS = clientOS;
        return this;
    }
    public String getClientOS() {
        return this.clientOS;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setClientVersion(String clientVersion) {
        this.clientVersion = clientVersion;
        return this;
    }
    public String getClientVersion() {
        return this.clientVersion;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setLoginIdentifier(String loginIdentifier) {
        this.loginIdentifier = loginIdentifier;
        return this;
    }
    public String getLoginIdentifier() {
        return this.loginIdentifier;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setSupportTypes(java.util.List<String> supportTypes) {
        this.supportTypes = supportTypes;
        return this;
    }
    public java.util.List<String> getSupportTypes() {
        return this.supportTypes;
    }

    public FindIdpListByLoginIdentifierShrinkRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}
