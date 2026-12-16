// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GrantMemberProjectRolesRequest extends TeaModel {
    /**
     * <p>The ID of the DataWorks workspace. You can log on to the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a> and go to the Workspace Configuration page to obtain the workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>105149</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The codes of the new workspace roles to be granted. You can specify 1 to 10 role codes. You can obtain the codes from the <code>PagingInfo.ProjectRoles[].Code</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListProjectRoles">ListProjectRoles</a> operation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RoleCodes")
    public java.util.List<String> roleCodes;

    /**
     * <p>The account ID of the existing workspace member to whom you want to grant the roles. You can obtain the ID from the <code>PagingInfo.ProjectMembers[].UserId</code> parameter returned by the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListProjectMembers">ListProjectMembers</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123422344899</p>
     */
    @NameInMap("UserId")
    public String userId;

    public static GrantMemberProjectRolesRequest build(java.util.Map<String, ?> map) throws Exception {
        GrantMemberProjectRolesRequest self = new GrantMemberProjectRolesRequest();
        return TeaModel.build(map, self);
    }

    public GrantMemberProjectRolesRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public GrantMemberProjectRolesRequest setRoleCodes(java.util.List<String> roleCodes) {
        this.roleCodes = roleCodes;
        return this;
    }
    public java.util.List<String> getRoleCodes() {
        return this.roleCodes;
    }

    public GrantMemberProjectRolesRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
