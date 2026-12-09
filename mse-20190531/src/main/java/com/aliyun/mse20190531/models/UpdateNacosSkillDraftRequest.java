// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mse20190531.models;

import com.aliyun.tea.*;

public class UpdateNacosSkillDraftRequest extends TeaModel {
    /**
     * <p>The commit message.</p>
     * 
     * <strong>example:</strong>
     * <p>Update description</p>
     */
    @NameInMap("CommitMsg")
    public String commitMsg;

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
     * <p>The JSON string of the skill card, which contains the complete skill information.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;name&quot;:&quot;customer-service-skill&quot;,&quot;description&quot;:&quot;...&quot;}</p>
     */
    @NameInMap("SkillCard")
    public String skillCard;

    /**
     * <p>The skill name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>customer-service-skill</p>
     */
    @NameInMap("SkillName")
    public String skillName;

    public static UpdateNacosSkillDraftRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateNacosSkillDraftRequest self = new UpdateNacosSkillDraftRequest();
        return TeaModel.build(map, self);
    }

    public UpdateNacosSkillDraftRequest setCommitMsg(String commitMsg) {
        this.commitMsg = commitMsg;
        return this;
    }
    public String getCommitMsg() {
        return this.commitMsg;
    }

    public UpdateNacosSkillDraftRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UpdateNacosSkillDraftRequest setNamespaceId(String namespaceId) {
        this.namespaceId = namespaceId;
        return this;
    }
    public String getNamespaceId() {
        return this.namespaceId;
    }

    public UpdateNacosSkillDraftRequest setSkillCard(String skillCard) {
        this.skillCard = skillCard;
        return this;
    }
    public String getSkillCard() {
        return this.skillCard;
    }

    public UpdateNacosSkillDraftRequest setSkillName(String skillName) {
        this.skillName = skillName;
        return this;
    }
    public String getSkillName() {
        return this.skillName;
    }

}
