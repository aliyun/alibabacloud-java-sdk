// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class SetOwnersRequest extends TeaModel {
    /**
     * <p>The user IDs of the owners. Separate multiple user IDs with commas (,). You can call the <a href="https://help.aliyun.com/document_detail/147098.html">GetUser</a> or <a href="https://help.aliyun.com/document_detail/141938.html">ListUsers</a> operation to obtain the value of UserId.</p>
     * <blockquote>
     * <p>The parameter name for the user ID is UserId.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>51****</p>
     */
    @NameInMap("OwnerIds")
    public String ownerIds;

    /**
     * <p>The owner type. Valid values:</p>
     * <ul>
     * <li>INSTANCE: the owner of an instance.</li>
     * <li>DATABASE: the owner of a physical database.</li>
     * <li>LOGIC_DATABASE: the owner of a logical database.</li>
     * <li>TABLE: the owner of a physical table.</li>
     * <li>LOGIC_TABLE: the owner of a logical table.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>INSTANCE</p>
     */
    @NameInMap("OwnerType")
    public String ownerType;

    /**
     * <p>The resource ID. The resource ID varies based on the owner type. The mappings between owner types and resource IDs are as follows:</p>
     * <ul>
     * <li>INSTANCE: the InstanceId of the instance. You can call the <a href="https://help.aliyun.com/document_detail/141936.html">ListInstances</a> operation to obtain the value of this parameter.</li>
     * <li>DATABASE: the DatabaseId of the physical database. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the value of this parameter.</li>
     * <li>LOGIC_DATABASE: the DatabaseId of the logical database. You can call the <a href="https://help.aliyun.com/document_detail/141874.html">ListLogicDatabases</a> operation to obtain the value of this parameter.</li>
     * <li>TABLE: the TableId of the physical table. You can call the <a href="https://help.aliyun.com/document_detail/141878.html">ListTables</a> operation to obtain the value of this parameter.</li>
     * <li>LOGIC_TABLE: the TableId of the logical table. You can call the <a href="https://help.aliyun.com/document_detail/141875.html">ListLogicTables</a> operation to obtain the value of this parameter.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>174****</p>
     */
    @NameInMap("ResourceId")
    public String resourceId;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>Move the pointer over the profile picture in the upper-right corner of the page to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static SetOwnersRequest build(java.util.Map<String, ?> map) throws Exception {
        SetOwnersRequest self = new SetOwnersRequest();
        return TeaModel.build(map, self);
    }

    public SetOwnersRequest setOwnerIds(String ownerIds) {
        this.ownerIds = ownerIds;
        return this;
    }
    public String getOwnerIds() {
        return this.ownerIds;
    }

    public SetOwnersRequest setOwnerType(String ownerType) {
        this.ownerType = ownerType;
        return this;
    }
    public String getOwnerType() {
        return this.ownerType;
    }

    public SetOwnersRequest setResourceId(String resourceId) {
        this.resourceId = resourceId;
        return this;
    }
    public String getResourceId() {
        return this.resourceId;
    }

    public SetOwnersRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
