// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobDataSourceConfig extends TeaModel {
    /**
     * <p>智算 CPFS 接入点 ID</p>
     * 
     * <strong>example:</strong>
     * <p>ap-example</p>
     */
    @NameInMap("AccessPointId")
    public String accessPointId;

    /**
     * <p>数据源 ID，与 Uri、ModelId 三选一</p>
     * 
     * <strong>example:</strong>
     * <p>d-gx8xxxxx</p>
     */
    @NameInMap("DataSourceId")
    public String dataSourceId;

    /**
     * <p>数据源版本</p>
     * 
     * <strong>example:</strong>
     * <p>v1</p>
     */
    @NameInMap("DataSourceVersion")
    public String dataSourceVersion;

    /**
     * <p>是否启用数据缓存</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("EnableCache")
    public Boolean enableCache;

    /**
     * <p>要挂载的 ModelGallery 模型 ID，使用有权访问的模型最新版本。与 DataSourceId、Uri 三选一；模型挂载仅支持只读访问。</p>
     * 
     * <strong>example:</strong>
     * <p>model-v63llpfh7u824imbni</p>
     */
    @NameInMap("ModelId")
    public String modelId;

    /**
     * <p>挂载访问模式</p>
     * 
     * <strong>example:</strong>
     * <p>RO</p>
     */
    @NameInMap("MountAccess")
    public String mountAccess;

    /**
     * <p>工作容器内的绝对挂载路径，RLJob 数据源必填</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/mnt/input</p>
     */
    @NameInMap("MountPath")
    public String mountPath;

    /**
     * <p>数据源扩展配置</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Options")
    public String options;

    /**
     * <p>访问该数据源使用的 RAM 角色 ARN</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1872xxxxxxxxx:role/account-pai-prod</p>
     */
    @NameInMap("RoleArn")
    public String roleArn;

    /**
     * <p>访问数据源使用的角色链 JSON 字符串</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("RoleChain")
    public String roleChain;

    /**
     * <p>数据源 URI，与 DataSourceId、ModelId 三选一</p>
     * 
     * <strong>example:</strong>
     * <p>oss://example-bucket/data/</p>
     */
    @NameInMap("Uri")
    public String uri;

    public static RLJobDataSourceConfig build(java.util.Map<String, ?> map) throws Exception {
        RLJobDataSourceConfig self = new RLJobDataSourceConfig();
        return TeaModel.build(map, self);
    }

    public RLJobDataSourceConfig setAccessPointId(String accessPointId) {
        this.accessPointId = accessPointId;
        return this;
    }
    public String getAccessPointId() {
        return this.accessPointId;
    }

    public RLJobDataSourceConfig setDataSourceId(String dataSourceId) {
        this.dataSourceId = dataSourceId;
        return this;
    }
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    public RLJobDataSourceConfig setDataSourceVersion(String dataSourceVersion) {
        this.dataSourceVersion = dataSourceVersion;
        return this;
    }
    public String getDataSourceVersion() {
        return this.dataSourceVersion;
    }

    public RLJobDataSourceConfig setEnableCache(Boolean enableCache) {
        this.enableCache = enableCache;
        return this;
    }
    public Boolean getEnableCache() {
        return this.enableCache;
    }

    public RLJobDataSourceConfig setModelId(String modelId) {
        this.modelId = modelId;
        return this;
    }
    public String getModelId() {
        return this.modelId;
    }

    public RLJobDataSourceConfig setMountAccess(String mountAccess) {
        this.mountAccess = mountAccess;
        return this;
    }
    public String getMountAccess() {
        return this.mountAccess;
    }

    public RLJobDataSourceConfig setMountPath(String mountPath) {
        this.mountPath = mountPath;
        return this;
    }
    public String getMountPath() {
        return this.mountPath;
    }

    public RLJobDataSourceConfig setOptions(String options) {
        this.options = options;
        return this;
    }
    public String getOptions() {
        return this.options;
    }

    public RLJobDataSourceConfig setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public RLJobDataSourceConfig setRoleChain(String roleChain) {
        this.roleChain = roleChain;
        return this;
    }
    public String getRoleChain() {
        return this.roleChain;
    }

    public RLJobDataSourceConfig setUri(String uri) {
        this.uri = uri;
        return this;
    }
    public String getUri() {
        return this.uri;
    }

}
