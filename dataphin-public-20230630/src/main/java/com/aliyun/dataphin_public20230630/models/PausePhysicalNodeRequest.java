// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class PausePhysicalNodeRequest extends TeaModel {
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
    public PausePhysicalNodeRequestPauseCommand pauseCommand;

    public static PausePhysicalNodeRequest build(java.util.Map<String, ?> map) throws Exception {
        PausePhysicalNodeRequest self = new PausePhysicalNodeRequest();
        return TeaModel.build(map, self);
    }

    public PausePhysicalNodeRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public PausePhysicalNodeRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public PausePhysicalNodeRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public PausePhysicalNodeRequest setPauseCommand(PausePhysicalNodeRequestPauseCommand pauseCommand) {
        this.pauseCommand = pauseCommand;
        return this;
    }
    public PausePhysicalNodeRequestPauseCommand getPauseCommand() {
        return this.pauseCommand;
    }

    public static class PausePhysicalNodeRequestPauseCommand extends TeaModel {
        /**
         * <p>The list of node IDs.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("NodeIdList")
        public java.util.List<String> nodeIdList;

        /**
         * <p>The project ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>13222210</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static PausePhysicalNodeRequestPauseCommand build(java.util.Map<String, ?> map) throws Exception {
            PausePhysicalNodeRequestPauseCommand self = new PausePhysicalNodeRequestPauseCommand();
            return TeaModel.build(map, self);
        }

        public PausePhysicalNodeRequestPauseCommand setNodeIdList(java.util.List<String> nodeIdList) {
            this.nodeIdList = nodeIdList;
            return this;
        }
        public java.util.List<String> getNodeIdList() {
            return this.nodeIdList;
        }

        public PausePhysicalNodeRequestPauseCommand setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

}
