// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class RevokeMemberProjectRolesShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the DataWorks workspace. You can log on to the <a href="https://dataworks.console.aliyun.com/workspace/list">DataWorks console</a> and go to the workspace configuration page to obtain the workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>105149</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The list of workspace role codes to revoke. Specify 1 to 10 role codes. You can view the roles granted to the member from the <code>ProjectMember.Roles[].Code</code> field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/GetProjectMember">GetProjectMember</a> operation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RoleCodes")
    public String roleCodesShrink;

    /**
     * <p>The account ID of the existing workspace member whose roles you want to revoke. You can obtain the ID from the <code>PagingInfo.ProjectMembers[].UserId</code> field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListProjectMembers">ListProjectMembers</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123422344899</p>
     */
    @NameInMap("UserId")
    public String userId;

    public static RevokeMemberProjectRolesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RevokeMemberProjectRolesShrinkRequest self = new RevokeMemberProjectRolesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RevokeMemberProjectRolesShrinkRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public RevokeMemberProjectRolesShrinkRequest setRoleCodesShrink(String roleCodesShrink) {
        this.roleCodesShrink = roleCodesShrink;
        return this;
    }
    public String getRoleCodesShrink() {
        return this.roleCodesShrink;
    }

    public RevokeMemberProjectRolesShrinkRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
