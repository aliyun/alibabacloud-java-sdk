// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetKnowledgeBaseConfigurationResponseBody extends TeaModel {
    /**
     * <p>Specifies whether to enable the AI version summary for subsequent content updates. If this parameter was not configured historically, false is returned.</p>
     */
    @NameInMap("changeRecordEnabled")
    public Boolean changeRecordEnabled;

    /**
     * <p>The business status code. A value of 200 indicates success. If the call fails, a specific business error code is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business ID of the root directory for the enterprise knowledge base. Subsequent configuration operations use this ID.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-example</p>
     */
    @NameInMap("directoryId")
    public String directoryId;

    /**
     * <p>The response message. The value is success if the call is successful. If the call fails, this parameter describes the cause of the error.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The digital employee association mode. A value of ALL indicates that the knowledge base is visible to all digital employees. A value of SPECIFIED indicates that the knowledge base is associated based on an explicit list. If ALL was not explicitly configured historically, SPECIFIED is returned. You cannot infer the mode solely based on whether the list is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>SPECIFIED</p>
     */
    @NameInMap("ooVisibilityMode")
    public String ooVisibilityMode;

    /**
     * <p>The internal names of the explicitly associated digital employees. The names are deduplicated and sorted. If the mode is ALL, an empty array is returned. If the mode is SPECIFIED, an empty array indicates that no employees are associated.</p>
     */
    @NameInMap("operatingObjectNames")
    public java.util.List<String> operatingObjectNames;

    /**
     * <p>The request tracking ID. You can use this ID to troubleshoot issues related to this call.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetKnowledgeBaseConfigurationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetKnowledgeBaseConfigurationResponseBody self = new GetKnowledgeBaseConfigurationResponseBody();
        return TeaModel.build(map, self);
    }

    public GetKnowledgeBaseConfigurationResponseBody setChangeRecordEnabled(Boolean changeRecordEnabled) {
        this.changeRecordEnabled = changeRecordEnabled;
        return this;
    }
    public Boolean getChangeRecordEnabled() {
        return this.changeRecordEnabled;
    }

    public GetKnowledgeBaseConfigurationResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetKnowledgeBaseConfigurationResponseBody setDirectoryId(String directoryId) {
        this.directoryId = directoryId;
        return this;
    }
    public String getDirectoryId() {
        return this.directoryId;
    }

    public GetKnowledgeBaseConfigurationResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetKnowledgeBaseConfigurationResponseBody setOoVisibilityMode(String ooVisibilityMode) {
        this.ooVisibilityMode = ooVisibilityMode;
        return this;
    }
    public String getOoVisibilityMode() {
        return this.ooVisibilityMode;
    }

    public GetKnowledgeBaseConfigurationResponseBody setOperatingObjectNames(java.util.List<String> operatingObjectNames) {
        this.operatingObjectNames = operatingObjectNames;
        return this;
    }
    public java.util.List<String> getOperatingObjectNames() {
        return this.operatingObjectNames;
    }

    public GetKnowledgeBaseConfigurationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
