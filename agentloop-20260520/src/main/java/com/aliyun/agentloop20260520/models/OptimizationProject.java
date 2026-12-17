// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class OptimizationProject extends TeaModel {
    /**
     * <p>The name of the associated AgentSpace.</p>
     * 
     * <strong>example:</strong>
     * <p>wx-coding</p>
     */
    @NameInMap("agentSpaceName")
    public String agentSpaceName;

    /**
     * <p>The project configuration, including the trajectoryFilter object.</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T07:00:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The optimization project description.</p>
     * 
     * <strong>example:</strong>
     * <p>Improve issue identification and answer accuracy</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The optimization project display name.</p>
     * 
     * <strong>example:</strong>
     * <p>DingTalk Q&amp;A optimization</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The optimization project ID.</p>
     * 
     * <strong>example:</strong>
     * <p>optproj_8829da60c21d48189a2c058fd61d83db</p>
     */
    @NameInMap("projectId")
    public String projectId;

    /**
     * <p>The optimization project name.</p>
     * 
     * <strong>example:</strong>
     * <p>dingtalk-qa</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The region where the project is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The directly associated resources.</p>
     */
    @NameInMap("resources")
    public java.util.List<OptimizationProjectResource> resources;

    /**
     * <p>Projects that can be queried are in the Active state.</p>
     * 
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The execution mode, filter scope, and automated summary.</p>
     */
    @NameInMap("summary")
    public java.util.Map<String, ?> summary;

    /**
     * <p>The update time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T08:00:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    public static OptimizationProject build(java.util.Map<String, ?> map) throws Exception {
        OptimizationProject self = new OptimizationProject();
        return TeaModel.build(map, self);
    }

    public OptimizationProject setAgentSpaceName(String agentSpaceName) {
        this.agentSpaceName = agentSpaceName;
        return this;
    }
    public String getAgentSpaceName() {
        return this.agentSpaceName;
    }

    public OptimizationProject setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public OptimizationProject setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public OptimizationProject setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public OptimizationProject setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public OptimizationProject setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public OptimizationProject setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public OptimizationProject setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public OptimizationProject setResources(java.util.List<OptimizationProjectResource> resources) {
        this.resources = resources;
        return this;
    }
    public java.util.List<OptimizationProjectResource> getResources() {
        return this.resources;
    }

    public OptimizationProject setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public OptimizationProject setSummary(java.util.Map<String, ?> summary) {
        this.summary = summary;
        return this;
    }
    public java.util.Map<String, ?> getSummary() {
        return this.summary;
    }

    public OptimizationProject setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

}
