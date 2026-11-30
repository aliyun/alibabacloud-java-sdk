// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class EditableNamespace extends TeaModel {
    /**
     * <p>The project name.</p>
     * 
     * <strong>example:</strong>
     * <p>test-flink-bigdata-default</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The user role.</p>
     * 
     * <strong>example:</strong>
     * <p>EDITOR</p>
     */
    @NameInMap("Role")
    public String role;

    /**
     * <p>The workspace ID.</p>
     * 
     * <strong>example:</strong>
     * <p>710d6a64d8****</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static EditableNamespace build(java.util.Map<String, ?> map) throws Exception {
        EditableNamespace self = new EditableNamespace();
        return TeaModel.build(map, self);
    }

    public EditableNamespace setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public EditableNamespace setRole(String role) {
        this.role = role;
        return this;
    }
    public String getRole() {
        return this.role;
    }

    public EditableNamespace setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
