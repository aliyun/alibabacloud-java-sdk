// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cbn20170912.models;

import com.aliyun.tea.*;

public class DescribeTransitRouterPolicyTablesRequest extends TeaModel {
    /**
     * <p>The filter conditions.</p>
     * <p>You can specify up to 5 filter conditions at a time.</p>
     */
    @NameInMap("Filter")
    public java.util.List<DescribeTransitRouterPolicyTablesRequestFilter> filter;

    /**
     * <p>The number of entries to return on each page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token that is used to retrieve the next page of results. Valid values:</p>
     * <p>If this is your first request or no subsequent request is to be sent, you do not need to specify this parameter.
     * If a subsequent request is to be sent, set the value to the NextToken value returned from the previous API call.</p>
     * 
     * <strong>example:</strong>
     * <p>dd20****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The tag information.</p>
     * <p>You can specify up to 20 tags at a time.</p>
     */
    @NameInMap("Tag")
    public java.util.List<DescribeTransitRouterPolicyTablesRequestTag> tag;

    /**
     * <p>The ID of the Enterprise Edition transit router.</p>
     * 
     * <strong>example:</strong>
     * <p>tr-uf654ttymmljlvh2x****</p>
     */
    @NameInMap("TransitRouterId")
    public String transitRouterId;

    public static DescribeTransitRouterPolicyTablesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeTransitRouterPolicyTablesRequest self = new DescribeTransitRouterPolicyTablesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeTransitRouterPolicyTablesRequest setFilter(java.util.List<DescribeTransitRouterPolicyTablesRequestFilter> filter) {
        this.filter = filter;
        return this;
    }
    public java.util.List<DescribeTransitRouterPolicyTablesRequestFilter> getFilter() {
        return this.filter;
    }

    public DescribeTransitRouterPolicyTablesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeTransitRouterPolicyTablesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribeTransitRouterPolicyTablesRequest setTag(java.util.List<DescribeTransitRouterPolicyTablesRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<DescribeTransitRouterPolicyTablesRequestTag> getTag() {
        return this.tag;
    }

    public DescribeTransitRouterPolicyTablesRequest setTransitRouterId(String transitRouterId) {
        this.transitRouterId = transitRouterId;
        return this;
    }
    public String getTransitRouterId() {
        return this.transitRouterId;
    }

    public static class DescribeTransitRouterPolicyTablesRequestFilter extends TeaModel {
        /**
         * <p>The filter condition. Valid values:</p>
         * <p>PolicyTableId: the ID of the Cloud Enterprise Network (CEN) instance.
         * By default, multiple filter conditions are connected by the AND operator. A resource matches the filter conditions only if it meets all of them.</p>
         * <p>You can specify up to 5 filter conditions at a time.</p>
         * 
         * <strong>example:</strong>
         * <p>PolicyTableId</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The value of the filter condition.</p>
         * <p>Specify the filter value based on the Key parameter. You can specify multiple filter values for a single key. Multiple filter values are connected by the OR operator. A resource matches the filter condition if it meets any of the filter values.</p>
         * <p>You can specify up to 5 filter values for a single filter condition.</p>
         */
        @NameInMap("Value")
        public java.util.List<String> value;

        public static DescribeTransitRouterPolicyTablesRequestFilter build(java.util.Map<String, ?> map) throws Exception {
            DescribeTransitRouterPolicyTablesRequestFilter self = new DescribeTransitRouterPolicyTablesRequestFilter();
            return TeaModel.build(map, self);
        }

        public DescribeTransitRouterPolicyTablesRequestFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeTransitRouterPolicyTablesRequestFilter setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

    public static class DescribeTransitRouterPolicyTablesRequestTag extends TeaModel {
        /**
         * <p>The tag key of the resource.</p>
         * <p>The tag key cannot be an empty string. It can be up to 64 characters in length, and cannot start with aliyun or acs:. It cannot contain http:// or https://.</p>
         * <p>You can specify up to 20 tag keys at a time.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the resource.</p>
         * <p>The tag value can be an empty string or a string up to 128 characters in length. It cannot start with aliyun or acs:, and cannot contain http:// or https://.</p>
         * <p>Each tag key corresponds to a tag value. You can specify up to 20 tag values at a time.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Value")
        public String value;

        public static DescribeTransitRouterPolicyTablesRequestTag build(java.util.Map<String, ?> map) throws Exception {
            DescribeTransitRouterPolicyTablesRequestTag self = new DescribeTransitRouterPolicyTablesRequestTag();
            return TeaModel.build(map, self);
        }

        public DescribeTransitRouterPolicyTablesRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeTransitRouterPolicyTablesRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
