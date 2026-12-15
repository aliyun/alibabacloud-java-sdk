// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class UpdateArchiveRuleRequest extends TeaModel {
    /**
     * <p>The name of the analyzer to which the archive rule belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The list of filter conditions.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Filter")
    public java.util.List<UpdateArchiveRuleRequestFilter> filter;

    /**
     * <p>The name of the archive rule to update.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ArchivePublicAccess</p>
     */
    @NameInMap("RuleName")
    public String ruleName;

    public static UpdateArchiveRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateArchiveRuleRequest self = new UpdateArchiveRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateArchiveRuleRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public UpdateArchiveRuleRequest setFilter(java.util.List<UpdateArchiveRuleRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<UpdateArchiveRuleRequestFilter> getFilter() {
        return this.filter;
    }

    public UpdateArchiveRuleRequest setRuleName(String ruleName) {
        this.ruleName = ruleName;
        return this;
    }
    public String getRuleName() {
        return this.ruleName;
    }

    public static class UpdateArchiveRuleRequestFilter extends TeaModel {
        /**
         * <p>The field name of the filter condition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceType</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The match type of the filter condition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Equals</p>
         */
        @NameInMap("MatchType")
        public String matchType;

        /**
         * <p>The list of values for the filter condition.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static UpdateArchiveRuleRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            UpdateArchiveRuleRequestFilter self = new UpdateArchiveRuleRequestFilter();
            return TeaModel.build(map, self);
        }

        public UpdateArchiveRuleRequestFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public UpdateArchiveRuleRequestFilter setMatchType(String matchType) {
            this.matchType = matchType;
            return this;
        }
        public String getMatchType() {
            return this.matchType;
        }

        public UpdateArchiveRuleRequestFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
