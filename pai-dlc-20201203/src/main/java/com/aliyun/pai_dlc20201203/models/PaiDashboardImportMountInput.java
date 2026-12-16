// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboardImportMountInput extends TeaModel {
    /**
     * <p>The dataset ID of the current workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>d-example</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>The dataset version.</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("DataSourceVersion")
    public String dataSourceVersion;

    /**
     * <p>A 12-character lowercase hexadecimal string. It can be omitted. Use a new identifier when changing the dataset, version, or subdirectory.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4e5f6</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>If omitted, the entire dataset directory is mounted.</p>
     * 
     * <strong>example:</strong>
     * <p>experiments/2026</p>
     */
    @NameInMap("SourceSubPath")
    public String sourceSubPath;

    public static PaiDashboardImportMountInput build(java.util.Map<String, ?> map) throws Exception {
        PaiDashboardImportMountInput self = new PaiDashboardImportMountInput();
        return TeaModel.build(map, self);
    }

    public PaiDashboardImportMountInput setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public PaiDashboardImportMountInput setDataSourceVersion(String dataSourceVersion) {
        this.dataSourceVersion = dataSourceVersion;
        return this;
    }
    public String getDataSourceVersion() {
        return this.dataSourceVersion;
    }

    public PaiDashboardImportMountInput setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public PaiDashboardImportMountInput setSourceSubPath(String sourceSubPath) {
        this.sourceSubPath = sourceSubPath;
        return this;
    }
    public String getSourceSubPath() {
        return this.sourceSubPath;
    }

}
