// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class CreateArchiveRuleRequest extends TeaModel {
    /**
     * <p>The name of the analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analyzer1</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The list of filter conditions.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Filter")
    public java.util.List<CreateArchiveRuleRequestFilter> filter;

    /**
     * <p>The name of the archive rule.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>rule1</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    public static CreateArchiveRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateArchiveRuleRequest self = new CreateArchiveRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateArchiveRuleRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public CreateArchiveRuleRequest setFilter(java.util.List<CreateArchiveRuleRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<CreateArchiveRuleRequestFilter> getFilter() {
        return this.filter;
    }

    public CreateArchiveRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public static class CreateArchiveRuleRequestFilter extends TeaModel {
        /**
         * <p>The key used for filtering.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FindingType</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The match type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Contains</p>
         */
        @NameInMap("MatchType")
        public String matchType;

        /**
         * <p>The list of match values. Each filter supports a maximum of 20 values. This parameter is not required when MatchType is set to Exists.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static CreateArchiveRuleRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            CreateArchiveRuleRequestFilter self = new CreateArchiveRuleRequestFilter();
            return TeaModel.build(map, self);
        }

        public CreateArchiveRuleRequestFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateArchiveRuleRequestFilter setMatchType(String matchType) {
            this.matchType = matchType;
            return this;
        }
        public String getMatchType() {
            return this.matchType;
        }

        public CreateArchiveRuleRequestFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
