// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class RemoveOrgChildrenRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the organization to remove.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>org-5yy5icj981xe5****</p>
     */
    @NameInMap("OrgId")
    public String orgId;

    public static RemoveOrgChildrenRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveOrgChildrenRequest self = new RemoveOrgChildrenRequest();
        return TeaModel.build(map, self);
    }

    public RemoveOrgChildrenRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public RemoveOrgChildrenRequest setOrgId(String orgId) {
        this.orgId = orgId;
        return this;
    }
    public String getOrgId() {
        return this.orgId;
    }

}
