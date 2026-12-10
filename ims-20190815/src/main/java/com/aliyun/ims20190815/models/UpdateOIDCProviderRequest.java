// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class UpdateOIDCProviderRequest extends TeaModel {
    /**
     * <p>The client IDs. Separate multiple client IDs with commas (,).</p>
     * <p>Format: The client ID can contain letters, digits, and the following special characters: <code>.-_:/</code>. It cannot start with a special character.</p>
     * <p>Length: A single client ID can be up to 128 characters in length.</p>
     * <blockquote>
     * <p>If you specify this parameter, all existing client IDs of the OIDC IdP are replaced. To add or delete a single client ID, use AddClientIdToOIDCProvider or RemoveClientIdFromOIDCProvider. For more information, see <a href="https://help.aliyun.com/document_detail/332057.html">AddClientIdToOIDCProvider</a> or <a href="https://help.aliyun.com/document_detail/332058.html">RemoveClientIdFromOIDCProvider</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>498469743454717****</p>
     */
    @NameInMap("ClientIds")
    public String clientIds;

    /**
     * <p>The custom claims used as conditions for the RAM access policy during subsequent role assumption. The value is a JSON array. Each element contains the Name (claim name) and Format (claim format) fields. Valid values for Format: string and array. You can specify up to 10 claims, and the claim names must be unique.</p>
     * <p>Claim name: The name can contain letters, digits, and the special characters <code>.</code>, <code>_</code>, and <code>-</code>. The name can be up to 128 characters in length. The following reserved names are not supported: iss, aud, sub, exp, iat, nbf, and nonce.</p>
     * <p>Claim format: Valid values are string and array.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Name&quot;:&quot;groups&quot;,&quot;Format&quot;:&quot;array&quot;},{&quot;Name&quot;:&quot;department&quot;,&quot;Format&quot;:&quot;string&quot;}]</p>
     */
    @NameInMap("CustomConditionClaims")
    public String customConditionClaims;

    /**
     * <p>The earliest allowed issuance time for ID tokens issued by the external IdP. If the time elapsed since the value of the <code>iat</code> field in the ID token exceeds this value, the request is rejected.
     * Unit: hours. Valid values: 1 to 168.</p>
     * 
     * <strong>example:</strong>
     * <p>6</p>
     */
    @NameInMap("IssuanceLimitTime")
    public Long issuanceLimitTime;

    /**
     * <p>The description of the OIDC IdP.</p>
     * <p>Length: The description can be up to 256 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a new OIDC Provider.</p>
     */
    @NameInMap("NewDescription")
    public String newDescription;

    /**
     * <p>The name of the OIDC IdP.</p>
     * 
     * <strong>example:</strong>
     * <p>TestOIDCProvider</p>
     */
    @NameInMap("OIDCProviderName")
    public String OIDCProviderName;

    public static UpdateOIDCProviderRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateOIDCProviderRequest self = new UpdateOIDCProviderRequest();
        return TeaModel.build(map, self);
    }

    public UpdateOIDCProviderRequest setClientIds(String clientIds) {
        this.clientIds = clientIds;
        return this;
    }
    public String getClientIds() {
        return this.clientIds;
    }

    public UpdateOIDCProviderRequest setCustomConditionClaims(String customConditionClaims) {
        this.customConditionClaims = customConditionClaims;
        return this;
    }
    public String getCustomConditionClaims() {
        return this.customConditionClaims;
    }

    public UpdateOIDCProviderRequest setIssuanceLimitTime(Long issuanceLimitTime) {
        this.issuanceLimitTime = issuanceLimitTime;
        return this;
    }
    public Long getIssuanceLimitTime() {
        return this.issuanceLimitTime;
    }

    public UpdateOIDCProviderRequest setNewDescription(String newDescription) {
        this.newDescription = newDescription;
        return this;
    }
    public String getNewDescription() {
        return this.newDescription;
    }

    public UpdateOIDCProviderRequest setOIDCProviderName(String OIDCProviderName) {
        this.OIDCProviderName = OIDCProviderName;
        return this;
    }
    public String getOIDCProviderName() {
        return this.OIDCProviderName;
    }

}
