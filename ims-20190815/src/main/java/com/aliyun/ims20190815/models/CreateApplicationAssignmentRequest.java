// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ims20190815.models;

import com.aliyun.tea.*;

public class CreateApplicationAssignmentRequest extends TeaModel {
    /**
     * <p>The application ID.</p>
     * <p>Before calling this operation, the assignment type (<code>AssignmentType</code>) of the target application must be set to <code>OnDemand</code> (on-demand assignment). Valid values of the assignment type:</p>
     * <ul>
     * <li><code>AllowAll</code>: No assignment is required. All RAM users and roles are allowed to access the application.</li>
     * <li><code>OnDemand</code>: On-demand assignment. RAM users and roles can access the application only after it is assigned to them.</li>
     * </ul>
     * <p>If the current assignment type of the target application is <code>AllowAll</code>, you must first call <code>SetApplicationAssignmentType</code> to switch it to <code>OnDemand</code>, and then call this operation to assign the application to the specified principal. You can call <code>GetApplicationProvisionInfo</code> or <code>ListApplicationProvisionInfos</code> to query the current assignment type of the target application.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>472457090344041****</p>
     */
    @NameInMap("AppId")
    public String appId;

    /**
     * <p>The principal name of the RAM user or the role name.</p>
     * <ul>
     * <li>User principal name: The format is <code>&lt;username&gt;@&lt;account-id&gt;.onaliyun.com</code>. You can obtain it by calling the <code>GetUser</code> or <code>ListUsers</code> operation.</li>
     * <li>Role name: You can obtain it by calling the RAM <code>ListRoles</code> operation.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:user@example.onaliyun.com">user@example.onaliyun.com</a></p>
     */
    @NameInMap("PrincipalName")
    public String principalName;

    /**
     * <p>The type of the principal to which the application is assigned.</p>
     * <ul>
     * <li>user: The principal is a RAM user. In this case, PrincipalName must be the user principal name.</li>
     * <li>role: The principal is a RAM role. In this case, PrincipalName must be the role name.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("PrincipalType")
    public String principalType;

    public static CreateApplicationAssignmentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateApplicationAssignmentRequest self = new CreateApplicationAssignmentRequest();
        return TeaModel.build(map, self);
    }

    public CreateApplicationAssignmentRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public CreateApplicationAssignmentRequest setPrincipalName(String principalName) {
        this.principalName = principalName;
        return this;
    }
    public String getPrincipalName() {
        return this.principalName;
    }

    public CreateApplicationAssignmentRequest setPrincipalType(String principalType) {
        this.principalType = principalType;
        return this;
    }
    public String getPrincipalType() {
        return this.principalType;
    }

}
