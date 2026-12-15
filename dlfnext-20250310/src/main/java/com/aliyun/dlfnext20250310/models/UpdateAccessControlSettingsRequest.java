// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class UpdateAccessControlSettingsRequest extends TeaModel {
    /**
     * <p>Specifies whether Catalog visibility control is enabled. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     */
    @NameInMap("catalogVisibilityEnabled")
    public Boolean catalogVisibilityEnabled;

    public static UpdateAccessControlSettingsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAccessControlSettingsRequest self = new UpdateAccessControlSettingsRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAccessControlSettingsRequest setCatalogVisibilityEnabled(Boolean catalogVisibilityEnabled) {
        this.catalogVisibilityEnabled = catalogVisibilityEnabled;
        return this;
    }
    public Boolean getCatalogVisibilityEnabled() {
        return this.catalogVisibilityEnabled;
    }

}
