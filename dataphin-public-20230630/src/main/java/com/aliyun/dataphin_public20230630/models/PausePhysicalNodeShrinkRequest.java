// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class PausePhysicalNodeShrinkRequest extends TeaModel {
    /**
     * <p>The environment identifier. Valid values:</p>
     * <ul>
     * <li>DEV: development environment. </li>
     * <li>PROD: production environment. This is the default value.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PROD</p>
     */
    @NameInMap("Env")
    public String env;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>The pause scheduling request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("PauseCommand")
    public String pauseCommandShrink;

    public static PausePhysicalNodeShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        PausePhysicalNodeShrinkRequest self = new PausePhysicalNodeShrinkRequest();
        return TeaModel.build(map, self);
    }

    public PausePhysicalNodeShrinkRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public PausePhysicalNodeShrinkRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public PausePhysicalNodeShrinkRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public PausePhysicalNodeShrinkRequest setPauseCommandShrink(String pauseCommandShrink) {
        this.pauseCommandShrink = pauseCommandShrink;
        return this;
    }
    public String getPauseCommandShrink() {
        return this.pauseCommandShrink;
    }

}
