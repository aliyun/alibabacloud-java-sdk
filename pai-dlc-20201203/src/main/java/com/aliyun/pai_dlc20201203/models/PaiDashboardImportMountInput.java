// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class PaiDashboardImportMountInput extends TeaModel {
    /**
     * <p>与 Uri 二选一。</p>
     * 
     * <strong>example:</strong>
     * <p>d-example</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>仅适用于 DataSourceId。</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("DataSourceVersion")
    public String dataSourceVersion;

    /**
     * <p>12 位小写十六进制字符串。可省略，更换来源、版本、子目录或角色时使用新标识。</p>
     * 
     * <strong>example:</strong>
     * <p>a1b2c3d4e5f6</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>仅适用于 OSS 数据集 ID 或 oss:// 直挂地址。请指定同一账号下已授权的角色。工作空间策略要求指定角色时必填。</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:role/oss-readonly</p>
     */
    @NameInMap("RoleArn")
    public String roleArn;

    /**
     * <p>仅适用于 DataSourceId。省略时挂载整个数据集目录。</p>
     * 
     * <strong>example:</strong>
     * <p>experiments/2026</p>
     */
    @NameInMap("SourceSubPath")
    public String sourceSubPath;

    /**
     * <p>与 DataSourceId 二选一。支持 nas://、oss://、cpfs:// 和 bmcpfs://。将目录写在 URI 中，勿包含密钥、签名或查询参数。</p>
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
