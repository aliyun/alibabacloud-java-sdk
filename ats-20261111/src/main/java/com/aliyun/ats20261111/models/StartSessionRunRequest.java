// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class StartSessionRunRequest extends TeaModel {
    /**
     * <p>与 Resume 恰选一项，携带用户本轮的新问题。</p>
     */
    @NameInMap("Message")
    public StartSessionRunRequestMessage message;

    /**
     * <p>本轮使用的工作空间资源引用，可省略。已解析的文档或图片使用 KnowledgeRefs。</p>
     */
    @NameInMap("Resources")
    public StartSessionRunRequestResources resources;

    /**
     * <p>与 Message 恰选一项，依据 GetSession 或 STATE_SNAPSHOT 的 PendingInterrupt 回复，使用新的 RunId。</p>
     */
    @NameInMap("Resume")
    public StartSessionRunRequestResume resume;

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

    public static StartSessionRunRequest build(java.util.Map<String, ?> map) throws Exception {
        StartSessionRunRequest self = new StartSessionRunRequest();
        return TeaModel.build(map, self);
    }

    public StartSessionRunRequest setMessage(StartSessionRunRequestMessage message) {
        this.message = message;
        return this;
    }
    public StartSessionRunRequestMessage getMessage() {
        return this.message;
    }

    public StartSessionRunRequest setResources(StartSessionRunRequestResources resources) {
        this.resources = resources;
        return this;
    }
    public StartSessionRunRequestResources getResources() {
        return this.resources;
    }

    public StartSessionRunRequest setResume(StartSessionRunRequestResume resume) {
        this.resume = resume;
        return this;
    }
    public StartSessionRunRequestResume getResume() {
        return this.resume;
    }

    public StartSessionRunRequest setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public StartSessionRunRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public StartSessionRunRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class StartSessionRunRequestMessage extends TeaModel {
        /**
         * <p>可选用户消息 UUID。省略时根据 SessionId 和 RunId 稳定派生。原样重试时保留原选择。</p>
         * 
         * <strong>example:</strong>
         * <p>7a048d11-7db9-51e0-ae5d-2014369051d6</p>
         */
        @NameInMap("MessageId")
        public String messageId;

        /**
         * <p>用户的非空白问题，长度为 1–200000 个 UTF-16 码元。超长时返回 InvalidText。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>验证登录是否成功</p>
         */
        @NameInMap("Text")
        public String text;

        public static StartSessionRunRequestMessage build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestMessage self = new StartSessionRunRequestMessage();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestMessage setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public StartSessionRunRequestMessage setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

    }

    public static class StartSessionRunRequestResourcesAttachments extends TeaModel {
        /**
         * <p>上传 ID。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
         */
        @NameInMap("UploadId")
        public String uploadId;

        /**
         * <p>用量。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test_input</p>
         */
        @NameInMap("Usage")
        public String usage;

        public static StartSessionRunRequestResourcesAttachments build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResourcesAttachments self = new StartSessionRunRequestResourcesAttachments();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResourcesAttachments setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

        public StartSessionRunRequestResourcesAttachments setUsage(String usage) {
            this.usage = usage;
            return this;
        }
        public String getUsage() {
            return this.usage;
        }

    }

    public static class StartSessionRunRequestResourcesKnowledgeRefs extends TeaModel {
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

        public static StartSessionRunRequestResourcesKnowledgeRefs build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResourcesKnowledgeRefs self = new StartSessionRunRequestResourcesKnowledgeRefs();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResourcesKnowledgeRefs setDirectoryPath(String directoryPath) {
            this.directoryPath = directoryPath;
            return this;
        }
        public String getDirectoryPath() {
            return this.directoryPath;
        }

        public StartSessionRunRequestResourcesKnowledgeRefs setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public StartSessionRunRequestResourcesKnowledgeRefs setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

    }

    public static class StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions extends TeaModel {
        /**
         * <p>每个 FeatureRevisions 条目必填。填写要校验修订号的功能点 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("FeatureId")
        public String featureId;

        /**
         * <p>每个 FeatureRevisions 条目必填。填写预期的功能点修订号。</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions self = new StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions setFeatureId(String featureId) {
            this.featureId = featureId;
            return this;
        }
        public String getFeatureId() {
            return this.featureId;
        }

        public StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

    public static class StartSessionRunRequestResourcesTestObjectRefsSelection extends TeaModel {
        /**
         * <p>Mode 为 features 时使用。传入所选功能点的 ID 列表。</p>
         */
        @NameInMap("FeatureIds")
        public java.util.List<String> featureIds;

        @NameInMap("FeatureRevisions")
        public java.util.List<StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions> featureRevisions;

        /**
         * <p>提交 Selection 时必填。modules 按模块选择，features 按功能点选择。</p>
         * 
         * <strong>example:</strong>
         * <p>modules</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>Mode 为 modules 时使用。传入所选模块的 ID 列表。</p>
         */
        @NameInMap("ModuleIds")
        public java.util.List<String> moduleIds;

        public static StartSessionRunRequestResourcesTestObjectRefsSelection build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResourcesTestObjectRefsSelection self = new StartSessionRunRequestResourcesTestObjectRefsSelection();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResourcesTestObjectRefsSelection setFeatureIds(java.util.List<String> featureIds) {
            this.featureIds = featureIds;
            return this;
        }
        public java.util.List<String> getFeatureIds() {
            return this.featureIds;
        }

        public StartSessionRunRequestResourcesTestObjectRefsSelection setFeatureRevisions(java.util.List<StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions> featureRevisions) {
            this.featureRevisions = featureRevisions;
            return this;
        }
        public java.util.List<StartSessionRunRequestResourcesTestObjectRefsSelectionFeatureRevisions> getFeatureRevisions() {
            return this.featureRevisions;
        }

        public StartSessionRunRequestResourcesTestObjectRefsSelection setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public StartSessionRunRequestResourcesTestObjectRefsSelection setModuleIds(java.util.List<String> moduleIds) {
            this.moduleIds = moduleIds;
            return this;
        }
        public java.util.List<String> getModuleIds() {
            return this.moduleIds;
        }

    }

    public static class StartSessionRunRequestResourcesTestObjectRefs extends TeaModel {
        /**
         * <p>引用内容的摘要，用于核对所引用的版本。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>current_object</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>修订版本。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        /**
         * <p>为当前对象的新消息选择模块（含子模块）或功能，可提交预期功能修订。服务在受理时固定范围，执行仍需授权。</p>
         */
        @NameInMap("Selection")
        public StartSessionRunRequestResourcesTestObjectRefsSelection selection;

        public static StartSessionRunRequestResourcesTestObjectRefs build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResourcesTestObjectRefs self = new StartSessionRunRequestResourcesTestObjectRefs();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResourcesTestObjectRefs setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public StartSessionRunRequestResourcesTestObjectRefs setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public StartSessionRunRequestResourcesTestObjectRefs setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public StartSessionRunRequestResourcesTestObjectRefs setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public StartSessionRunRequestResourcesTestObjectRefs setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

        public StartSessionRunRequestResourcesTestObjectRefs setSelection(StartSessionRunRequestResourcesTestObjectRefsSelection selection) {
            this.selection = selection;
            return this;
        }
        public StartSessionRunRequestResourcesTestObjectRefsSelection getSelection() {
            return this.selection;
        }

    }

    public static class StartSessionRunRequestResources extends TeaModel {
        /**
         * <p>引用已完成上传的文件。临时测试输入使用 CHAT_ATTACHMENT 返回的 UploadId 和 Usage=test_input。</p>
         */
        @NameInMap("Attachments")
        public java.util.List<StartSessionRunRequestResourcesAttachments> attachments;

        /**
         * <p>最多 10 项。每项传 KnowledgeBaseId，另从 FileId 或 DirectoryPath 中恰选一项。</p>
         */
        @NameInMap("KnowledgeRefs")
        public java.util.List<StartSessionRunRequestResourcesKnowledgeRefs> knowledgeRefs;

        /**
         * <p>从测试对象查询取得。current_object 仅引用当前对象。agent_snapshot 使用 ObjectType=agent，并携带对应 Revision 和 Digest。</p>
         */
        @NameInMap("TestObjectRefs")
        public java.util.List<StartSessionRunRequestResourcesTestObjectRefs> testObjectRefs;

        public static StartSessionRunRequestResources build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResources self = new StartSessionRunRequestResources();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResources setAttachments(java.util.List<StartSessionRunRequestResourcesAttachments> attachments) {
            this.attachments = attachments;
            return this;
        }
        public java.util.List<StartSessionRunRequestResourcesAttachments> getAttachments() {
            return this.attachments;
        }

        public StartSessionRunRequestResources setKnowledgeRefs(java.util.List<StartSessionRunRequestResourcesKnowledgeRefs> knowledgeRefs) {
            this.knowledgeRefs = knowledgeRefs;
            return this;
        }
        public java.util.List<StartSessionRunRequestResourcesKnowledgeRefs> getKnowledgeRefs() {
            return this.knowledgeRefs;
        }

        public StartSessionRunRequestResources setTestObjectRefs(java.util.List<StartSessionRunRequestResourcesTestObjectRefs> testObjectRefs) {
            this.testObjectRefs = testObjectRefs;
            return this;
        }
        public java.util.List<StartSessionRunRequestResourcesTestObjectRefs> getTestObjectRefs() {
            return this.testObjectRefs;
        }

    }

    public static class StartSessionRunRequestResumeTargetTaskRef extends TeaModel {
        /**
         * <p>业务任务 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>63921e09-38ec-515f-b50f-7c914f1f10e0</p>
         */
        @NameInMap("BusinessTaskId")
        public String businessTaskId;

        /**
         * <p>所引用资源的标识，须与引用类型匹配。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>会话 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>b2a5b118-684c-513f-80c0-5265081790a8</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        /**
         * <p>类型。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation_task</p>
         */
        @NameInMap("Type")
        public String type;

        public static StartSessionRunRequestResumeTargetTaskRef build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResumeTargetTaskRef self = new StartSessionRunRequestResumeTargetTaskRef();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResumeTargetTaskRef setBusinessTaskId(String businessTaskId) {
            this.businessTaskId = businessTaskId;
            return this;
        }
        public String getBusinessTaskId() {
            return this.businessTaskId;
        }

        public StartSessionRunRequestResumeTargetTaskRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public StartSessionRunRequestResumeTargetTaskRef setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public StartSessionRunRequestResumeTargetTaskRef setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class StartSessionRunRequestResume extends TeaModel {
        /**
         * <p>复制当前 PendingInterrupt.InterruptId。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>13d81395-d3b1-5966-828e-a579284fe723</p>
         */
        @NameInMap("InterruptId")
        public String interruptId;

        /**
         * <p>用户按当前 AnswerSchema 提供的答案。保留任意 JSON 键和值。</p>
         */
        @NameInMap("Payload")
        public java.util.Map<String, ?> payload;

        /**
         * <p>resolved 时须传符合 AnswerSchema 的 Payload。cancelled 时省略 Payload。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>resolved</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>原样复制 PendingInterrupt.TargetTaskRef，包括其 SessionId（若有）。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("TargetTaskRef")
        public StartSessionRunRequestResumeTargetTaskRef targetTaskRef;

        public static StartSessionRunRequestResume build(java.util.Map<String, ?> map) throws Exception {
            StartSessionRunRequestResume self = new StartSessionRunRequestResume();
            return TeaModel.build(map, self);
        }

        public StartSessionRunRequestResume setInterruptId(String interruptId) {
            this.interruptId = interruptId;
            return this;
        }
        public String getInterruptId() {
            return this.interruptId;
        }

        public StartSessionRunRequestResume setPayload(java.util.Map<String, ?> payload) {
            this.payload = payload;
            return this;
        }
        public java.util.Map<String, ?> getPayload() {
            return this.payload;
        }

        public StartSessionRunRequestResume setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public StartSessionRunRequestResume setTargetTaskRef(StartSessionRunRequestResumeTargetTaskRef targetTaskRef) {
            this.targetTaskRef = targetTaskRef;
            return this;
        }
        public StartSessionRunRequestResumeTargetTaskRef getTargetTaskRef() {
            return this.targetTaskRef;
        }

    }

}
