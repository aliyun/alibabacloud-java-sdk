// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class SavedQueryResource extends TeaModel {
    /**
     * <p>The resource provider. The value is fixed to DLF.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DLF</p>
     */
    @NameInMap("provider")
    public String provider;

    /**
     * <p>The extensible Fusion tier identifier, such as standard or preview. The value cannot be empty or consist only of whitespace, and can contain up to 32 Unicode characters. The system does not verify whether the specification is enabled when saving the value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("spec")
    public String spec;

    public static SavedQueryResource build(java.util.Map<String, ?> map) throws Exception {
        SavedQueryResource self = new SavedQueryResource();
        return TeaModel.build(map, self);
    }

    public SavedQueryResource setProvider(String provider) {
        this.provider = provider;
        return this;
    }
    public String getProvider() {
        return this.provider;
    }

    public SavedQueryResource setSpec(String spec) {
        this.spec = spec;
        return this;
    }
    public String getSpec() {
        return this.spec;
    }

}
