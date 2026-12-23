// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ContextualAnswerRequest extends TeaModel {
    /**
     * <p>The file content involved in the current Q&amp;A. Use the response of the ContextualRetrieval operation as the input parameter.</p>
     */
    @NameInMap("Files")
    public java.util.List<ContextualFile> files;

    /**
     * <p>The conversation history and tool calling history. The latest message is at the end (index n-1), and the oldest message is at the beginning (index 0). The messages must be in user-assistant pairs, with a total of 2*n+1 messages, and the length of the latest question cannot exceed 1,000 characters. The conversation history is limited to 100 messages.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Messages")
    public java.util.List<ContextualMessage> messages;

    /**
     * <p>The name of the project. For more information about how to obtain the project name, see <a href="https://www.alibabacloud.com/help/en/imm/getting-started/create-a-project-1">Create a project</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("ProjectName")
    public String projectName;

    public static ContextualAnswerRequest build(java.util.Map<String, ?> map) throws Exception {
        ContextualAnswerRequest self = new ContextualAnswerRequest();
        return TeaModel.build(map, self);
    }

    public ContextualAnswerRequest setFiles(java.util.List<ContextualFile> files) {
        this.files = files;
        return this;
    }
    public java.util.List<ContextualFile> getFiles() {
        return this.files;
    }

    public ContextualAnswerRequest setMessages(java.util.List<ContextualMessage> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<ContextualMessage> getMessages() {
        return this.messages;
    }

    public ContextualAnswerRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

}
