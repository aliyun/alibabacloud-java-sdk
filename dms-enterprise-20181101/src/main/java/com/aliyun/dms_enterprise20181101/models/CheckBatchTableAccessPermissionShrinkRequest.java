// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CheckBatchTableAccessPermissionShrinkRequest extends TeaModel {
    /**
     * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the physical database ID, or call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> operation to obtain the logical database ID. &gt; The value of DatabaseId is the same as the value of DbId.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>43XXX</p>
     */
    @NameInMap("DbId")
    public Long dbId;

    /**
     * <p>Specifies whether the database is a logical database. Valid values:</p>
     * <ul>
     * <li>true: Logical database.</li>
     * <li>false: Physical database.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Logic")
    public Boolean logic;

    /**
     * <p>The type of permission to be checked.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>QUERY</p>
     */
    @NameInMap("PermissionType")
    public String permissionType;

    /**
     * <p>The table names.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TableNameList")
    public String tableNameListShrink;

    /**
     * <p>The tenant ID. &gt; You can obtain the tenant ID by moving the pointer over the profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static CheckBatchTableAccessPermissionShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckBatchTableAccessPermissionShrinkRequest self = new CheckBatchTableAccessPermissionShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CheckBatchTableAccessPermissionShrinkRequest setDbId(Long dbId) {
        this.dbId = dbId;
        return this;
    }
    public Long getDbId() {
        return this.dbId;
    }

    public CheckBatchTableAccessPermissionShrinkRequest setLogic(Boolean logic) {
        this.logic = logic;
        return this;
    }
    public Boolean getLogic() {
        return this.logic;
    }

    public CheckBatchTableAccessPermissionShrinkRequest setPermissionType(String permissionType) {
        this.permissionType = permissionType;
        return this;
    }
    public String getPermissionType() {
        return this.permissionType;
    }

    public CheckBatchTableAccessPermissionShrinkRequest setTableNameListShrink(String tableNameListShrink) {
        this.tableNameListShrink = tableNameListShrink;
        return this;
    }
    public String getTableNameListShrink() {
        return this.tableNameListShrink;
    }

    public CheckBatchTableAccessPermissionShrinkRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
