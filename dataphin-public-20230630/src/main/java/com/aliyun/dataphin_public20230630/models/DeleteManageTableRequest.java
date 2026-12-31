// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class DeleteManageTableRequest extends TeaModel {
    /**
     * <p>The table deletion command.</p>
     */
    @NameInMap("DeleteCommand")
    public DeleteManageTableRequestDeleteCommand deleteCommand;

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
     * <p>The project ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1231</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    public static DeleteManageTableRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteManageTableRequest self = new DeleteManageTableRequest();
        return TeaModel.build(map, self);
    }

    public DeleteManageTableRequest setDeleteCommand(DeleteManageTableRequestDeleteCommand deleteCommand) {
        this.deleteCommand = deleteCommand;
        return this;
    }
    public DeleteManageTableRequestDeleteCommand getDeleteCommand() {
        return this.deleteCommand;
    }

    public DeleteManageTableRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public DeleteManageTableRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public DeleteManageTableRequest setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public static class DeleteManageTableRequestDeleteCommand extends TeaModel {
        /**
         * <p>The table management ID (table GUID).</p>
         * 
         * <strong>example:</strong>
         * <p>t_1011</p>
         */
        @NameInMap("TableManageId")
        public String tableManageId;

        /**
         * <p>The table name. This parameter is used for reverse lookup when the GUID is not provided.</p>
         * 
         * <strong>example:</strong>
         * <p>t_test</p>
         */
        @NameInMap("TableName")
        public String tableName;

        public static DeleteManageTableRequestDeleteCommand build(java.util.Map<String, ?> map) throws Exception {
            DeleteManageTableRequestDeleteCommand self = new DeleteManageTableRequestDeleteCommand();
            return TeaModel.build(map, self);
        }

        public DeleteManageTableRequestDeleteCommand setTableManageId(String tableManageId) {
            this.tableManageId = tableManageId;
            return this;
        }
        public String getTableManageId() {
            return this.tableManageId;
        }

        public DeleteManageTableRequestDeleteCommand setTableName(String tableName) {
            this.tableName = tableName;
            return this;
        }
        public String getTableName() {
            return this.tableName;
        }

    }

}
