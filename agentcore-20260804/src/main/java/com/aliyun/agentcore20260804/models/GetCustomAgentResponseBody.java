// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetCustomAgentResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. The value is SUCCESS if the request succeeds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The latest submitted configuration and status of the custom code or image agent. To determine whether the configuration has taken effect, check the latestVersionStatus field.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public GetCustomAgentResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The value is 200 if the request succeeds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the request. The value is success if the request succeeds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, used to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550E8400-E29B-41D4-A716-446655440000</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was processed successfully. A value of true indicates that the request was processed successfully. A successful creation, update, or deletion does not mean that the backend operation is complete.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetCustomAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCustomAgentResponseBody self = new GetCustomAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCustomAgentResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetCustomAgentResponseBody setData(GetCustomAgentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetCustomAgentResponseBodyData getData() {
        return this.data;
    }

    public GetCustomAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetCustomAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetCustomAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCustomAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetCustomAgentResponseBodyDataAgenticFsMounts extends TeaModel {
        /**
         * <p>The NAS access point ID. This parameter is optional and must be provided in pairs with fileSystemId. It must correspond to the server and is used for display in edit mode and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0</p>
         */
        @NameInMap("accessPointId")
        public String accessPointId;

        /**
         * <p>The NAS file system ID. This parameter is optional and must be provided in pairs with accessPointId. It must correspond to the server and is used for display in edit mode and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789</p>
         */
        @NameInMap("fileSystemId")
        public String fileSystemId;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overrides, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/agenticfs/data</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The relative directory in the mounted access point.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace/data</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether the mount is read-only. A value of true indicates read-only. A value of false indicates read and write.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The AgenticFS access point domain name used for mounting.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("server")
        public String server;

        public static GetCustomAgentResponseBodyDataAgenticFsMounts build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataAgenticFsMounts self = new GetCustomAgentResponseBodyDataAgenticFsMounts();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataAgenticFsMounts setAccessPointId(String accessPointId) {
            this.accessPointId = accessPointId;
            return this;
        }
        public String getAccessPointId() {
            return this.accessPointId;
        }

        public GetCustomAgentResponseBodyDataAgenticFsMounts setFileSystemId(String fileSystemId) {
            this.fileSystemId = fileSystemId;
            return this;
        }
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        public GetCustomAgentResponseBodyDataAgenticFsMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public GetCustomAgentResponseBodyDataAgenticFsMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetCustomAgentResponseBodyDataAgenticFsMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public GetCustomAgentResponseBodyDataAgenticFsMounts setServer(String server) {
            this.server = server;
            return this;
        }
        public String getServer() {
            return this.server;
        }

    }

    public static class GetCustomAgentResponseBodyDataArtifactCode extends TeaModel {
        /**
         * <p>The startup command for the code package. This is required in code package mode. The working directory is the root directory of the extracted code, /code, such as python main.py. Quotes and escapes are supported. Environment variables, pipes, and logical operations are not automatically expanded. For complex commands, use scripts within the package.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python main.py</p>
         */
        @NameInMap("entrypoint")
        public String entrypoint;

        /**
         * <p>The identifier of the code runtime environment for the currently saved configuration. The runtime image uses a saved snapshot. Adding a new version to the catalog does not automatically change the existing configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python3.12</p>
         */
        @NameInMap("languageRuntime")
        public String languageRuntime;

        /**
         * <p>The fixed oss:// address of the platform code package referenced by the currently saved configuration. It does not include the signature parameters of the source HTTPS link. It can be used to reuse existing code packages. To download the content, call GetAgentCodePackageDownloadUrl.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://agentcore-platform-example/code-packages/workspaces/ws-a1b2c3d4e5f6/550e8400-e29b-41d4-a716-446655440000/package.zip</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        public static GetCustomAgentResponseBodyDataArtifactCode build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataArtifactCode self = new GetCustomAgentResponseBodyDataArtifactCode();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataArtifactCode setEntrypoint(String entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public String getEntrypoint() {
            return this.entrypoint;
        }

        public GetCustomAgentResponseBodyDataArtifactCode setLanguageRuntime(String languageRuntime) {
            this.languageRuntime = languageRuntime;
            return this;
        }
        public String getLanguageRuntime() {
            return this.languageRuntime;
        }

        public GetCustomAgentResponseBodyDataArtifactCode setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

    }

    public static class GetCustomAgentResponseBodyDataArtifactContainer extends TeaModel {
        /**
         * <p>The account to which the ACR image belongs. The default value is current. For cross-account access, use other.</p>
         * 
         * <strong>example:</strong>
         * <p>other</p>
         */
        @NameInMap("accountType")
        public String accountType;

        /**
         * <p>The custom executable program and startup parameters. If not configured, the default startup method of the image is used.</p>
         * 
         * <strong>example:</strong>
         * <p>python app.py</p>
         */
        @NameInMap("entrypoint")
        public String entrypoint;

        /**
         * <p>The original image address for cross-account ACR. This is required when explicitly submitting the source. Specify registry/namespace/repo:tag or registry/namespace/repo@sha256:&lt;64-digit lowercase hexadecimal&gt;, omitting the protocol prefix. Both address formats support direct pull and caching.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.cn-hangzhou.cr.aliyuncs.com/team/agent:v1</p>
         */
        @NameInMap("image")
        public String image;

        /**
         * <p>The ID of the ACR instance to which the image repository belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-a1b2c3d4e5f6</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The instance name in the current workspace mapping. This is empty when the mapping is missing.</p>
         * 
         * <strong>example:</strong>
         * <p>Production image instance</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>The namespace to which the ACR image repository belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The ARN of the pull role in the current workspace mapping. A new value is returned after the role is changed. This is empty when the mapping is missing.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/acr-pull</p>
         */
        @NameInMap("pullRoleArn")
        public String pullRoleArn;

        /**
         * <p>The name of the image repository in the ACR namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>chat-agent</p>
         */
        @NameInMap("repo")
        public String repo;

        /**
         * <p>The digest of the latest saved agent version. For tag sources, the digest resolved at submission is returned. For digest sources, the digest specified at submission is returned. The existence of the image is subject to the actual pull or cache task result. This is empty when historical versions lack a digest.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("resolvedDigest")
        public String resolvedDigest;

        /**
         * <p>The latest submitted image tag.</p>
         * 
         * <strong>example:</strong>
         * <p>v1.0.0</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The image source type. acr indicates an ACR image, and custom indicates a custom image source. For the corresponding source configurations, refer to the descriptions of artifact.container and customImage.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acr</p>
         */
        @NameInMap("type")
        public String type;

        public static GetCustomAgentResponseBodyDataArtifactContainer build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataArtifactContainer self = new GetCustomAgentResponseBodyDataArtifactContainer();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setEntrypoint(String entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public String getEntrypoint() {
            return this.entrypoint;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setPullRoleArn(String pullRoleArn) {
            this.pullRoleArn = pullRoleArn;
            return this;
        }
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setRepo(String repo) {
            this.repo = repo;
            return this;
        }
        public String getRepo() {
            return this.repo;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setResolvedDigest(String resolvedDigest) {
            this.resolvedDigest = resolvedDigest;
            return this;
        }
        public String getResolvedDigest() {
            return this.resolvedDigest;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public GetCustomAgentResponseBodyDataArtifactContainer setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetCustomAgentResponseBodyDataArtifact extends TeaModel {
        /**
         * <p>The code package deployment configuration. This is mutually exclusive with container. The code package uses the ZIP or TAR.GZ format. Dependencies are packaged by the user. The platform does not install dependencies or perform online builds.</p>
         */
        @NameInMap("code")
        public GetCustomAgentResponseBodyDataArtifactCode code;

        /**
         * <p>The latest submitted ACR container image configuration.</p>
         */
        @NameInMap("container")
        public GetCustomAgentResponseBodyDataArtifactContainer container;

        /**
         * <p>The TCP port listened on by the agent service.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        public static GetCustomAgentResponseBodyDataArtifact build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataArtifact self = new GetCustomAgentResponseBodyDataArtifact();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataArtifact setCode(GetCustomAgentResponseBodyDataArtifactCode code) {
            this.code = code;
            return this;
        }
        public GetCustomAgentResponseBodyDataArtifactCode getCode() {
            return this.code;
        }

        public GetCustomAgentResponseBodyDataArtifact setContainer(GetCustomAgentResponseBodyDataArtifactContainer container) {
            this.container = container;
            return this;
        }
        public GetCustomAgentResponseBodyDataArtifactContainer getContainer() {
            return this.container;
        }

        public GetCustomAgentResponseBodyDataArtifact setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

    }

    public static class GetCustomAgentResponseBodyDataCodePackageInfo extends TeaModel {
        /**
         * <p>The CRC64 of the code package object.</p>
         * 
         * <strong>example:</strong>
         * <p>456</p>
         */
        @NameInMap("crc64")
        public String crc64;

        /**
         * <p>The ETag of the code package object.</p>
         * 
         * <strong>example:</strong>
         * <p>fixed-etag</p>
         */
        @NameInMap("etag")
        public String etag;

        /**
         * <p>The original file name of the code package.</p>
         * 
         * <strong>example:</strong>
         * <p>main.zip</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The compressed size of the code package.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("fileSize")
        public Long fileSize;

        /**
         * <p>The format of the code package.</p>
         * 
         * <strong>example:</strong>
         * <p>zip</p>
         */
        @NameInMap("format")
        public String format;

        public static GetCustomAgentResponseBodyDataCodePackageInfo build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataCodePackageInfo self = new GetCustomAgentResponseBodyDataCodePackageInfo();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataCodePackageInfo setCrc64(String crc64) {
            this.crc64 = crc64;
            return this;
        }
        public String getCrc64() {
            return this.crc64;
        }

        public GetCustomAgentResponseBodyDataCodePackageInfo setEtag(String etag) {
            this.etag = etag;
            return this;
        }
        public String getEtag() {
            return this.etag;
        }

        public GetCustomAgentResponseBodyDataCodePackageInfo setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public GetCustomAgentResponseBodyDataCodePackageInfo setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public GetCustomAgentResponseBodyDataCodePackageInfo setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class GetCustomAgentResponseBodyDataCurrentImagePullNetwork extends TeaModel {
        /**
         * <p>Required when type is set to vpc. The vSwitch must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>Required when submitting pullNetwork, and verified by the backend. The default value for new creations is the public network, which is independent of the agent runtime network.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>Required when type is set to vpc. The vSwitch must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>Required when type is set to vpc. The associated account and region are verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetCustomAgentResponseBodyDataCurrentImagePullNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataCurrentImagePullNetwork self = new GetCustomAgentResponseBodyDataCurrentImagePullNetwork();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataCurrentImagePullNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetCustomAgentResponseBodyDataCurrentImagePullNetwork setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetCustomAgentResponseBodyDataCurrentImagePullNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public GetCustomAgentResponseBodyDataCurrentImagePullNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetCustomAgentResponseBodyDataCurrentImage extends TeaModel {
        /**
         * <p>The digest of the current effective image. If the latest submission has not taken effect or has failed, the value of the effective version is used. This field is empty if no effective version exists or the historical digest is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("digest")
        public String digest;

        /**
         * <p>The original image address for the custom source.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/team/agent:v1</p>
         */
        @NameInMap("image")
        public String image;

        /**
         * <p>The instance ID of the ACR source.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-example</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The namespace of the ACR source.</p>
         * 
         * <strong>example:</strong>
         * <p>team</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The dedicated pull network for the custom source.</p>
         */
        @NameInMap("pullNetwork")
        public GetCustomAgentResponseBodyDataCurrentImagePullNetwork pullNetwork;

        /**
         * <p>The repository name of the ACR source.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        @NameInMap("repo")
        public String repo;

        /**
         * <p>The certificate exception option for the custom source.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("skipTlsVerify")
        public Boolean skipTlsVerify;

        /**
         * <p>The image source type of the current effective version.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The tag of the ACR source.</p>
         * 
         * <strong>example:</strong>
         * <p>v1</p>
         */
        @NameInMap("tag")
        public String tag;

        /**
         * <p>The source username for the effective image.</p>
         * 
         * <strong>example:</strong>
         * <p>reader</p>
         */
        @NameInMap("username")
        public String username;

        public static GetCustomAgentResponseBodyDataCurrentImage build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataCurrentImage self = new GetCustomAgentResponseBodyDataCurrentImage();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataCurrentImage setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setPullNetwork(GetCustomAgentResponseBodyDataCurrentImagePullNetwork pullNetwork) {
            this.pullNetwork = pullNetwork;
            return this;
        }
        public GetCustomAgentResponseBodyDataCurrentImagePullNetwork getPullNetwork() {
            return this.pullNetwork;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setRepo(String repo) {
            this.repo = repo;
            return this;
        }
        public String getRepo() {
            return this.repo;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setSkipTlsVerify(Boolean skipTlsVerify) {
            this.skipTlsVerify = skipTlsVerify;
            return this;
        }
        public Boolean getSkipTlsVerify() {
            return this.skipTlsVerify;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public GetCustomAgentResponseBodyDataCurrentImage setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class GetCustomAgentResponseBodyDataCustomImagePullNetwork extends TeaModel {
        /**
         * <p>Required when type is set to vpc. The vSwitch must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>Required when submitting pullNetwork, and verified by the backend. The default value for new creations is the public network, which is independent of the agent runtime network.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>Required when type is set to vpc. The vSwitch must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>Required when type is set to vpc. The associated account and region are verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static GetCustomAgentResponseBodyDataCustomImagePullNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataCustomImagePullNetwork self = new GetCustomAgentResponseBodyDataCustomImagePullNetwork();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataCustomImagePullNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public GetCustomAgentResponseBodyDataCustomImagePullNetwork setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetCustomAgentResponseBodyDataCustomImagePullNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public GetCustomAgentResponseBodyDataCustomImagePullNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class GetCustomAgentResponseBodyDataCustomImage extends TeaModel {
        /**
         * <p>The latest saved source address, which may still be in preparation.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/team/agent:v1</p>
         */
        @NameInMap("image")
        public String image;

        /**
         * <p>The saved dedicated pull network.</p>
         */
        @NameInMap("pullNetwork")
        public GetCustomAgentResponseBodyDataCustomImagePullNetwork pullNetwork;

        /**
         * <p>The saved HTTPS certificate exception option.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("skipTlsVerify")
        public Boolean skipTlsVerify;

        /**
         * <p>The verified username for the source.</p>
         * 
         * <strong>example:</strong>
         * <p>reader</p>
         */
        @NameInMap("username")
        public String username;

        public static GetCustomAgentResponseBodyDataCustomImage build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataCustomImage self = new GetCustomAgentResponseBodyDataCustomImage();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataCustomImage setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public GetCustomAgentResponseBodyDataCustomImage setPullNetwork(GetCustomAgentResponseBodyDataCustomImagePullNetwork pullNetwork) {
            this.pullNetwork = pullNetwork;
            return this;
        }
        public GetCustomAgentResponseBodyDataCustomImagePullNetwork getPullNetwork() {
            return this.pullNetwork;
        }

        public GetCustomAgentResponseBodyDataCustomImage setSkipTlsVerify(Boolean skipTlsVerify) {
            this.skipTlsVerify = skipTlsVerify;
            return this;
        }
        public Boolean getSkipTlsVerify() {
            return this.skipTlsVerify;
        }

        public GetCustomAgentResponseBodyDataCustomImage setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class GetCustomAgentResponseBodyDataEnvironmentVariables extends TeaModel {
        /**
         * <p>The name of the environment variable.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>LOG_LEVEL</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The string value of the environment variable. Empty strings are allowed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>info</p>
         */
        @NameInMap("value")
        public String value;

        public static GetCustomAgentResponseBodyDataEnvironmentVariables build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataEnvironmentVariables self = new GetCustomAgentResponseBodyDataEnvironmentVariables();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataEnvironmentVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetCustomAgentResponseBodyDataEnvironmentVariables setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetCustomAgentResponseBodyDataEnvironment extends TeaModel {
        /**
         * <p>The list of environment variables in the latest submission.</p>
         */
        @NameInMap("variables")
        public java.util.List<GetCustomAgentResponseBodyDataEnvironmentVariables> variables;

        public static GetCustomAgentResponseBodyDataEnvironment build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataEnvironment self = new GetCustomAgentResponseBodyDataEnvironment();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataEnvironment setVariables(java.util.List<GetCustomAgentResponseBodyDataEnvironmentVariables> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.List<GetCustomAgentResponseBodyDataEnvironmentVariables> getVariables() {
            return this.variables;
        }

    }

    public static class GetCustomAgentResponseBodyDataHealthCheck extends TeaModel {
        /**
         * <p>This parameter does not take effect.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("healthyThreshold")
        @Deprecated
        public Integer healthyThreshold;

        /**
         * <p>The interval between two consecutive health checks, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("intervalSeconds")
        public Integer intervalSeconds;

        /**
         * <p>The Health Check Path.</p>
         * 
         * <strong>example:</strong>
         * <p>/healthz</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The port accessed for HTTP health checks.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        /**
         * <p>The timeout period for a single health check, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("timeoutSeconds")
        public Integer timeoutSeconds;

        /**
         * <p>The number of consecutive health check failures required to mark the agent as unhealthy.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("unhealthyThreshold")
        public Integer unhealthyThreshold;

        public static GetCustomAgentResponseBodyDataHealthCheck build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataHealthCheck self = new GetCustomAgentResponseBodyDataHealthCheck();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public GetCustomAgentResponseBodyDataHealthCheck setHealthyThreshold(Integer healthyThreshold) {
            this.healthyThreshold = healthyThreshold;
            return this;
        }
        public Integer getHealthyThreshold() {
            return this.healthyThreshold;
        }

        public GetCustomAgentResponseBodyDataHealthCheck setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public GetCustomAgentResponseBodyDataHealthCheck setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetCustomAgentResponseBodyDataHealthCheck setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public GetCustomAgentResponseBodyDataHealthCheck setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public GetCustomAgentResponseBodyDataHealthCheck setUnhealthyThreshold(Integer unhealthyThreshold) {
            this.unhealthyThreshold = unhealthyThreshold;
            return this;
        }
        public Integer getUnhealthyThreshold() {
            return this.unhealthyThreshold;
        }

    }

    public static class GetCustomAgentResponseBodyDataImagePreparation extends TeaModel {
        /**
         * <p>The phase of the current image preparation. Configuration acceptance does not mean successful deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>QUEUED</p>
         */
        @NameInMap("phase")
        public String phase;

        /**
         * <p>The task ID submitted from the console. This is not the RM operation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-example:1</p>
         */
        @NameInMap("preparationId")
        public String preparationId;

        public static GetCustomAgentResponseBodyDataImagePreparation build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataImagePreparation self = new GetCustomAgentResponseBodyDataImagePreparation();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataImagePreparation setPhase(String phase) {
            this.phase = phase;
            return this;
        }
        public String getPhase() {
            return this.phase;
        }

        public GetCustomAgentResponseBodyDataImagePreparation setPreparationId(String preparationId) {
            this.preparationId = preparationId;
            return this;
        }
        public String getPreparationId() {
            return this.preparationId;
        }

    }

    public static class GetCustomAgentResponseBodyDataLatestExecutionError extends TeaModel {
        /**
         * <p>The reason code for the wait or execution failure of the latest configuration. It is used to determine the subsequent processing method.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AgentExecutionFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The description of the reason why the latest configuration is waiting or failed to execute. Refer to the code and retryable fields to determine what to do next.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Agent execution failed. Check the configuration and resubmit</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Specifies whether automatic retry is performed. If true, you can query again later. If false, check and fix the configuration based on the reason, and then resubmit.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        public static GetCustomAgentResponseBodyDataLatestExecutionError build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataLatestExecutionError self = new GetCustomAgentResponseBodyDataLatestExecutionError();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataLatestExecutionError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetCustomAgentResponseBodyDataLatestExecutionError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetCustomAgentResponseBodyDataLatestExecutionError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

    }

    public static class GetCustomAgentResponseBodyDataLoggingSls extends TeaModel {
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

        public static GetCustomAgentResponseBodyDataLoggingSls build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataLoggingSls self = new GetCustomAgentResponseBodyDataLoggingSls();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataLoggingSls setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public GetCustomAgentResponseBodyDataLoggingSls setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

    }

    public static class GetCustomAgentResponseBodyDataLogging extends TeaModel {
        /**
         * <p>The Simple Log Service (SLS) log delivery destination.</p>
         */
        @NameInMap("sls")
        public GetCustomAgentResponseBodyDataLoggingSls sls;

        public static GetCustomAgentResponseBodyDataLogging build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataLogging self = new GetCustomAgentResponseBodyDataLogging();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataLogging setSls(GetCustomAgentResponseBodyDataLoggingSls sls) {
            this.sls = sls;
            return this;
        }
        public GetCustomAgentResponseBodyDataLoggingSls getSls() {
            return this.sls;
        }

    }

    public static class GetCustomAgentResponseBodyDataNetworkAccessInternet extends TeaModel {
        /**
         * <p>Specifies whether Internet access is allowed on the agent side. The actual access remains restricted by the workspace configuration.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetCustomAgentResponseBodyDataNetworkAccessInternet build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataNetworkAccessInternet self = new GetCustomAgentResponseBodyDataNetworkAccessInternet();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataNetworkAccessInternet setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetCustomAgentResponseBodyDataNetworkAccessVpc extends TeaModel {
        /**
         * <p>Specifies whether access to the user VPC configured for the workspace is allowed on the agent side. The actual access remains restricted by the workspace configuration.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetCustomAgentResponseBodyDataNetworkAccessVpc build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataNetworkAccessVpc self = new GetCustomAgentResponseBodyDataNetworkAccessVpc();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataNetworkAccessVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetCustomAgentResponseBodyDataNetwork extends TeaModel {
        /**
         * <p>The Internet access configuration of the agent. If this item is not configured, Internet access is allowed on the agent side but remains restricted by the workspace configuration.</p>
         */
        @NameInMap("accessInternet")
        public GetCustomAgentResponseBodyDataNetworkAccessInternet accessInternet;

        /**
         * <p>The user VPC access configuration of the agent. If this item is not configured, VPC access is allowed on the agent side but remains restricted by the workspace configuration.</p>
         */
        @NameInMap("accessVpc")
        public GetCustomAgentResponseBodyDataNetworkAccessVpc accessVpc;

        public static GetCustomAgentResponseBodyDataNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataNetwork self = new GetCustomAgentResponseBodyDataNetwork();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataNetwork setAccessInternet(GetCustomAgentResponseBodyDataNetworkAccessInternet accessInternet) {
            this.accessInternet = accessInternet;
            return this;
        }
        public GetCustomAgentResponseBodyDataNetworkAccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        public GetCustomAgentResponseBodyDataNetwork setAccessVpc(GetCustomAgentResponseBodyDataNetworkAccessVpc accessVpc) {
            this.accessVpc = accessVpc;
            return this;
        }
        public GetCustomAgentResponseBodyDataNetworkAccessVpc getAccessVpc() {
            return this.accessVpc;
        }

    }

    public static class GetCustomAgentResponseBodyDataObservability extends TeaModel {
        /**
         * <p>Specifies whether agent observability is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetCustomAgentResponseBodyDataObservability build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataObservability self = new GetCustomAgentResponseBodyDataObservability();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataObservability setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetCustomAgentResponseBodyDataOssMounts extends TeaModel {
        /**
         * <p>The name of the mounted OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-data</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overrides, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/oss/train</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The non-empty relative directory prefix in the currently configured bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>datasets/train</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether the mount is read-only. A value of true indicates read-only. A value of false indicates read and write.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static GetCustomAgentResponseBodyDataOssMounts build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataOssMounts self = new GetCustomAgentResponseBodyDataOssMounts();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataOssMounts setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public GetCustomAgentResponseBodyDataOssMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public GetCustomAgentResponseBodyDataOssMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetCustomAgentResponseBodyDataOssMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class GetCustomAgentResponseBodyDataProtocolPaths extends TeaModel {
        /**
         * <p>The usage description of the current API path.</p>
         * 
         * <strong>example:</strong>
         * <p>AG-UI conversation API</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The API path corresponding to the current protocol.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>/agui</p>
         */
        @NameInMap("name")
        public String name;

        public static GetCustomAgentResponseBodyDataProtocolPaths build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataProtocolPaths self = new GetCustomAgentResponseBodyDataProtocolPaths();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataProtocolPaths setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetCustomAgentResponseBodyDataProtocolPaths setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetCustomAgentResponseBodyDataProtocol extends TeaModel {
        /**
         * <p>The request header configuration for the current protocol, where the key is the name and the value is a string.</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The list of API paths corresponding to the current protocol.</p>
         */
        @NameInMap("paths")
        public java.util.List<GetCustomAgentResponseBodyDataProtocolPaths> paths;

        /**
         * <p>The invoke protocol type. Valid values:</p>
         * <ul>
         * <li>agui: AG-UI protocol</li>
         * <li>openai-chat-completion: OpenAI Chat Completions compatible protocol</li>
         * <li>custom: custom protocol</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agui</p>
         */
        @NameInMap("type")
        public String type;

        public static GetCustomAgentResponseBodyDataProtocol build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataProtocol self = new GetCustomAgentResponseBodyDataProtocol();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataProtocol setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public GetCustomAgentResponseBodyDataProtocol setPaths(java.util.List<GetCustomAgentResponseBodyDataProtocolPaths> paths) {
            this.paths = paths;
            return this;
        }
        public java.util.List<GetCustomAgentResponseBodyDataProtocolPaths> getPaths() {
            return this.paths;
        }

        public GetCustomAgentResponseBodyDataProtocol setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetCustomAgentResponseBodyDataRuntimeCompute extends TeaModel {
        /**
         * <p>The compute specification. INTERACTIVE: 1 vCPU and 2 GiB of memory. STANDARD: 2 vCPUs and 4 GiB of memory. HEAVY: 4 vCPUs and 8 GiB of memory.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("computeClass")
        public String computeClass;

        public static GetCustomAgentResponseBodyDataRuntimeCompute build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataRuntimeCompute self = new GetCustomAgentResponseBodyDataRuntimeCompute();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataRuntimeCompute setComputeClass(String computeClass) {
            this.computeClass = computeClass;
            return this;
        }
        public String getComputeClass() {
            return this.computeClass;
        }

    }

    public static class GetCustomAgentResponseBodyDataRuntimeHpa extends TeaModel {
        /**
         * <p>Indicates whether elastic scaling is enabled in the current configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The maximum number of concurrent sessions per instance in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxConcurrentSessionsPerSandbox")
        public Integer maxConcurrentSessionsPerSandbox;

        /**
         * <p>The maximum number of instances in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("maxSandboxCount")
        public Integer maxSandboxCount;

        /**
         * <p>The minimum number of instances in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("minSandboxCount")
        public Integer minSandboxCount;

        /**
         * <p>The maximum idle time for a session in the current configuration, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("sessionTtlSeconds")
        public Integer sessionTtlSeconds;

        public static GetCustomAgentResponseBodyDataRuntimeHpa build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataRuntimeHpa self = new GetCustomAgentResponseBodyDataRuntimeHpa();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataRuntimeHpa setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetCustomAgentResponseBodyDataRuntimeHpa setMaxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
            this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
            return this;
        }
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        public GetCustomAgentResponseBodyDataRuntimeHpa setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public GetCustomAgentResponseBodyDataRuntimeHpa setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public GetCustomAgentResponseBodyDataRuntimeHpa setSessionTtlSeconds(Integer sessionTtlSeconds) {
            this.sessionTtlSeconds = sessionTtlSeconds;
            return this;
        }
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

    }

    public static class GetCustomAgentResponseBodyDataRuntimeSessionPolicy extends TeaModel {
        /**
         * <p>The name of the HTTP request header used by the session policy. This parameter applies to ISOLATED_HEADER_FIELD.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Session-Id</p>
         */
        @NameInMap("headerName")
        public String headerName;

        /**
         * <p>The session policy type. AFFINITY: session affinity. ISOLATED_HEADER_FIELD: associates sessions by using the request header specified in headerName. ISOLATED_COOKIE is not recommended. The compatible value DISABLED in a request is returned as AFFINITY.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AFFINITY</p>
         */
        @NameInMap("type")
        public String type;

        public static GetCustomAgentResponseBodyDataRuntimeSessionPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataRuntimeSessionPolicy self = new GetCustomAgentResponseBodyDataRuntimeSessionPolicy();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataRuntimeSessionPolicy setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

        public GetCustomAgentResponseBodyDataRuntimeSessionPolicy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetCustomAgentResponseBodyDataRuntime extends TeaModel {
        /**
         * <p>The compute resource configuration of the agent runtime instance.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("compute")
        public GetCustomAgentResponseBodyDataRuntimeCompute compute;

        /**
         * <p>The elastic policy configuration of the agent.</p>
         */
        @NameInMap("hpa")
        public GetCustomAgentResponseBodyDataRuntimeHpa hpa;

        /**
         * <p>The session policy configuration of the agent.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("sessionPolicy")
        public GetCustomAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy;

        public static GetCustomAgentResponseBodyDataRuntime build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyDataRuntime self = new GetCustomAgentResponseBodyDataRuntime();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyDataRuntime setCompute(GetCustomAgentResponseBodyDataRuntimeCompute compute) {
            this.compute = compute;
            return this;
        }
        public GetCustomAgentResponseBodyDataRuntimeCompute getCompute() {
            return this.compute;
        }

        public GetCustomAgentResponseBodyDataRuntime setHpa(GetCustomAgentResponseBodyDataRuntimeHpa hpa) {
            this.hpa = hpa;
            return this;
        }
        public GetCustomAgentResponseBodyDataRuntimeHpa getHpa() {
            return this.hpa;
        }

        public GetCustomAgentResponseBodyDataRuntime setSessionPolicy(GetCustomAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }
        public GetCustomAgentResponseBodyDataRuntimeSessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

    }

    public static class GetCustomAgentResponseBodyData extends TeaModel {
        /**
         * <p>The inbound access method.</p>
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
         * <p>The unique identifier of the custom code or image agent. You can obtain this ID from the response of CreateCustomAgent or ListCustomAgents.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-550e8400e29b41d4a716446655440000</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The NAS storage mount configuration. Currently, the AgenticFS type is supported, which is used to mount file directories in access points to agent runtime instances. This is the latest submitted NAS mount.</p>
         */
        @NameInMap("agenticFsMounts")
        public java.util.List<GetCustomAgentResponseBodyDataAgenticFsMounts> agenticFsMounts;

        /**
         * <p>The latest submitted deployment artifact configuration, including the service listening port and ACR container image. Refer to latestVersionStatus to determine whether it has taken effect.</p>
         */
        @NameInMap("artifact")
        public GetCustomAgentResponseBodyDataArtifact artifact;

        /**
         * <p>The currently saved code package information.</p>
         */
        @NameInMap("codePackageInfo")
        public GetCustomAgentResponseBodyDataCodePackageInfo codePackageInfo;

        /**
         * <p>The creation method of the agent. For custom code or image agents, CUSTOM is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM</p>
         */
        @NameInMap("createMode")
        public String createMode;

        /**
         * <p>The time when the agent was created. The time is in ISO 8601 format. A trailing Z indicates the UTC time zone. Fractional seconds may be included.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-10T06:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The image source snapshot of the current effective configuration version. This field is null before the initial configuration takes effect and does not represent the health status.</p>
         */
        @NameInMap("currentImage")
        public GetCustomAgentResponseBodyDataCurrentImage currentImage;

        /**
         * <p>The recently saved source and the verified username for the source. The source may be in preparation or failed. The password is not returned.</p>
         */
        @NameInMap("customImage")
        public GetCustomAgentResponseBodyDataCustomImage customImage;

        /**
         * <p>The deployment method of the agent. For custom code or image agents deployed and managed by the platform, MANAGED is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>MANAGED</p>
         */
        @NameInMap("deployType")
        public String deployType;

        /**
         * <p>The description of the agent&quot;s purpose.</p>
         * 
         * <strong>example:</strong>
         * <p>Custom agent that provides conversation services</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The effective configuration version.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("effectiveSpecVersion")
        public Long effectiveSpecVersion;

        /**
         * <p>The environment variable configuration for the agent process.</p>
         */
        @NameInMap("environment")
        public GetCustomAgentResponseBodyDataEnvironment environment;

        /**
         * <p>The HTTP health check configuration of the agent. This field is empty if not configured.</p>
         */
        @NameInMap("healthCheck")
        public GetCustomAgentResponseBodyDataHealthCheck healthCheck;

        /**
         * <p>The ID of the currently associated image cache.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>img-example</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("imageCacheId")
        public String imageCacheId;

        /**
         * <p>The current associated image preparation task. The phase indicates the acceptance status. To query real-time progress, call the preparation interface. A standard save operation does not create an image preparation task.</p>
         */
        @NameInMap("imagePreparation")
        public GetCustomAgentResponseBodyDataImagePreparation imagePreparation;

        /**
         * <p>The wait or execution error of the latest configured version. This is returned only when the version is waiting for retry or fails to execute.</p>
         */
        @NameInMap("latestExecutionError")
        public GetCustomAgentResponseBodyDataLatestExecutionError latestExecutionError;

        /**
         * <p>The latest configuration version number. Updates with the same configuration may retain the original version number. This field does not indicate that the configuration has taken effect.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("latestSpecVersion")
        public Long latestSpecVersion;

        /**
         * <p>The execution status corresponding to latestSpecVersion. pending: waiting for execution. processing: executing. waiting_retry: waiting for retry. succeeded: execution succeeded. failed: execution failed. superseded: superseded by a subsequent version.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("latestVersionStatus")
        public String latestVersionStatus;

        /**
         * <p>The log delivery configuration from the latest submission.</p>
         */
        @NameInMap("logging")
        public GetCustomAgentResponseBodyDataLogging logging;

        /**
         * <p>The name of the custom code or image agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-custom-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network access configuration of the agent. The actual access scope is also restricted by the workspace network configuration.</p>
         */
        @NameInMap("network")
        public GetCustomAgentResponseBodyDataNetwork network;

        /**
         * <p>The observability configuration for the high-code agent.</p>
         */
        @NameInMap("observability")
        public GetCustomAgentResponseBodyDataObservability observability;

        /**
         * <p>The latest submitted list of OSS directory mounts.</p>
         */
        @NameInMap("ossMounts")
        public java.util.List<GetCustomAgentResponseBodyDataOssMounts> ossMounts;

        /**
         * <p>The list of invocation protocol configurations for the agent.</p>
         */
        @NameInMap("protocol")
        public java.util.List<GetCustomAgentResponseBodyDataProtocol> protocol;

        /**
         * <p>The region ID of the workspace to which the agent belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The ARN of the RAM role used when the agent accesses user cloud resources.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/agentcore-runtime-role</p>
         */
        @NameInMap("roleArn")
        public String roleArn;

        /**
         * <p>The latest submitted runtime configuration, including the compute specifications, session policy, and elastic policy.</p>
         */
        @NameInMap("runtime")
        public GetCustomAgentResponseBodyDataRuntime runtime;

        /**
         * <p>The count of running instances by phase. Keys include PENDING (creating or initializing), RUNNING (running), HIBERNATING (hibernating), HIBERNATED (hibernated), RESUMING (resuming), TERMINATING (terminating), and FAILED (failed). Only phases that actually occur are returned. Missing keys are treated as 0.</p>
         */
        @NameInMap("sandboxPhaseCounts")
        public java.util.Map<String, Long> sandboxPhaseCounts;

        /**
         * <p>The overall status of the agent. Creating: creating. Running: running. Failed: failed. Updating: updating. Deleting: deleting. Deleted: deleted. To check the execution progress of the latest configuration, query latestVersionStatus.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The time when the agent was last updated. The time is in ISO 8601 format. A trailing Z indicates the UTC time zone. Fractional seconds may be included.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-10T06:05:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The image cache switch.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("useImageCache")
        public Boolean useImageCache;

        /**
         * <p>The ID of the workspace to which the custom code or image agent belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-a1b2c3d4e5f6</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        /**
         * <p>The accepted high-code agent configuration. A value of true indicates that workspace storage mounting is enabled. A value of false indicates that it is disabled. If this field is omitted during creation or missing in the historical configuration, the default value is false. The actual mount for each endpoint takes effect based on its deployed version.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("workspaceStorageMountEnabled")
        public Boolean workspaceStorageMountEnabled;

        public static GetCustomAgentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetCustomAgentResponseBodyData self = new GetCustomAgentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetCustomAgentResponseBodyData setAccessMode(String accessMode) {
            this.accessMode = accessMode;
            return this;
        }
        public String getAccessMode() {
            return this.accessMode;
        }

        public GetCustomAgentResponseBodyData setAccessScope(String accessScope) {
            this.accessScope = accessScope;
            return this;
        }
        public String getAccessScope() {
            return this.accessScope;
        }

        public GetCustomAgentResponseBodyData setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public GetCustomAgentResponseBodyData setAgenticFsMounts(java.util.List<GetCustomAgentResponseBodyDataAgenticFsMounts> agenticFsMounts) {
            this.agenticFsMounts = agenticFsMounts;
            return this;
        }
        public java.util.List<GetCustomAgentResponseBodyDataAgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        public GetCustomAgentResponseBodyData setArtifact(GetCustomAgentResponseBodyDataArtifact artifact) {
            this.artifact = artifact;
            return this;
        }
        public GetCustomAgentResponseBodyDataArtifact getArtifact() {
            return this.artifact;
        }

        public GetCustomAgentResponseBodyData setCodePackageInfo(GetCustomAgentResponseBodyDataCodePackageInfo codePackageInfo) {
            this.codePackageInfo = codePackageInfo;
            return this;
        }
        public GetCustomAgentResponseBodyDataCodePackageInfo getCodePackageInfo() {
            return this.codePackageInfo;
        }

        public GetCustomAgentResponseBodyData setCreateMode(String createMode) {
            this.createMode = createMode;
            return this;
        }
        public String getCreateMode() {
            return this.createMode;
        }

        public GetCustomAgentResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetCustomAgentResponseBodyData setCurrentImage(GetCustomAgentResponseBodyDataCurrentImage currentImage) {
            this.currentImage = currentImage;
            return this;
        }
        public GetCustomAgentResponseBodyDataCurrentImage getCurrentImage() {
            return this.currentImage;
        }

        public GetCustomAgentResponseBodyData setCustomImage(GetCustomAgentResponseBodyDataCustomImage customImage) {
            this.customImage = customImage;
            return this;
        }
        public GetCustomAgentResponseBodyDataCustomImage getCustomImage() {
            return this.customImage;
        }

        public GetCustomAgentResponseBodyData setDeployType(String deployType) {
            this.deployType = deployType;
            return this;
        }
        public String getDeployType() {
            return this.deployType;
        }

        public GetCustomAgentResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetCustomAgentResponseBodyData setEffectiveSpecVersion(Long effectiveSpecVersion) {
            this.effectiveSpecVersion = effectiveSpecVersion;
            return this;
        }
        public Long getEffectiveSpecVersion() {
            return this.effectiveSpecVersion;
        }

        public GetCustomAgentResponseBodyData setEnvironment(GetCustomAgentResponseBodyDataEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public GetCustomAgentResponseBodyDataEnvironment getEnvironment() {
            return this.environment;
        }

        public GetCustomAgentResponseBodyData setHealthCheck(GetCustomAgentResponseBodyDataHealthCheck healthCheck) {
            this.healthCheck = healthCheck;
            return this;
        }
        public GetCustomAgentResponseBodyDataHealthCheck getHealthCheck() {
            return this.healthCheck;
        }

        public GetCustomAgentResponseBodyData setImageCacheId(String imageCacheId) {
            this.imageCacheId = imageCacheId;
            return this;
        }
        public String getImageCacheId() {
            return this.imageCacheId;
        }

        public GetCustomAgentResponseBodyData setImagePreparation(GetCustomAgentResponseBodyDataImagePreparation imagePreparation) {
            this.imagePreparation = imagePreparation;
            return this;
        }
        public GetCustomAgentResponseBodyDataImagePreparation getImagePreparation() {
            return this.imagePreparation;
        }

        public GetCustomAgentResponseBodyData setLatestExecutionError(GetCustomAgentResponseBodyDataLatestExecutionError latestExecutionError) {
            this.latestExecutionError = latestExecutionError;
            return this;
        }
        public GetCustomAgentResponseBodyDataLatestExecutionError getLatestExecutionError() {
            return this.latestExecutionError;
        }

        public GetCustomAgentResponseBodyData setLatestSpecVersion(Long latestSpecVersion) {
            this.latestSpecVersion = latestSpecVersion;
            return this;
        }
        public Long getLatestSpecVersion() {
            return this.latestSpecVersion;
        }

        public GetCustomAgentResponseBodyData setLatestVersionStatus(String latestVersionStatus) {
            this.latestVersionStatus = latestVersionStatus;
            return this;
        }
        public String getLatestVersionStatus() {
            return this.latestVersionStatus;
        }

        public GetCustomAgentResponseBodyData setLogging(GetCustomAgentResponseBodyDataLogging logging) {
            this.logging = logging;
            return this;
        }
        public GetCustomAgentResponseBodyDataLogging getLogging() {
            return this.logging;
        }

        public GetCustomAgentResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetCustomAgentResponseBodyData setNetwork(GetCustomAgentResponseBodyDataNetwork network) {
            this.network = network;
            return this;
        }
        public GetCustomAgentResponseBodyDataNetwork getNetwork() {
            return this.network;
        }

        public GetCustomAgentResponseBodyData setObservability(GetCustomAgentResponseBodyDataObservability observability) {
            this.observability = observability;
            return this;
        }
        public GetCustomAgentResponseBodyDataObservability getObservability() {
            return this.observability;
        }

        public GetCustomAgentResponseBodyData setOssMounts(java.util.List<GetCustomAgentResponseBodyDataOssMounts> ossMounts) {
            this.ossMounts = ossMounts;
            return this;
        }
        public java.util.List<GetCustomAgentResponseBodyDataOssMounts> getOssMounts() {
            return this.ossMounts;
        }

        public GetCustomAgentResponseBodyData setProtocol(java.util.List<GetCustomAgentResponseBodyDataProtocol> protocol) {
            this.protocol = protocol;
            return this;
        }
        public java.util.List<GetCustomAgentResponseBodyDataProtocol> getProtocol() {
            return this.protocol;
        }

        public GetCustomAgentResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetCustomAgentResponseBodyData setRoleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }
        public String getRoleArn() {
            return this.roleArn;
        }

        public GetCustomAgentResponseBodyData setRuntime(GetCustomAgentResponseBodyDataRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public GetCustomAgentResponseBodyDataRuntime getRuntime() {
            return this.runtime;
        }

        public GetCustomAgentResponseBodyData setSandboxPhaseCounts(java.util.Map<String, Long> sandboxPhaseCounts) {
            this.sandboxPhaseCounts = sandboxPhaseCounts;
            return this;
        }
        public java.util.Map<String, Long> getSandboxPhaseCounts() {
            return this.sandboxPhaseCounts;
        }

        public GetCustomAgentResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetCustomAgentResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetCustomAgentResponseBodyData setUseImageCache(Boolean useImageCache) {
            this.useImageCache = useImageCache;
            return this;
        }
        public Boolean getUseImageCache() {
            return this.useImageCache;
        }

        public GetCustomAgentResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public GetCustomAgentResponseBodyData setWorkspaceStorageMountEnabled(Boolean workspaceStorageMountEnabled) {
            this.workspaceStorageMountEnabled = workspaceStorageMountEnabled;
            return this;
        }
        public Boolean getWorkspaceStorageMountEnabled() {
            return this.workspaceStorageMountEnabled;
        }

    }

}
