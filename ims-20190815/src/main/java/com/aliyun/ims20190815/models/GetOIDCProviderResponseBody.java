// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class GetOIDCProviderResponseBody extends TeaModel {
    /**
     * <p>The OIDC IdP information.</p>
     */
    @NameInMap("OIDCProvider")
    public GetOIDCProviderResponseBodyOIDCProvider OIDCProvider;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>E5E1A300-279D-5FBD-A8CF-F4EDC20C4896</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetOIDCProviderResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetOIDCProviderResponseBody self = new GetOIDCProviderResponseBody();
        return TeaModel.build(map, self);
    }

    public GetOIDCProviderResponseBody setOIDCProvider(GetOIDCProviderResponseBodyOIDCProvider OIDCProvider) {
        this.OIDCProvider = OIDCProvider;
        return this;
    }
    public GetOIDCProviderResponseBodyOIDCProvider getOIDCProvider() {
        return this.OIDCProvider;
    }

    public GetOIDCProviderResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetOIDCProviderResponseBodyOIDCProvider extends TeaModel {
        /**
         * <p>The ARN of the OIDC IdP.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::177242285274****:oidc-provider/TestOIDCProvider</p>
         */
        @NameInMap("Arn")
        public String arn;

        /**
         * <p>The client IDs. Multiple client IDs are separated by commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>498469743454717****</p>
         */
        @NameInMap("ClientIds")
        public String clientIds;

        /**
         * <p>The creation time in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-11-11T06:56:03Z</p>
         */
        @NameInMap("CreateDate")
        public String createDate;

        /**
         * <p>The custom claims used as conditions for the RAM access policy during subsequent role assumption. The value is a JSON array. Each element contains the Name (claim name) and Format (claim format, valid values: string and array) fields. You can specify up to 10 claims, and the claim names must be unique.</p>
         * <p>Claim name: The name can contain letters, digits, and the special characters ., _, and -. Maximum length: 128 characters. The following reserved names are not supported: iss, aud, sub, exp, iat, nbf, and nonce.</p>
         * <p>Claim format: Valid values are string and array.</p>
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
         * <p>This is a new OIDC Provider.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The verification fingerprints of the HTTPS CA certificate. Multiple fingerprints are separated by commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>902ef2deeb3c5b13ea4c3d5193629309e231****</p>
         */
        @NameInMap("Fingerprints")
        public String fingerprints;

        /**
         * <p>The creation timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1636613763000</p>
         */
        @NameInMap("GmtCreate")
        public String gmtCreate;

        /**
         * <p>The modification timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1636706309000</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The earliest issuance time allowed for an external IdP to issue an ID token. If the time difference between the <code>iat</code> field in the ID token and the current time is greater than this value, the request is rejected.
         * Unit: hours. Valid values: 1 to 168.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        @NameInMap("IssuanceLimitTime")
        public Long issuanceLimitTime;

        /**
         * <p>The issuer URL of the OIDC IdP.</p>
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
         * <p>The update time in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-11-12T08:38:29Z</p>
         */
        @NameInMap("UpdateDate")
        public String updateDate;

        public static GetOIDCProviderResponseBodyOIDCProvider build(java.util.Map<String, ?> map) throws Exception {
            GetOIDCProviderResponseBodyOIDCProvider self = new GetOIDCProviderResponseBodyOIDCProvider();
            return TeaModel.build(map, self);
        }

        public GetOIDCProviderResponseBodyOIDCProvider setArn(String arn) {
            this.arn = arn;
            return this;
        }
        public String getArn() {
            return this.arn;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setClientIds(String clientIds) {
            this.clientIds = clientIds;
            return this;
        }
        public String getClientIds() {
            return this.clientIds;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setCreateDate(String createDate) {
            this.createDate = createDate;
            return this;
        }
        public String getCreateDate() {
            return this.createDate;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setCustomConditionClaims(String customConditionClaims) {
            this.customConditionClaims = customConditionClaims;
            return this;
        }
        public String getCustomConditionClaims() {
            return this.customConditionClaims;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setFingerprints(String fingerprints) {
            this.fingerprints = fingerprints;
            return this;
        }
        public String getFingerprints() {
            return this.fingerprints;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setGmtCreate(String gmtCreate) {
            this.gmtCreate = gmtCreate;
            return this;
        }
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setIssuanceLimitTime(Long issuanceLimitTime) {
            this.issuanceLimitTime = issuanceLimitTime;
            return this;
        }
        public Long getIssuanceLimitTime() {
            return this.issuanceLimitTime;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setIssuerUrl(String issuerUrl) {
            this.issuerUrl = issuerUrl;
            return this;
        }
        public String getIssuerUrl() {
            return this.issuerUrl;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setOIDCProviderName(String OIDCProviderName) {
            this.OIDCProviderName = OIDCProviderName;
            return this;
        }
        public String getOIDCProviderName() {
            return this.OIDCProviderName;
        }

        public GetOIDCProviderResponseBodyOIDCProvider setUpdateDate(String updateDate) {
            this.updateDate = updateDate;
            return this;
        }
        public String getUpdateDate() {
            return this.updateDate;
        }

    }

}
