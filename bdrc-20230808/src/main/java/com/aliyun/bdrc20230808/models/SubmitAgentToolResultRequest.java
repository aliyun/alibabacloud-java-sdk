// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class SubmitAgentToolResultRequest extends TeaModel {
    /**
     * <p>The text of the tool result, which is the user&quot;s response to the follow-up question. Maximum length: 8,000 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Select Option 1: Use the basic edition of Cloud Backup for ECS file backup</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The event ID of the associated custom tool calling invoke (the event ID of agent.custom_tool_use).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>evt_00***2gh8</p>
     */
    @NameInMap("CustomToolUseId")
    public String customToolUseId;

    /**
     * <p>Specifies whether the tool execution encountered an error. Default value: false.</p>
     */
    @NameInMap("IsError")
    public Boolean isError;

    public static SubmitAgentToolResultRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitAgentToolResultRequest self = new SubmitAgentToolResultRequest();
        return TeaModel.build(map, self);
    }

    public SubmitAgentToolResultRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public SubmitAgentToolResultRequest setCustomToolUseId(String customToolUseId) {
        this.customToolUseId = customToolUseId;
        return this;
    }
    public String getCustomToolUseId() {
        return this.customToolUseId;
    }

    public SubmitAgentToolResultRequest setIsError(Boolean isError) {
        this.isError = isError;
        return this;
    }
    public Boolean getIsError() {
        return this.isError;
    }

}
