// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SetCollaborationGroupBusinessScopeResponseBody extends TeaModel {
    /**
     * <p>The business status code. Returns the string 200 upon success, or an error code to identify the cause upon failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The ID of the collaboration space, such as cg_123456.</p>
     * 
     * <strong>example:</strong>
     * <p>cg_123456</p>
     */
    @NameInMap("collaborationGroupId")
    public String collaborationGroupId;

    /**
     * <p>The synchronization status of row and column permission mappings.</p>
     * 
     * <strong>example:</strong>
     * <p>MAPPED</p>
     */
    @NameInMap("mappingStatus")
    public String mappingStatus;

    /**
     * <p>The description of the business execution result. Contains a description for the caller to locate the cause upon failure.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The tracking ID of the request, used to troubleshoot call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01900000-0000-7000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The version of the business scope after saving.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("scopeVersion")
    public Long scopeVersion;

    public static SetCollaborationGroupBusinessScopeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetCollaborationGroupBusinessScopeResponseBody self = new SetCollaborationGroupBusinessScopeResponseBody();
        return TeaModel.build(map, self);
    }

    public SetCollaborationGroupBusinessScopeResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SetCollaborationGroupBusinessScopeResponseBody setCollaborationGroupId(String collaborationGroupId) {
        this.collaborationGroupId = collaborationGroupId;
        return this;
    }
    public String getCollaborationGroupId() {
        return this.collaborationGroupId;
    }

    public SetCollaborationGroupBusinessScopeResponseBody setMappingStatus(String mappingStatus) {
        this.mappingStatus = mappingStatus;
        return this;
    }
    public String getMappingStatus() {
        return this.mappingStatus;
    }

    public SetCollaborationGroupBusinessScopeResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SetCollaborationGroupBusinessScopeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SetCollaborationGroupBusinessScopeResponseBody setScopeVersion(Long scopeVersion) {
        this.scopeVersion = scopeVersion;
        return this;
    }
    public Long getScopeVersion() {
        return this.scopeVersion;
    }

}
