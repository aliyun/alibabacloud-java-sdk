// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class EditLogicDatabaseRequest extends TeaModel {
    /**
     * <ul>
     * <li>To update the alias of the logical database, enter a new alias.</li>
     * <li>If you do not need to update the alias, you can call the <a href="https://help.aliyun.com/document_detail/141872.html">GetLogicDatabase</a> or <a href="https://help.aliyun.com/document_detail/211425.html">GetDBTopology</a> operation to obtain the value of this parameter.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test_logic_db</p>
     */
    @NameInMap("Alias")
    public String alias;

    /**
     * <p>The physical databases that correspond to the logical database.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("DatabaseIds")
    public java.util.List<Long> databaseIds;

    /**
     * <p>The ID of the logical database. You can call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> operation to obtain the value of this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1***</p>
     */
    @NameInMap("LogicDbId")
    public Long logicDbId;

    /**
     * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> or <a href="https://help.aliyun.com/document_detail/198074.html">ListUserTenants</a> operation to obtain the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static EditLogicDatabaseRequest build(java.util.Map<String, ?> map) throws Exception {
        EditLogicDatabaseRequest self = new EditLogicDatabaseRequest();
        return TeaModel.build(map, self);
    }

    public EditLogicDatabaseRequest setAlias(String alias) {
        this.alias = alias;
        return this;
    }
    public String getAlias() {
        return this.alias;
    }

    public EditLogicDatabaseRequest setDatabaseIds(java.util.List<Long> databaseIds) {
        this.databaseIds = databaseIds;
        return this;
    }
    public java.util.List<Long> getDatabaseIds() {
        return this.databaseIds;
    }

    public EditLogicDatabaseRequest setLogicDbId(Long logicDbId) {
        this.logicDbId = logicDbId;
        return this;
    }
    public Long getLogicDbId() {
        return this.logicDbId;
    }

    public EditLogicDatabaseRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
