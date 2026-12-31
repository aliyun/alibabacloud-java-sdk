// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class SwitchBatchTaskTypeRequest extends TeaModel {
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
     * <p>The command to switch the offline task type.</p>
     */
    @NameInMap("SwitchCommand")
    public SwitchBatchTaskTypeRequestSwitchCommand switchCommand;

    public static SwitchBatchTaskTypeRequest build(java.util.Map<String, ?> map) throws Exception {
        SwitchBatchTaskTypeRequest self = new SwitchBatchTaskTypeRequest();
        return TeaModel.build(map, self);
    }

    public SwitchBatchTaskTypeRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public SwitchBatchTaskTypeRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public SwitchBatchTaskTypeRequest setSwitchCommand(SwitchBatchTaskTypeRequestSwitchCommand switchCommand) {
        this.switchCommand = switchCommand;
        return this;
    }
    public SwitchBatchTaskTypeRequestSwitchCommand getSwitchCommand() {
        return this.switchCommand;
    }

    public static class SwitchBatchTaskTypeRequestSwitchCommand extends TeaModel {
        /**
         * <p>The ID of the file in the folder tree to which the node belongs.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7176758077577280</p>
         */
        @NameInMap("FileId")
        public Long fileId;

        /**
         * <p>The project ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>7128268454335680</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The target task type. Valid values:</p>
         * <ul>
         * <li>1: Scheduled task.</li>
         * <li>3: Manual task.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TargetScheduleType")
        public Integer targetScheduleType;

        public static SwitchBatchTaskTypeRequestSwitchCommand build(java.util.Map<String, ?> map) throws Exception {
            SwitchBatchTaskTypeRequestSwitchCommand self = new SwitchBatchTaskTypeRequestSwitchCommand();
            return TeaModel.build(map, self);
        }

        public SwitchBatchTaskTypeRequestSwitchCommand setFileId(Long fileId) {
            this.fileId = fileId;
            return this;
        }
        public Long getFileId() {
            return this.fileId;
        }

        public SwitchBatchTaskTypeRequestSwitchCommand setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public SwitchBatchTaskTypeRequestSwitchCommand setTargetScheduleType(Integer targetScheduleType) {
            this.targetScheduleType = targetScheduleType;
            return this;
        }
        public Integer getTargetScheduleType() {
            return this.targetScheduleType;
        }

    }

}
