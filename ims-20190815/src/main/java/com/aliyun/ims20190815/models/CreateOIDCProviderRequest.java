// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class CreateOIDCProviderRequest extends TeaModel {
    /**
     * <p>The client IDs. The IDs are provided by the external IdP. Separate multiple client IDs with commas (,).</p>
     * <p>Format: A client ID can contain letters, digits, and special characters such as periods (.), hyphens (-), underscores (_), colons (:), and forward slashes (/). It cannot start with a special character.</p>
     * <p>Length: A single client ID can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>498469743454717****</p>
     */
    @NameInMap("ClientIds")
    public String clientIds;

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
     * <p>Length: The description can be up to 256 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is an OIDC Provider.</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The verification fingerprints of the HTTPS CA certificate. The fingerprints are provided by the external IdP. Separate multiple fingerprints with commas (,).</p>
     * <p>Format: A fingerprint can contain only letters and digits.</p>
     * <p>Length: A single fingerprint can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>902ef2deeb3c5b13ea4c3d5193629309e231****</p>
     */
    @NameInMap("Fingerprints")
    public String fingerprints;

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
     * <p>The issuer URL. The URL is provided by the external IdP and must be unique within the same Alibaba Cloud account.</p>
     * <p>Format: The URL must start with <code>https</code> and conform to the standard URL format. It cannot contain query parameters (identified by <code>?</code>), fragments (identified by <code>#</code>), or logon information (identified by <code>@</code>).</p>
     * <p>Length: The URL can be up to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://xxxxxx.example.com">https://xxxxxx.example.com</a></p>
     */
    @NameInMap("IssuerUrl")
    public String issuerUrl;

    /**
     * <p>The name of the OIDC IdP.</p>
     * <p>Format: The name can contain letters, digits, and special characters such as periods (.), hyphens (-), and underscores (_). It cannot start or end with a special character.</p>
     * <p>Length: The name can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>TestOIDCProvider</p>
     */
    @NameInMap("OIDCProviderName")
    public String OIDCProviderName;

    public static CreateOIDCProviderRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateOIDCProviderRequest self = new CreateOIDCProviderRequest();
        return TeaModel.build(map, self);
    }

    public CreateOIDCProviderRequest setClientIds(String clientIds) {
        this.clientIds = clientIds;
        return this;
    }
    public String getClientIds() {
        return this.clientIds;
    }

    public CreateOIDCProviderRequest setCustomConditionClaims(String customConditionClaims) {
        this.customConditionClaims = customConditionClaims;
        return this;
    }
    public String getCustomConditionClaims() {
        return this.customConditionClaims;
    }

    public CreateOIDCProviderRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateOIDCProviderRequest setFingerprints(String fingerprints) {
        this.fingerprints = fingerprints;
        return this;
    }
    public String getFingerprints() {
        return this.fingerprints;
    }

    public CreateOIDCProviderRequest setIssuanceLimitTime(Long issuanceLimitTime) {
        this.issuanceLimitTime = issuanceLimitTime;
        return this;
    }
    public Long getIssuanceLimitTime() {
        return this.issuanceLimitTime;
    }

    public CreateOIDCProviderRequest setIssuerUrl(String issuerUrl) {
        this.issuerUrl = issuerUrl;
        return this;
    }
    public String getIssuerUrl() {
        return this.issuerUrl;
    }

    public CreateOIDCProviderRequest setOIDCProviderName(String OIDCProviderName) {
        this.OIDCProviderName = OIDCProviderName;
        return this;
    }
    public String getOIDCProviderName() {
        return this.OIDCProviderName;
    }

}
