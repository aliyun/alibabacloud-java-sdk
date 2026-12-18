// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboardImportMountInput extends TeaModel {
    /**
     * <p>This parameter is mutually exclusive with Uri.</p>
     * 
     * <strong>example:</strong>
     * <p>d-example</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>This parameter applies only to DataSourceId.</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("DataSourceVersion")
    public String dataSourceVersion;

    /**
     * <p>The 12-character lowercase hexadecimal string. This parameter is optional. Use a new identifier when you change the source, version, subdirectory, or role.</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4e5f6</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>This parameter applies only to OSS dataset IDs or oss:// inline mount addresses. Specify an authorized role within the same account. This parameter is required if the workspace policy requires you to specify a role.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:role/oss-readonly</p>
     */
    @NameInMap("RoleArn")
    public String roleArn;

    /**
     * <p>This parameter applies only to DataSourceId. If this parameter is omitted, the entire dataset directory is mounted.</p>
     * 
     * <strong>example:</strong>
     * <p>experiments/2026</p>
     */
    @NameInMap("SourceSubPath")
    public String sourceSubPath;

    /**
     * <p>This parameter is mutually exclusive with DataSourceId. Supported URI schemes include nas://, oss://, cpfs://, and bmcpfs://. Include the directory in the URI. Do not include keys, signatures, or query parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket.oss-cn-hangzhou-internal.aliyuncs.com/logs/</p>
     */
    @NameInMap("Uri")
    public String uri;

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

    public PaiDashboardImportMountInput setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public PaiDashboardImportMountInput setSourceSubPath(String sourceSubPath) {
        this.sourceSubPath = sourceSubPath;
        return this;
    }
    public String getSourceSubPath() {
        return this.sourceSubPath;
    }

    public PaiDashboardImportMountInput setUri(String uri) {
        this.uri = uri;
        return this;
    }
    public String getUri() {
        return this.uri;
    }

}
