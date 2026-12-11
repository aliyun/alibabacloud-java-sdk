// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RemoveCollaborationGroupMembersResponseBody extends TeaModel {
    /**
     * <p>The actual number of human members added or removed.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("affectedCount")
    public Long affectedCount;

    /**
     * <p>The business status code. A value of 200 indicates success. If the request fails, an error code is returned to identify the cause.</p>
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
     * <p>The description of the business execution result. If the request fails, this field contains a description to help the caller identify the cause.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The tracking ID of the request, which is used to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01900000-0000-7000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RemoveCollaborationGroupMembersResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveCollaborationGroupMembersResponseBody self = new RemoveCollaborationGroupMembersResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveCollaborationGroupMembersResponseBody setAffectedCount(Long affectedCount) {
        this.affectedCount = affectedCount;
        return this;
    }
    public Long getAffectedCount() {
        return this.affectedCount;
    }

    public RemoveCollaborationGroupMembersResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RemoveCollaborationGroupMembersResponseBody setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public RemoveCollaborationGroupMembersResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RemoveCollaborationGroupMembersResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
