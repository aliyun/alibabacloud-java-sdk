// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class CustomRoleBrief extends TeaModel {
    /**
     * <p>The creation time. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1714058507</p>
     */
    @NameInMap("createdAt")
    public Long createdAt;

    /**
     * <p>The role description.</p>
     * 
     * <strong>example:</strong>
     * <p>Custom development role</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The last modification time. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1714058843</p>
     */
    @NameInMap("modifiedAt")
    public Long modifiedAt;

    /**
     * <p>The project namespace name.</p>
     * 
     * <strong>example:</strong>
     * <p>default-namespace</p>
     */
    @NameInMap("namespace")
    public String namespace;

    /**
     * <p>Indicates whether the role is predefined.</p>
     */
    @NameInMap("preDefined")
    public Boolean preDefined;

    /**
     * <p>The role ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5f2d9a8c-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
     */
    @NameInMap("roleId")
    public String roleId;

    /**
     * <p>The role name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>developer-role</p>
     */
    @NameInMap("roleName")
    public String roleName;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>a14bd5d90a****</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CustomRoleBrief build(java.util.Map<String, ?> map) throws Exception {
        CustomRoleBrief self = new CustomRoleBrief();
        return TeaModel.build(map, self);
    }

    public CustomRoleBrief setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public Long getCreatedAt() {
        return this.createdAt;
    }

    public CustomRoleBrief setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CustomRoleBrief setModifiedAt(Long modifiedAt) {
        this.modifiedAt = modifiedAt;
        return this;
    }
    public Long getModifiedAt() {
        return this.modifiedAt;
    }

    public CustomRoleBrief setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public CustomRoleBrief setPreDefined(Boolean preDefined) {
        this.preDefined = preDefined;
        return this;
    }
    public Boolean getPreDefined() {
        return this.preDefined;
    }

    public CustomRoleBrief setRoleId(String roleId) {
        this.roleId = roleId;
        return this;
    }
    public String getRoleId() {
        return this.roleId;
    }

    public CustomRoleBrief setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }
    public String getRoleName() {
        return this.roleName;
    }

    public CustomRoleBrief setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
