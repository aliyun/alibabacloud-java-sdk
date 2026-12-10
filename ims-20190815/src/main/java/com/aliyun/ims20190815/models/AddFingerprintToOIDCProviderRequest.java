// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class AddFingerprintToOIDCProviderRequest extends TeaModel {
    /**
     * <p>The verification fingerprint of the HTTPS CA certificate.</p>
     * <p>Format: Only letters and digits are allowed.</p>
     * <p>Length: Up to 128 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>902ef2deeb3c5b13ea4c3d5193629309e231****</p>
     */
    @NameInMap("Fingerprint")
    public String fingerprint;

    /**
     * <p>The name of the OIDC IdP.</p>
     * 
     * <strong>example:</strong>
     * <p>TestOIDCProvider</p>
     */
    @NameInMap("OIDCProviderName")
    public String OIDCProviderName;

    public static AddFingerprintToOIDCProviderRequest build(java.util.Map<String, ?> map) throws Exception {
        AddFingerprintToOIDCProviderRequest self = new AddFingerprintToOIDCProviderRequest();
        return TeaModel.build(map, self);
    }

    public AddFingerprintToOIDCProviderRequest setFingerprint(String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }
    public String getFingerprint() {
        return this.fingerprint;
    }

    public AddFingerprintToOIDCProviderRequest setOIDCProviderName(String OIDCProviderName) {
        this.OIDCProviderName = OIDCProviderName;
        return this;
    }
    public String getOIDCProviderName() {
        return this.OIDCProviderName;
    }

}
