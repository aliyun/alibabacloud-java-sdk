// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboardImportMount extends TeaModel {
    /**
     * <p>The dataset ID of the current workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>d-example</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>The dataset type.</p>
     * 
     * <strong>example:</strong>
     * <p>nas</p>
     */
    @NameInMap("DataSourceType")
    public String dataSourceType;

    /**
     * <p>The dataset version.</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("DataSourceVersion")
    public String dataSourceVersion;

    /**
     * <p>The container mount ID.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4e5f6</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The platform-assigned read-only container path.</p>
     * 
     * <strong>example:</strong>
     * <p>/mnt/imports/a1b2c3d4e5f6</p>
     */
    @NameInMap("MountPath")
    public String mountPath;

    /**
     * <p>The subdirectory relative to the dataset root directory.</p>
     * 
     * <strong>example:</strong>
     * <p>experiments/2026</p>
     */
    @NameInMap("SourceSubPath")
    public String sourceSubPath;

    public static PaiDashboardImportMount build(java.util.Map<String, ?> map) throws Exception {
        PaiDashboardImportMount self = new PaiDashboardImportMount();
        return TeaModel.build(map, self);
    }

    public PaiDashboardImportMount setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public PaiDashboardImportMount setDataSourceType(String dataSourceType) {
        this.dataSourceType = dataSourceType;
        return this;
    }
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    public PaiDashboardImportMount setDataSourceVersion(String dataSourceVersion) {
        this.dataSourceVersion = dataSourceVersion;
        return this;
    }
    public String getDataSourceVersion() {
        return this.dataSourceVersion;
    }

    public PaiDashboardImportMount setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public PaiDashboardImportMount setMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }
    public String getMountPath() {
        return this.mountPath;
    }

    public PaiDashboardImportMount setSourceSubPath(String sourceSubPath) {
        this.sourceSubPath = sourceSubPath;
        return this;
    }
    public String getSourceSubPath() {
        return this.sourceSubPath;
    }

}
