// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListArchiveRulesResponseBody extends TeaModel {
    /**
     * <p>The list of archive rules.</p>
     */
    @NameInMap("ArchiveRules")
    public java.util.List<ListArchiveRulesResponseBodyArchiveRules> archiveRules;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListArchiveRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListArchiveRulesResponseBody self = new ListArchiveRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListArchiveRulesResponseBody setArchiveRules(java.util.List<ListArchiveRulesResponseBodyArchiveRules> archiveRules) {
        this.archiveRules = archiveRules;
        return this;
    }
    public java.util.List<ListArchiveRulesResponseBodyArchiveRules> getArchiveRules() {
        return this.archiveRules;
    }

    public ListArchiveRulesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListArchiveRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListArchiveRulesResponseBodyArchiveRulesFilter extends TeaModel {
        /**
         * <p>The field name of the filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceType</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The match type.</p>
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

        public static ListArchiveRulesResponseBodyArchiveRulesFilter build(java.util.Map<String, ?> map) throws Exception {
            ListArchiveRulesResponseBodyArchiveRulesFilter self = new ListArchiveRulesResponseBodyArchiveRulesFilter();
            return TeaModel.build(map, self);
        }

        public ListArchiveRulesResponseBodyArchiveRulesFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListArchiveRulesResponseBodyArchiveRulesFilter setMatchType(String matchType) {
            this.matchType = matchType;
            return this;
        }
        public String getMatchType() {
            return this.matchType;
        }

        public ListArchiveRulesResponseBodyArchiveRulesFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

    public static class ListArchiveRulesResponseBodyArchiveRules extends TeaModel {
        /**
         * <p>The time when the archive rule was created. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-02-01T08:00:00Z</p>
         */
        @NameInMap("CreatedTime")
        public String createdTime;

        /**
         * <p>The list of filter conditions for the rule.</p>
         */
        @NameInMap("Filter")
        public java.util.List<ListArchiveRulesResponseBodyArchiveRulesFilter> filter;

        /**
         * <p>The name of the archive rule.</p>
         * 
         * <strong>example:</strong>
         * <p>ArchivePublicAccess</p>
         */
        @NameInMap("RuleName")
        public String ruleName;

        /**
         * <p>The time when the archive rule was last updated. The time is in ISO 8601 format in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-01T10:00:00Z</p>
         */
        @NameInMap("UpdatedTime")
        public String updatedTime;

        public static ListArchiveRulesResponseBodyArchiveRules build(java.util.Map<String, ?> map) throws Exception {
            ListArchiveRulesResponseBodyArchiveRules self = new ListArchiveRulesResponseBodyArchiveRules();
            return TeaModel.build(map, self);
        }

        public ListArchiveRulesResponseBodyArchiveRules setCreatedTime(String createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public String getCreatedTime() {
            return this.createdTime;
        }

        public ListArchiveRulesResponseBodyArchiveRules setFilter(java.util.List<ListArchiveRulesResponseBodyArchiveRulesFilter> filter) {
            this.filter = filter;
            return this;
        }
        public java.util.List<ListArchiveRulesResponseBodyArchiveRulesFilter> getFilter() {
            return this.filter;
        }

        public ListArchiveRulesResponseBodyArchiveRules setRuleName(String ruleName) {
            this.ruleName = ruleName;
            return this;
        }
        public String getRuleName() {
            return this.ruleName;
        }

        public ListArchiveRulesResponseBodyArchiveRules setUpdatedTime(String updatedTime) {
            this.updatedTime = updatedTime;
            return this;
        }
        public String getUpdatedTime() {
            return this.updatedTime;
        }

    }

}
