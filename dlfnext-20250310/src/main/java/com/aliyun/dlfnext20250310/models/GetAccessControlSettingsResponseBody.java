// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class GetAccessControlSettingsResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the current caller has permissions to update the tenant access control settings. A value of true indicates that the caller has the permissions, and a value of false indicates that the caller does not.</p>
     */
    @NameInMap("canManage")
    public Boolean canManage;

    /**
     * <p>Indicates whether catalog visibility control is enabled. A value of true indicates that it is enabled, and a value of false indicates that it is disabled.</p>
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
