// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeSearchConditionResponseBody extends TeaModel {
    /**
     * <p>The list of filter conditions.</p>
     */
    @NameInMap("ConditionList")
    public java.util.List<DescribeSearchConditionResponseBodyConditionList> conditionList;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3AEC47AF-8CFA-485E-AC9A-3A8ABC06EA7F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeSearchConditionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSearchConditionResponseBody self = new DescribeSearchConditionResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSearchConditionResponseBody setConditionList(java.util.List<DescribeSearchConditionResponseBodyConditionList> conditionList) {
        this.conditionList = conditionList;
        return this;
    }
    public java.util.List<DescribeSearchConditionResponseBodyConditionList> getConditionList() {
        return this.conditionList;
    }

    public DescribeSearchConditionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class DescribeSearchConditionResponseBodyConditionList extends TeaModel {
        /**
         * <p>The type of the filter condition. Valid values:</p>
         * <ul>
         * <li><strong>system</strong>: the default filter condition provided by the system.</li>
         * <li><strong>user</strong>: the custom filter condition.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("ConditionType")
        public String conditionType;

        /**
         * <p>The filter conditions. The value is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><strong>filterParams</strong>: the filter parameters. The value is in JSON format and contains the following fields:<ul>
         * <li><p><strong>labelKey</strong>: the key to be rendered.</p>
         * </li>
         * <li><p><strong>label</strong>: the display name.</p>
         * </li>
         * <li><p><strong>value</strong>: the value of the filter condition. The value is in JSON format and contains the following fields:</p>
         * <ul>
         * <li><strong>name</strong>: the filter item.</li>
         * <li><strong>value</strong>: the value of the filter item.</li>
         * </ul>
         * </li>
         * </ul>
         * </li>
         * <li><strong>LogicalExp</strong>: the logical relationship between conditions. Valid values:<ul>
         * <li><strong>AND</strong>: the filter conditions are connected by the <strong>AND</strong> operator.</li>
         * <li><strong>OR</strong>: the filter conditions are connected by the <strong>OR</strong> operator.<blockquote>
         * <p>When <strong>ConditionType</strong> is set to <strong>system</strong>, <strong>labelKey</strong> exists and is used only for internationalization rendering.</p>
         * </blockquote>
         * </li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;filterParams&quot;:[{&quot;labelKey&quot;:&quot;a|b&quot;,&quot;value&quot;:&quot;{\\&quot;name\\&quot;:\\&quot;sadsasd\\&quot;,\\&quot;value\\&quot;:\\&quot;dasdsdas\\&quot;}&quot;}],&quot;LogicalExp&quot;:&quot;OR&quot;}</p>
         */
        @NameInMap("FilterConditions")
        public String filterConditions;

        /**
         * <p>The name of the filter condition.</p>
         * 
         * <strong>example:</strong>
         * <p>StopMachine</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The key of the filter condition name.</p>
         * 
         * <strong>example:</strong>
         * <p>stop_machine</p>
         */
        @NameInMap("NameKey")
        public String nameKey;

        public static DescribeSearchConditionResponseBodyConditionList build(java.util.Map<String, ?> map) throws Exception {
            DescribeSearchConditionResponseBodyConditionList self = new DescribeSearchConditionResponseBodyConditionList();
            return TeaModel.build(map, self);
        }

        public DescribeSearchConditionResponseBodyConditionList setConditionType(String conditionType) {
            this.conditionType = conditionType;
            return this;
        }
        public String getConditionType() {
            return this.conditionType;
        }

        public DescribeSearchConditionResponseBodyConditionList setFilterConditions(String filterConditions) {
            this.filterConditions = filterConditions;
            return this;
        }
        public String getFilterConditions() {
            return this.filterConditions;
        }

        public DescribeSearchConditionResponseBodyConditionList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeSearchConditionResponseBodyConditionList setNameKey(String nameKey) {
            this.nameKey = nameKey;
            return this;
        }
        public String getNameKey() {
            return this.nameKey;
        }

    }

}
