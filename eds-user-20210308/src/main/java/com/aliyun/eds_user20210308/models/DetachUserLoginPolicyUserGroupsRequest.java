// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class DetachUserLoginPolicyUserGroupsRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The IDs of the user groups to dissociate.</p>
     */
    @NameInMap("UserGroupIds")
    public java.util.List<String> userGroupIds;

    public static DetachUserLoginPolicyUserGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        DetachUserLoginPolicyUserGroupsRequest self = new DetachUserLoginPolicyUserGroupsRequest();
        return TeaModel.build(map, self);
    }

    public DetachUserLoginPolicyUserGroupsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public DetachUserLoginPolicyUserGroupsRequest setUserGroupIds(java.util.List<String> userGroupIds) {
        this.userGroupIds = userGroupIds;
        return this;
    }
    public java.util.List<String> getUserGroupIds() {
        return this.userGroupIds;
    }

}
