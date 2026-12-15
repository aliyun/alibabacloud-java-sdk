// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListFindingsRequest extends TeaModel {
    /**
     * <p>The analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The list of filter conditions.</p>
     */
    @NameInMap("Filter")
    public java.util.List<ListFindingsRequestFilter> filter;

    /**
     * <p>The maximum number of findings to return in a single request. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first request. For subsequent requests, use the NextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListFindingsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListFindingsRequest self = new ListFindingsRequest();
        return TeaModel.build(map, self);
    }

    public ListFindingsRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public ListFindingsRequest setFilter(java.util.List<ListFindingsRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<ListFindingsRequestFilter> getFilter() {
        return this.filter;
    }

    public ListFindingsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListFindingsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public static class ListFindingsRequestFilter extends TeaModel {
        /**
         * <p>The field name of the filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceType</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The match type of the filter condition.</p>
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

        public static ListFindingsRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            ListFindingsRequestFilter self = new ListFindingsRequestFilter();
            return TeaModel.build(map, self);
        }

        public ListFindingsRequestFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListFindingsRequestFilter setMatchType(String matchType) {
            this.matchType = matchType;
            return this;
        }
        public String getMatchType() {
            return this.matchType;
        }

        public ListFindingsRequestFilter setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
