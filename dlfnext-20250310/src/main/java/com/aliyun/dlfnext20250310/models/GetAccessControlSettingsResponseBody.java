// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class GetAccessControlSettingsResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the current caller has permissions to update the tenant access control settings. Valid values:</p>
     * <ul>
     * <li>true: The caller has permissions to update the settings.</li>
     * <li>false: The caller does not have permissions to update the settings.</li>
     * </ul>
     */
    @NameInMap("canManage")
    public Boolean canManage;

    /**
     * <p>Indicates whether catalog visibility control is enabled. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.</li>
     * </ul>
     */
    @NameInMap("catalogVisibilityEnabled")
    public Boolean catalogVisibilityEnabled;

    public static GetAccessControlSettingsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAccessControlSettingsResponseBody self = new GetAccessControlSettingsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAccessControlSettingsResponseBody setCanManage(Boolean canManage) {
        this.canManage = canManage;
        return this;
    }
    public Boolean getCanManage() {
        return this.canManage;
    }

    public GetAccessControlSettingsResponseBody setCatalogVisibilityEnabled(Boolean catalogVisibilityEnabled) {
        this.catalogVisibilityEnabled = catalogVisibilityEnabled;
        return this;
    }
    public Boolean getCatalogVisibilityEnabled() {
        return this.catalogVisibilityEnabled;
    }

}
