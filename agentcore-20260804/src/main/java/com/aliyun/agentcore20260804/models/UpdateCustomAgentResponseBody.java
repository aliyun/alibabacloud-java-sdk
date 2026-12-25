// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateCustomAgentResponseBody extends TeaModel {
    /**
     * <p>The result code of the request. The value is SUCCESS when the request succeeds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The latest submitted configuration and status of the custom code or image agent. A successful response indicates that the request is accepted, but the configuration may not have taken effect.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public UpdateCustomAgentResponseBodyData data;

    /**
     * <p>The HTTP status code of the request. The value is 200 when the request succeeds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message that describes the processing result of the request. The value is success when the request succeeds.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request.</p>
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

    public static UpdateCustomAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateCustomAgentResponseBody self = new UpdateCustomAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateCustomAgentResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateCustomAgentResponseBody setData(UpdateCustomAgentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateCustomAgentResponseBodyData getData() {
        return this.data;
    }

    public UpdateCustomAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateCustomAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateCustomAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateCustomAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateCustomAgentResponseBodyDataAgenticFsMounts extends TeaModel {
        /**
         * <p>The ID of the NAS access point. It is optional and provided in pairs with fileSystemId. It must correspond to the server and is used for form population and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0</p>
         */
        @NameInMap("accessPointId")
        public String accessPointId;

        /**
         * <p>The ID of the NAS file system. It is optional and provided in pairs with accessPointId. It must correspond to the server and is used for form population and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789</p>
         */
        @NameInMap("fileSystemId")
        public String fileSystemId;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overrides, and must avoid platform reserved directories.</p>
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
         * <p>Indicates whether the mount is read-only. A value of true indicates read-only. A value of false indicates read and write.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The domain name of the AgenticFS access point used for the mount.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("server")
        public String server;

        public static UpdateCustomAgentResponseBodyDataAgenticFsMounts build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataAgenticFsMounts self = new UpdateCustomAgentResponseBodyDataAgenticFsMounts();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataAgenticFsMounts setAccessPointId(String accessPointId) {
            this.accessPointId = accessPointId;
            return this;
        }
        public String getAccessPointId() {
            return this.accessPointId;
        }

        public UpdateCustomAgentResponseBodyDataAgenticFsMounts setFileSystemId(String fileSystemId) {
            this.fileSystemId = fileSystemId;
            return this;
        }
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        public UpdateCustomAgentResponseBodyDataAgenticFsMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public UpdateCustomAgentResponseBodyDataAgenticFsMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateCustomAgentResponseBodyDataAgenticFsMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public UpdateCustomAgentResponseBodyDataAgenticFsMounts setServer(String server) {
            this.server = server;
            return this;
        }
        public String getServer() {
            return this.server;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataArtifactCode extends TeaModel {
        /**
         * <p>The startup command of the code package. This parameter is required in code package mode. The working directory is the root directory of the extracted code, which is /code. Example: python main.py. Quotes and escape characters are supported. Environment variables, pipes, and logical operations are not automatically expanded. For complex commands, use scripts within the package.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python main.py</p>
         */
        @NameInMap("entrypoint")
        public String entrypoint;

        /**
         * <p>The code runtime environment identifier of the currently saved configuration. The runtime image uses a saved snapshot. Adding a new version to the catalog does not automatically change the existing configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>python3.12</p>
         */
        @NameInMap("languageRuntime")
        public String languageRuntime;

        /**
         * <p>The oss:// address of the platform-fixed code package referenced by the currently saved configuration. This address does not include the signature parameters of the source HTTPS link. You can use it to reuse an existing code package. To download the content, call GetAgentCodePackageDownloadUrl.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://agentcore-platform-example/code-packages/workspaces/ws-a1b2c3d4e5f6/550e8400-e29b-41d4-a716-446655440000/package.zip</p>
         */
        @NameInMap("sourceUri")
        public String sourceUri;

        public static UpdateCustomAgentResponseBodyDataArtifactCode build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataArtifactCode self = new UpdateCustomAgentResponseBodyDataArtifactCode();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataArtifactCode setEntrypoint(String entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public String getEntrypoint() {
            return this.entrypoint;
        }

        public UpdateCustomAgentResponseBodyDataArtifactCode setLanguageRuntime(String languageRuntime) {
            this.languageRuntime = languageRuntime;
            return this;
        }
        public String getLanguageRuntime() {
            return this.languageRuntime;
        }

        public UpdateCustomAgentResponseBodyDataArtifactCode setSourceUri(String sourceUri) {
            this.sourceUri = sourceUri;
            return this;
        }
        public String getSourceUri() {
            return this.sourceUri;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataArtifactContainer extends TeaModel {
        /**
         * <p>The account to which the ACR image belongs. By default, this parameter is processed as current. For cross-account access, use other.</p>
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
         * <p>The original image address for cross-account ACR. This parameter is required when you explicitly submit the source. Specify the address in the registry/namespace/repo:tag or registry/namespace/repo@sha256:&lt;64-character lowercase hexadecimal&gt; format, and omit the protocol prefix. Both address formats support direct pull and caching.</p>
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
         * <p>The instance name in the current workspace mapping. This field is empty if the mapping is missing.</p>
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
         * <p>The ARN of the pull role in the current workspace mapping. A new value is returned after the role is changed. This field is empty if the mapping is missing.</p>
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
         * <p>The resolved digest of the latest saved agent version. For tag sources, the digest resolved at submission is returned. For digest sources, the digest specified at submission is returned. The existence of the image is subject to the actual pull or cache task result. This field is empty if historical versions lack a digest.</p>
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
         * <p>The type of the image source. A value of acr indicates an ACR image. A value of custom indicates a custom image source. For the configuration of the corresponding source, see the descriptions of artifact.container and customImage.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acr</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateCustomAgentResponseBodyDataArtifactContainer build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataArtifactContainer self = new UpdateCustomAgentResponseBodyDataArtifactContainer();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setAccountType(String accountType) {
            this.accountType = accountType;
            return this;
        }
        public String getAccountType() {
            return this.accountType;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setEntrypoint(String entrypoint) {
            this.entrypoint = entrypoint;
            return this;
        }
        public String getEntrypoint() {
            return this.entrypoint;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setPullRoleArn(String pullRoleArn) {
            this.pullRoleArn = pullRoleArn;
            return this;
        }
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setRepo(String repo) {
            this.repo = repo;
            return this;
        }
        public String getRepo() {
            return this.repo;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setResolvedDigest(String resolvedDigest) {
            this.resolvedDigest = resolvedDigest;
            return this;
        }
        public String getResolvedDigest() {
            return this.resolvedDigest;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public UpdateCustomAgentResponseBodyDataArtifactContainer setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataArtifact extends TeaModel {
        /**
         * <p>The code package deployment configuration. This field is mutually exclusive with container. The code package uses the ZIP or TAR.GZ format. Dependencies are packaged by the user. The platform does not install dependencies or build online.</p>
         */
        @NameInMap("code")
        public UpdateCustomAgentResponseBodyDataArtifactCode code;

        /**
         * <p>The latest submitted ACR container image configuration.</p>
         */
        @NameInMap("container")
        public UpdateCustomAgentResponseBodyDataArtifactContainer container;

        /**
         * <p>The TCP port listened on by the agent service.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8080</p>
         */
        @NameInMap("port")
        public Integer port;

        public static UpdateCustomAgentResponseBodyDataArtifact build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataArtifact self = new UpdateCustomAgentResponseBodyDataArtifact();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataArtifact setCode(UpdateCustomAgentResponseBodyDataArtifactCode code) {
            this.code = code;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataArtifactCode getCode() {
            return this.code;
        }

        public UpdateCustomAgentResponseBodyDataArtifact setContainer(UpdateCustomAgentResponseBodyDataArtifactContainer container) {
            this.container = container;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataArtifactContainer getContainer() {
            return this.container;
        }

        public UpdateCustomAgentResponseBodyDataArtifact setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataCodePackageInfo extends TeaModel {
        /**
         * <p>The CRC64 value of the code package object.</p>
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
         * <p>The original code package file name.</p>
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

        public static UpdateCustomAgentResponseBodyDataCodePackageInfo build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataCodePackageInfo self = new UpdateCustomAgentResponseBodyDataCodePackageInfo();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataCodePackageInfo setCrc64(String crc64) {
            this.crc64 = crc64;
            return this;
        }
        public String getCrc64() {
            return this.crc64;
        }

        public UpdateCustomAgentResponseBodyDataCodePackageInfo setEtag(String etag) {
            this.etag = etag;
            return this;
        }
        public String getEtag() {
            return this.etag;
        }

        public UpdateCustomAgentResponseBodyDataCodePackageInfo setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public UpdateCustomAgentResponseBodyDataCodePackageInfo setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public UpdateCustomAgentResponseBodyDataCodePackageInfo setFormat(String format) {
            this.format = format;
            return this;
        }
        public String getFormat() {
            return this.format;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork extends TeaModel {
        /**
         * <p>Required when type=vpc. It must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>Required when submitting pullNetwork and verified by the backend. The default is the public network for new creations. It is independent of the agent runtime network.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>Required when type=vpc. It must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>Required when type=vpc. The associated account and region are verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork self = new UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataCurrentImage extends TeaModel {
        /**
         * <p>The digest of the current active image. If the latest submission has not taken effect or has failed, the value of the active version is used. This field is empty if no active version exists or the historical digest is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa</p>
         */
        @NameInMap("digest")
        public String digest;

        /**
         * <p>The original image address of the custom source.</p>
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
         * <p>The dedicated pull network of the custom source.</p>
         */
        @NameInMap("pullNetwork")
        public UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork pullNetwork;

        /**
         * <p>The repository name of the ACR source.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        @NameInMap("repo")
        public String repo;

        /**
         * <p>The certificate exception option of the custom source.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("skipTlsVerify")
        public Boolean skipTlsVerify;

        /**
         * <p>The image source type of the current active version.</p>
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
         * <p>The source username of the valid image.</p>
         * 
         * <strong>example:</strong>
         * <p>reader</p>
         */
        @NameInMap("username")
        public String username;

        public static UpdateCustomAgentResponseBodyDataCurrentImage build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataCurrentImage self = new UpdateCustomAgentResponseBodyDataCurrentImage();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setPullNetwork(UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork pullNetwork) {
            this.pullNetwork = pullNetwork;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataCurrentImagePullNetwork getPullNetwork() {
            return this.pullNetwork;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setRepo(String repo) {
            this.repo = repo;
            return this;
        }
        public String getRepo() {
            return this.repo;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setSkipTlsVerify(Boolean skipTlsVerify) {
            this.skipTlsVerify = skipTlsVerify;
            return this;
        }
        public Boolean getSkipTlsVerify() {
            return this.skipTlsVerify;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setTag(String tag) {
            this.tag = tag;
            return this;
        }
        public String getTag() {
            return this.tag;
        }

        public UpdateCustomAgentResponseBodyDataCurrentImage setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataCustomImagePullNetwork extends TeaModel {
        /**
         * <p>Required when type=vpc. It must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-example</p>
         */
        @NameInMap("securityGroupId")
        public String securityGroupId;

        /**
         * <p>Required when submitting pullNetwork and verified by the backend. The default is the public network for new creations. It is independent of the agent runtime network.</p>
         * 
         * <strong>example:</strong>
         * <p>public</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>Required when type=vpc. It must belong to the selected VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>vsw-example</p>
         */
        @NameInMap("vSwitchId")
        public String vSwitchId;

        /**
         * <p>Required when type=vpc. The associated account and region are verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-example</p>
         */
        @NameInMap("vpcId")
        public String vpcId;

        public static UpdateCustomAgentResponseBodyDataCustomImagePullNetwork build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataCustomImagePullNetwork self = new UpdateCustomAgentResponseBodyDataCustomImagePullNetwork();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataCustomImagePullNetwork setSecurityGroupId(String securityGroupId) {
            this.securityGroupId = securityGroupId;
            return this;
        }
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        public UpdateCustomAgentResponseBodyDataCustomImagePullNetwork setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateCustomAgentResponseBodyDataCustomImagePullNetwork setVSwitchId(String vSwitchId) {
            this.vSwitchId = vSwitchId;
            return this;
        }
        public String getVSwitchId() {
            return this.vSwitchId;
        }

        public UpdateCustomAgentResponseBodyDataCustomImagePullNetwork setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataCustomImage extends TeaModel {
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
        public UpdateCustomAgentResponseBodyDataCustomImagePullNetwork pullNetwork;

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

        public static UpdateCustomAgentResponseBodyDataCustomImage build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataCustomImage self = new UpdateCustomAgentResponseBodyDataCustomImage();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataCustomImage setImage(String image) {
            this.image = image;
            return this;
        }
        public String getImage() {
            return this.image;
        }

        public UpdateCustomAgentResponseBodyDataCustomImage setPullNetwork(UpdateCustomAgentResponseBodyDataCustomImagePullNetwork pullNetwork) {
            this.pullNetwork = pullNetwork;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataCustomImagePullNetwork getPullNetwork() {
            return this.pullNetwork;
        }

        public UpdateCustomAgentResponseBodyDataCustomImage setSkipTlsVerify(Boolean skipTlsVerify) {
            this.skipTlsVerify = skipTlsVerify;
            return this;
        }
        public Boolean getSkipTlsVerify() {
            return this.skipTlsVerify;
        }

        public UpdateCustomAgentResponseBodyDataCustomImage setUsername(String username) {
            this.username = username;
            return this;
        }
        public String getUsername() {
            return this.username;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataEnvironmentVariables extends TeaModel {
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

        public static UpdateCustomAgentResponseBodyDataEnvironmentVariables build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataEnvironmentVariables self = new UpdateCustomAgentResponseBodyDataEnvironmentVariables();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataEnvironmentVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateCustomAgentResponseBodyDataEnvironmentVariables setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataEnvironment extends TeaModel {
        /**
         * <p>The list of environment variables in the latest submission.</p>
         */
        @NameInMap("variables")
        public java.util.List<UpdateCustomAgentResponseBodyDataEnvironmentVariables> variables;

        public static UpdateCustomAgentResponseBodyDataEnvironment build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataEnvironment self = new UpdateCustomAgentResponseBodyDataEnvironment();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataEnvironment setVariables(java.util.List<UpdateCustomAgentResponseBodyDataEnvironmentVariables> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.List<UpdateCustomAgentResponseBodyDataEnvironmentVariables> getVariables() {
            return this.variables;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataHealthCheck extends TeaModel {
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
         * <p>The interval between two health checks, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("intervalSeconds")
        public Integer intervalSeconds;

        /**
         * <p>The HTTP health check path.</p>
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

        public static UpdateCustomAgentResponseBodyDataHealthCheck build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataHealthCheck self = new UpdateCustomAgentResponseBodyDataHealthCheck();
            return TeaModel.build(map, self);
        }

        @Deprecated
        public UpdateCustomAgentResponseBodyDataHealthCheck setHealthyThreshold(Integer healthyThreshold) {
            this.healthyThreshold = healthyThreshold;
            return this;
        }
        public Integer getHealthyThreshold() {
            return this.healthyThreshold;
        }

        public UpdateCustomAgentResponseBodyDataHealthCheck setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public UpdateCustomAgentResponseBodyDataHealthCheck setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateCustomAgentResponseBodyDataHealthCheck setPort(Integer port) {
            this.port = port;
            return this;
        }
        public Integer getPort() {
            return this.port;
        }

        public UpdateCustomAgentResponseBodyDataHealthCheck setTimeoutSeconds(Integer timeoutSeconds) {
            this.timeoutSeconds = timeoutSeconds;
            return this;
        }
        public Integer getTimeoutSeconds() {
            return this.timeoutSeconds;
        }

        public UpdateCustomAgentResponseBodyDataHealthCheck setUnhealthyThreshold(Integer unhealthyThreshold) {
            this.unhealthyThreshold = unhealthyThreshold;
            return this;
        }
        public Integer getUnhealthyThreshold() {
            return this.unhealthyThreshold;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataImageCachePreparation extends TeaModel {
        /**
         * <p>The ID of the cache associated with this request.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>img-example</p>
         */
        @NameInMap("imageId")
        public String imageId;

        /**
         * <p>The cache status at the time of acceptance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("statusAtAcceptance")
        public String statusAtAcceptance;

        /**
         * <p>The acceptance status of the cache preparation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCEPTED</p>
         */
        @NameInMap("submissionStatus")
        public String submissionStatus;

        public static UpdateCustomAgentResponseBodyDataImageCachePreparation build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataImageCachePreparation self = new UpdateCustomAgentResponseBodyDataImageCachePreparation();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataImageCachePreparation setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public UpdateCustomAgentResponseBodyDataImageCachePreparation setStatusAtAcceptance(String statusAtAcceptance) {
            this.statusAtAcceptance = statusAtAcceptance;
            return this;
        }
        public String getStatusAtAcceptance() {
            return this.statusAtAcceptance;
        }

        public UpdateCustomAgentResponseBodyDataImageCachePreparation setSubmissionStatus(String submissionStatus) {
            this.submissionStatus = submissionStatus;
            return this;
        }
        public String getSubmissionStatus() {
            return this.submissionStatus;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataImagePreparation extends TeaModel {
        /**
         * <p>The current image preparation phase. Configuration acceptance does not indicate that the deployment is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>QUEUED</p>
         */
        @NameInMap("phase")
        public String phase;

        /**
         * <p>The task ID submitted from the console for this request, which is not the RM operationId.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-example:1</p>
         */
        @NameInMap("preparationId")
        public String preparationId;

        public static UpdateCustomAgentResponseBodyDataImagePreparation build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataImagePreparation self = new UpdateCustomAgentResponseBodyDataImagePreparation();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataImagePreparation setPhase(String phase) {
            this.phase = phase;
            return this;
        }
        public String getPhase() {
            return this.phase;
        }

        public UpdateCustomAgentResponseBodyDataImagePreparation setPreparationId(String preparationId) {
            this.preparationId = preparationId;
            return this;
        }
        public String getPreparationId() {
            return this.preparationId;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataLatestExecutionError extends TeaModel {
        /**
         * <p>The reason code for the waiting or execution failure of the latest configuration. This code is used to determine the subsequent handling method.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AgentExecutionFailed</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The description of the reason why the latest configuration is waiting or failed to execute. Combine this with code and retryable to determine what to do next.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>The agent failed to execute. Check the configuration and resubmit</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Specifies whether automatic retry is enabled. If true, you can query again later. If false, check and fix the configuration based on the reason, and then resubmit.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        public static UpdateCustomAgentResponseBodyDataLatestExecutionError build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataLatestExecutionError self = new UpdateCustomAgentResponseBodyDataLatestExecutionError();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataLatestExecutionError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public UpdateCustomAgentResponseBodyDataLatestExecutionError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public UpdateCustomAgentResponseBodyDataLatestExecutionError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataLoggingSls extends TeaModel {
        /**
         * <p>The name of the Simple Log Service Logstore that receives agent logs.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-runtime</p>
         */
        @NameInMap("logstore")
        public String logstore;

        /**
         * <p>The name of the Simple Log Service project that receives agent logs.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-logs</p>
         */
        @NameInMap("project")
        public String project;

        public static UpdateCustomAgentResponseBodyDataLoggingSls build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataLoggingSls self = new UpdateCustomAgentResponseBodyDataLoggingSls();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataLoggingSls setLogstore(String logstore) {
            this.logstore = logstore;
            return this;
        }
        public String getLogstore() {
            return this.logstore;
        }

        public UpdateCustomAgentResponseBodyDataLoggingSls setProject(String project) {
            this.project = project;
            return this;
        }
        public String getProject() {
            return this.project;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataLogging extends TeaModel {
        /**
         * <p>The Simple Log Service (SLS) log delivery destination.</p>
         */
        @NameInMap("sls")
        public UpdateCustomAgentResponseBodyDataLoggingSls sls;

        public static UpdateCustomAgentResponseBodyDataLogging build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataLogging self = new UpdateCustomAgentResponseBodyDataLogging();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataLogging setSls(UpdateCustomAgentResponseBodyDataLoggingSls sls) {
            this.sls = sls;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataLoggingSls getSls() {
            return this.sls;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataNetworkAccessInternet extends TeaModel {
        /**
         * <p>Specifies whether Internet access is allowed on the agent side. The actual access remains restricted by the workspace.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateCustomAgentResponseBodyDataNetworkAccessInternet build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataNetworkAccessInternet self = new UpdateCustomAgentResponseBodyDataNetworkAccessInternet();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataNetworkAccessInternet setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataNetworkAccessVpc extends TeaModel {
        /**
         * <p>Specifies whether access to the user VPC configured for the workspace is allowed on the agent side. The actual access remains restricted by the workspace.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateCustomAgentResponseBodyDataNetworkAccessVpc build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataNetworkAccessVpc self = new UpdateCustomAgentResponseBodyDataNetworkAccessVpc();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataNetworkAccessVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataNetwork extends TeaModel {
        /**
         * <p>The Internet access configuration of the agent. If this item is not configured, Internet access is allowed on the agent side but remains restricted by the workspace.</p>
         */
        @NameInMap("accessInternet")
        public UpdateCustomAgentResponseBodyDataNetworkAccessInternet accessInternet;

        /**
         * <p>The user VPC access configuration of the agent. If this item is not configured, user VPC access is allowed on the agent side but remains restricted by the workspace.</p>
         */
        @NameInMap("accessVpc")
        public UpdateCustomAgentResponseBodyDataNetworkAccessVpc accessVpc;

        public static UpdateCustomAgentResponseBodyDataNetwork build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataNetwork self = new UpdateCustomAgentResponseBodyDataNetwork();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataNetwork setAccessInternet(UpdateCustomAgentResponseBodyDataNetworkAccessInternet accessInternet) {
            this.accessInternet = accessInternet;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataNetworkAccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        public UpdateCustomAgentResponseBodyDataNetwork setAccessVpc(UpdateCustomAgentResponseBodyDataNetworkAccessVpc accessVpc) {
            this.accessVpc = accessVpc;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataNetworkAccessVpc getAccessVpc() {
            return this.accessVpc;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataObservability extends TeaModel {
        /**
         * <p>Specifies whether to enable agent observability.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateCustomAgentResponseBodyDataObservability build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataObservability self = new UpdateCustomAgentResponseBodyDataObservability();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataObservability setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataOssMounts extends TeaModel {
        /**
         * <p>The name of the mounted OSS bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-data</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overrides, and must avoid platform reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/oss/train</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The source path of the OSS mount in the current configuration. A value of / indicates the root directory of the bucket. Other values indicate the object prefix in the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>datasets/train</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Indicates whether the mount is read-only. A value of true indicates read-only. A value of false indicates read and write.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static UpdateCustomAgentResponseBodyDataOssMounts build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataOssMounts self = new UpdateCustomAgentResponseBodyDataOssMounts();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataOssMounts setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public UpdateCustomAgentResponseBodyDataOssMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public UpdateCustomAgentResponseBodyDataOssMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateCustomAgentResponseBodyDataOssMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataProtocolPaths extends TeaModel {
        /**
         * <p>The purpose description of the current API path.</p>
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

        public static UpdateCustomAgentResponseBodyDataProtocolPaths build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataProtocolPaths self = new UpdateCustomAgentResponseBodyDataProtocolPaths();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataProtocolPaths setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateCustomAgentResponseBodyDataProtocolPaths setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataProtocol extends TeaModel {
        /**
         * <p>The request header configuration for the current protocol, where the key is the name and the value is a string.</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The list of API paths corresponding to the current protocol.</p>
         */
        @NameInMap("paths")
        public java.util.List<UpdateCustomAgentResponseBodyDataProtocolPaths> paths;

        /**
         * <p>The invocation protocol type. Valid values:</p>
         * <ul>
         * <li>agui: AG-UI protocol.</li>
         * <li>openai-chat-completion: OpenAI Chat Completions compatible protocol.</li>
         * <li>custom: Custom protocol.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agui</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateCustomAgentResponseBodyDataProtocol build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataProtocol self = new UpdateCustomAgentResponseBodyDataProtocol();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataProtocol setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public UpdateCustomAgentResponseBodyDataProtocol setPaths(java.util.List<UpdateCustomAgentResponseBodyDataProtocolPaths> paths) {
            this.paths = paths;
            return this;
        }
        public java.util.List<UpdateCustomAgentResponseBodyDataProtocolPaths> getPaths() {
            return this.paths;
        }

        public UpdateCustomAgentResponseBodyDataProtocol setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataRuntimeCompute extends TeaModel {
        /**
         * <p>The compute specification. Valid values: INTERACTIVE: 1 vCPU and 2 GiB of memory; STANDARD: 2 vCPUs and 4 GiB of memory; HEAVY: 4 vCPUs and 8 GiB of memory.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("computeClass")
        public String computeClass;

        public static UpdateCustomAgentResponseBodyDataRuntimeCompute build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataRuntimeCompute self = new UpdateCustomAgentResponseBodyDataRuntimeCompute();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataRuntimeCompute setComputeClass(String computeClass) {
            this.computeClass = computeClass;
            return this;
        }
        public String getComputeClass() {
            return this.computeClass;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataRuntimeHpa extends TeaModel {
        /**
         * <p>Indicates whether elastic scaling is enabled in the current configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The maximum number of concurrent sessions per sandbox in the current configuration. Valid values: 1 to 100.</p>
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
         * <p>The maximum session idle time in the current configuration, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>600</p>
         */
        @NameInMap("sessionTtlSeconds")
        public Integer sessionTtlSeconds;

        public static UpdateCustomAgentResponseBodyDataRuntimeHpa build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataRuntimeHpa self = new UpdateCustomAgentResponseBodyDataRuntimeHpa();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataRuntimeHpa setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateCustomAgentResponseBodyDataRuntimeHpa setMaxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
            this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
            return this;
        }
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        public UpdateCustomAgentResponseBodyDataRuntimeHpa setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public UpdateCustomAgentResponseBodyDataRuntimeHpa setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public UpdateCustomAgentResponseBodyDataRuntimeHpa setSessionTtlSeconds(Integer sessionTtlSeconds) {
            this.sessionTtlSeconds = sessionTtlSeconds;
            return this;
        }
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy extends TeaModel {
        /**
         * <p>The name of the HTTP request header used by the session policy. This parameter is applicable when the type is ISOLATED_HEADER_FIELD.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Session-Id</p>
         */
        @NameInMap("headerName")
        public String headerName;

        /**
         * <p>The session policy type. Valid values: AFFINITY: session affinity. ISOLATED_HEADER_FIELD: uses the request header specified by headerName to associate sessions. ISOLATED_COOKIE: not recommended. The compatible value DISABLED in the request is returned as AFFINITY.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>AFFINITY</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy self = new UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

        public UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateCustomAgentResponseBodyDataRuntime extends TeaModel {
        /**
         * <p>The compute resource configuration of the agent runtime instance.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("compute")
        public UpdateCustomAgentResponseBodyDataRuntimeCompute compute;

        /**
         * <p>The currently saved elastic policy configuration, including the switch, the upper and lower limits of the number of instances, the maximum number of concurrent sessions per instance, and the session idle timeout. The upper and lower limits of the number of instances are configurations. The actual number is subject to the snapshot queried by sandboxPhaseCounts.</p>
         */
        @NameInMap("hpa")
        public UpdateCustomAgentResponseBodyDataRuntimeHpa hpa;

        /**
         * <p>The session policy configuration of the agent.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("sessionPolicy")
        public UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy;

        public static UpdateCustomAgentResponseBodyDataRuntime build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyDataRuntime self = new UpdateCustomAgentResponseBodyDataRuntime();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyDataRuntime setCompute(UpdateCustomAgentResponseBodyDataRuntimeCompute compute) {
            this.compute = compute;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataRuntimeCompute getCompute() {
            return this.compute;
        }

        public UpdateCustomAgentResponseBodyDataRuntime setHpa(UpdateCustomAgentResponseBodyDataRuntimeHpa hpa) {
            this.hpa = hpa;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataRuntimeHpa getHpa() {
            return this.hpa;
        }

        public UpdateCustomAgentResponseBodyDataRuntime setSessionPolicy(UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataRuntimeSessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

    }

    public static class UpdateCustomAgentResponseBodyData extends TeaModel {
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
         * <p>The unique identifier of the custom code or image agent. You can obtain it from the response of CreateCustomAgent or ListCustomAgents.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-550e8400e29b41d4a716446655440000</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The NAS storage mount configuration. Currently, the AgenticFS type is supported, which is used to mount file directories in the access point to the agent runtime instance. This is the latest submitted NAS mount.</p>
         */
        @NameInMap("agenticFsMounts")
        public java.util.List<UpdateCustomAgentResponseBodyDataAgenticFsMounts> agenticFsMounts;

        /**
         * <p>The latest submitted deployment artifact configuration, including the service listening port and ACR container image. To check whether it has taken effect, refer to latestVersionStatus.</p>
         */
        @NameInMap("artifact")
        public UpdateCustomAgentResponseBodyDataArtifact artifact;

        /**
         * <p>The currently saved code package information.</p>
         */
        @NameInMap("codePackageInfo")
        public UpdateCustomAgentResponseBodyDataCodePackageInfo codePackageInfo;

        /**
         * <p>The creation method of the agent. For custom code or image agents, the value is CUSTOM.</p>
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
         * <p>The image source snapshot of the current active configuration version. This field is null before the initial configuration takes effect and does not represent the health status.</p>
         */
        @NameInMap("currentImage")
        public UpdateCustomAgentResponseBodyDataCurrentImage currentImage;

        /**
         * <p>The recently saved source and the verified username for the source. The source may be in preparation or failed. The password is not returned.</p>
         */
        @NameInMap("customImage")
        public UpdateCustomAgentResponseBodyDataCustomImage customImage;

        /**
         * <p>The deployment method of the agent. Custom code or image agents are deployed and managed by the platform, and the value is MANAGED.</p>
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
         * <p>Optional. Read-only. The most recent effective configuration version. The value is null before the first effective version, and this field may be omitted in the response. If an effective version exists, the version number is returned.</p>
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
        public UpdateCustomAgentResponseBodyDataEnvironment environment;

        /**
         * <p>The HTTP health check configuration of the agent. This field is empty if not configured.</p>
         */
        @NameInMap("healthCheck")
        public UpdateCustomAgentResponseBodyDataHealthCheck healthCheck;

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
         * <p>The summary of the acceptance for the current image cache preparation.</p>
         */
        @NameInMap("imageCachePreparation")
        public UpdateCustomAgentResponseBodyDataImageCachePreparation imageCachePreparation;

        /**
         * <p>The current associated image preparation task. The phase indicates an acceptance prompt. You can query the real-time progress by calling the preparation API. A normal save operation does not create an image preparation task.</p>
         */
        @NameInMap("imagePreparation")
        public UpdateCustomAgentResponseBodyDataImagePreparation imagePreparation;

        /**
         * <p>The waiting or execution error of the latest configuration version. This field is returned only when the version is waiting for retry or fails to execute.</p>
         */
        @NameInMap("latestExecutionError")
        public UpdateCustomAgentResponseBodyDataLatestExecutionError latestExecutionError;

        /**
         * <p>The latest configuration version number. Updates to the same configuration may retain the original version number. This field does not indicate that the configuration has taken effect.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("latestSpecVersion")
        public Long latestSpecVersion;

        /**
         * <p>The execution status corresponding to latestSpecVersion. Valid values:</p>
         * <ul>
         * <li>pending: waiting for execution</li>
         * <li>processing: executing</li>
         * <li>waiting_retry: waiting for retry</li>
         * <li>succeeded: execution succeeded</li>
         * <li>failed: execution failed</li>
         * <li>superseded: superseded by a subsequent version</li>
         * </ul>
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
        public UpdateCustomAgentResponseBodyDataLogging logging;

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
         * <p>The network access configuration of the agent. The actual access scope is also restricted by the network configuration of the workspace.</p>
         */
        @NameInMap("network")
        public UpdateCustomAgentResponseBodyDataNetwork network;

        /**
         * <p>The high-code agent observability configuration.</p>
         */
        @NameInMap("observability")
        public UpdateCustomAgentResponseBodyDataObservability observability;

        /**
         * <p>The latest submitted list of OSS directory mounts.</p>
         */
        @NameInMap("ossMounts")
        public java.util.List<UpdateCustomAgentResponseBodyDataOssMounts> ossMounts;

        /**
         * <p>The list of invocation protocol configurations for the agent.</p>
         */
        @NameInMap("protocol")
        public java.util.List<UpdateCustomAgentResponseBodyDataProtocol> protocol;

        /**
         * <p>The region ID of the workspace to which the agent belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The ARN of the RAM role used by the agent to access user cloud resources.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/agentcore-runtime-role</p>
         */
        @NameInMap("roleArn")
        public String roleArn;

        /**
         * <p>The latest committed runtime configuration, including compute specifications, session policy, and elastic policy.</p>
         */
        @NameInMap("runtime")
        public UpdateCustomAgentResponseBodyDataRuntime runtime;

        /**
         * <p>The count of instances by running phase. Valid keys: PENDING (creating or initializing), RUNNING (running), HIBERNATING (hibernating), HIBERNATED (hibernated), RESUMING (resuming), TERMINATING (terminating), and FAILED (failed). Only phases that actually occur are returned. Missing keys are treated as 0.</p>
         */
        @NameInMap("sandboxPhaseCounts")
        public java.util.Map<String, Long> sandboxPhaseCounts;

        /**
         * <p>The overall status of the agent. Valid values:</p>
         * <ul>
         * <li>Creating: creating</li>
         * <li>Running: running</li>
         * <li>Failed: failed</li>
         * <li>Updating: updating</li>
         * <li>Deleting: deleting</li>
         * <li>Deleted: deleted
         * To check the execution progress of the latest configuration, query latestVersionStatus.</li>
         * </ul>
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

        public static UpdateCustomAgentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateCustomAgentResponseBodyData self = new UpdateCustomAgentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateCustomAgentResponseBodyData setAccessMode(String accessMode) {
            this.accessMode = accessMode;
            return this;
        }
        public String getAccessMode() {
            return this.accessMode;
        }

        public UpdateCustomAgentResponseBodyData setAccessScope(String accessScope) {
            this.accessScope = accessScope;
            return this;
        }
        public String getAccessScope() {
            return this.accessScope;
        }

        public UpdateCustomAgentResponseBodyData setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public UpdateCustomAgentResponseBodyData setAgenticFsMounts(java.util.List<UpdateCustomAgentResponseBodyDataAgenticFsMounts> agenticFsMounts) {
            this.agenticFsMounts = agenticFsMounts;
            return this;
        }
        public java.util.List<UpdateCustomAgentResponseBodyDataAgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        public UpdateCustomAgentResponseBodyData setArtifact(UpdateCustomAgentResponseBodyDataArtifact artifact) {
            this.artifact = artifact;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataArtifact getArtifact() {
            return this.artifact;
        }

        public UpdateCustomAgentResponseBodyData setCodePackageInfo(UpdateCustomAgentResponseBodyDataCodePackageInfo codePackageInfo) {
            this.codePackageInfo = codePackageInfo;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataCodePackageInfo getCodePackageInfo() {
            return this.codePackageInfo;
        }

        public UpdateCustomAgentResponseBodyData setCreateMode(String createMode) {
            this.createMode = createMode;
            return this;
        }
        public String getCreateMode() {
            return this.createMode;
        }

        public UpdateCustomAgentResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateCustomAgentResponseBodyData setCurrentImage(UpdateCustomAgentResponseBodyDataCurrentImage currentImage) {
            this.currentImage = currentImage;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataCurrentImage getCurrentImage() {
            return this.currentImage;
        }

        public UpdateCustomAgentResponseBodyData setCustomImage(UpdateCustomAgentResponseBodyDataCustomImage customImage) {
            this.customImage = customImage;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataCustomImage getCustomImage() {
            return this.customImage;
        }

        public UpdateCustomAgentResponseBodyData setDeployType(String deployType) {
            this.deployType = deployType;
            return this;
        }
        public String getDeployType() {
            return this.deployType;
        }

        public UpdateCustomAgentResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateCustomAgentResponseBodyData setEffectiveSpecVersion(Long effectiveSpecVersion) {
            this.effectiveSpecVersion = effectiveSpecVersion;
            return this;
        }
        public Long getEffectiveSpecVersion() {
            return this.effectiveSpecVersion;
        }

        public UpdateCustomAgentResponseBodyData setEnvironment(UpdateCustomAgentResponseBodyDataEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataEnvironment getEnvironment() {
            return this.environment;
        }

        public UpdateCustomAgentResponseBodyData setHealthCheck(UpdateCustomAgentResponseBodyDataHealthCheck healthCheck) {
            this.healthCheck = healthCheck;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataHealthCheck getHealthCheck() {
            return this.healthCheck;
        }

        public UpdateCustomAgentResponseBodyData setImageCacheId(String imageCacheId) {
            this.imageCacheId = imageCacheId;
            return this;
        }
        public String getImageCacheId() {
            return this.imageCacheId;
        }

        public UpdateCustomAgentResponseBodyData setImageCachePreparation(UpdateCustomAgentResponseBodyDataImageCachePreparation imageCachePreparation) {
            this.imageCachePreparation = imageCachePreparation;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataImageCachePreparation getImageCachePreparation() {
            return this.imageCachePreparation;
        }

        public UpdateCustomAgentResponseBodyData setImagePreparation(UpdateCustomAgentResponseBodyDataImagePreparation imagePreparation) {
            this.imagePreparation = imagePreparation;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataImagePreparation getImagePreparation() {
            return this.imagePreparation;
        }

        public UpdateCustomAgentResponseBodyData setLatestExecutionError(UpdateCustomAgentResponseBodyDataLatestExecutionError latestExecutionError) {
            this.latestExecutionError = latestExecutionError;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataLatestExecutionError getLatestExecutionError() {
            return this.latestExecutionError;
        }

        public UpdateCustomAgentResponseBodyData setLatestSpecVersion(Long latestSpecVersion) {
            this.latestSpecVersion = latestSpecVersion;
            return this;
        }
        public Long getLatestSpecVersion() {
            return this.latestSpecVersion;
        }

        public UpdateCustomAgentResponseBodyData setLatestVersionStatus(String latestVersionStatus) {
            this.latestVersionStatus = latestVersionStatus;
            return this;
        }
        public String getLatestVersionStatus() {
            return this.latestVersionStatus;
        }

        public UpdateCustomAgentResponseBodyData setLogging(UpdateCustomAgentResponseBodyDataLogging logging) {
            this.logging = logging;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataLogging getLogging() {
            return this.logging;
        }

        public UpdateCustomAgentResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateCustomAgentResponseBodyData setNetwork(UpdateCustomAgentResponseBodyDataNetwork network) {
            this.network = network;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataNetwork getNetwork() {
            return this.network;
        }

        public UpdateCustomAgentResponseBodyData setObservability(UpdateCustomAgentResponseBodyDataObservability observability) {
            this.observability = observability;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataObservability getObservability() {
            return this.observability;
        }

        public UpdateCustomAgentResponseBodyData setOssMounts(java.util.List<UpdateCustomAgentResponseBodyDataOssMounts> ossMounts) {
            this.ossMounts = ossMounts;
            return this;
        }
        public java.util.List<UpdateCustomAgentResponseBodyDataOssMounts> getOssMounts() {
            return this.ossMounts;
        }

        public UpdateCustomAgentResponseBodyData setProtocol(java.util.List<UpdateCustomAgentResponseBodyDataProtocol> protocol) {
            this.protocol = protocol;
            return this;
        }
        public java.util.List<UpdateCustomAgentResponseBodyDataProtocol> getProtocol() {
            return this.protocol;
        }

        public UpdateCustomAgentResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public UpdateCustomAgentResponseBodyData setRoleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }
        public String getRoleArn() {
            return this.roleArn;
        }

        public UpdateCustomAgentResponseBodyData setRuntime(UpdateCustomAgentResponseBodyDataRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public UpdateCustomAgentResponseBodyDataRuntime getRuntime() {
            return this.runtime;
        }

        public UpdateCustomAgentResponseBodyData setSandboxPhaseCounts(java.util.Map<String, Long> sandboxPhaseCounts) {
            this.sandboxPhaseCounts = sandboxPhaseCounts;
            return this;
        }
        public java.util.Map<String, Long> getSandboxPhaseCounts() {
            return this.sandboxPhaseCounts;
        }

        public UpdateCustomAgentResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateCustomAgentResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public UpdateCustomAgentResponseBodyData setUseImageCache(Boolean useImageCache) {
            this.useImageCache = useImageCache;
            return this;
        }
        public Boolean getUseImageCache() {
            return this.useImageCache;
        }

        public UpdateCustomAgentResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
