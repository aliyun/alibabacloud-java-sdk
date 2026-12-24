// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ExperimentConfig extends TeaModel {
    /**
     * <p>The ID of the endpoint connector. This parameter is required when the mode is set to user or agent.</p>
     * 
     * <strong>example:</strong>
     * <p>otv-odezh-1x1h75w7330v19783f2n4ootvro96751</p>
     */
    @NameInMap("endpointConnectorId")
    public String endpointConnectorId;

    /**
     * <p>The experiment label (A/B/C/D/E).</p>
     * 
     * <strong>example:</strong>
     * <p>A</p>
     */
    @NameInMap("label")
    public String label;

    /**
     * <p>The model name. Set this parameter to agent for agent scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>qwen-max</p>
     */
    @NameInMap("modelName")
    public String modelName;

    /**
     * <p>The model parameters.</p>
     */
    @NameInMap("modelParameters")
    public ModelParameters modelParameters;

    /**
     * <p>The model provider. Valid values: dashscope (default), user, and agent.</p>
     * 
     * <strong>example:</strong>
     * <p>dashscope</p>
     */
    @NameInMap("modelProvider")
    public String modelProvider;

    /**
     * <p>The experiment name.</p>
     * 
     * <strong>example:</strong>
     * <p>baseline</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The prompt message template. This template supports the {{variable name}} placeholder.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;role&quot;:&quot;user&quot;,&quot;content&quot;:&quot;Please answer: {{question}}&quot;}]</p>
     */
    @NameInMap("promptTemplate")
    public java.util.List<PromptTemplateItem> promptTemplate;

    /**
     * <p>The request body template for the agent. This parameter is required in agent mode and supports the {{variable name}} placeholder.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;input&quot;:&quot;{{question}}&quot;}</p>
     */
    @NameInMap("requestBodyTemplate")
    public String requestBodyTemplate;

    /**
     * <p>The request header template for the agent. This parameter is optional in agent mode and supports the {{variable name}} placeholder.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Content-Type: application/json&quot; }</p>
     */
    @NameInMap("requestHeaderTemplate")
    public String requestHeaderTemplate;

    /**
     * <p>The request method for the agent. Valid values: POST (default) and GET.</p>
     * 
     * <strong>example:</strong>
     * <p>POST</p>
     */
    @NameInMap("requestMethod")
    public String requestMethod;

    public static ExperimentConfig build(java.util.Map<String, ?> map) throws Exception {
        ExperimentConfig self = new ExperimentConfig();
        return TeaModel.build(map, self);
    }

    public ExperimentConfig setEndpointConnectorId(String endpointConnectorId) {
        this.endpointConnectorId = endpointConnectorId;
        return this;
    }
    public String getEndpointConnectorId() {
        return this.endpointConnectorId;
    }

    public ExperimentConfig setLabel(String label) {
        this.label = label;
        return this;
    }
    public String getLabel() {
        return this.label;
    }

    public ExperimentConfig setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public ExperimentConfig setModelParameters(ModelParameters modelParameters) {
        this.modelParameters = modelParameters;
        return this;
    }
    public ModelParameters getModelParameters() {
        return this.modelParameters;
    }

    public ExperimentConfig setModelProvider(String modelProvider) {
        this.modelProvider = modelProvider;
        return this;
    }
    public String getModelProvider() {
        return this.modelProvider;
    }

    public ExperimentConfig setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ExperimentConfig setPromptTemplate(java.util.List<PromptTemplateItem> promptTemplate) {
        this.promptTemplate = promptTemplate;
        return this;
    }
    public java.util.List<PromptTemplateItem> getPromptTemplate() {
        return this.promptTemplate;
    }

    public ExperimentConfig setRequestBodyTemplate(String requestBodyTemplate) {
        this.requestBodyTemplate = requestBodyTemplate;
        return this;
    }
    public String getRequestBodyTemplate() {
        return this.requestBodyTemplate;
    }

    public ExperimentConfig setRequestHeaderTemplate(String requestHeaderTemplate) {
        this.requestHeaderTemplate = requestHeaderTemplate;
        return this;
    }
    public String getRequestHeaderTemplate() {
        return this.requestHeaderTemplate;
    }

    public ExperimentConfig setRequestMethod(String requestMethod) {
        this.requestMethod = requestMethod;
        return this;
    }
    public String getRequestMethod() {
        return this.requestMethod;
    }

}
