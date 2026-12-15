// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetArchiveRuleResponseBody extends TeaModel {
    /**
     * <p>The archive rule.</p>
     */
    @NameInMap("ArchiveRule")
    public GetArchiveRuleResponseBodyArchiveRule archiveRule;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>B04F3228-49E3-5777-8DC6-91B83A9485D3</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetArchiveRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetArchiveRuleResponseBody self = new GetArchiveRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public GetArchiveRuleResponseBody setArchiveRule(GetArchiveRuleResponseBodyArchiveRule archiveRule) {
        this.archiveRule = archiveRule;
        return this;
    }
    public GetArchiveRuleResponseBodyArchiveRule getArchiveRule() {
        return this.archiveRule;
    }

    public GetArchiveRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetArchiveRuleResponseBodyArchiveRuleFilter extends TeaModel {
        /**
         * <p>The key used by the filter for matching.</p>
         * 
         * <strong>example:</strong>
         * <p>Finding Type</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The match type.</p>
         * 
         * <strong>example:</strong>
         * <p>Contains</p>
         */
        @NameInMap("MatchType")
        public String matchType;

        /**
         * <p>The list of match values. Each filter supports up to 20 values. This parameter is not required when MatchType is set to Exists.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static GetArchiveRuleResponseBodyArchiveRuleFilter build(java.util.Map<String, ?> map) throws Exception {
            GetArchiveRuleResponseBodyArchiveRuleFilter self = new GetArchiveRuleResponseBodyArchiveRuleFilter();
            return TeaModel.build(map, self);
        }

        public GetArchiveRuleResponseBodyArchiveRuleFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public GetArchiveRuleResponseBodyArchiveRuleFilter setMatchType(String matchType) {
            this.matchType = matchType;
            return this;
        }
        public String getMatchType() {
            return this.matchType;
        }

        public GetArchiveRuleResponseBodyArchiveRuleFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class GetArchiveRuleResponseBodyArchiveRule extends TeaModel {
        /**
         * <p>The time when the archive rule was created. The time is in ISO 8601 format and in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T07:56:59Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The list of filter conditions.</p>
         */
        @NameInMap("Filter")
        public java.util.List<GetArchiveRuleResponseBodyArchiveRuleFilter> filter;

        /**
         * <p>The name of the archive rule.</p>
         * 
         * <strong>example:</strong>
         * <p>rule-example</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The time when the archive rule was last updated. The time is in ISO 8601 format and in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-18T07:56:59Z</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static GetArchiveRuleResponseBodyArchiveRule build(java.util.Map<String, ?> map) throws Exception {
            GetArchiveRuleResponseBodyArchiveRule self = new GetArchiveRuleResponseBodyArchiveRule();
            return TeaModel.build(map, self);
        }

        public GetArchiveRuleResponseBodyArchiveRule setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public GetArchiveRuleResponseBodyArchiveRule setFilter(java.util.List<GetArchiveRuleResponseBodyArchiveRuleFilter> filter) {
            this.filter = filter;
            return this;
        }
        public java.util.List<GetArchiveRuleResponseBodyArchiveRuleFilter> getFilter() {
            return this.filter;
        }

        public GetArchiveRuleResponseBodyArchiveRule setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public GetArchiveRuleResponseBodyArchiveRule setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

}
