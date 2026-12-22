// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class OfflineDerivedIndexRequest extends TeaModel {
    /**
     * <p>The request command.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Command")
    public OfflineDerivedIndexRequestCommand command;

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
     * <p>The ID of the operation user.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The positive integer ID of the target project. All derived metrics must belong to this project. Basic mode operates on the production environment, and standard mode operates on the development environment. You do not need to pass Env.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static OfflineDerivedIndexRequest build(java.util.Map<String, ?> map) throws Exception {
        OfflineDerivedIndexRequest self = new OfflineDerivedIndexRequest();
        return TeaModel.build(map, self);
    }

    public OfflineDerivedIndexRequest setCommand(OfflineDerivedIndexRequestCommand command) {
        this.command = command;
        return this;
    }
    public OfflineDerivedIndexRequestCommand getCommand() {
        return this.command;
    }

    public OfflineDerivedIndexRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public OfflineDerivedIndexRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public OfflineDerivedIndexRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public static class OfflineDerivedIndexRequestCommand extends TeaModel {
        /**
         * <p>The list of derived metric IDs.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("DerivedIndexIdList")
        public java.util.List<Long> derivedIndexIdList;

        /**
         * <p>Optional. The reason for taking offline or the change description. Up to 128 characters. An empty string is used when omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>Take derived metrics offline</p>
         */
        @NameInMap("OfflineComment")
        public String offlineComment;

        public static OfflineDerivedIndexRequestCommand build(java.util.Map<String, ?> map) throws Exception {
            OfflineDerivedIndexRequestCommand self = new OfflineDerivedIndexRequestCommand();
            return TeaModel.build(map, self);
        }

        public OfflineDerivedIndexRequestCommand setDerivedIndexIdList(java.util.List<Long> derivedIndexIdList) {
            this.derivedIndexIdList = derivedIndexIdList;
            return this;
        }
        public java.util.List<Long> getDerivedIndexIdList() {
            return this.derivedIndexIdList;
        }

        public OfflineDerivedIndexRequestCommand setOfflineComment(String offlineComment) {
            this.offlineComment = offlineComment;
            return this;
        }
        public String getOfflineComment() {
            return this.offlineComment;
        }

    }

}
