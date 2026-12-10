// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class CreateOIDCProviderResponseBody extends TeaModel {
    /**
     * <p>The information about the OIDC IdP.</p>
     */
    @NameInMap("OIDCProvider")
    public CreateOIDCProviderResponseBodyOIDCProvider OIDCProvider;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>64B11B41-636D-51E3-A39B-C8703CD2218C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateOIDCProviderResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateOIDCProviderResponseBody self = new CreateOIDCProviderResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateOIDCProviderResponseBody setOIDCProvider(CreateOIDCProviderResponseBodyOIDCProvider OIDCProvider) {
        this.OIDCProvider = OIDCProvider;
        return this;
    }
    public CreateOIDCProviderResponseBodyOIDCProvider getOIDCProvider() {
        return this.OIDCProvider;
    }

    public CreateOIDCProviderResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateOIDCProviderResponseBodyOIDCProvider extends TeaModel {
        /**
         * <p>The Alibaba Cloud Resource Name (ARN) of the OIDC IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::177242285274****:oidc-provider/TestOIDCProvider</p>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The client IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>498469743454717****</p>
         */
        @NameInMap("ClientIds")
        public String clientIds;

        /**
         * <p>The time when the OIDC identity provider was created. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-11-11T06:56:03Z</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The custom claims that are used as conditions for the Resource Access Management (RAM) access policy during subsequent role assumption. The value is a JSON array. Each element contains the Name (claim name) and Format (claim format) fields. You can specify up to 10 claims, and the claim names must be unique.</p>
         * <p>Claim name: The name can contain letters, digits, and special characters such as periods (.), underscores (_), and hyphens (-). The name can be up to 128 characters in length. The following reserved names are not supported: iss, aud, sub, exp, iat, nbf, and nonce.</p>
         * <p>Claim format: Valid values: string and array.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Name&quot;:&quot;groups&quot;,&quot;Format&quot;:&quot;array&quot;},{&quot;Name&quot;:&quot;department&quot;,&quot;Format&quot;:&quot;string&quot;}]</p>
         */
        @NameInMap("CustomConditionClaims")
        public String customConditionClaims;

        /**
         * <p>The description of the OIDC IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>This is an OIDC Provider.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The verification fingerprints of the HTTPS CA certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>902ef2deeb3c5b13ea4c3d5193629309e231****</p>
         */
        @NameInMap("Fingerprints")
        public String fingerprints;

        /**
         * <p>The time when the OIDC identity provider was created. The time is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1636613763000</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The time when the OIDC identity provider was updated. The time is a UNIX timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1636613763000</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The earliest allowed issuance time for the external IdP to issue an ID token. If the difference between the current time and the <code>iat</code> field in the ID token exceeds this value, the request is rejected.
         * Unit: hours. Valid values: 1 to 168.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        @NameInMap("IssuanceLimitTime")
        public Long issuanceLimitTime;

        /**
         * <p>The issuer URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxxxxx.example.com">https://xxxxxx.example.com</a></p>
         */
        @NameInMap("IssuerUrl")
        public String issuerUrl;

        /**
         * <p>The name of the OIDC IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>TestOIDCProvider</p>
         */
        @NameInMap("OIDCProviderName")
        public String OIDCProviderName;

        /**
         * <p>The time when the OIDC identity provider was updated. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-11-11T06:56:03Z</p>
         */
        @NameInMap("UpdateDate")
        public String updateDate;

        public static CreateOIDCProviderResponseBodyOIDCProvider build(java.util.Map<String, ?> map) throws Exception {
            CreateOIDCProviderResponseBodyOIDCProvider self = new CreateOIDCProviderResponseBodyOIDCProvider();
            return TeaModel.build(map, self);
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setClientIds(String clientIds) {
            this.clientIds = clientIds;
            return this;
        }
        public String getClientIds() {
            return this.clientIds;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setCustomConditionClaims(String customConditionClaims) {
            this.customConditionClaims = customConditionClaims;
            return this;
        }
        public String getCustomConditionClaims() {
            return this.customConditionClaims;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setFingerprints(String fingerprints) {
            this.fingerprints = fingerprints;
            return this;
        }
        public String getFingerprints() {
            return this.fingerprints;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setIssuanceLimitTime(Long issuanceLimitTime) {
            this.issuanceLimitTime = issuanceLimitTime;
            return this;
        }
        public Long getIssuanceLimitTime() {
            return this.issuanceLimitTime;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setIssuerUrl(String issuerUrl) {
            this.issuerUrl = issuerUrl;
            return this;
        }
        public String getIssuerUrl() {
            return this.issuerUrl;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setOIDCProviderName(String OIDCProviderName) {
            this.OIDCProviderName = OIDCProviderName;
            return this;
        }
        public String getOIDCProviderName() {
            return this.OIDCProviderName;
        }

        public CreateOIDCProviderResponseBodyOIDCProvider setUpdateDate(String updateDate) {
            this.updateDate = updateDate;
            return this;
        }
        public String getUpdateDate() {
            return this.updateDate;
        }

    }

}
