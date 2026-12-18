// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eventbridge20200401.models;

import com.aliyun.tea.*;

public class SinkLingqueKnowledgeBaseParameters extends TeaModel {
    /**
     * <p>The AgentKey of the Chatbot workspace, used to identify the workspace to which the target knowledge base belongs. You must obtain the AgentKey after your account is added to the whitelist by Chatbot. You can view the AgentKey in the Chatbot console.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1a2b3c4d5e6f****</p>
     */
    @NameInMap("AgentKey")
    public String agentKey;

    /**
     * <p>The category ID of the Chatbot knowledge base. The category must belong to the workspace specified by AgentKey. You can view the category ID in the Chatbot console. If the category ID does not exist or belongs to a different workspace, the Cat.NotFound.CatNotFound error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567</p>
     */
    @NameInMap("CategoryId")
    public Long categoryId;

    /**
     * <p>The document parsing and chunking configuration. This is a JSON string that follows the same format as the Config parameter of the Chatbot CreateDoc operation. If this parameter is not specified, the default parsing and chunking policy of Chatbot is used.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The effective end time of the document. The time must be in UTC and in the same format as StartDate. If this parameter is not specified, the effective end time is not set or modified.</p>
     * 
     * <strong>example:</strong>
     * <p>2027-12-14T00:00:00Z</p>
     */
    @NameInMap("EndDate")
    public String endDate;

    /**
     * <p>The name of the Resource Access Management (RAM) role that EventBridge is authorized to assume under your account to access the Chatbot knowledge base. You must create the role in the RAM console and set the trusted service to Event Bus.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AliyunEventBridgeDefaultRole</p>
     */
    @NameInMap("RoleName")
    public String roleName;

    /**
     * <p>The effective start time of the document. The time must be in UTC and in the yyyy-MM-dd&quot;T&quot;HH:mm:ss&quot;Z&quot; format. If this parameter is not specified, the effective start time is not set or modified.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-14T00:00:00Z</p>
     */
    @NameInMap("StartDate")
    public String startDate;

    /**
     * <p>The list of tag IDs. This parameter follows the same format as the TagIds parameter (List<Long>) of the Chatbot CreateDoc or SyncDoc operation. If a specified tag does not exist, the Gtag.NotFound.Tag error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[123,456]</p>
     */
    @NameInMap("TagIds")
    public java.util.List<Long> tagIds;

    public static SinkLingqueKnowledgeBaseParameters build(java.util.Map<String, ?> map) throws Exception {
        SinkLingqueKnowledgeBaseParameters self = new SinkLingqueKnowledgeBaseParameters();
        return TeaModel.build(map, self);
    }

    public SinkLingqueKnowledgeBaseParameters setAgentKey(String agentKey) {
        this.agentKey = agentKey;
        return this;
    }
    public String getAgentKey() {
        return this.agentKey;
    }

    public SinkLingqueKnowledgeBaseParameters setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
        return this;
    }
    public Long getCategoryId() {
        return this.categoryId;
    }

    public SinkLingqueKnowledgeBaseParameters setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public SinkLingqueKnowledgeBaseParameters setEndDate(String endDate) {
        this.endDate = endDate;
        return this;
    }
    public String getEndDate() {
        return this.endDate;
    }

    public SinkLingqueKnowledgeBaseParameters setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }
    public String getRoleName() {
        return this.roleName;
    }

    public SinkLingqueKnowledgeBaseParameters setStartDate(String startDate) {
        this.startDate = startDate;
        return this;
    }
    public String getStartDate() {
        return this.startDate;
    }

    public SinkLingqueKnowledgeBaseParameters setTagIds(java.util.List<Long> tagIds) {
        this.tagIds = tagIds;
        return this;
    }
    public java.util.List<Long> getTagIds() {
        return this.tagIds;
    }

}
