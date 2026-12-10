// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListModelTemplatesShrinkRequest extends TeaModel {
    /**
     * <p>The agent platform.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE_AGENTIC_COMPUTER</p>
     */
    @NameInMap("AgentPlatform")
    public String agentPlatform;

    /**
     * <p>The list of agent platforms. This parameter supports Common. If both AgentPlatform and this list are specified, AgentPlatform takes precedence and this list is ignored. If no platform filter is specified, ENTERPRISE is used by default, and you must explicitly include COMMON to query Common model groups. If you also filter by provider, set the value to Common.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;ENTERPRISE&quot;]</p>
     */
    @NameInMap("AgentPlatformList")
    public java.util.List<String> agentPlatformList;

    /**
     * <p>The name of the agent provider.</p>
     * 
     * <strong>example:</strong>
     * <p>OpenClaw</p>
     */
    @NameInMap("AgentProvider")
    public String agentProvider;

    /**
     * <p>The list of agent providers. This parameter supports Common. If both AgentProvider and this list are specified, AgentProvider takes precedence and this list is ignored. You must explicitly include COMMON in the platform filter when querying Common model groups.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;OpenClaw&quot;]</p>
     */
    @NameInMap("AgentProviderList")
    public java.util.List<String> agentProviderList;

    /**
     * <p>The business type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BizType")
    public Integer bizType;

    /**
     * <p>Specifies whether a model is configured in the group.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("HasModel")
    public Boolean hasModel;

    /**
     * <p>Specifies whether to include the system default group when querying User in the Enterprise and Commercial Edition COMMON or Common authorization list. Default value: false. Matched default groups are ranked after all tenant-created groups.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeSystemDefaultGroup")
    public Boolean includeSystemDefaultGroup;

    /**
     * <p>The display language for the names and descriptions of system default groups. This parameter is also used for name-based searches. Valid values: zh-CN, en-US, ja-JP, and zh-TW. If this parameter is not specified or an unsupported value is provided, Simplified Chinese is used.</p>
     * 
     * <strong>example:</strong>
     * <p>en-US</p>
     */
    @NameInMap("Language")
    public String language;

    /**
     * <p>The list of template group IDs to filter.</p>
     */
    @NameInMap("ModelTemplateIdList")
    public String modelTemplateIdListShrink;

    /**
     * <p>The name of the model group. Fuzzy match is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>coding-openai</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The page number. Pages start from 1. Specifying 0 or 1 returns the same result.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The authorization scope filter. Valid values: ALL_USER, USER_MIXED, and RESOURCE_MIXED in strict uppercase. Case variants and unknown values return an InvalidParameter error. If this parameter is not specified, no filtering is applied. Unlike the create and update operations, RESOURCE_MIXED is allowed in filter scenarios to filter non-Common model groups.</p>
     * 
     * <strong>example:</strong>
     * <p>ALL_USER</p>
     */
    @NameInMap("RefScope")
    public String refScope;

    /**
     * <p>The template source filter. Valid values: User for tenant-created templates (default if not specified) and System for system-preset templates.</p>
     * 
     * <strong>example:</strong>
     * <p>User</p>
     */
    @NameInMap("Source")
    public String source;

    public static ListModelTemplatesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListModelTemplatesShrinkRequest self = new ListModelTemplatesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListModelTemplatesShrinkRequest setAgentPlatform(String agentPlatform) {
        this.agentPlatform = agentPlatform;
        return this;
    }
    public String getAgentPlatform() {
        return this.agentPlatform;
    }

    public ListModelTemplatesShrinkRequest setAgentPlatformList(java.util.List<String> agentPlatformList) {
        this.agentPlatformList = agentPlatformList;
        return this;
    }
    public java.util.List<String> getAgentPlatformList() {
        return this.agentPlatformList;
    }

    public ListModelTemplatesShrinkRequest setAgentProvider(String agentProvider) {
        this.agentProvider = agentProvider;
        return this;
    }
    public String getAgentProvider() {
        return this.agentProvider;
    }

    public ListModelTemplatesShrinkRequest setAgentProviderList(java.util.List<String> agentProviderList) {
        this.agentProviderList = agentProviderList;
        return this;
    }
    public java.util.List<String> getAgentProviderList() {
        return this.agentProviderList;
    }

    public ListModelTemplatesShrinkRequest setBizType(Integer bizType) {
        this.bizType = bizType;
        return this;
    }
    public Integer getBizType() {
        return this.bizType;
    }

    public ListModelTemplatesShrinkRequest setHasModel(Boolean hasModel) {
        this.hasModel = hasModel;
        return this;
    }
    public Boolean getHasModel() {
        return this.hasModel;
    }

    public ListModelTemplatesShrinkRequest setIncludeSystemDefaultGroup(Boolean includeSystemDefaultGroup) {
        this.includeSystemDefaultGroup = includeSystemDefaultGroup;
        return this;
    }
    public Boolean getIncludeSystemDefaultGroup() {
        return this.includeSystemDefaultGroup;
    }

    public ListModelTemplatesShrinkRequest setLanguage(String language) {
        this.language = language;
        return this;
    }
    public String getLanguage() {
        return this.language;
    }

    public ListModelTemplatesShrinkRequest setModelTemplateIdListShrink(String modelTemplateIdListShrink) {
        this.modelTemplateIdListShrink = modelTemplateIdListShrink;
        return this;
    }
    public String getModelTemplateIdListShrink() {
        return this.modelTemplateIdListShrink;
    }

    public ListModelTemplatesShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListModelTemplatesShrinkRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListModelTemplatesShrinkRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListModelTemplatesShrinkRequest setRefScope(String refScope) {
        this.refScope = refScope;
        return this;
    }
    public String getRefScope() {
        return this.refScope;
    }

    public ListModelTemplatesShrinkRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
