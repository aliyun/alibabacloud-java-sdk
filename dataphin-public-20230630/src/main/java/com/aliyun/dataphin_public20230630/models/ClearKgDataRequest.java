// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class ClearKgDataRequest extends TeaModel {
    /**
     * <p>The command to clear the knowledge graph data.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ClearCommand")
    public ClearKgDataRequestClearCommand clearCommand;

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

    public static ClearKgDataRequest build(java.util.Map<String, ?> map) throws Exception {
        ClearKgDataRequest self = new ClearKgDataRequest();
        return TeaModel.build(map, self);
    }

    public ClearKgDataRequest setClearCommand(ClearKgDataRequestClearCommand clearCommand) {
        this.clearCommand = clearCommand;
        return this;
    }
    public ClearKgDataRequestClearCommand getClearCommand() {
        return this.clearCommand;
    }

    public ClearKgDataRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public ClearKgDataRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public static class ClearKgDataRequestClearCommand extends TeaModel {
        /**
         * <p>The selected entity type codes.</p>
         */
        @NameInMap("EntityTypeCodes")
        public java.util.List<String> entityTypeCodes;

        /**
         * <p>Specifies whether to resume the failed original tasks in the current workspace.</p>
         */
        @NameInMap("IsRetry")
        public Boolean isRetry;

        /**
         * <p>The selected relation type codes.</p>
         */
        @NameInMap("RelationTypeCodes")
        public java.util.List<String> relationTypeCodes;

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>wk01</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static ClearKgDataRequestClearCommand build(java.util.Map<String, ?> map) throws Exception {
            ClearKgDataRequestClearCommand self = new ClearKgDataRequestClearCommand();
            return TeaModel.build(map, self);
        }

        public ClearKgDataRequestClearCommand setEntityTypeCodes(java.util.List<String> entityTypeCodes) {
            this.entityTypeCodes = entityTypeCodes;
            return this;
        }
        public java.util.List<String> getEntityTypeCodes() {
            return this.entityTypeCodes;
        }

        public ClearKgDataRequestClearCommand setIsRetry(Boolean isRetry) {
            this.isRetry = isRetry;
            return this;
        }
        public Boolean getIsRetry() {
            return this.isRetry;
        }

        public ClearKgDataRequestClearCommand setRelationTypeCodes(java.util.List<String> relationTypeCodes) {
            this.relationTypeCodes = relationTypeCodes;
            return this;
        }
        public java.util.List<String> getRelationTypeCodes() {
            return this.relationTypeCodes;
        }

        public ClearKgDataRequestClearCommand setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}
