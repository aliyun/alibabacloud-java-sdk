// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dlfnext20250310.models;

import com.aliyun.tea.*;

public class CleanRoomOutputDestinationSpec extends TeaModel {
    /**
     * <p>创建者账号下的非共享托管 Paimon catalog ID（最长 64 个字符；destinationType 为 TABLE 时必填）。</p>
     * 
     * <strong>example:</strong>
     * <p>clg-paimon-0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("catalogId")
    public String catalogId;

    /**
     * <p>目标 Paimon catalog 中已存在的非 system 数据库名称（最长 128 个字符；destinationType 为 TABLE 时必填）。</p>
     * 
     * <strong>example:</strong>
     * <p>cleanroom_outputs</p>
     */
    @NameInMap("databaseName")
    public String databaseName;

    /**
     * <p>输出目标类型，当前仅支持 TABLE。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TABLE</p>
     */
    @NameInMap("destinationType")
    public String destinationType;

    /**
     * <p>目标表格式（可选），仅支持 PAIMON，省略时默认为 PAIMON。</p>
     * 
     * <strong>example:</strong>
     * <p>PAIMON</p>
     */
    @NameInMap("tableFormat")
    public String tableFormat;

    public static CleanRoomOutputDestinationSpec build(java.util.Map<String, ?> map) throws Exception {
        CleanRoomOutputDestinationSpec self = new CleanRoomOutputDestinationSpec();
        return TeaModel.build(map, self);
    }

    public CleanRoomOutputDestinationSpec setCatalogId(String catalogId) {
        this.catalogId = catalogId;
        return this;
    }
    public String getCatalogId() {
        return this.catalogId;
    }

    public CleanRoomOutputDestinationSpec setDatabaseName(String databaseName) {
        this.databaseName = databaseName;
        return this;
    }
    public String getDatabaseName() {
        return this.databaseName;
    }

    public CleanRoomOutputDestinationSpec setDestinationType(String destinationType) {
        this.destinationType = destinationType;
        return this;
    }
    public String getDestinationType() {
        return this.destinationType;
    }

    public CleanRoomOutputDestinationSpec setTableFormat(String tableFormat) {
        this.tableFormat = tableFormat;
        return this;
    }
    public String getTableFormat() {
        return this.tableFormat;
    }

}
