// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class EvaluatorVariableExtractorMappingValue extends TeaModel {
    /**
     * <p>The evaluation data field to be extracted. The extraction expression applies to the content of this field. This parameter is required when saving the evaluation task. It can be omitted in the test run API and is inferred by the backend from the expression. Multiple variables can share the same source field.</p>
     * 
     * <strong>example:</strong>
     * <p>trace.output</p>
     */
    @NameInMap("originField")
    public String originField;

    /**
     * <p>The extraction method. jsonpath indicates that values are retrieved from the JSON content of the field by using JSONPath. regex indicates that regular expression matching is performed on the full text of the field. If capturing groups are included, the first capturing group is retrieved. If no capturing groups are included, the entire matched segment is retrieved.</p>
     * 
     * <strong>example:</strong>
     * <p>jsonpath</p>
     */
    @NameInMap("type")
    public String type;

    /**
     * <p>The extraction expression. The meaning is determined by type. If type is jsonpath, enter a JSONPath. You can write a relative path relative to originField (such as $.order.expected) or an absolute path starting from the root (such as $trace.output.order.expected). If type is regex, enter a regular expression. Note that backslashes must be escaped in JSON. The expression syntax is verified when saving. For regular expressions, RE2 compatibility is additionally verified. Syntax such as lookaheads, lookbehinds, backreferences, named groups, atomic groups, and possessive quantifiers is rejected.</p>
     * 
     * <strong>example:</strong>
     * <p>$.order.expected</p>
     */
    @NameInMap("expression")
    public String expression;

    public static EvaluatorVariableExtractorMappingValue build(java.util.Map<String, ?> map) throws Exception {
        EvaluatorVariableExtractorMappingValue self = new EvaluatorVariableExtractorMappingValue();
        return TeaModel.build(map, self);
    }

    public EvaluatorVariableExtractorMappingValue setOriginField(String originField) {
        this.originField = originField;
        return this;
    }
    public String getOriginField() {
        return this.originField;
    }

    public EvaluatorVariableExtractorMappingValue setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public EvaluatorVariableExtractorMappingValue setExpression(String expression) {
        this.expression = expression;
        return this;
    }
    public String getExpression() {
        return this.expression;
    }

}
