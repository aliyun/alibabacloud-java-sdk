// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class DeleteArchiveRuleRequest extends TeaModel {
    /**
     * <p>The name of the analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analyser1</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The name of the archive rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rule1</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    public static DeleteArchiveRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteArchiveRuleRequest self = new DeleteArchiveRuleRequest();
        return TeaModel.build(map, self);
    }

    public DeleteArchiveRuleRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public DeleteArchiveRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

}
