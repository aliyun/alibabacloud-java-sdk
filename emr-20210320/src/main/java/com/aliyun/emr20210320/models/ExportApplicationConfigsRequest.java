// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class ExportApplicationConfigsRequest extends TeaModel {
    /**
     * <p>The list of application configurations to export.</p>
     */
    @NameInMap("ApplicationConfigFiles")
    public java.util.List<ApplicationConfigFile> applicationConfigFiles;

    /**
     * <p>The cluster ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>c-b933c5aac8fe****</p>
     */
    @NameInMap("ClusterId")
    public String clusterId;

    /**
     * <p>The configuration scope. Valid values: CLUSTER, NODE_GROUP, NODE, and ALL.</p>
     * 
     * <strong>example:</strong>
     * <p>CLUSTER</p>
     */
    @NameInMap("ConfigScope")
    public String configScope;

    /**
     * <p>The export mode for service configurations. Valid values:</p>
     * <ul>
     * <li>MODIFICATION</li>
     * <li>ALL</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MODIFICATION</p>
     */
    @NameInMap("ExportMode")
    public String exportMode;

    /**
     * <p>The file format for exporting application configurations. Valid values:</p>
     * <ul>
     * <li>JSON</li>
     * <li>XML</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>XML</p>
     */
    @NameInMap("FileFormat")
    public String fileFormat;

    /**
     * <p>The list of node group IDs.</p>
     */
    @NameInMap("NodeGroupIds")
    public java.util.List<String> nodeGroupIds;

    /**
     * <p>The list of node IDs.</p>
     */
    @NameInMap("NodeIds")
    public java.util.List<String> nodeIds;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ExportApplicationConfigsRequest build(java.util.Map<String, ?> map) throws Exception {
        ExportApplicationConfigsRequest self = new ExportApplicationConfigsRequest();
        return TeaModel.build(map, self);
    }

    public ExportApplicationConfigsRequest setApplicationConfigFiles(java.util.List<ApplicationConfigFile> applicationConfigFiles) {
        this.applicationConfigFiles = applicationConfigFiles;
        return this;
    }
    public java.util.List<ApplicationConfigFile> getApplicationConfigFiles() {
        return this.applicationConfigFiles;
    }

    public ExportApplicationConfigsRequest setClusterId(String clusterId) {
        this.clusterId = clusterId;
        return this;
    }
    public String getClusterId() {
        return this.clusterId;
    }

    public ExportApplicationConfigsRequest setConfigScope(String configScope) {
        this.configScope = configScope;
        return this;
    }
    public String getConfigScope() {
        return this.configScope;
    }

    public ExportApplicationConfigsRequest setExportMode(String exportMode) {
        this.exportMode = exportMode;
        return this;
    }
    public String getExportMode() {
        return this.exportMode;
    }

    public ExportApplicationConfigsRequest setFileFormat(String fileFormat) {
        this.fileFormat = fileFormat;
        return this;
    }
    public String getFileFormat() {
        return this.fileFormat;
    }

    public ExportApplicationConfigsRequest setNodeGroupIds(java.util.List<String> nodeGroupIds) {
        this.nodeGroupIds = nodeGroupIds;
        return this;
    }
    public java.util.List<String> getNodeGroupIds() {
        return this.nodeGroupIds;
    }

    public ExportApplicationConfigsRequest setNodeIds(java.util.List<String> nodeIds) {
        this.nodeIds = nodeIds;
        return this;
    }
    public java.util.List<String> getNodeIds() {
        return this.nodeIds;
    }

    public ExportApplicationConfigsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}
