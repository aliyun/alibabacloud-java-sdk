// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class SendMessageRequest extends TeaModel {
    /**
     * <p>The list of attachments.</p>
     */
    @NameInMap("attachments")
    public java.util.List<SendMessageRequestAttachments> attachments;

    /**
     * <p>The MESSAGE commands. A skill command must include <code>payload.skillId</code>. A compact command must be sent separately without a body or attachments.</p>
     */
    @NameInMap("commands")
    public java.util.List<SendMessageRequestCommands> commands;

    /**
     * <p>The message text in MESSAGE mode. This parameter cannot be empty. The type parameter can be omitted in this mode.</p>
     * 
     * <strong>example:</strong>
     * <p>Query the status of the sample resource without making changes</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The optional fixed model ID.</p>
     * <p><strong>Model determination logic when sending a new message</strong></p>
     * <p>When sending a new message (<code>MESSAGE</code>, the default method), SendMessage determines the model to use in the following order:</p>
     * <ol>
     * <li><strong><code>modelId</code> is specified</strong>. The specified fixed model is used. You can call <code>ListAvailableModels</code> to query available models. If you use your own API key, the key must have the selected model enabled.</li>
     * <li><strong><code>modelId</code> is omitted, and the current session has a saved model</strong>. The model saved in the session is used. If the model is taken offline, the call fails. You can explicitly specify another available <code>modelId</code>.</li>
     * <li><strong><code>modelId</code> is omitted, no model is selected for the session, and the default model of the account is a specific model</strong>. The fixed model is used. If the model is taken offline, the call fails. You can change the default model of the account or explicitly specify an available <code>modelId</code>.</li>
     * <li><strong><code>modelId</code> is omitted, no model is selected for the session, and the default model of the account is Auto or not set</strong>. The model currently recommended by the system is used. If the recommended model is upgraded and your own API key used for this call does not have the new model enabled, the call fails.</li>
     * </ol>
     * <p><strong>Compatibility note</strong>. To maintain compatibility with existing integrations, <code>modelId</code> remains optional. To determine the model used for the current message, you can explicitly specify <code>modelId</code>. To specify a fixed default model for a session that does not have a selected model, you can set the default model of the account to a specific model.</p>
     * <p><strong>Resume and reconnect</strong></p>
     * <ul>
     * <li><strong>Resume a run (<code>RESUME</code>)</strong>. If <code>modelId</code> is specified, the run is resumed by using the specified model. If <code>modelId</code> is omitted, the model of the original run is used first.</li>
     * <li><strong>Reconnect to a run (<code>RECONNECT</code>)</strong>. After a successful reconnection, the specified model is saved to the session for subsequent messages. The original run continues to use the original model. If <code>modelId</code> is omitted, the event stream of the original run is resumed, and the current settings of the session are retained.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>qwen4-max</p>
     * 
     * <strong>if can be null:</strong>
     * <p>false</p>
     */
    @NameInMap("modelId")
    public String modelId;

    /**
     * <p>The list of interrupt replies. This parameter is required when <code>type</code> is set to <code>RESUME</code>. You must reply to all pending interrupts at once. Each <code>interruptId</code> can appear only once.</p>
     */
    @NameInMap("resume")
    public java.util.List<SendMessageRequestResume> resume;

    /**
     * <p>The ID of the active run to resubscribe to. This parameter is required in RECONNECT mode.</p>
     * 
     * <strong>example:</strong>
     * <p>run_example_001</p>
     */
    @NameInMap("runId")
    public String runId;

    /**
     * <p>The request type. Valid values: <code>MESSAGE</code> (sends a message), <code>RESUME</code> (resumes a run), and <code>RECONNECT</code> (reconnects to a run). Default value: <code>MESSAGE</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>MESSAGE</p>
     */
    @NameInMap("type")
    public String type;

    public static SendMessageRequest build(java.util.Map<String, ?> map) throws Exception {
        SendMessageRequest self = new SendMessageRequest();
        return TeaModel.build(map, self);
    }

    public SendMessageRequest setAttachments(java.util.List<SendMessageRequestAttachments> attachments) {
        this.attachments = attachments;
        return this;
    }
    public java.util.List<SendMessageRequestAttachments> getAttachments() {
        return this.attachments;
    }

    public SendMessageRequest setCommands(java.util.List<SendMessageRequestCommands> commands) {
        this.commands = commands;
        return this;
    }
    public java.util.List<SendMessageRequestCommands> getCommands() {
        return this.commands;
    }

    public SendMessageRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public SendMessageRequest setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }
    public String getModelId() {
        return this.modelId;
    }

    public SendMessageRequest setResume(java.util.List<SendMessageRequestResume> resume) {
        this.resume = resume;
        return this;
    }
    public java.util.List<SendMessageRequestResume> getResume() {
        return this.resume;
    }

    public SendMessageRequest setRunId(String runId) {
        this.runId = runId;
        return this;
    }
    public String getRunId() {
        return this.runId;
    }

    public SendMessageRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public static class SendMessageRequestAttachments extends TeaModel {
        /**
         * <p>The file name extension.</p>
         * 
         * <strong>example:</strong>
         * <p>xlsx</p>
         */
        @NameInMap("fileExtension")
        public String fileExtension;

        /**
         * <p>The ID of the file after it is uploaded.</p>
         * 
         * <strong>example:</strong>
         * <p>att_12345678</p>
         */
        @NameInMap("fileId")
        public String fileId;

        /**
         * <p>The original name of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>File.xlsx</p>
         */
        @NameInMap("sourceName")
        public String sourceName;

        /**
         * <p>The workspace path.</p>
         * 
         * <strong>example:</strong>
         * <p>source/att_12345678.xlsx</p>
         */
        @NameInMap("workspacePath")
        public String workspacePath;

        public static SendMessageRequestAttachments build(java.util.Map<String, ?> map) throws Exception {
            SendMessageRequestAttachments self = new SendMessageRequestAttachments();
            return TeaModel.build(map, self);
        }

        public SendMessageRequestAttachments setFileExtension(String fileExtension) {
            this.fileExtension = fileExtension;
            return this;
        }
        public String getFileExtension() {
            return this.fileExtension;
        }

        public SendMessageRequestAttachments setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public SendMessageRequestAttachments setSourceName(String sourceName) {
            this.sourceName = sourceName;
            return this;
        }
        public String getSourceName() {
            return this.sourceName;
        }

        public SendMessageRequestAttachments setWorkspacePath(String workspacePath) {
            this.workspacePath = workspacePath;
            return this;
        }
        public String getWorkspacePath() {
            return this.workspacePath;
        }

    }

    public static class SendMessageRequestCommandsPayload extends TeaModel {
        /**
         * <p>The skill name snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Intelligent analysis</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The skill ID.</p>
         * 
         * <strong>example:</strong>
         * <p>agentcore_example</p>
         */
        @NameInMap("skillId")
        public String skillId;

        public static SendMessageRequestCommandsPayload build(java.util.Map<String, ?> map) throws Exception {
            SendMessageRequestCommandsPayload self = new SendMessageRequestCommandsPayload();
            return TeaModel.build(map, self);
        }

        public SendMessageRequestCommandsPayload setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SendMessageRequestCommandsPayload setSkillId(String skillId) {
            this.skillId = skillId;
            return this;
        }
        public String getSkillId() {
            return this.skillId;
        }

    }

    public static class SendMessageRequestCommands extends TeaModel {
        /**
         * <p>The parameter object corresponding to the command type. A skill command must specify the skill to be executed by using <code>skillId</code>. The <code>name</code> parameter is optional and only saves a snapshot of the display name. It is not involved in execution or authorization judgment. A compact command omits this object.</p>
         */
        @NameInMap("payload")
        public SendMessageRequestCommandsPayload payload;

        /**
         * <p>The command type.</p>
         * 
         * <strong>example:</strong>
         * <p>skill</p>
         */
        @NameInMap("type")
        public String type;

        public static SendMessageRequestCommands build(java.util.Map<String, ?> map) throws Exception {
            SendMessageRequestCommands self = new SendMessageRequestCommands();
            return TeaModel.build(map, self);
        }

        public SendMessageRequestCommands setPayload(SendMessageRequestCommandsPayload payload) {
            this.payload = payload;
            return this;
        }
        public SendMessageRequestCommandsPayload getPayload() {
            return this.payload;
        }

        public SendMessageRequestCommands setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class SendMessageRequestResume extends TeaModel {
        /**
         * <p>The ID of the interrupt to be replied to. Obtain this value from <code>data.outcome.interrupts[].id</code> in the SSE <code>RUN_FINISHED</code> event or the <code>GetRun</code> response.</p>
         * 
         * <strong>example:</strong>
         * <p>interrupt_example_001</p>
         */
        @NameInMap("interruptId")
        public String interruptId;

        /**
         * <p>The interrupt handling result. This parameter is required when <code>status</code> is set to <code>resolved</code> and must conform to the <code>responseSchema</code> of the corresponding interrupt. This parameter is not passed when <code>status</code> is set to <code>cancelled</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        @NameInMap("payload")
        public Object payload;

        /**
         * <p>The reply method for the current interrupt. A value of <code>resolved</code> indicates that the answer, confirmation, or tool result required by the interrupt is submitted, and the <code>payload</code> parameter must be specified. A value of <code>cancelled</code> indicates that the interrupt is canceled, and the <code>payload</code> parameter is not passed.</p>
         * 
         * <strong>example:</strong>
         * <p>resolved</p>
         */
        @NameInMap("status")
        public String status;

        public static SendMessageRequestResume build(java.util.Map<String, ?> map) throws Exception {
            SendMessageRequestResume self = new SendMessageRequestResume();
            return TeaModel.build(map, self);
        }

        public SendMessageRequestResume setInterruptId(String interruptId) {
            this.interruptId = interruptId;
            return this;
        }
        public String getInterruptId() {
            return this.interruptId;
        }

        public SendMessageRequestResume setPayload(Object payload) {
            this.payload = payload;
            return this;
        }
        public Object getPayload() {
            return this.payload;
        }

        public SendMessageRequestResume setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
