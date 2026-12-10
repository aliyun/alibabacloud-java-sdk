// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiccs20191015.models;

import com.aliyun.tea.*;

public class RemoveAgentFromSkillGroupShrinkRequest extends TeaModel {
    /**
     * <p>The list of agent IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("AgentIds")
    public String agentIdsShrink;

    /**
     * <p>The AICCS instance ID.
     * You can obtain the ID in the <b>Instances</b> section of the left-side navigation pane in the <a href="https://aiccs.console.aliyun.com/overview">Artificial Intelligence Cloud Call Service console</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ccc_xp_pre-cn-78v1gnp97002</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The skill group ID.</p>
     * <p>You can call the <a href="https://www.alibabacloud.com/help/en/aiccs/developer-reference/api-aiccs-2019-10-15-queryskillgroups">QuerySkillGroups</a> operation and view the <strong>SkillGroupId</strong> parameter in the response to obtain the skill group ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1146****</p>
     */
    @NameInMap("SkillGroupId")
    public Long skillGroupId;

    public static RemoveAgentFromSkillGroupShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveAgentFromSkillGroupShrinkRequest self = new RemoveAgentFromSkillGroupShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RemoveAgentFromSkillGroupShrinkRequest setAgentIdsShrink(String agentIdsShrink) {
        this.agentIdsShrink = agentIdsShrink;
        return this;
    }
    public String getAgentIdsShrink() {
        return this.agentIdsShrink;
    }

    public RemoveAgentFromSkillGroupShrinkRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public RemoveAgentFromSkillGroupShrinkRequest setSkillGroupId(Long skillGroupId) {
        this.skillGroupId = skillGroupId;
        return this;
    }
    public Long getSkillGroupId() {
        return this.skillGroupId;
    }

}
