// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class Evaluator extends TeaModel {
    /**
     * <p>The evaluator configuration parameters.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;size&quot;:7}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The evaluation filter conditions.</p>
     */
    @NameInMap("filters")
    public java.util.Map<String, String> filters;

    /**
     * <p>The evaluator name.</p>
     * 
     * <strong>example:</strong>
     * <p>agent_task_completion</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The evaluation result name.</p>
     * 
     * <strong>example:</strong>
     * <p>agent_task_completion</p>
     */
    @NameInMap("resultName")
    public String resultName;

    /**
     * <p>The evaluation result type.</p>
     * 
     * <strong>example:</strong>
     * <p>score</p>
     */
    @NameInMap("resultType")
    public String resultType;

    /**
     * <p>The evaluation variable mapping.</p>
     */
    @NameInMap("variableMapping")
    public java.util.Map<String, String> variableMapping;

    public static Evaluator build(java.util.Map<String, ?> map) throws Exception {
        Evaluator self = new Evaluator();
        return TeaModel.build(map, self);
    }

    public Evaluator setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public Evaluator setFilters(java.util.Map<String, String> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.Map<String, String> getFilters() {
        return this.filters;
    }

    public Evaluator setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public Evaluator setResultName(String resultName) {
        this.resultName = resultName;
        return this;
    }
    public String getResultName() {
        return this.resultName;
    }

    public Evaluator setResultType(String resultType) {
        this.resultType = resultType;
        return this;
    }
    public String getResultType() {
        return this.resultType;
    }

    public Evaluator setVariableMapping(java.util.Map<String, String> variableMapping) {
        this.variableMapping = variableMapping;
        return this;
    }
    public java.util.Map<String, String> getVariableMapping() {
        return this.variableMapping;
    }

}
