// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ApplicationConfig extends TeaModel {
    /**
     * <p>The application name. You can view the list of application names for each EMR release on the cluster creation page in the EMR console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>HDFS</p>
     */
    @NameInMap("ApplicationName")
    public String applicationName;

    /**
     * <p>The configuration file name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hdfs-site.xml</p>
     */
    @NameInMap("ConfigFileName")
    public String configFileName;

    /**
     * <p>The configuration item key.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dfs.namenode.checkpoint.period</p>
     */
    @NameInMap("ConfigItemKey")
    public String configItemKey;

    /**
     * <p>The configuration item value.</p>
     * 
     * <strong>example:</strong>
     * <p>3600s</p>
     */
    @NameInMap("ConfigItemValue")
    public String configItemValue;

    /**
     * <p>The configuration scope. Valid values:</p>
     * <ul>
     * <li>CLUSTER: Cluster level.</li>
     * <li>NODE_GROUP: Node group level.</li>
     * </ul>
     * <p>Default value: CLUSTER.</p>
     * 
     * <strong>example:</strong>
     * <p>NODE_GROUP</p>
     */
    @NameInMap("ConfigScope")
    public String configScope;

    /**
     * <p>The node group ID. This parameter takes effect when ConfigScope is set to NODE_GROUP. The NodeGroupId parameter takes precedence over NodeGroupName.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-869471354ecd****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The node group name. This parameter takes effect when ConfigScope is set to NODE_GROUP and NodeGroupId is empty.</p>
     * 
     * <strong>example:</strong>
     * <p>core-1</p>
     */
    @NameInMap("NodeGroupName")
    public String nodeGroupName;

    public static ApplicationConfig build(java.util.Map<String, ?> map) throws Exception {
        ApplicationConfig self = new ApplicationConfig();
        return TeaModel.build(map, self);
    }

    public ApplicationConfig setApplicationName(String applicationName) {
        this.applicationName = applicationName;
        return this;
    }
    public String getApplicationName() {
        return this.applicationName;
    }

    public ApplicationConfig setConfigFileName(String configFileName) {
        this.configFileName = configFileName;
        return this;
    }
    public String getConfigFileName() {
        return this.configFileName;
    }

    public ApplicationConfig setConfigItemKey(String configItemKey) {
        this.configItemKey = configItemKey;
        return this;
    }
    public String getConfigItemKey() {
        return this.configItemKey;
    }

    public ApplicationConfig setConfigItemValue(String configItemValue) {
        this.configItemValue = configItemValue;
        return this;
    }
    public String getConfigItemValue() {
        return this.configItemValue;
    }

    public ApplicationConfig setConfigScope(String configScope) {
        this.configScope = configScope;
        return this;
    }
    public String getConfigScope() {
        return this.configScope;
    }

    public ApplicationConfig setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public ApplicationConfig setNodeGroupName(String nodeGroupName) {
        this.nodeGroupName = nodeGroupName;
        return this;
    }
    public String getNodeGroupName() {
        return this.nodeGroupName;
    }

}
