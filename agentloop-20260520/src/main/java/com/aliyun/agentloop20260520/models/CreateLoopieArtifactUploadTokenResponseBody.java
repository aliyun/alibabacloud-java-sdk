// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieArtifactUploadTokenResponseBody extends TeaModel {
    /**
     * <p>The AccessKey ID of the upload credential, which corresponds to the OSSAccessKeyId form field.</p>
     * 
     * <strong>example:</strong>
     * <p>STS.****</p>
     */
    @NameInMap("accessId")
    public String accessId;

    /**
     * <p>The Loopie artifact directory. After the upload, concatenate the file name to this directory to obtain the artifact file path.</p>
     * 
     * <strong>example:</strong>
     * <p>upload/</p>
     */
    @NameInMap("artifactPath")
    public String artifactPath;

    /**
     * <p>The OSS object key prefix. Concatenate the file name to this prefix to form the key of the upload form.</p>
     * 
     * <strong>example:</strong>
     * <p>example/upload/</p>
     */
    @NameInMap("dir")
    public String dir;

    /**
     * <p>The expiration time of the upload credential. The value is a UNIX timestamp in seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1796115900</p>
     */
    @NameInMap("expire")
    public Long expire;

    /**
     * <p>The form submission URL of OSS PostObject.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-beijing.aliyuncs.com">https://example-bucket.oss-cn-beijing.aliyuncs.com</a></p>
     */
    @NameInMap("host")
    public String host;

    /**
     * <p>The maximum size of a single uploaded file, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>104857600</p>
     */
    @NameInMap("maxSize")
    public Long maxSize;

    /**
     * <p>The Base64-encoded upload policy, which corresponds to the policy form field.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJleHBpcmF0aW9uIjoi****</p>
     */
    @NameInMap("policy")
    public String policy;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The Security Token Service (STS) temporary security token. If this field is returned, specify it in the x-oss-security-token form field.</p>
     * 
     * <strong>example:</strong>
     * <p>CAISdemo****</p>
     */
    @NameInMap("securityToken")
    public String securityToken;

    /**
     * <p>The signature of the upload policy, which corresponds to the signature form field.</p>
     * 
     * <strong>example:</strong>
     * <p>demoSign****</p>
     */
    @NameInMap("signature")
    public String signature;

    /**
     * <p>The HTTP status code returned by OSS upon a successful upload, which corresponds to the success_action_status form field.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("successActionStatus")
    public String successActionStatus;

    public static CreateLoopieArtifactUploadTokenResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieArtifactUploadTokenResponseBody self = new CreateLoopieArtifactUploadTokenResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateLoopieArtifactUploadTokenResponseBody setAccessId(String accessId) {
        this.accessId = accessId;
        return this;
    }
    public String getAccessId() {
        return this.accessId;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setArtifactPath(String artifactPath) {
        this.artifactPath = artifactPath;
        return this;
    }
    public String getArtifactPath() {
        return this.artifactPath;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setDir(String dir) {
        this.dir = dir;
        return this;
    }
    public String getDir() {
        return this.dir;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setExpire(Long expire) {
        this.expire = expire;
        return this;
    }
    public Long getExpire() {
        return this.expire;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setHost(String host) {
        this.host = host;
        return this;
    }
    public String getHost() {
        return this.host;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setMaxSize(Long maxSize) {
        this.maxSize = maxSize;
        return this;
    }
    public Long getMaxSize() {
        return this.maxSize;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setPolicy(String policy) {
        this.policy = policy;
        return this;
    }
    public String getPolicy() {
        return this.policy;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setSignature(String signature) {
        this.signature = signature;
        return this;
    }
    public String getSignature() {
        return this.signature;
    }

    public CreateLoopieArtifactUploadTokenResponseBody setSuccessActionStatus(String successActionStatus) {
        this.successActionStatus = successActionStatus;
        return this;
    }
    public String getSuccessActionStatus() {
        return this.successActionStatus;
    }

}
