// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class PutLogMonitorRequest extends TeaModel {
    /**
     * <p>The definition of the aggregation calculation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Aggregates")
    public java.util.List<PutLogMonitorRequestAggregates> aggregates;

    /**
     * <p>The ID of the application group.</p>
     * 
     * <strong>example:</strong>
     * <p>7301****</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The spatial dimension aggregation for data. This is equivalent to the GROUP BY clause in SQL, which groups monitoring data based on specified dimensions. If no dimension is selected for GROUP BY, all monitoring data is aggregated based on the aggregation method.</p>
     */
    @NameInMap("Groupbys")
    public java.util.List<PutLogMonitorRequestGroupbys> groupbys;

    /**
     * <p>The ID of the log monitoring task.</p>
     * 
     * <strong>example:</strong>
     * <p>16****</p>
     */
    @NameInMap("LogId")
    public String logId;

    /**
     * <p>The extended field. The extended field provides arithmetic operations for the results of statistical methods.</p>
     * <p>For example, if you configure the total number of HTTP status code requests (TotalNumber) and the number of requests with an HTTP status code greater than 499 (5xxNumber) in the statistical method, you can use the extended field to calculate the server error rate: 5xxNumber/TotalNumber*100.</p>
     * <p>JSON format: {&quot;extend&quot;:{&quot;errorPercent&quot;:&quot;5xxNumber/TotalNumber*100&quot;}}. The fields are described as follows:</p>
     * <ul>
     * <li><p>extend: required.</p>
     * </li>
     * <li><p>errorPercent: the alias of the new field generated from the calculation result. You can name it based on your actual needs. </p>
     * </li>
     * <li><p>errorPercent: the calculation expression of the existing field.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;extend&quot;:{&quot;errorPercent&quot;:&quot;5XXNumber/TotalNumber*100&quot;}}</p>
     */
    @NameInMap("MetricExpress")
    public String metricExpress;

    /**
     * <p>The name of the metric. For more information about the metrics supported by CloudMonitor for Alibaba Cloud services, see <a href="https://help.aliyun.com/document_detail/163515.html">Cloud service monitoring metrics</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cpu_total</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The name of the Simple Log Service Logstore.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-logstore</p>
     */
    @NameInMap("SlsLogstore")
    public String slsLogstore;

    /**
     * <p>The name of the Simple Log Service project.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test-project</p>
     */
    @NameInMap("SlsProject")
    public String slsProject;

    /**
     * <p>The region where the Simple Log Service project resides.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("SlsRegionId")
    public String slsRegionId;

    /**
     * <p>The precomputation window time. Unit: seconds. CloudMonitor performs an aggregation calculation on the data at the defined precomputation time.</p>
     * 
     * <strong>example:</strong>
     * <p>60,300</p>
     */
    @NameInMap("Tumblingwindows")
    public String tumblingwindows;

    /**
     * <p>The unit.</p>
     * 
     * <strong>example:</strong>
     * <p>Percent</p>
     */
    @NameInMap("Unit")
    public String unit;

    /**
     * <p>The filtering rule for screening, used together with ValueFilterRelation. This is equivalent to the WHERE clause in SQL. If you do not specify this parameter, all data is processed. For example, if the log contains the Level and Error fields and you want to count the number of times Error occurs per minute, you can define the statistical method as summing Level where Level=Error.</p>
     */
    @NameInMap("ValueFilter")
    public java.util.List<PutLogMonitorRequestValueFilter> valueFilter;

    /**
     * <p>The filter condition for log filtering. Valid values:</p>
     * <ul>
     * <li><p>and: AND.</p>
     * </li>
     * <li><p>or: OR.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <p>This parameter must be used together with <code>ValueFilter.N.Key</code>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>and</p>
     */
    @NameInMap("ValueFilterRelation")
    public String valueFilterRelation;

    public static PutLogMonitorRequest build(java.util.Map<String, ?> map) throws Exception {
        PutLogMonitorRequest self = new PutLogMonitorRequest();
        return TeaModel.build(map, self);
    }

    public PutLogMonitorRequest setAggregates(java.util.List<PutLogMonitorRequestAggregates> aggregates) {
        this.aggregates = aggregates;
        return this;
    }
    public java.util.List<PutLogMonitorRequestAggregates> getAggregates() {
        return this.aggregates;
    }

    public PutLogMonitorRequest setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public PutLogMonitorRequest setGroupbys(java.util.List<PutLogMonitorRequestGroupbys> groupbys) {
        this.groupbys = groupbys;
        return this;
    }
    public java.util.List<PutLogMonitorRequestGroupbys> getGroupbys() {
        return this.groupbys;
    }

    public PutLogMonitorRequest setLogId(String logId) {
        this.logId = logId;
        return this;
    }
    public String getLogId() {
        return this.logId;
    }

    public PutLogMonitorRequest setMetricExpress(String metricExpress) {
        this.metricExpress = metricExpress;
        return this;
    }
    public String getMetricExpress() {
        return this.metricExpress;
    }

    public PutLogMonitorRequest setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public PutLogMonitorRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public PutLogMonitorRequest setSlsLogstore(String slsLogstore) {
        this.slsLogstore = slsLogstore;
        return this;
    }
    public String getSlsLogstore() {
        return this.slsLogstore;
    }

    public PutLogMonitorRequest setSlsProject(String slsProject) {
        this.slsProject = slsProject;
        return this;
    }
    public String getSlsProject() {
        return this.slsProject;
    }

    public PutLogMonitorRequest setSlsRegionId(String slsRegionId) {
        this.slsRegionId = slsRegionId;
        return this;
    }
    public String getSlsRegionId() {
        return this.slsRegionId;
    }

    public PutLogMonitorRequest setTumblingwindows(String tumblingwindows) {
        this.tumblingwindows = tumblingwindows;
        return this;
    }
    public String getTumblingwindows() {
        return this.tumblingwindows;
    }

    public PutLogMonitorRequest setUnit(String unit) {
        this.unit = unit;
        return this;
    }
    public String getUnit() {
        return this.unit;
    }

    public PutLogMonitorRequest setValueFilter(java.util.List<PutLogMonitorRequestValueFilter> valueFilter) {
        this.valueFilter = valueFilter;
        return this;
    }
    public java.util.List<PutLogMonitorRequestValueFilter> getValueFilter() {
        return this.valueFilter;
    }

    public PutLogMonitorRequest setValueFilterRelation(String valueFilterRelation) {
        this.valueFilterRelation = valueFilterRelation;
        return this;
    }
    public String getValueFilterRelation() {
        return this.valueFilterRelation;
    }

    public static class PutLogMonitorRequestAggregates extends TeaModel {
        /**
         * <p>The alias of the aggregation calculation. Valid values of N: 1 to 10.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Count</p>
         */
        @NameInMap("Alias")
        public String alias;

        /**
         * <p>The original field name for the aggregation calculation. Valid values of N: 1 to 10.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sourceCount</p>
         */
        @NameInMap("FieldName")
        public String fieldName;

        /**
         * <p>The statistical method used to aggregate log data within the calculation period. Valid values of N: 1 to 10. Valid values:</p>
         * <ul>
         * <li>count: count.</li>
         * <li>sum: sum.</li>
         * <li>avg: average value.</li>
         * <li>max: maximum value.</li>
         * <li>min: minimum value.</li>
         * <li>countps: the average count per second for the specified field within the statistical period.</li>
         * <li>sumps: the average sum per second for the specified field within the statistical period.</li>
         * <li>distinct: the number of times the specified field appears within the statistical period after deduplication.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>count</p>
         */
        @NameInMap("Function")
        public String function;

        public static PutLogMonitorRequestAggregates build(java.util.Map<String, ?> map) throws Exception {
            PutLogMonitorRequestAggregates self = new PutLogMonitorRequestAggregates();
            return TeaModel.build(map, self);
        }

        public PutLogMonitorRequestAggregates setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public PutLogMonitorRequestAggregates setFieldName(String fieldName) {
            this.fieldName = fieldName;
            return this;
        }
        public String getFieldName() {
            return this.fieldName;
        }

        public PutLogMonitorRequestAggregates setFunction(String function) {
            this.function = function;
            return this;
        }
        public String getFunction() {
            return this.function;
        }

    }

    public static class PutLogMonitorRequestGroupbys extends TeaModel {
        /**
         * <p>The alias for GROUP BY. Valid values of N: 1 to 10.</p>
         * 
         * <strong>example:</strong>
         * <p>CPUUtilization</p>
         */
        @NameInMap("Alias")
        public String alias;

        /**
         * <p>The field name for GROUP BY. Valid values of N: 1 to 10.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu</p>
         */
        @NameInMap("FieldName")
        public String fieldName;

        public static PutLogMonitorRequestGroupbys build(java.util.Map<String, ?> map) throws Exception {
            PutLogMonitorRequestGroupbys self = new PutLogMonitorRequestGroupbys();
            return TeaModel.build(map, self);
        }

        public PutLogMonitorRequestGroupbys setAlias(String alias) {
            this.alias = alias;
            return this;
        }
        public String getAlias() {
            return this.alias;
        }

        public PutLogMonitorRequestGroupbys setFieldName(String fieldName) {
            this.fieldName = fieldName;
            return this;
        }
        public String getFieldName() {
            return this.fieldName;
        }

    }

    public static class PutLogMonitorRequestValueFilter extends TeaModel {
        /**
         * <p>The name of the field matched in the log. Valid values of N: 1 to 10.</p>
         * 
         * <strong>example:</strong>
         * <p>lh_source</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The matching method for the field value. Valid values of N: 1 to 10. Valid values:</p>
         * <ul>
         * <li><code>contain</code>: contains.</li>
         * <li><code>notContain</code>: does not contain.</li>
         * <li><code>&gt;</code>: greater than.</li>
         * <li><code>&lt;</code>: less than.</li>
         * <li><code>&gt;=</code>: greater than or equal to.</li>
         * <li><code>&lt;=</code>: less than or equal to.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>contain</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>The value of the field matched in the log. Valid values of N: 1 to 10.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("Value")
        public String value;

        public static PutLogMonitorRequestValueFilter build(java.util.Map<String, ?> map) throws Exception {
            PutLogMonitorRequestValueFilter self = new PutLogMonitorRequestValueFilter();
            return TeaModel.build(map, self);
        }

        public PutLogMonitorRequestValueFilter setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public PutLogMonitorRequestValueFilter setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public PutLogMonitorRequestValueFilter setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
