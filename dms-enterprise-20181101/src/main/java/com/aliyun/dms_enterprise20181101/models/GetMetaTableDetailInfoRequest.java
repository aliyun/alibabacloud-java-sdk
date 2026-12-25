// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class GetMetaTableDetailInfoRequest extends TeaModel {
    /**
     * <p>The user ID of the API caller.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("RealLoginUserUid")
    public String realLoginUserUid;

    /**
     * <p>The GUID of the table in DMS.</p>
     * <blockquote>
     * <ul>
     * <li><p>For a logical database, call the <a href="https://help.aliyun.com/document_detail/141875.html">ListLogicTables</a> operation and set the ReturnGuid parameter to true.</p>
     * </li>
     * <li><p>For a physical database, call the <a href="https://help.aliyun.com/document_detail/141878.html">ListTables</a> operation and set the ReturnGuid parameter to true.</p>
     * </li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>IDB_L_9032.db-test.yuyang_test</p>
     */
    @NameInMap("TableGuid")
    public String tableGuid;

    /**
     * <p>The tenant ID.</p>
     * <blockquote>
     * <p>You can find the tenant ID by hovering over your profile picture in the upper-right corner of the console. For more information, see <a href="https://help.aliyun.com/document_detail/181330.html">View tenant information</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static GetMetaTableDetailInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMetaTableDetailInfoRequest self = new GetMetaTableDetailInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetMetaTableDetailInfoRequest setRealLoginUserUid(String realLoginUserUid) {
        this.realLoginUserUid = realLoginUserUid;
        return this;
    }
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public GetMetaTableDetailInfoRequest setTableGuid(String tableGuid) {
        this.tableGuid = tableGuid;
        return this;
    }
    public String getTableGuid() {
        return this.tableGuid;
    }

    public GetMetaTableDetailInfoRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}
