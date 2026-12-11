// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeleteGymRequest extends TeaModel {
    /**
     * <p>Specifies whether to skip the occupancy check before deletion. Default value: false. If there are in-progress tasks or unrestored baselines, a 409 GymInUse error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("force")
    public Boolean force;

    public static DeleteGymRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteGymRequest self = new DeleteGymRequest();
        return TeaModel.build(map, self);
    }

    public DeleteGymRequest setForce(Boolean force) {
        this.force = force;
        return this;
    }
    public Boolean getForce() {
        return this.force;
    }

}
