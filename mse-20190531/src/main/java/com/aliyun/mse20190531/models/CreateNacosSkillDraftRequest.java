// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class CreateNacosSkillDraftRequest extends TeaModel {
    /**
     * <p>The version based on which the skill is forked. If you do not specify this parameter, a new skill is created.</p>
     * 
     * <strong>example:</strong>
     * <p>0.0.1</p>
     */
    @NameInMap("BasedOnVersion")
    public String basedOnVersion;

    /**
     * <p>The commit message.</p>
     * 
     * <strong>example:</strong>
     * <p>Initial version</p>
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
     * <p>The ID of the namespace in the specified Nacos instance. To use the default namespace, explicitly specify public.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("NamespaceId")
    public String namespaceId;

    /**
     * <p>The JSON string of the skill card, which contains the complete skill information.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;customer-service-skill&quot;,&quot;description&quot;:&quot;...&quot;}</p>
     */
    @NameInMap("SkillCard")
    public String skillCard;

    /**
     * <p>The name of the skill.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>customer-service-skill</p>
     */
    @NameInMap("SkillName")
    public String skillName;

    /**
     * <p>The specified draft version number. If you do not specify this parameter, the version number is automatically incremented.</p>
     * 
     * <strong>example:</strong>
     * <p>0.0.2</p>
     */
    @NameInMap("TargetVersion")
    public String targetVersion;

    public static CreateNacosSkillDraftRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateNacosSkillDraftRequest self = new CreateNacosSkillDraftRequest();
        return TeaModel.build(map, self);
    }

    public CreateNacosSkillDraftRequest setBasedOnVersion(String basedOnVersion) {
        this.basedOnVersion = basedOnVersion;
        return this;
    }
    public String getBasedOnVersion() {
        return this.basedOnVersion;
    }

    public CreateNacosSkillDraftRequest setCommitMsg(String commitMsg) {
        this.commitMsg = commitMsg;
        return this;
    }
    public String getCommitMsg() {
        return this.commitMsg;
    }

    public CreateNacosSkillDraftRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public CreateNacosSkillDraftRequest setNamespaceId(String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }
    public String getNamespaceId() {
        return this.namespaceId;
    }

    public CreateNacosSkillDraftRequest setSkillCard(String skillCard) {
        this.skillCard = skillCard;
        return this;
    }
    public String getSkillCard() {
        return this.skillCard;
    }

    public CreateNacosSkillDraftRequest setSkillName(String skillName) {
        this.skillName = skillName;
        return this;
    }
    public String getSkillName() {
        return this.skillName;
    }

    public CreateNacosSkillDraftRequest setTargetVersion(String targetVersion) {
        this.targetVersion = targetVersion;
        return this;
    }
    public String getTargetVersion() {
        return this.targetVersion;
    }

}
