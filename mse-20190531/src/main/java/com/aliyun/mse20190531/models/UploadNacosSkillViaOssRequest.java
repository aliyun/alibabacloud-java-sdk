// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UploadNacosSkillViaOssRequest extends TeaModel {
    /**
     * <p>The commit message for the current skill upload.</p>
     * 
     * <strong>example:</strong>
     * <p>Upload customer service skill version 1.0.0</p>
     */
    @NameInMap("CommitMsg")
    public String commitMsg;

    /**
     * <p>The ID of the Nacos instance.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mse-cn-0d9example</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The ID of the namespace in the destination Nacos instance. To use the default namespace, explicitly pass public.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("NamespaceId")
    public String namespaceId;

    /**
     * <p>The name of the OSS object that stores the skill ZIP file to be uploaded.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>skills/customer-service-skill.zip</p>
     */
    @NameInMap("OssObjectName")
    public String ossObjectName;

    /**
     * <p>Specifies whether to overwrite an existing skill. Default value: false.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Overwrite")
    public Boolean overwrite;

    /**
     * <p>Specifies the target version to upload. This parameter is optional and serves as a fallback when no version information is included in the ZIP file.</p>
     * 
     * <strong>example:</strong>
     * <p>1.0.0</p>
     */
    @NameInMap("TargetVersion")
    public String targetVersion;

    public static UploadNacosSkillViaOssRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadNacosSkillViaOssRequest self = new UploadNacosSkillViaOssRequest();
        return TeaModel.build(map, self);
    }

    public UploadNacosSkillViaOssRequest setCommitMsg(String commitMsg) {
        this.commitMsg = commitMsg;
        return this;
    }
    public String getCommitMsg() {
        return this.commitMsg;
    }

    public UploadNacosSkillViaOssRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UploadNacosSkillViaOssRequest setNamespaceId(String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }
    public String getNamespaceId() {
        return this.namespaceId;
    }

    public UploadNacosSkillViaOssRequest setOssObjectName(String ossObjectName) {
        this.ossObjectName = ossObjectName;
        return this;
    }
    public String getOssObjectName() {
        return this.ossObjectName;
    }

    public UploadNacosSkillViaOssRequest setOverwrite(Boolean overwrite) {
        this.overwrite = overwrite;
        return this;
    }
    public Boolean getOverwrite() {
        return this.overwrite;
    }

    public UploadNacosSkillViaOssRequest setTargetVersion(String targetVersion) {
        this.targetVersion = targetVersion;
        return this;
    }
    public String getTargetVersion() {
        return this.targetVersion;
    }

}
