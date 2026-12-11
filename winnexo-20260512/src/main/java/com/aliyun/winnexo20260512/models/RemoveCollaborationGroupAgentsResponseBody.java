// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class RemoveCollaborationGroupAgentsResponseBody extends TeaModel {
    /**
     * <p>The actual number of digital employees added or removed.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("affectedCount")
    public Long affectedCount;

    /**
     * <p>The business status code. A string value of 200 is returned upon success. Upon failure, an error code is returned to identify the cause.</p>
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
     * <p>The description of the business execution result. Upon failure, this field contains a description to help the caller identify the cause.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The tracking ID of the request, which is used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01900000-0000-7000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The optimistic lock version of the main table for the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("version")
    public Long version;

    public static RemoveCollaborationGroupAgentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveCollaborationGroupAgentsResponseBody self = new RemoveCollaborationGroupAgentsResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveCollaborationGroupAgentsResponseBody setAffectedCount(Long affectedCount) {
        this.affectedCount = affectedCount;
        return this;
    }
    public Long getAffectedCount() {
        return this.affectedCount;
    }

    public RemoveCollaborationGroupAgentsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public RemoveCollaborationGroupAgentsResponseBody setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public RemoveCollaborationGroupAgentsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public RemoveCollaborationGroupAgentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public RemoveCollaborationGroupAgentsResponseBody setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

}
