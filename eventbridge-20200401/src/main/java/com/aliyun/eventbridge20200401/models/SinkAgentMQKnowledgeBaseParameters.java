// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eventbridge20200401.models;

import com.aliyun.tea.*;

public class SinkAgentMQKnowledgeBaseParameters extends TeaModel {
    /**
     * <p>The AgentMQ data catalog to which the destination knowledge base belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my_catalog</p>
     */
    @NameInMap("Catalog")
    public String catalog;

    /**
     * <p>The knowledge base ID returned by AgentMQ, which must correspond to the specified catalog, namespace, and knowledge base name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-0123456789abcdef</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The name of the AgentMQ knowledge base in the specified namespace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-knowledge-base</p>
     */
    @NameInMap("KnowledgeBaseName")
    public String knowledgeBaseName;

    /**
     * <p>The namespace to which the destination knowledge base belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my_namespace</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    /**
     * <p>The name of the RAM role that authorizes EventBridge to write to the destination knowledge base.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>EventBridgeInvokeAgentMQRole</p>
     */
    @NameInMap("RoleName")
    public String roleName;

    public static SinkAgentMQKnowledgeBaseParameters build(java.util.Map<String, ?> map) throws Exception {
        SinkAgentMQKnowledgeBaseParameters self = new SinkAgentMQKnowledgeBaseParameters();
        return TeaModel.build(map, self);
    }

    public SinkAgentMQKnowledgeBaseParameters setCatalog(String catalog) {
        this.catalog = catalog;
        return this;
    }
    public String getCatalog() {
        return this.catalog;
    }

    public SinkAgentMQKnowledgeBaseParameters setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public SinkAgentMQKnowledgeBaseParameters setKnowledgeBaseName(String knowledgeBaseName) {
        this.knowledgeBaseName = knowledgeBaseName;
        return this;
    }
    public String getKnowledgeBaseName() {
        return this.knowledgeBaseName;
    }

    public SinkAgentMQKnowledgeBaseParameters setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

    public SinkAgentMQKnowledgeBaseParameters setRoleName(String roleName) {
        this.roleName = roleName;
        return this;
    }
    public String getRoleName() {
        return this.roleName;
    }

}
