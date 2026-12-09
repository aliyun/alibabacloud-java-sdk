// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class PublishNacosSkillVersionRequest extends TeaModel {
    /**
     * <p>The Nacos instance ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>mse-cn-0d9example</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The namespace ID of the target Nacos instance. Explicitly pass public for the default namespace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("NamespaceId")
    public String namespaceId;

    /**
     * <p>The skill name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>customer-service-skill</p>
     */
    @NameInMap("SkillName")
    public String skillName;

    /**
     * <p>The version number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0.0.2</p>
     */
    @NameInMap("SkillVersion")
    public String skillVersion;

    /**
     * <p>Specifies whether to update the latest label.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UpdateLatestLabel")
    public Boolean updateLatestLabel;

    public static PublishNacosSkillVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        PublishNacosSkillVersionRequest self = new PublishNacosSkillVersionRequest();
        return TeaModel.build(map, self);
    }

    public PublishNacosSkillVersionRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public PublishNacosSkillVersionRequest setNamespaceId(String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }
    public String getNamespaceId() {
        return this.namespaceId;
    }

    public PublishNacosSkillVersionRequest setSkillName(String skillName) {
        this.skillName = skillName;
        return this;
    }
    public String getSkillName() {
        return this.skillName;
    }

    public PublishNacosSkillVersionRequest setSkillVersion(String skillVersion) {
        this.skillVersion = skillVersion;
        return this;
    }
    public String getSkillVersion() {
        return this.skillVersion;
    }

    public PublishNacosSkillVersionRequest setUpdateLatestLabel(Boolean updateLatestLabel) {
        this.updateLatestLabel = updateLatestLabel;
        return this;
    }
    public Boolean getUpdateLatestLabel() {
        return this.updateLatestLabel;
    }

}
