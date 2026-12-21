// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetFileProtectDashboardRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static GetFileProtectDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFileProtectDashboardRequest self = new GetFileProtectDashboardRequest();
        return TeaModel.build(map, self);
    }

    public GetFileProtectDashboardRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}
