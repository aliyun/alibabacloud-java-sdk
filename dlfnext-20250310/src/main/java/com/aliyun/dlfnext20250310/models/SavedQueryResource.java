// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class SavedQueryResource extends TeaModel {
    /**
     * <p>资源提供方，固定为 DLF。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("provider")
    public String provider;

    /**
     * <p>可扩展的 Fusion tier 标识，例如 standard、preview。非空且不能全为空白，最多 32 个 Unicode 字符；保存时不校验规格是否已启用。</p>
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
