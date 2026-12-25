// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateCustomAgentRequest extends TeaModel {
    /**
     * <p>The JSON configuration of the custom code or image agent. You must specify name, artifact, roleArn, and runtime.</p>
     */
    @NameInMap("body")
    public CreateCustomAgentRequestBody body;

    /**
     * <p>The idempotency token passed as a query parameter. Required when explicitly submitting customImage or container.type=custom. Optional for ACR image and code package submissions. The token must be 1 to 128 characters in length and can contain letters, digits, periods, underscores, colons, and hyphens. Reuse the same token for retries of the same submission. Using the same token with different parameters will be rejected.</p>
     * 
     * <strong>example:</strong>
     * <p>custom-agent-request-20261010-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateCustomAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCustomAgentRequest self = new CreateCustomAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateCustomAgentRequest setBody(CreateCustomAgentRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateCustomAgentRequestBody getBody() {
        return this.body;
    }

    public CreateCustomAgentRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateCustomAgentRequestBodyAgenticFsMounts extends TeaModel {
        /**
         * <p>The NAS access point ID. Optional. Provided in pairs with fileSystemId. Must correspond to the server. Used for edit echo and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0</p>
         */
        @NameInMap("accessPointId")
        public String accessPointId;

        /**
         * <p>The NAS file system ID. Optional. Provided in pairs with accessPointId. Must correspond to the server. Used for edit echo and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789</p>
         */
        @NameInMap("fileSystemId")
        public String fileSystemId;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets cannot be duplicated or form parent-child overrides, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/agenticfs/data</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The existing non-empty relative directory under the AccessPoint. Required for each mount item. Root directories, absolute paths, or parent directory jumps are not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace/data</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether to mount as read-only. true indicates read-only, and false indicates read and write. If omitted, the default value is false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The AccessPoint domain name. Required for each mount item. Uses the DomainName from the NAS ListAccessPoints response. Does not include the protocol, port, or path.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("server")
        public String server;

        public static CreateCustomAgentRequestBodyAgenticFsMounts build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyAgenticFsMounts self = new CreateCustomAgentRequestBodyAgenticFsMounts();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyAgenticFsMounts setAccessPointId(String accessPointId) {
            this.accessPointId = accessPointId;
            return this;
        }
        public String getAccessPointId() {
            return this.accessPointId;
        }

        public CreateCustomAgentRequestBodyAgenticFsMounts setFileSystemId(String fileSystemId) {
            this.fileSystemId = fileSystemId;
            return this;
        }
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        public CreateCustomAgentRequestBodyAgenticFsMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public CreateCustomAgentRequestBodyAgenticFsMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateCustomAgentRequestBodyAgenticFsMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public CreateCustomAgentRequestBodyAgenticFsMounts setServer(String server) {
            this.server = server;
            return this;
        }
        public String getServer() {
            return this.server;
        }

    }

    public static class CreateCustomAgentRequestBodyArtifactCode extends TeaModel {
        /**
         * <p>The startup command for the code package. This parameter is required in code package mode. The working directory is the root directory of the extracted code, which is /code. Example: python main.py. Quotes and escape characters are supported. Environment variables, pipes, and logical operations are not automatically expanded. For complex commands, use a script within the package.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python main.py</p>
         */
        @NameInMap("entrypoint")
        public String entrypoint;

        /**
         * <p>The identifier of the code runtime environment, such as python3.12. When you create or switch the environment, use the identifier returned by ListAgentCodeRuntimes. The identifier is validated by the current version catalog and is not a fixed enum value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python3.12</p>
         */
        @NameInMap("languageRuntime")
        public String languageRuntime;

        /**
         * <p>The source URI of the code package. OSS URIs (oss://) or HTTPS object URLs of standard OSS public domain names (including OSS signed URLs) are supported. External sites, custom domain names, or extra authentication request headers are not supported. After a local upload, use the sourceUri returned by GetAgentCodePackageUploadUrl. The URI is re-validated and transferred during creation or update. After it is saved, a fixed oss:// URI of the platform is returned. You can reuse this fixed URI for regular updates.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://my-agent-bucket/packages/main.zip</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        public static CreateCustomAgentRequestBodyArtifactCode build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyArtifactCode self = new CreateCustomAgentRequestBodyArtifactCode();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyArtifactCode setEntrypoint(String entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public String getEntrypoint() {
            return this.entrypoint;
        }

        public CreateCustomAgentRequestBodyArtifactCode setLanguageRuntime(String languageRuntime) {
            this.languageRuntime = languageRuntime;
            return this;
        }
        public String getLanguageRuntime() {
            return this.languageRuntime;
        }

        public CreateCustomAgentRequestBodyArtifactCode setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

    }

    public static class CreateCustomAgentRequestBodyArtifactContainer extends TeaModel {
        /**
         * <p>The account to which the ACR image belongs. By default, this parameter is processed as current. For cross-account access, use other.</p>
         * 
         * <strong>example:</strong>
         * <p>other</p>
         */
        @NameInMap("accountType")
        public String accountType;

        /**
         * <p>The optional image startup command. If specified, it must be a non-empty string. If omitted, the default startup method of the image is used.</p>
         * 
         * <strong>example:</strong>
         * <p>python app.py</p>
         */
        @NameInMap("entrypoint")
        public String entrypoint;

        /**
         * <p>The original image address for cross-account ACR. This parameter is required when the source is explicitly submitted. Specify registry/namespace/repo:tag or registry/namespace/repo@sha256:&lt;64-character lowercase hexadecimal&gt;. Omit the protocol prefix. Both address formats support direct pull and caching.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.cn-hangzhou.cr.aliyuncs.com/team/agent:v1</p>
         */
        @NameInMap("image")
        public String image;

        /**
         * <p>The ID of the ACR instance to which the image repository belongs. This parameter cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-a1b2c3d4e5f6</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The namespace to which the ACR image repository belongs. This parameter cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The name of the image repository in the ACR namespace. This parameter cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>chat-agent</p>
         */
        @NameInMap("repo")
        public String repo;

        /**
         * <p>The image tag used for deployment. This parameter cannot be empty. When you update the tag, you must also provide artifact.port and other required image fields.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The image source type. A value of acr indicates an ACR image, and custom indicates a custom image source. For the configuration of the corresponding source, refer to the descriptions of artifact.container and customImage.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acr</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateCustomAgentRequestBodyArtifactContainer build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyArtifactContainer self = new CreateCustomAgentRequestBodyArtifactContainer();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyArtifactContainer setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setEntrypoint(String entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public String getEntrypoint() {
            return this.entrypoint;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setRepo(String repo) {
            this.repo = repo;
            return this;
        }
        public String getRepo() {
            return this.repo;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public CreateCustomAgentRequestBodyArtifactContainer setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateCustomAgentRequestBodyArtifact extends TeaModel {
        /**
         * <p>The code package deployment configuration. This parameter is mutually exclusive with container. You must provide sourceUri, languageRuntime, and entrypoint at the same time, and specify artifact.port. ZIP and TAR.GZ formats are supported. Dependencies must be included in the package by the caller.</p>
         */
        @NameInMap("code")
        public CreateCustomAgentRequestBodyArtifactCode code;

        /**
         * <p>The container image deployment configuration. This parameter is mutually exclusive with code. For Container Registry (ACR) sources, specify type=acr, instanceId, namespace, repo, and tag. For custom sources, specify type=custom and submit the complete customImage.</p>
         */
        @NameInMap("container")
        public CreateCustomAgentRequestBodyArtifactContainer container;

        /**
         * <p>The TCP port on which the agent service listens. Valid values: 1 to 65535.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        public static CreateCustomAgentRequestBodyArtifact build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyArtifact self = new CreateCustomAgentRequestBodyArtifact();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyArtifact setCode(CreateCustomAgentRequestBodyArtifactCode code) {
            this.code = code;
            return this;
        }
        public CreateCustomAgentRequestBodyArtifactCode getCode() {
            return this.code;
        }

        public CreateCustomAgentRequestBodyArtifact setContainer(CreateCustomAgentRequestBodyArtifactContainer container) {
            this.container = container;
            return this;
        }
        public CreateCustomAgentRequestBodyArtifactContainer getContainer() {
            return this.container;
        }

        public CreateCustomAgentRequestBodyArtifact setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

    }

    public static class CreateCustomAgentRequestBodyCustomImagePullNetwork extends TeaModel {
        /**
         * <p>The vSwitch ID. This parameter is required when type is set to vpc and must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>The network type. This parameter is required when pullNetwork is submitted and is validated by the backend. A default public network is created, which is independent of the agent runtime network.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The vSwitch ID. This parameter is required when type is set to vpc and must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>The VPC ID. This parameter is required when type is set to vpc. The associated account and region are validated by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static CreateCustomAgentRequestBodyCustomImagePullNetwork build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyCustomImagePullNetwork self = new CreateCustomAgentRequestBodyCustomImagePullNetwork();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyCustomImagePullNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public CreateCustomAgentRequestBodyCustomImagePullNetwork setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateCustomAgentRequestBodyCustomImagePullNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public CreateCustomAgentRequestBodyCustomImagePullNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class CreateCustomAgentRequestBodyCustomImage extends TeaModel {
        /**
         * <p>The image address. This parameter is required when customImage is submitted and is validated by the backend. Specify the full registry[:port]/repository:tag or registry[:port]/repository@sha256:digest format. Multi-level paths are supported. Do not include the protocol or user information.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/team/agent:v1</p>
         */
        @NameInMap("image")
        public String image;

        /**
         * <p>The password or token for the repository.</p>
         * 
         * <strong>example:</strong>
         * <p>example-registry-token</p>
         */
        @NameInMap("password")
        public String password;

        /**
         * <p>The pull network configuration. This parameter is required when customImage is submitted and is validated by the backend. Specify the complete independent pull network configuration. For public networks, only pass type=public.</p>
         */
        @NameInMap("pullNetwork")
        public CreateCustomAgentRequestBodyCustomImagePullNetwork pullNetwork;

        /**
         * <p>Specifies whether to skip HTTPS certificate verification.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("skipTlsVerify")
        public Boolean skipTlsVerify;

        /**
         * <p>The username for the repository.</p>
         * 
         * <strong>example:</strong>
         * <p>reader</p>
         */
        @NameInMap("username")
        public String username;

        public static CreateCustomAgentRequestBodyCustomImage build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyCustomImage self = new CreateCustomAgentRequestBodyCustomImage();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyCustomImage setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public CreateCustomAgentRequestBodyCustomImage setPassword(String password) {
            this.password = password;
            return this;
        }
        public String getPassword() {
            return this.password;
        }

        public CreateCustomAgentRequestBodyCustomImage setPullNetwork(CreateCustomAgentRequestBodyCustomImagePullNetwork pullNetwork) {
            this.pullNetwork = pullNetwork;
            return this;
        }
        public CreateCustomAgentRequestBodyCustomImagePullNetwork getPullNetwork() {
            return this.pullNetwork;
        }

        public CreateCustomAgentRequestBodyCustomImage setSkipTlsVerify(Boolean skipTlsVerify) {
            this.skipTlsVerify = skipTlsVerify;
            return this;
        }
        public Boolean getSkipTlsVerify() {
            return this.skipTlsVerify;
        }

        public CreateCustomAgentRequestBodyCustomImage setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints extends TeaModel {
        /**
         * <p>Required. Valid values: 1 to 100.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("maxInstances")
        public Integer maxInstances;

        /**
         * <p>Required. Valid values: 0 to 100. This value cannot be greater than maxInstances in the same item.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("minInstances")
        public Integer minInstances;

        /**
         * <p>Required only for each trigger point of monthly. Must be non-empty and deduplicated. Valid values are integers from 1 to 31. Each row is selected independently. If the date does not exist in the month, it does not trigger and is not postponed to the end of the month. Must be omitted for other cycles.</p>
         */
        @NameInMap("monthDays")
        public java.util.List<Integer> monthDays;

        /**
         * <p>Required. Format: HH:mm:ss. Interpreted in the time zone of the policy. Accurate to the minute, and the seconds are fixed at 00.</p>
         * 
         * <strong>example:</strong>
         * <p>09:00:00</p>
         */
        @NameInMap("time")
        public String time;

        /**
         * <p>Required only for each trigger point of weekly. Must be non-empty and deduplicated. Valid values are integers from 1 to 7, where 1 represents Monday and 7 represents Sunday. Each row is selected independently. Must be omitted for other cycles.</p>
         */
        @NameInMap("weekdays")
        public java.util.List<Integer> weekdays;

        public static CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints self = new CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints setMaxInstances(Integer maxInstances) {
            this.maxInstances = maxInstances;
            return this;
        }
        public Integer getMaxInstances() {
            return this.maxInstances;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints setMinInstances(Integer minInstances) {
            this.minInstances = minInstances;
            return this;
        }
        public Integer getMinInstances() {
            return this.minInstances;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints setMonthDays(java.util.List<Integer> monthDays) {
            this.monthDays = monthDays;
            return this;
        }
        public java.util.List<Integer> getMonthDays() {
            return this.monthDays;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints setWeekdays(java.util.List<Integer> weekdays) {
            this.weekdays = weekdays;
            return this;
        }
        public java.util.List<Integer> getWeekdays() {
            return this.weekdays;
        }

    }

    public static class CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies extends TeaModel {
        /**
         * <p>Required only when validity=range. The format is the same as startTime, and the seconds are fixed at 00. It must be later than startTime. The interval does not include the end time. For forever, the start and end times must be omitted. Valid dates and cross-field constraints are validated by the console.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T00:00:00</p>
         */
        @NameInMap("endTime")
        public String endTime;

        /**
         * <p>Required. Must be unique and stable within the endpoint. Generated by the frontend when added, and retained during editing and retries.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-weekday</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>Required. 5 indicates normal, and 10 indicates high priority. The default selection for new policies is normal. You must explicitly include it during submission. The API does not set a default value. When the final dynamicPolicy.enabled is true, the validity periods of high-priority policies cannot overlap, but end-to-end connection is allowed. Long-term high-priority policies can overlap with other high-priority policies. When disabled, overlapping drafts can be saved, and the final configuration is validated when re-enabled. The validity of other fields and trigger conflicts within the policy are always validated. priority must be explicitly provided.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("priority")
        public Integer priority;

        /**
         * <p>Required. daily means every day, weekly means every week, and monthly means every month. Only submit the fields corresponding to the cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>weekly</p>
         */
        @NameInMap("repeat")
        public String repeat;

        /**
         * <p>Required only when validity=range. Format: YYYY-MM-DDTHH:mm:ss in the policy time zone, without a time zone offset. The seconds are fixed at 00. The interval includes the start time. When editing, existing past start times are retained, and updates or retries are not rejected because they are earlier than the current time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-01T00:00:00</p>
         */
        @NameInMap("startTime")
        public String startTime;

        /**
         * <p>Required and non-empty. Each item must be complete. The day of the week or day of the month is configured independently for each item. Within the same policy, daily triggers conflict if the time is the same. weekly and monthly triggers conflict only if the time is the same and the date sets intersect. This is validated by the console.</p>
         */
        @NameInMap("timePoints")
        public java.util.List<CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints> timePoints;

        /**
         * <p>Required. A valid IANA time zone. All dates and times in this policy are interpreted in this time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timeZone")
        public String timeZone;

        /**
         * <p>Required. forever indicates long-term validity, and range indicates short-term validity. After expiration, the policy and its trigger results exit the current calculation, and the remaining policies are recalculated. If no candidates exist, the basic values are restored. The saved configuration is not automatically deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>range</p>
         */
        @NameInMap("validity")
        public String validity;

        public static CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies self = new CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setEndTime(String endTime) {
            this.endTime = endTime;
            return this;
        }
        public String getEndTime() {
            return this.endTime;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setRepeat(String repeat) {
            this.repeat = repeat;
            return this;
        }
        public String getRepeat() {
            return this.repeat;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setStartTime(String startTime) {
            this.startTime = startTime;
            return this;
        }
        public String getStartTime() {
            return this.startTime;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setTimePoints(java.util.List<CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints> timePoints) {
            this.timePoints = timePoints;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPoliciesTimePoints> getTimePoints() {
            return this.timePoints;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setTimeZone(String timeZone) {
            this.timeZone = timeZone;
            return this;
        }
        public String getTimeZone() {
            return this.timeZone;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies setValidity(String validity) {
            this.validity = validity;
            return this;
        }
        public String getValidity() {
            return this.validity;
        }

    }

    public static class CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy extends TeaModel {
        /**
         * <p>Required during creation. If omitted during an update, the original value is retained. Disabling it retains the existing policies and restores the basic upper and lower limits. Re-enabling it triggers immediate calculation. When finally enabled, policies cannot be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>Required during creation. If omitted during an update, the original list is retained. If passed, the entire list is replaced and not merged by ID. To clear the list, you must also ensure that the final enabled value is false. Each item must be complete. Conditional requirements and cross-field constraints are validated by the server. The display order does not indicate priority.</p>
         */
        @NameInMap("policies")
        public java.util.List<CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies> policies;

        public static CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy self = new CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy setPolicies(java.util.List<CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies> policies) {
            this.policies = policies;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicyPolicies> getPolicies() {
            return this.policies;
        }

    }

    public static class CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy extends TeaModel {
        /**
         * <p>Provide the complete configuration during creation. If omitted during an update, the original configuration is retained. If passed, it is merged by field. Null values are not accepted. The response returns the saved complete configuration. If no dynamic configuration exists in history, it is normalized to enabled=false and policies=[].</p>
         */
        @NameInMap("dynamicPolicy")
        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy dynamicPolicy;

        /**
         * <p>Independent of dynamicPolicy.enabled. If omitted during an update, the original value is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>Valid values: 0 to 100. This value cannot be less than minSandboxCount. The basic upper and lower limits are used when dynamic scaling is disabled or no candidates exist.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("maxSandboxCount")
        public Integer maxSandboxCount;

        /**
         * <p>A non-negative integer. Specify this field when explicitly creating a watermark policy. The default value for new forms is 1. The default value for legacy requests is 0. If omitted during an update, the original value is retained. A value of 0 disables extra reservation. During scheduled periods, the previous value is retained. When the watermark takes effect, it cannot exceed the maximum number of instances multiplied by the number of sessions per instance of the bound version. The watermark cannot be enabled if each instance has only one session.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("minIdleSessions")
        public Integer minIdleSessions;

        /**
         * <p>Valid values: 0 to 100. This value cannot be greater than maxSandboxCount. Submit this field in pairs with maxSandboxCount during an update. If both are omitted, the original values are retained. If dynamic candidates exist, the dynamic results are not overwritten.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("minSandboxCount")
        public Integer minSandboxCount;

        /**
         * <p>SESSION_WATERLINE scales based on the number of idle sessions. SCHEDULED uses enabled non-empty scheduled rules. When updating only the mode, the scheduled switch is toggled synchronously. If both are passed, they must be consistent. Legacy requests can still toggle through dynamicPolicy.</p>
         * 
         * <strong>example:</strong>
         * <p>SESSION_WATERLINE</p>
         */
        @NameInMap("scalingMode")
        public String scalingMode;

        public static CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy self = new CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy setDynamicPolicy(CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy dynamicPolicy) {
            this.dynamicPolicy = dynamicPolicy;
            return this;
        }
        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicyDynamicPolicy getDynamicPolicy() {
            return this.dynamicPolicy;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy setMinIdleSessions(Integer minIdleSessions) {
            this.minIdleSessions = minIdleSessions;
            return this;
        }
        public Integer getMinIdleSessions() {
            return this.minIdleSessions;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy setScalingMode(String scalingMode) {
            this.scalingMode = scalingMode;
            return this;
        }
        public String getScalingMode() {
            return this.scalingMode;
        }

    }

    public static class CreateCustomAgentRequestBodyEnvironmentVariables extends TeaModel {
        /**
         * <p>The name of the environment variable. It cannot be empty and must be unique within the current list of environment variables.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>LOG_LEVEL</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The value of the environment variable. It must be a string. Empty strings are allowed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>info</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateCustomAgentRequestBodyEnvironmentVariables build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyEnvironmentVariables self = new CreateCustomAgentRequestBodyEnvironmentVariables();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyEnvironmentVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateCustomAgentRequestBodyEnvironmentVariables setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateCustomAgentRequestBodyEnvironment extends TeaModel {
        /**
         * <p>The list of environment variables. Each item includes a name and a value. The entire list is replaced during an update.</p>
         */
        @NameInMap("variables")
        public java.util.List<CreateCustomAgentRequestBodyEnvironmentVariables> variables;

        public static CreateCustomAgentRequestBodyEnvironment build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyEnvironment self = new CreateCustomAgentRequestBodyEnvironment();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyEnvironment setVariables(java.util.List<CreateCustomAgentRequestBodyEnvironmentVariables> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyEnvironmentVariables> getVariables() {
            return this.variables;
        }

    }

    public static class CreateCustomAgentRequestBodyHealthCheck extends TeaModel {
        /**
         * <p>This parameter is currently invalid. Omit this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("healthyThreshold")
        @Deprecated
        public Integer healthyThreshold;

        /**
         * <p>The interval between two health checks, in seconds. Must be a positive integer. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("intervalSeconds")
        public Integer intervalSeconds;

        /**
         * <p>The HTTP health check path. Must start with a forward slash (/). Default value: /healthz.</p>
         * 
         * <strong>example:</strong>
         * <p>/healthz</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The port accessed for health checks. Required when a health check is configured. Valid values: 1 to 65535.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The timeout period for a single health check, in seconds. Must be a positive integer and less than intervalSeconds. Default value: 2.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The number of consecutive health check failures required to mark the instance as unhealthy. Must be a positive integer. Default value: 3.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("unhealthyThreshold")
        public Integer unhealthyThreshold;

        public static CreateCustomAgentRequestBodyHealthCheck build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyHealthCheck self = new CreateCustomAgentRequestBodyHealthCheck();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public CreateCustomAgentRequestBodyHealthCheck setHealthyThreshold(Integer healthyThreshold) {
            this.healthyThreshold = healthyThreshold;
            return this;
        }
        public Integer getHealthyThreshold() {
            return this.healthyThreshold;
        }

        public CreateCustomAgentRequestBodyHealthCheck setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public CreateCustomAgentRequestBodyHealthCheck setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateCustomAgentRequestBodyHealthCheck setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public CreateCustomAgentRequestBodyHealthCheck setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public CreateCustomAgentRequestBodyHealthCheck setUnhealthyThreshold(Integer unhealthyThreshold) {
            this.unhealthyThreshold = unhealthyThreshold;
            return this;
        }
        public Integer getUnhealthyThreshold() {
            return this.unhealthyThreshold;
        }

    }

    public static class CreateCustomAgentRequestBodyLoggingSls extends TeaModel {
        /**
         * <p>The name of the SLS Logstore that receives agent logs.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-runtime</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The name of the SLS project that receives agent logs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-logs</p>
         */
        @NameInMap("project")
        public String project;

        public static CreateCustomAgentRequestBodyLoggingSls build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyLoggingSls self = new CreateCustomAgentRequestBodyLoggingSls();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyLoggingSls setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public CreateCustomAgentRequestBodyLoggingSls setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

    }

    public static class CreateCustomAgentRequestBodyLogging extends TeaModel {
        /**
         * <p>The SLS log delivery destination. When this object is configured, neither project nor logstore can be empty.</p>
         */
        @NameInMap("sls")
        public CreateCustomAgentRequestBodyLoggingSls sls;

        public static CreateCustomAgentRequestBodyLogging build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyLogging self = new CreateCustomAgentRequestBodyLogging();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyLogging setSls(CreateCustomAgentRequestBodyLoggingSls sls) {
            this.sls = sls;
            return this;
        }
        public CreateCustomAgentRequestBodyLoggingSls getSls() {
            return this.sls;
        }

    }

    public static class CreateCustomAgentRequestBodyNetworkAccessInternet extends TeaModel {
        /**
         * <p>Specifies whether to allow the agent to access the Internet. A Boolean value is required when accessInternet is configured. The workspace must also allow Internet access for this setting to take effect.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateCustomAgentRequestBodyNetworkAccessInternet build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyNetworkAccessInternet self = new CreateCustomAgentRequestBodyNetworkAccessInternet();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyNetworkAccessInternet setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateCustomAgentRequestBodyNetworkAccessVpc extends TeaModel {
        /**
         * <p>Specifies whether to allow the agent to access the user VPC configured for the workspace. A Boolean value is required when accessVpc is configured. The workspace must also allow VPC access for this setting to take effect.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateCustomAgentRequestBodyNetworkAccessVpc build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyNetworkAccessVpc self = new CreateCustomAgentRequestBodyNetworkAccessVpc();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyNetworkAccessVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateCustomAgentRequestBodyNetwork extends TeaModel {
        /**
         * <p>The Internet access configuration. If this item is omitted, Internet access is not restricted on the agent side. However, the workspace must still allow Internet access.</p>
         */
        @NameInMap("accessInternet")
        public CreateCustomAgentRequestBodyNetworkAccessInternet accessInternet;

        /**
         * <p>The user VPC access configuration. If this item is omitted, VPC access is not restricted on the agent side. However, the workspace must be configured to allow access to the user VPC.</p>
         */
        @NameInMap("accessVpc")
        public CreateCustomAgentRequestBodyNetworkAccessVpc accessVpc;

        public static CreateCustomAgentRequestBodyNetwork build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyNetwork self = new CreateCustomAgentRequestBodyNetwork();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyNetwork setAccessInternet(CreateCustomAgentRequestBodyNetworkAccessInternet accessInternet) {
            this.accessInternet = accessInternet;
            return this;
        }
        public CreateCustomAgentRequestBodyNetworkAccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        public CreateCustomAgentRequestBodyNetwork setAccessVpc(CreateCustomAgentRequestBodyNetworkAccessVpc accessVpc) {
            this.accessVpc = accessVpc;
            return this;
        }
        public CreateCustomAgentRequestBodyNetworkAccessVpc getAccessVpc() {
            return this.accessVpc;
        }

    }

    public static class CreateCustomAgentRequestBodyObservability extends TeaModel {
        /**
         * <p>Specifies whether to enable agent observability.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateCustomAgentRequestBodyObservability build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyObservability self = new CreateCustomAgentRequestBodyObservability();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyObservability setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateCustomAgentRequestBodyOssMounts extends TeaModel {
        /**
         * <p>The name of the OSS bucket. Required for each mount item. The name must be 3 to 63 characters in length and can contain only lowercase letters, digits, and hyphens. It cannot start or end with a hyphen.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-data</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets cannot be duplicated or form parent-child overrides, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/oss/train</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The non-empty relative object directory prefix within the bucket. Required for each mount item.</p>
         * 
         * <strong>example:</strong>
         * <p>datasets/train</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether to mount as read-only. true indicates read-only, and false indicates read and write. If omitted, the default value is false.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static CreateCustomAgentRequestBodyOssMounts build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyOssMounts self = new CreateCustomAgentRequestBodyOssMounts();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyOssMounts setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public CreateCustomAgentRequestBodyOssMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public CreateCustomAgentRequestBodyOssMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateCustomAgentRequestBodyOssMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class CreateCustomAgentRequestBodyProtocolPaths extends TeaModel {
        /**
         * <p>The purpose description of the current API path.</p>
         * 
         * <strong>example:</strong>
         * <p>AG-UI conversation API</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The non-empty API path corresponding to the current protocol.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/agui</p>
         */
        @NameInMap("name")
        public String name;

        public static CreateCustomAgentRequestBodyProtocolPaths build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyProtocolPaths self = new CreateCustomAgentRequestBodyProtocolPaths();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyProtocolPaths setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateCustomAgentRequestBodyProtocolPaths setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class CreateCustomAgentRequestBodyProtocol extends TeaModel {
        /**
         * <p>The request header configuration for the current protocol. The key is a non-empty request header name, and the value must be a string.</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The list of API paths corresponding to the current protocol.</p>
         */
        @NameInMap("paths")
        public java.util.List<CreateCustomAgentRequestBodyProtocolPaths> paths;

        /**
         * <p>The invocation protocol type. Valid values: agui (AG-UI protocol), openai-chat-completion (OpenAI Chat Completions compatible protocol), and custom (custom protocol).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agui</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateCustomAgentRequestBodyProtocol build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyProtocol self = new CreateCustomAgentRequestBodyProtocol();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyProtocol setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public CreateCustomAgentRequestBodyProtocol setPaths(java.util.List<CreateCustomAgentRequestBodyProtocolPaths> paths) {
            this.paths = paths;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyProtocolPaths> getPaths() {
            return this.paths;
        }

        public CreateCustomAgentRequestBodyProtocol setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateCustomAgentRequestBodyRuntimeCompute extends TeaModel {
        /**
         * <p>The compute specification. INTERACTIVE provides 1 vCPU and 2 GiB of memory. STANDARD provides 2 vCPUs and 4 GiB of memory. HEAVY provides 4 vCPUs and 8 GiB of memory.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("computeClass")
        public String computeClass;

        public static CreateCustomAgentRequestBodyRuntimeCompute build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyRuntimeCompute self = new CreateCustomAgentRequestBodyRuntimeCompute();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyRuntimeCompute setComputeClass(String computeClass) {
            this.computeClass = computeClass;
            return this;
        }
        public String getComputeClass() {
            return this.computeClass;
        }

    }

    public static class CreateCustomAgentRequestBodyRuntimeHpa extends TeaModel {
        /**
         * <p>Specifies whether to enable elastic scaling. Default value: false.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The maximum number of concurrent sessions allowed per instance. Valid values: 1 to 20. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxConcurrentSessionsPerSandbox")
        public Integer maxConcurrentSessionsPerSandbox;

        /**
         * <p>The maximum number of instances. Valid values: 0 to 100. Default value: 10. This value cannot be less than minSandboxCount.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxSandboxCount")
        public Integer maxSandboxCount;

        /**
         * <p>The minimum number of instances. Valid values: 0 to 100. Default value: 1. This value cannot be greater than maxSandboxCount.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("minSandboxCount")
        public Integer minSandboxCount;

        /**
         * <p>The maximum idle time for a session, in seconds. Valid values: 60 to 86400. Default value: 600.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("sessionTtlSeconds")
        public Integer sessionTtlSeconds;

        public static CreateCustomAgentRequestBodyRuntimeHpa build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyRuntimeHpa self = new CreateCustomAgentRequestBodyRuntimeHpa();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyRuntimeHpa setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateCustomAgentRequestBodyRuntimeHpa setMaxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
            this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
            return this;
        }
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        public CreateCustomAgentRequestBodyRuntimeHpa setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public CreateCustomAgentRequestBodyRuntimeHpa setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public CreateCustomAgentRequestBodyRuntimeHpa setSessionTtlSeconds(Integer sessionTtlSeconds) {
            this.sessionTtlSeconds = sessionTtlSeconds;
            return this;
        }
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

    }

    public static class CreateCustomAgentRequestBodyRuntimeSessionPolicy extends TeaModel {
        /**
         * <p>The name of the request header used for session identification. Required when type is set to ISOLATED_HEADER_FIELD. Must be a valid HTTP request header name. Do not specify this parameter for other policy types.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Session-Id</p>
         */
        @NameInMap("headerName")
        public String headerName;

        /**
         * <p>The session policy type. Valid values: AFFINITY (session affinity), ISOLATED_HEADER_FIELD (uses the request header specified by headerName to associate sessions), ISOLATED_COOKIE (not recommended), and DISABLED (a compatibility option that returns AFFINITY in the response).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AFFINITY</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateCustomAgentRequestBodyRuntimeSessionPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyRuntimeSessionPolicy self = new CreateCustomAgentRequestBodyRuntimeSessionPolicy();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyRuntimeSessionPolicy setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

        public CreateCustomAgentRequestBodyRuntimeSessionPolicy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateCustomAgentRequestBodyRuntime extends TeaModel {
        /**
         * <p>The compute resource configuration for the agent runtime instance.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("compute")
        public CreateCustomAgentRequestBodyRuntimeCompute compute;

        /**
         * <p>The elastic scaling and session configuration. Omitted fields use default values. To retain the original policy during an update, submit the complete hpa object or omit the entire runtime object.</p>
         */
        @NameInMap("hpa")
        public CreateCustomAgentRequestBodyRuntimeHpa hpa;

        /**
         * <p>The session policy configuration. Specifies how sessions are associated with requests.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("sessionPolicy")
        public CreateCustomAgentRequestBodyRuntimeSessionPolicy sessionPolicy;

        public static CreateCustomAgentRequestBodyRuntime build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBodyRuntime self = new CreateCustomAgentRequestBodyRuntime();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBodyRuntime setCompute(CreateCustomAgentRequestBodyRuntimeCompute compute) {
            this.compute = compute;
            return this;
        }
        public CreateCustomAgentRequestBodyRuntimeCompute getCompute() {
            return this.compute;
        }

        public CreateCustomAgentRequestBodyRuntime setHpa(CreateCustomAgentRequestBodyRuntimeHpa hpa) {
            this.hpa = hpa;
            return this;
        }
        public CreateCustomAgentRequestBodyRuntimeHpa getHpa() {
            return this.hpa;
        }

        public CreateCustomAgentRequestBodyRuntime setSessionPolicy(CreateCustomAgentRequestBodyRuntimeSessionPolicy sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }
        public CreateCustomAgentRequestBodyRuntimeSessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

    }

    public static class CreateCustomAgentRequestBody extends TeaModel {
        /**
         * <p>The inbound access mode.</p>
         * 
         * <strong>example:</strong>
         * <p>API_KEY</p>
         */
        @NameInMap("accessMode")
        public String accessMode;

        /**
         * <p>The user access scope.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("accessScope")
        public String accessScope;

        /**
         * <p>The NAS storage mount configuration. Currently supports the AgenticFS type, which is used to mount file directories in access points to agent runtime instances. The AgenticFS directory mount list. The total number of items with ossMounts cannot exceed 10. If omitted or set to [] during creation, no mounts exist. If omitted during an update, the original value is retained. If set to [], the list is cleared. Null is not accepted.</p>
         */
        @NameInMap("agenticFsMounts")
        public java.util.List<CreateCustomAgentRequestBodyAgenticFsMounts> agenticFsMounts;

        /**
         * <p>The deployment artifact configuration. You must specify the service listening port in the port parameter and choose either code or container as the deployment method.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("artifact")
        public CreateCustomAgentRequestBodyArtifact artifact;

        /**
         * <p>The custom image source. This parameter is required when artifact.container.type is set to custom and can be omitted for other sources.</p>
         */
        @NameInMap("customImage")
        public CreateCustomAgentRequestBodyCustomImage customImage;

        /**
         * <p>Optional. For applicable runtime forms, submit the complete policy in the same request when creating the default endpoint. You must include the master switch, basic upper and lower limits, and the complete dynamicPolicy. For explicit watermarks, you must also specify minIdleSessions. The server saves the agent, default endpoint, and policy in a single creation request. If the request fails, no agent without a default endpoint is retained. If omitted, the existing creation behavior is used. You can modify it later by calling UpdateServiceEndpoint.</p>
         */
        @NameInMap("defaultEndpointElasticityPolicy")
        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy defaultEndpointElasticityPolicy;

        /**
         * <p>The description of the agent purpose. A maximum of 1,024 characters are allowed after leading and trailing whitespaces are removed.</p>
         * 
         * <strong>example:</strong>
         * <p>A custom agent that provides conversation services</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The environment variable configuration passed to the agent runtime process.</p>
         */
        @NameInMap("environment")
        public CreateCustomAgentRequestBodyEnvironment environment;

        /**
         * <p>The optional HTTP health check configuration. The port field is required when this object is provided. Unspecified fields use default values. Omitting this object during creation means no health check is configured. During an update, omitting this top-level field retains the original configuration, while passing null removes the health check.</p>
         */
        @NameInMap("healthCheck")
        public CreateCustomAgentRequestBodyHealthCheck healthCheck;

        /**
         * <p>The log delivery configuration for the agent. You can specify the Simple Log Service (SLS) project and Logstore. After a successful creation or update, verify that logs are delivered properly.</p>
         */
        @NameInMap("logging")
        public CreateCustomAgentRequestBodyLogging logging;

        /**
         * <p>The name of the custom code or image agent. The length is 1 to 128 characters after leading and trailing spaces are removed. The name must be unique within the same workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-custom-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network access configuration for the agent. If this object is provided, omitted access items are treated as allowed. The actual accessible scope is still restricted by the workspace network configuration. To retain the original restrictions during an update, specify both accessInternet and accessVpc.</p>
         */
        @NameInMap("network")
        public CreateCustomAgentRequestBodyNetwork network;

        /**
         * <p>The high-code agent observability configuration.</p>
         */
        @NameInMap("observability")
        public CreateCustomAgentRequestBodyObservability observability;

        /**
         * <p>The list of OSS directory mounts. The total number of items in this list and agenticFsMounts cannot exceed 10. The entire list is replaced during an update. Pass an empty array to clear the list.</p>
         */
        @NameInMap("ossMounts")
        public java.util.List<CreateCustomAgentRequestBodyOssMounts> ossMounts;

        /**
         * <p>The list of invocation protocols supported by the agent. Each item includes the protocol type and optional paths and headers. The entire list is replaced during an update.</p>
         */
        @NameInMap("protocol")
        public java.util.List<CreateCustomAgentRequestBodyProtocol> protocol;

        /**
         * <p>The ARN of the RAM role used by the agent to access user cloud resources. The role must have the permissions to access the cloud resources.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/agentcore-runtime-role</p>
         */
        @NameInMap("roleArn")
        public String roleArn;

        /**
         * <p>The runtime configuration. You must specify both compute and sessionPolicy. Omitted fields in hpa use default values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("runtime")
        public CreateCustomAgentRequestBodyRuntime runtime;

        /**
         * <p>If omitted during creation, the default value is false. Explicitly set to true or false. New contracts reject null and invalid types. Existing compatible endpoints are handled according to migration agreements.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("useImageCache")
        public Boolean useImageCache;

        /**
         * <p>Default value: false. When set to true, the code package or custom image agent mounts the platform or private OSS configured for the current workspace during the first deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("workspaceStorageMountEnabled")
        public Boolean workspaceStorageMountEnabled;

        public static CreateCustomAgentRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateCustomAgentRequestBody self = new CreateCustomAgentRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateCustomAgentRequestBody setAccessMode(String accessMode) {
            this.accessMode = accessMode;
            return this;
        }
        public String getAccessMode() {
            return this.accessMode;
        }

        public CreateCustomAgentRequestBody setAccessScope(String accessScope) {
            this.accessScope = accessScope;
            return this;
        }
        public String getAccessScope() {
            return this.accessScope;
        }

        public CreateCustomAgentRequestBody setAgenticFsMounts(java.util.List<CreateCustomAgentRequestBodyAgenticFsMounts> agenticFsMounts) {
            this.agenticFsMounts = agenticFsMounts;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyAgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        public CreateCustomAgentRequestBody setArtifact(CreateCustomAgentRequestBodyArtifact artifact) {
            this.artifact = artifact;
            return this;
        }
        public CreateCustomAgentRequestBodyArtifact getArtifact() {
            return this.artifact;
        }

        public CreateCustomAgentRequestBody setCustomImage(CreateCustomAgentRequestBodyCustomImage customImage) {
            this.customImage = customImage;
            return this;
        }
        public CreateCustomAgentRequestBodyCustomImage getCustomImage() {
            return this.customImage;
        }

        public CreateCustomAgentRequestBody setDefaultEndpointElasticityPolicy(CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy defaultEndpointElasticityPolicy) {
            this.defaultEndpointElasticityPolicy = defaultEndpointElasticityPolicy;
            return this;
        }
        public CreateCustomAgentRequestBodyDefaultEndpointElasticityPolicy getDefaultEndpointElasticityPolicy() {
            return this.defaultEndpointElasticityPolicy;
        }

        public CreateCustomAgentRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateCustomAgentRequestBody setEnvironment(CreateCustomAgentRequestBodyEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public CreateCustomAgentRequestBodyEnvironment getEnvironment() {
            return this.environment;
        }

        public CreateCustomAgentRequestBody setHealthCheck(CreateCustomAgentRequestBodyHealthCheck healthCheck) {
            this.healthCheck = healthCheck;
            return this;
        }
        public CreateCustomAgentRequestBodyHealthCheck getHealthCheck() {
            return this.healthCheck;
        }

        public CreateCustomAgentRequestBody setLogging(CreateCustomAgentRequestBodyLogging logging) {
            this.logging = logging;
            return this;
        }
        public CreateCustomAgentRequestBodyLogging getLogging() {
            return this.logging;
        }

        public CreateCustomAgentRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateCustomAgentRequestBody setNetwork(CreateCustomAgentRequestBodyNetwork network) {
            this.network = network;
            return this;
        }
        public CreateCustomAgentRequestBodyNetwork getNetwork() {
            return this.network;
        }

        public CreateCustomAgentRequestBody setObservability(CreateCustomAgentRequestBodyObservability observability) {
            this.observability = observability;
            return this;
        }
        public CreateCustomAgentRequestBodyObservability getObservability() {
            return this.observability;
        }

        public CreateCustomAgentRequestBody setOssMounts(java.util.List<CreateCustomAgentRequestBodyOssMounts> ossMounts) {
            this.ossMounts = ossMounts;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyOssMounts> getOssMounts() {
            return this.ossMounts;
        }

        public CreateCustomAgentRequestBody setProtocol(java.util.List<CreateCustomAgentRequestBodyProtocol> protocol) {
            this.protocol = protocol;
            return this;
        }
        public java.util.List<CreateCustomAgentRequestBodyProtocol> getProtocol() {
            return this.protocol;
        }

        public CreateCustomAgentRequestBody setRoleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }
        public String getRoleArn() {
            return this.roleArn;
        }

        public CreateCustomAgentRequestBody setRuntime(CreateCustomAgentRequestBodyRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public CreateCustomAgentRequestBodyRuntime getRuntime() {
            return this.runtime;
        }

        public CreateCustomAgentRequestBody setUseImageCache(Boolean useImageCache) {
            this.useImageCache = useImageCache;
            return this;
        }
        public Boolean getUseImageCache() {
            return this.useImageCache;
        }

        public CreateCustomAgentRequestBody setWorkspaceStorageMountEnabled(Boolean workspaceStorageMountEnabled) {
            this.workspaceStorageMountEnabled = workspaceStorageMountEnabled;
            return this;
        }
        public Boolean getWorkspaceStorageMountEnabled() {
            return this.workspaceStorageMountEnabled;
        }

    }

}
