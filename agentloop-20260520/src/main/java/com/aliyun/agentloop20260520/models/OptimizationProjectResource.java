// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class OptimizationProjectResource extends TeaModel {
    /**
     * <p>The additional information that varies by resource type and purpose. For example, the project property of a Logstore indicates the Simple Log Service project to which it belongs.</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, ?> attributes;

    /**
     * <p>The identifier of the associated resource. For example, use this ID when querying evaluation tasks. Resources referenced only by name may not return an ID.</p>
     * 
     * <strong>example:</strong>
     * <p>eval-task-8b36f2e2b1f94f9c91ce7a4b0f6d9c25</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>The name of the associated resource. For example, use this name when querying datasets associated with the project. Resources referenced only by ID may not return a name.</p>
     * 
     * <strong>example:</strong>
     * <p>opt_dingtalk-qa_eval_default</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The purpose of the resource in the project. For evaluation tasks, defaultEvaluation indicates default evaluation, and customEvaluation indicates custom evaluation.</p>
     * 
     * <strong>example:</strong>
     * <p>defaultEvaluation</p>
     */
    @NameInMap("purpose")
    public String purpose;

    /**
     * <p>The type of the associated resource. For example, Dataset indicates a dataset, and EvaluationTask indicates an evaluation task.</p>
     * 
     * <strong>example:</strong>
     * <p>EvaluationTask</p>
     */
    @NameInMap("type")
    public String type;

    public static OptimizationProjectResource build(java.util.Map<String, ?> map) throws Exception {
        OptimizationProjectResource self = new OptimizationProjectResource();
        return TeaModel.build(map, self);
    }

    public OptimizationProjectResource setAttributes(java.util.Map<String, ?> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, ?> getAttributes() {
        return this.attributes;
    }

    public OptimizationProjectResource setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public OptimizationProjectResource setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public OptimizationProjectResource setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }
    public String getPurpose() {
        return this.purpose;
    }

    public OptimizationProjectResource setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
