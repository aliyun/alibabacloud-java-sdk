// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateCollaborationGroupResponseBody extends TeaModel {
    /**
     * <p>The business status code. Returns the string 200 upon success. Use the error code to identify the cause upon failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The ID of the collaboration workspace, such as cg_123456.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_123456</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The current workspace goal. Empty if not set.</p>
     * 
     * <strong>example:</strong>
     * <p>Follow up on key opportunities weekly</p>
     */
    @NameInMap("goal")
    public String goal;

    /**
     * <p>The description of the business execution result. Contains a description for the caller to locate the cause upon failure.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The current workspace name.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales collaboration workspace</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The tracking ID of the request, used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01900000-0000-7000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The optimistic locking version of the workspace main table.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("version")
    public Long version;

    public static UpdateCollaborationGroupResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateCollaborationGroupResponseBody self = new UpdateCollaborationGroupResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateCollaborationGroupResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateCollaborationGroupResponseBody setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public UpdateCollaborationGroupResponseBody setGoal(String goal) {
        this.goal = goal;
        return this;
    }
    public String getGoal() {
        return this.goal;
    }

    public UpdateCollaborationGroupResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateCollaborationGroupResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateCollaborationGroupResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateCollaborationGroupResponseBody setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

}
