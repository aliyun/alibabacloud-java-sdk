// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody extends TeaModel {
    /**
     * <p>The authentication token ID.</p>
     * 
     * <strong>example:</strong>
     * <p>atntkn_01kqflm0sxxx8nmdc1cb5dskxxxxx</p>
     */
    @NameInMap("authenticationTokenId")
    public String authenticationTokenId;

    /**
     * <p>The authentication token type.</p>
     * <blockquote>
     * <p>Fixed value: <code>jwt</code>, which indicates a JWT authentication token.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>jwt</p>
     */
    @NameInMap("authenticationTokenType")
    public String authenticationTokenType;

    /**
     * <p>The consumer ID of the authentication token.</p>
     * 
     * <strong>example:</strong>
     * <p>test_jwt_subject</p>
     */
    @NameInMap("consumerId")
    public String consumerId;

    /**
     * <p>The consumer type of the authentication token. Valid values:</p>
     * <ul>
     * <li>application: application</li>
     * <li>custom: custom type</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("consumerType")
    public String consumerType;

    /**
     * <p>The creation time of the authentication token. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1649830225000</p>
     */
    @NameInMap("createTime")
    public Long createTime;

    /**
     * <p>The creator ID of the authentication token.</p>
     * 
     * <strong>example:</strong>
     * <p>app_ngtkgrrxxxxktg5eao6z4xxxxx</p>
     */
    @NameInMap("creatorId")
    public String creatorId;

    /**
     * <p>The creator type of the authentication token. Valid values:</p>
     * <ul>
     * <li>application: application</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>application</p>
     */
    @NameInMap("creatorType")
    public String creatorType;

    /**
     * <p>The credential provider ID.</p>
     * 
     * <strong>example:</strong>
     * <p>atp_01kr2cmj5gxxx4fvmls2e93dxxxxx</p>
     */
    @NameInMap("credentialProviderId")
    public String credentialProviderId;

    /**
     * <p>The expiration time of the authentication token. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1772693568000</p>
     */
    @NameInMap("expirationTime")
    public Long expirationTime;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>idaas_ue2jvisn35ea5lmthk267xxxxx</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The content of the JWT authentication token.</p>
     */
    @NameInMap("jwtContent")
    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent jwtContent;

    /**
     * <p>Indicates whether the authentication token is revoked.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("revoked")
    public Boolean revoked;

    /**
     * <p>The update time of the authentication token. The value is a UNIX timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1649830225000</p>
     */
    @NameInMap("updateTime")
    public Long updateTime;

    public static ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody self = new ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setAuthenticationTokenId(String authenticationTokenId) {
        this.authenticationTokenId = authenticationTokenId;
        return this;
    }
    public String getAuthenticationTokenId() {
        return this.authenticationTokenId;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setAuthenticationTokenType(String authenticationTokenType) {
        this.authenticationTokenType = authenticationTokenType;
        return this;
    }
    public String getAuthenticationTokenType() {
        return this.authenticationTokenType;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setConsumerId(String consumerId) {
        this.consumerId = consumerId;
        return this;
    }
    public String getConsumerId() {
        return this.consumerId;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setConsumerType(String consumerType) {
        this.consumerType = consumerType;
        return this;
    }
    public String getConsumerType() {
        return this.consumerType;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }
    public Long getCreateTime() {
        return this.createTime;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setCreatorId(String creatorId) {
        this.creatorId = creatorId;
        return this;
    }
    public String getCreatorId() {
        return this.creatorId;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setCreatorType(String creatorType) {
        this.creatorType = creatorType;
        return this;
    }
    public String getCreatorType() {
        return this.creatorType;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setCredentialProviderId(String credentialProviderId) {
        this.credentialProviderId = credentialProviderId;
        return this;
    }
    public String getCredentialProviderId() {
        return this.credentialProviderId;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setExpirationTime(Long expirationTime) {
        this.expirationTime = expirationTime;
        return this;
    }
    public Long getExpirationTime() {
        return this.expirationTime;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setJwtContent(ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent jwtContent) {
        this.jwtContent = jwtContent;
        return this;
    }
    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent getJwtContent() {
        return this.jwtContent;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setRevoked(Boolean revoked) {
        this.revoked = revoked;
        return this;
    }
    public Boolean getRevoked() {
        return this.revoked;
    }

    public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBody setUpdateTime(Long updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public Long getUpdateTime() {
        return this.updateTime;
    }

    public static class ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent extends TeaModel {
        /**
         * <p>The derived short token of the JWT.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-Nx2vzxxxxxxxxxxxxxxxxx</p>
         */
        @NameInMap("derivedShortToken")
        public String derivedShortToken;

        /**
         * <p>The JWT content.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOixxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        @NameInMap("jwtValue")
        public String jwtValue;

        public static ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent build(java.util.Map<String, ?> map) throws Exception {
            ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent self = new ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent();
            return TeaModel.build(map, self);
        }

        public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent setDerivedShortToken(String derivedShortToken) {
            this.derivedShortToken = derivedShortToken;
            return this;
        }
        public String getDerivedShortToken() {
            return this.derivedShortToken;
        }

        public ObtainJwtAuthenticationTokenByDerivedShortTokenResponseBodyJwtContent setJwtValue(String jwtValue) {
            this.jwtValue = jwtValue;
            return this;
        }
        public String getJwtValue() {
            return this.jwtValue;
        }

    }

}
