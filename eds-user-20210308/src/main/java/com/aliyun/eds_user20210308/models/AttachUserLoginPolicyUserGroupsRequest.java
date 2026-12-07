// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class AttachUserLoginPolicyUserGroupsRequest extends TeaModel {
    /**
     * <p>The channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The ID of the logon policy to which you want to associate the user groups.</p>
     * 
     * <strong>example:</strong>
     * <p>up-89unlabdl****</p>
     */
    @NameInMap("PolicyId")
    public String policyId;

    /**
     * <p>The list of user group IDs to associate.</p>
     */
    @NameInMap("UserGroupIds")
    public java.util.List<String> userGroupIds;

    public static AttachUserLoginPolicyUserGroupsRequest build(java.util.Map<String, ?> map) throws Exception {
        AttachUserLoginPolicyUserGroupsRequest self = new AttachUserLoginPolicyUserGroupsRequest();
        return TeaModel.build(map, self);
    }

    public AttachUserLoginPolicyUserGroupsRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public AttachUserLoginPolicyUserGroupsRequest setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public AttachUserLoginPolicyUserGroupsRequest setUserGroupIds(java.util.List<String> userGroupIds) {
        this.userGroupIds = userGroupIds;
        return this;
    }
    public java.util.List<String> getUserGroupIds() {
        return this.userGroupIds;
    }

}
