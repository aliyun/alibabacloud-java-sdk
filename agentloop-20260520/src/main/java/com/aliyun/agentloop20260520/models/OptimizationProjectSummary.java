// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class OptimizationProjectSummary extends TeaModel {
    /**
     * <p>The name of the associated AgentSpace.</p>
     * 
     * <strong>example:</strong>
     * <p>wx-coding</p>
     */
    @NameInMap("agentSpaceName")
    public String agentSpaceName;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-30T07:00:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The description of the optimization project.</p>
     * 
     * <strong>example:</strong>
     * <p>Improve issue troubleshooting and answer accuracy</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name of the optimization project.</p>
     * 
     * <strong>example:</strong>
     * <p>DingTalk Q&amp;A optimization</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The ID of the optimization project.</p>
     * 
     * <strong>example:</strong>
     * <p>optproj_8829da60c21d48189a2c058fd61d83db</p>
     */
    @NameInMap("projectId")
    public String projectId;

    /**
     * <p>The name of the optimization project.</p>
     * 
     * <strong>example:</strong>
     * <p>dingtalk-qa</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The ID of the region where the project is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The status of the optimization project. Projects that can be queried are in the Active state.</p>
     * 
     * <strong>example:</strong>
     * <p>Active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The runtime mode, filter scope, and automation summary.</p>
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

    public static OptimizationProjectSummary build(java.util.Map<String, ?> map) throws Exception {
        OptimizationProjectSummary self = new OptimizationProjectSummary();
        return TeaModel.build(map, self);
    }

    public OptimizationProjectSummary setAgentSpaceName(String agentSpaceName) {
        this.agentSpaceName = agentSpaceName;
        return this;
    }
    public String getAgentSpaceName() {
        return this.agentSpaceName;
    }

    public OptimizationProjectSummary setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public OptimizationProjectSummary setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public OptimizationProjectSummary setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public OptimizationProjectSummary setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public OptimizationProjectSummary setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public OptimizationProjectSummary setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public OptimizationProjectSummary setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public OptimizationProjectSummary setSummary(java.util.Map<String, ?> summary) {
        this.summary = summary;
        return this;
    }
    public java.util.Map<String, ?> getSummary() {
        return this.summary;
    }

    public OptimizationProjectSummary setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

}
