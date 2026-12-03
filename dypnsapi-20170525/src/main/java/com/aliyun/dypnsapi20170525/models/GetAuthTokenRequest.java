// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class GetAuthTokenRequest extends TeaModel {
    /**
     * <p>The business type. Valid values:</p>
     * <ul>
     * <li>0: Local phone number verification.</li>
     * <li>1: One-click logon.<blockquote>
     * <p>Due to business process optimization, the number of calls to the client authentication API operation is reduced. This parameter is <strong>required</strong>.</p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("BizType")
    public Integer bizType;

    /**
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("CmApiCode")
    public Integer cmApiCode;

    /**
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("CtApiCode")
    public Integer ctApiCode;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("CuApiCode")
    public Integer cuApiCode;

    /**
     * <p>The origin URL of the request. Specify the origin URL that you entered when creating the authentication scheme in the console. The format is <strong>protocol + // + domain name</strong>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.aliyundoc.com">https://www.aliyundoc.com</a></p>
     */
    @NameInMap("Origin")
    public String origin;

    @NameInMap("OwnerId")
    public Long ownerId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The scheme code.</p>
     * <blockquote>
     * <p>Due to scheme upgrades, this parameter is <strong>required</strong>. Create an authentication scheme in the console and specify the scheme code. For more information, see <a href="https://help.aliyun.com/document_detail/615129.html">Manage authentication schemes</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>FC10000010643****</p>
     */
    @NameInMap("SceneCode")
    public String sceneCode;

    /**
     * <p>The URL of the requested page. Specify the page URL that you entered when creating the authentication scheme in the console. The format is <strong>protocol + // + domain name + /</strong>.</p>
     * <blockquote>
     * <p>For testing purposes, you can temporarily specify a public IP address. Use a domain name when the service goes live.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://www.aliyundoc.com/">https://www.aliyundoc.com/</a></p>
     */
    @NameInMap("Url")
    public String url;

    @NameInMap("Version")
    public String version;

    public static GetAuthTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAuthTokenRequest self = new GetAuthTokenRequest();
        return TeaModel.build(map, self);
    }

    public GetAuthTokenRequest setBizType(Integer bizType) {
        this.bizType = bizType;
        return this;
    }
    public Integer getBizType() {
        return this.bizType;
    }

    public GetAuthTokenRequest setCmApiCode(Integer cmApiCode) {
        this.cmApiCode = cmApiCode;
        return this;
    }
    public Integer getCmApiCode() {
        return this.cmApiCode;
    }

    public GetAuthTokenRequest setCtApiCode(Integer ctApiCode) {
        this.ctApiCode = ctApiCode;
        return this;
    }
    public Integer getCtApiCode() {
        return this.ctApiCode;
    }

    public GetAuthTokenRequest setCuApiCode(Integer cuApiCode) {
        this.cuApiCode = cuApiCode;
        return this;
    }
    public Integer getCuApiCode() {
        return this.cuApiCode;
    }

    public GetAuthTokenRequest setOrigin(String origin) {
        this.origin = origin;
        return this;
    }
    public String getOrigin() {
        return this.origin;
    }

    public GetAuthTokenRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public GetAuthTokenRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public GetAuthTokenRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public GetAuthTokenRequest setSceneCode(String sceneCode) {
        this.sceneCode = sceneCode;
        return this;
    }
    public String getSceneCode() {
        return this.sceneCode;
    }

    public GetAuthTokenRequest setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

    public GetAuthTokenRequest setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}
