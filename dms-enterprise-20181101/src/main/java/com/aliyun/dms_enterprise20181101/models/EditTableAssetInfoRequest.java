// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class EditTableAssetInfoRequest extends TeaModel {
    /**
     * <p>The business description of the table (AI-enhanced description), which is used for semantic table search. If you leave this parameter empty, the original description is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>Stores basic user order information, including order status, amount, and shipping address</p>
     */
    @NameInMap("AssetDescription")
    public String assetDescription;

    /**
     * <p>The database ID. You can call the <a href="https://help.aliyun.com/document_detail/141873.html">ListDatabases</a> operation to obtain the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1***</p>
     */
    @NameInMap("DbId")
    public String dbId;

    /**
     * <p>The business summary of the table, which is used for semantic table search. If you leave this parameter empty, the original summary is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>Primary order table</p>
     */
    @NameInMap("Summary")
    public String summary;

    /**
     * <p>The table name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>order_info</p>
     */
    @NameInMap("TableName")
    public String tableName;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>Move the pointer over the profile picture in the upper-right corner of the console to view the tenant ID. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The Chinese name of the table. If you leave this parameter empty, the original value remains unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>Order information table</p>
     */
    @NameInMap("Title")
    public String title;

    public static EditTableAssetInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        EditTableAssetInfoRequest self = new EditTableAssetInfoRequest();
        return TeaModel.build(map, self);
    }

    public EditTableAssetInfoRequest setAssetDescription(String assetDescription) {
        this.assetDescription = assetDescription;
        return this;
    }
    public String getAssetDescription() {
        return this.assetDescription;
    }

    public EditTableAssetInfoRequest setDbId(String dbId) {
        this.dbId = dbId;
        return this;
    }
    public String getDbId() {
        return this.dbId;
    }

    public EditTableAssetInfoRequest setSummary(String summary) {
        this.summary = summary;
        return this;
    }
    public String getSummary() {
        return this.summary;
    }

    public EditTableAssetInfoRequest setTableName(String tableName) {
        this.tableName = tableName;
        return this;
    }
    public String getTableName() {
        return this.tableName;
    }

    public EditTableAssetInfoRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public EditTableAssetInfoRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
