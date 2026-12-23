// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class ContextualMessage extends TeaModel {
    /**
     * <p>The message content.</p>
     * 
     * <strong>example:</strong>
     * <p>Hello</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The list of files in the conversation.</p>
     */
    @NameInMap("Files")
    public java.util.List<ContextualFile> files;

    /**
     * <p>The conversation role.</p>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("Role")
    public String role;

    public static ContextualMessage build(java.util.Map<String, ?> map) throws Exception {
        ContextualMessage self = new ContextualMessage();
        return TeaModel.build(map, self);
    }

    public ContextualMessage setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public ContextualMessage setFiles(java.util.List<ContextualFile> files) {
        this.files = files;
        return this;
    }
    public java.util.List<ContextualFile> getFiles() {
        return this.files;
    }

    public ContextualMessage setRole(String role) {
        this.role = role;
        return this;
    }
    public String getRole() {
        return this.role;
    }

}
