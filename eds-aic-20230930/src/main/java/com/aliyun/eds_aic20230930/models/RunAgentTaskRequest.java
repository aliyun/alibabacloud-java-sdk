// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_aic20230930.models;

import com.aliyun.tea.*;

public class RunAgentTaskRequest extends TeaModel {
    /**
     * <p>The region ID of the mobile node.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("BizRegionId")
    public String bizRegionId;

    /**
     * <p>The list of mobile node IDs. A single request supports up to 100 nodes.</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The maximum number of execution steps for the task to prevent infinite loops. Valid values: 50 to 1000. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("MaxSteps")
    public Integer maxSteps;

    /**
     * <p>The runtime configuration that contains the runtime parameters for the current task, such as skills.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Skills&quot;:[&quot;sk-abc&quot;,&quot;sk-def&quot;]}</p>
     */
    @NameInMap("RunConfig")
    public RunAgentTaskRequestRunConfig runConfig;

    /**
     * <p>Specifies whether to write the task artifacts to the user&quot;s OSS.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("SaveArtifacts")
    public Boolean saveArtifacts;

    /**
     * <p>The scheduling plan ID. If specified, the execution record is associated with the corresponding scheduled task to facilitate aggregation by scheduling dimension.</p>
     * 
     * <strong>example:</strong>
     * <p>sch-260625-pbj2****</p>
     */
    @NameInMap("ScheduleId")
    public String scheduleId;

    /**
     * <p>The target array. Each element is an object that contains InstanceId and SessionId.</p>
     */
    @NameInMap("Targets")
    public java.util.List<RunAgentTaskRequestTargets> targets;

    /**
     * <p>The task configuration ID. This ID is used to trigger a task with the specified configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>tsk-260625-49be****</p>
     */
    @NameInMap("TaskConfigId")
    public String taskConfigId;

    /**
     * <p>The task timeout period in seconds. Valid values: 300 to 3600. Default value: 3600.</p>
     * 
     * <strong>example:</strong>
     * <p>3600</p>
     */
    @NameInMap("TimeoutSeconds")
    public Integer timeoutSeconds;

    /**
     * <p>The user prompt in natural language. The agent performs operations based on this prompt.</p>
     * 
     * <strong>example:</strong>
     * <p>Download DingTalk from the app store</p>
     */
    @NameInMap("UserPrompt")
    public String userPrompt;

    public static RunAgentTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        RunAgentTaskRequest self = new RunAgentTaskRequest();
        return TeaModel.build(map, self);
    }

    public RunAgentTaskRequest setBizRegionId(String bizRegionId) {
        this.bizRegionId = bizRegionId;
        return this;
    }
    public String getBizRegionId() {
        return this.bizRegionId;
    }

    public RunAgentTaskRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public RunAgentTaskRequest setMaxSteps(Integer maxSteps) {
        this.maxSteps = maxSteps;
        return this;
    }
    public Integer getMaxSteps() {
        return this.maxSteps;
    }

    public RunAgentTaskRequest setRunConfig(RunAgentTaskRequestRunConfig runConfig) {
        this.runConfig = runConfig;
        return this;
    }
    public RunAgentTaskRequestRunConfig getRunConfig() {
        return this.runConfig;
    }

    public RunAgentTaskRequest setSaveArtifacts(Boolean saveArtifacts) {
        this.saveArtifacts = saveArtifacts;
        return this;
    }
    public Boolean getSaveArtifacts() {
        return this.saveArtifacts;
    }

    public RunAgentTaskRequest setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
        return this;
    }
    public String getScheduleId() {
        return this.scheduleId;
    }

    public RunAgentTaskRequest setTargets(java.util.List<RunAgentTaskRequestTargets> targets) {
        this.targets = targets;
        return this;
    }
    public java.util.List<RunAgentTaskRequestTargets> getTargets() {
        return this.targets;
    }

    public RunAgentTaskRequest setTaskConfigId(String taskConfigId) {
        this.taskConfigId = taskConfigId;
        return this;
    }
    public String getTaskConfigId() {
        return this.taskConfigId;
    }

    public RunAgentTaskRequest setTimeoutSeconds(Integer timeoutSeconds) {
        this.timeoutSeconds = timeoutSeconds;
        return this;
    }
    public Integer getTimeoutSeconds() {
        return this.timeoutSeconds;
    }

    public RunAgentTaskRequest setUserPrompt(String userPrompt) {
        this.userPrompt = userPrompt;
        return this;
    }
    public String getUserPrompt() {
        return this.userPrompt;
    }

    public static class RunAgentTaskRequestRunConfigArtifact extends TeaModel {
        /**
         * <p>The artifact destination type: OSS, CLOUD_PHONE_LOCAL, or OSSFS_MOUNT. If this parameter is omitted, only OSS is identified by the Uri prefix, and the device path must be explicitly declared. OSSFS_MOUNT is currently rolled out as a canary release feature based on the account whitelist. If a non-whitelisted account specifies this type, the request is synchronously rejected before the task is created, and the UnsupportedOssfsArtifactTarget error code is returned. CLOUD_PHONE_LOCAL is not subject to the whitelist restriction.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The artifact target directory. When Type is set to OSS, the value is in the oss://bucket/prefix/ format and must be the same as the bound workspace storage. Custom artifact buckets are not supported in the current phase. When Type is set to a local or mounted path, the value is the absolute directory on the device.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://bucket/tasks/task-1/</p>
         */
        @NameInMap("Uri")
        public String uri;

        public static RunAgentTaskRequestRunConfigArtifact build(java.util.Map<String, ?> map) throws Exception {
            RunAgentTaskRequestRunConfigArtifact self = new RunAgentTaskRequestRunConfigArtifact();
            return TeaModel.build(map, self);
        }

        public RunAgentTaskRequestRunConfigArtifact setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public RunAgentTaskRequestRunConfigArtifact setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
        }

    }

    public static class RunAgentTaskRequestRunConfigInputFiles extends TeaModel {
        /**
         * <p>The attachment source type: OSS, CLOUD_PHONE_LOCAL, or OSSFS_MOUNT. The attachment source does not verify the account whitelist. The path visibility of OSSFS_MOUNT is determined by the client-side runtime.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The attachment address. When SourceType is set to OSS, this is an HTTPS presigned download URL that supports the GET method. When SourceType is set to CLOUD_PHONE_LOCAL or OSSFS_MOUNT, this is the absolute path on the device.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&Signature=">https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&amp;Signature=</a>..</p>
         */
        @NameInMap("Uri")
        public String uri;

        public static RunAgentTaskRequestRunConfigInputFiles build(java.util.Map<String, ?> map) throws Exception {
            RunAgentTaskRequestRunConfigInputFiles self = new RunAgentTaskRequestRunConfigInputFiles();
            return TeaModel.build(map, self);
        }

        public RunAgentTaskRequestRunConfigInputFiles setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public RunAgentTaskRequestRunConfigInputFiles setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
        }

    }

    public static class RunAgentTaskRequestRunConfig extends TeaModel {
        /**
         * <p>The custom agent ID. This parameter specifies the agent that executes the current task. If you do not specify this parameter, the agent parsed from the session or task configuration is used.</p>
         * 
         * <strong>example:</strong>
         * <p>agt-0hbe4n5gm9uc*****</p>
         */
        @NameInMap("AgentId")
        public String agentId;

        /**
         * <p>The artifact destination. This parameter is optional. If this parameter is not specified, the existing semantics of SaveArtifacts are used, and artifacts are saved to the default instance directory of the bound workspace bucket. When Type is set to OSSFS_MOUNT, it is a canary release feature and is currently available only to user accounts. If a non-user account specifies this type, the request is synchronously rejected before the task is created, and the UnsupportedOssfsArtifactTarget error code is returned. CLOUD_PHONE_LOCAL is not subject to this restriction. Only version 2612W1 is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;OSSFS_MOUNT&quot;,&quot;Uri&quot;:&quot;/mnt/qwen/output/&quot;}</p>
         */
        @NameInMap("Artifact")
        public RunAgentTaskRequestRunConfigArtifact artifact;

        /**
         * <p>The list of task attachments. The SourceType of all attachments within the same task must be consistent, with a maximum of 5 attachments. By default, 15 file types are allowed: videos (mp4, mov, mkv, avi), images (jpg, jpeg, png), and plain text (txt, md, html, json, csv, xml, yaml, log), and the whitelist can be extended online. The size of a single file is validated by the frontend (videos and images ≤ 100 MB, plain text ≤ 500 MB). Authorization is borne by the address itself, and no AccessToken is required. Only version 2612W1 is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;SourceType&quot;:&quot;OSS&quot;,&quot;Uri&quot;:&quot;<a href="https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&Signature=..%22,%22Name%22:%22a.png%22%7D%5D">https://bucket.oss-cn-hangzhou.aliyuncs.com/uid/task-input/req/a.png?Expires=..&amp;Signature=..&quot;,&quot;Name&quot;:&quot;a.png&quot;}]</a></p>
         */
        @NameInMap("InputFiles")
        public java.util.List<RunAgentTaskRequestRunConfigInputFiles> inputFiles;

        /**
         * <p>The model code. This parameter specifies the model used for the current task. If you do not specify this parameter, the model bound to the agent is used.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.7-plus</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>The list of skill IDs. You can specify up to 10 skill IDs. Only the first skill ID is passed through when the command is issued. All skill IDs are stored in the task_skill_relation table for reverse lookup.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sk-abc&quot;,&quot;sk-def&quot;]</p>
         */
        @NameInMap("Skills")
        public java.util.List<String> skills;

        public static RunAgentTaskRequestRunConfig build(java.util.Map<String, ?> map) throws Exception {
            RunAgentTaskRequestRunConfig self = new RunAgentTaskRequestRunConfig();
            return TeaModel.build(map, self);
        }

        public RunAgentTaskRequestRunConfig setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public RunAgentTaskRequestRunConfig setArtifact(RunAgentTaskRequestRunConfigArtifact artifact) {
            this.artifact = artifact;
            return this;
        }
        public RunAgentTaskRequestRunConfigArtifact getArtifact() {
            return this.artifact;
        }

        public RunAgentTaskRequestRunConfig setInputFiles(java.util.List<RunAgentTaskRequestRunConfigInputFiles> inputFiles) {
            this.inputFiles = inputFiles;
            return this;
        }
        public java.util.List<RunAgentTaskRequestRunConfigInputFiles> getInputFiles() {
            return this.inputFiles;
        }

        public RunAgentTaskRequestRunConfig setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public RunAgentTaskRequestRunConfig setSkills(java.util.List<String> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<String> getSkills() {
            return this.skills;
        }

    }

    public static class RunAgentTaskRequestTargets extends TeaModel {
        /**
         * <p>The mobile node ID, such as acp-xxx.</p>
         * 
         * <strong>example:</strong>
         * <p>acp-5hh4a31emkt6u****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The session ID. Tasks with the same session ID share the context, such as ses-260702-21b****.</p>
         * 
         * <strong>example:</strong>
         * <p>ses-260702-21bh****。</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        public static RunAgentTaskRequestTargets build(java.util.Map<String, ?> map) throws Exception {
            RunAgentTaskRequestTargets self = new RunAgentTaskRequestTargets();
            return TeaModel.build(map, self);
        }

        public RunAgentTaskRequestTargets setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public RunAgentTaskRequestTargets setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}
