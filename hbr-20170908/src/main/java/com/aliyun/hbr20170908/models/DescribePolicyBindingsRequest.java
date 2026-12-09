// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class DescribePolicyBindingsRequest extends TeaModel {
    /**
     * <p>The list of data source IDs.</p>
     */
    @NameInMap("DataSourceIds")
    public java.util.List<String> dataSourceIds;

    /**
     * <p>The query filters.</p>
     */
    @NameInMap("Filters")
    public java.util.List<DescribePolicyBindingsRequestFilters> filters;

    /**
     * <p>The number of results returned per query. Valid values: 10 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The token used to retrieve the next page of policy and data source bindings.</p>
     * 
     * <strong>example:</strong>
     * <p>caeba0bbb2be03f84eb48b699f0a</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The policy ID.</p>
     * 
     * <strong>example:</strong>
     * <p>po-000************hky</p>
     */
    @NameInMap("PolicyId")
    public String policyId;

    /**
     * <p>The data source type. Valid values:</p>
     * <ul>
     * <li><strong>UDM_ECS</strong>: ECS instance backup.</li>
     * <li><strong>OSS</strong>: OSS backup.</li>
     * <li><strong>NAS</strong>: Alibaba Cloud NAS backup.</li>
     * <li><strong>COMMON_NAS</strong>: On-premises NAS backup.</li>
     * <li><strong>ECS_FILE</strong>: ECS File Backup Standard Edition.</li>
     * <li><strong>File</strong>: On-premises file backup.</li>
     * <li><strong>COMMON_FILE_SYSTEM</strong>: CPFS backup.</li>
     * <li><strong>OTS</strong>: Tablestore backup.</li>
     * <li><strong>CPFS</strong>: Agentless CPFS backup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>UDM_ECS</p>
     */
    @NameInMap("SourceType")
    public String sourceType;

    public static DescribePolicyBindingsRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribePolicyBindingsRequest self = new DescribePolicyBindingsRequest();
        return TeaModel.build(map, self);
    }

    public DescribePolicyBindingsRequest setDataSourceIds(java.util.List<String> dataSourceIds) {
        this.dataSourceIds = dataSourceIds;
        return this;
    }
    public java.util.List<String> getDataSourceIds() {
        return this.dataSourceIds;
    }

    public DescribePolicyBindingsRequest setFilters(java.util.List<DescribePolicyBindingsRequestFilters> filters) {
        this.filters = filters;
        return this;
    }
    public java.util.List<DescribePolicyBindingsRequestFilters> getFilters() {
        return this.filters;
    }

    public DescribePolicyBindingsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribePolicyBindingsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public DescribePolicyBindingsRequest setPolicyId(String policyId) {
        this.policyId = policyId;
        return this;
    }
    public String getPolicyId() {
        return this.policyId;
    }

    public DescribePolicyBindingsRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public static class DescribePolicyBindingsRequestFilters extends TeaModel {
        /**
         * <p>The key in the query filter. Valid values:</p>
         * <ul>
         * <li><strong>PolicyId</strong>: The backup policy ID.</li>
         * <li><strong>DataSourceId</strong>: The ECS instance ID.</li>
         * <li><strong>DataSourceType</strong>: The data source type.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DataSourceType</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The matching method. Default value: IN. This parameter specifies the matching operator for the key and value in the filter. Valid values:</p>
         * <ul>
         * <li><strong>EQUAL</strong>: Equal to.</li>
         * <li><strong>NOT_EQUAL</strong>: Not equal to.</li>
         * <li><strong>GREATER_THAN</strong>: Greater than.</li>
         * <li><strong>GREATER_THAN_OR_EQUAL</strong>: Greater than or equal to.</li>
         * <li><strong>LESS_THAN</strong>: Less than.</li>
         * <li><strong>LESS_THAN_OR_EQUAL</strong>: Less than or equal to.</li>
         * <li><strong>BETWEEN</strong>: Within a range. The value is a JSON array in the <code>[lower_bound,upper_bound]</code> format.</li>
         * <li><strong>IN</strong>: In a set. The value is an array.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>IN</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The values to be matched in the query filter.</p>
         */
        @NameInMap("Values")
        public java.util.List<String> values;

        public static DescribePolicyBindingsRequestFilters build(java.util.Map<String, ?> map) throws Exception {
            DescribePolicyBindingsRequestFilters self = new DescribePolicyBindingsRequestFilters();
            return TeaModel.build(map, self);
        }

        public DescribePolicyBindingsRequestFilters setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribePolicyBindingsRequestFilters setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public DescribePolicyBindingsRequestFilters setValues(java.util.List<String> values) {
            this.values = values;
            return this;
        }
        public java.util.List<String> getValues() {
            return this.values;
        }

    }

}
