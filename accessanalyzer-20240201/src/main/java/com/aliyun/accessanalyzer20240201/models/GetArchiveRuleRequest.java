// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetArchiveRuleRequest extends TeaModel {
    /**
     * <p>The name of the analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analyzer-example</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The name of the archive rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rule-example</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    public static GetArchiveRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        GetArchiveRuleRequest self = new GetArchiveRuleRequest();
        return TeaModel.build(map, self);
    }

    public GetArchiveRuleRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public GetArchiveRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

}
