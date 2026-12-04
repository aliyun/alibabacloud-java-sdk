// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAllTenantRolesRequest extends TeaModel {
    /**
     * <p>The region ID. If you do not specify this parameter, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The MaxCompute tenant ID. If you do not specify this parameter, the tenant to which the current caller belongs is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static ListAllTenantRolesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAllTenantRolesRequest self = new ListAllTenantRolesRequest();
        return TeaModel.build(map, self);
    }

    public ListAllTenantRolesRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListAllTenantRolesRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}
