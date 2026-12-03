// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class SubmitSessionRunInputRequest extends TeaModel {
    /**
     * <p>每条新补充使用新的不透明字符串，1–160 字符，首尾无空白。同一次补充重试时沿用原值，支持 msg-UUID。含 U+0000–U+001F、U+007F 控制字符或会触发脱敏的凭证内容时返回 InvalidParameter。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-9f151528-79cc-48d6-9ea3-004fb2437235</p>
     */
    @NameInMap("InputId")
    public String inputId;

    /**
     * <p>最多 10 项。每项传 KnowledgeBaseId，另从 FileId 或 DirectoryPath 中恰选一项。</p>
     */
    @NameInMap("KnowledgeRefs")
    public java.util.List<SubmitSessionRunInputRequestKnowledgeRefs> knowledgeRefs;

    /**
     * <p>本次补充消息，只传用户输入的 Text。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Message")
    public SubmitSessionRunInputRequestMessage message;

    /**
     * <p>调用方为一轮生成并保存的 UUID。按该轮查询、取消或重试时复用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>51c15571-98e4-432f-879a-b9a6dd7af590</p>
     */
    @NameInMap("RunId")
    public String runId;

    /**
     * <p>CreateSession 返回的 Data.SessionId。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>65b027f1-b896-4ca8-aabb-0c97be3592df</p>
     */
    @NameInMap("SessionId")
    public String sessionId;

    /**
     * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static SubmitSessionRunInputRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitSessionRunInputRequest self = new SubmitSessionRunInputRequest();
        return TeaModel.build(map, self);
    }

    public SubmitSessionRunInputRequest setInputId(String inputId) {
        this.inputId = inputId;
        return this;
    }
    public String getInputId() {
        return this.inputId;
    }

    public SubmitSessionRunInputRequest setKnowledgeRefs(java.util.List<SubmitSessionRunInputRequestKnowledgeRefs> knowledgeRefs) {
        this.knowledgeRefs = knowledgeRefs;
        return this;
    }
    public java.util.List<SubmitSessionRunInputRequestKnowledgeRefs> getKnowledgeRefs() {
        return this.knowledgeRefs;
    }

    public SubmitSessionRunInputRequest setMessage(SubmitSessionRunInputRequestMessage message) {
        this.message = message;
        return this;
    }
    public SubmitSessionRunInputRequestMessage getMessage() {
        return this.message;
    }

    public SubmitSessionRunInputRequest setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public SubmitSessionRunInputRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public SubmitSessionRunInputRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class SubmitSessionRunInputRequestKnowledgeRefs extends TeaModel {
        /**
         * <p>相对于知识库根目录的路径。</p>
         * 
         * <strong>example:</strong>
         * <p>regression/login</p>
         */
        @NameInMap("DirectoryPath")
        public String directoryPath;

        /**
         * <p>文件 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
         */
        @NameInMap("FileId")
        public String fileId;

        /**
         * <p>知识库 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        public static SubmitSessionRunInputRequestKnowledgeRefs build(java.util.Map<String, ?> map) throws Exception {
            SubmitSessionRunInputRequestKnowledgeRefs self = new SubmitSessionRunInputRequestKnowledgeRefs();
            return TeaModel.build(map, self);
        }

        public SubmitSessionRunInputRequestKnowledgeRefs setDirectoryPath(String directoryPath) {
            this.directoryPath = directoryPath;
            return this;
        }
        public String getDirectoryPath() {
            return this.directoryPath;
        }

        public SubmitSessionRunInputRequestKnowledgeRefs setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public SubmitSessionRunInputRequestKnowledgeRefs setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

    }

    public static class SubmitSessionRunInputRequestMessage extends TeaModel {
        /**
         * <p>用户的非空白补充内容，最多 200000 个字符，并受当前部署输入上限约束。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>验证登录是否成功</p>
         */
        @NameInMap("Text")
        public String text;

        public static SubmitSessionRunInputRequestMessage build(java.util.Map<String, ?> map) throws Exception {
            SubmitSessionRunInputRequestMessage self = new SubmitSessionRunInputRequestMessage();
            return TeaModel.build(map, self);
        }

        public SubmitSessionRunInputRequestMessage setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

}
