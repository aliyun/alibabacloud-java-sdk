// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class PutCustomMetricRequest extends TeaModel {
    /**
     * <p>The list of monitoring data.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("MetricList")
    public java.util.List<PutCustomMetricRequestMetricList> metricList;

    @NameInMap("RegionId")
    public String regionId;

    public static PutCustomMetricRequest build(java.util.Map<String, ?> map) throws Exception {
        PutCustomMetricRequest self = new PutCustomMetricRequest();
        return TeaModel.build(map, self);
    }

    public PutCustomMetricRequest setMetricList(java.util.List<PutCustomMetricRequestMetricList> metricList) {
        this.metricList = metricList;
        return this;
    }
    public java.util.List<PutCustomMetricRequestMetricList> getMetricList() {
        return this.metricList;
    }

    public PutCustomMetricRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public static class PutCustomMetricRequestMetricList extends TeaModel {
        /**
         * <p>The dimension map used to query the monitoring data of a specified resource. Valid values of N: 1 to 21.</p>
         * <p>Format: a collection of key-value pairs. A common key-value pair is <code>{&quot;Key&quot;:&quot;Value&quot;}</code>.</p>
         * <p>The key and value must be 1 to 64 characters in length. If the length exceeds 64 characters, only the first 64 characters are retained.</p>
         * <p>The key and value can contain letters, digits, periods (.), hyphens (-), underscores (_), forward slashes (/), and backslashes ().</p>
         * <blockquote>
         * <p>The Dimensions parameter must be specified as a JSON string representing the map object, and the elements must be passed in sequence.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;sampleName1&quot;:&quot;value1&quot;,&quot;sampleName2&quot;:&quot;value2&quot;}</p>
         */
        @NameInMap("Dimensions")
        public String dimensions;

        /**
         * <p>The ID of the application group. Valid values of N: 1 to 21.</p>
         * <blockquote>
         * <p>If the metric does not belong to any application group, enter 0.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("GroupId")
        public String groupId;

        /**
         * <p>The name of the metric. Valid values of N: 1 to 21. For more information, see <a href="https://help.aliyun.com/document_detail/163515.html">Alibaba Cloud service metrics</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cpu_total</p>
         */
        @NameInMap("MetricName")
        public String metricName;

        /**
         * <p>The aggregation period. Valid values of N: 1 to 21. Unit: seconds. Valid values: 60 and 300.</p>
         * <blockquote>
         * <p>If the type of the reported value is 1, you must specify this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("Period")
        public String period;

        /**
         * <p>The time when the metric occurred. Valid values of N: 1 to 21. The following two formats are supported:</p>
         * <ul>
         * <li>UTC time. Format: YYYY-MM-DDThh:mm:ssZ. Example: 20171012T132456.888+0800.</li>
         * <li>Long timestamp. Example: 1508136760000.</li>
         * </ul>
         * <p>When <code>Type=0</code> (raw data), the difference between the metric time and the current server time cannot exceed 1 hour. If the time difference exceeds this range, an HTTP 400 error is returned. The unit of a Long timestamp is milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1508136760000</p>
         */
        @NameInMap("Time")
        public String time;

        /**
         * <p>The type of the reported value. Valid values of N: 1 to 21. Valid values:</p>
         * <ul>
         * <li>0: raw data.</li>
         * <li>1: aggregate data.</li>
         * </ul>
         * <blockquote>
         * <p>When reporting aggregate data, report data for both the 60-second and 300-second periods. Otherwise, you cannot query monitoring data that spans more than 7 days.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The set of metric values. Valid values of N: 1 to 21.</p>
         * <blockquote>
         * <p>If the type of the reported value is 0, raw values are reported. CloudMonitor aggregates the raw values into multiple values such as maximum, count, and sum based on the period.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;value&quot;:10.5}</p>
         */
        @NameInMap("Values")
        public String values;

        public static PutCustomMetricRequestMetricList build(java.util.Map<String, ?> map) throws Exception {
            PutCustomMetricRequestMetricList self = new PutCustomMetricRequestMetricList();
            return TeaModel.build(map, self);
        }

        public PutCustomMetricRequestMetricList setDimensions(String dimensions) {
            this.dimensions = dimensions;
            return this;
        }
        public String getDimensions() {
            return this.dimensions;
        }

        public PutCustomMetricRequestMetricList setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public PutCustomMetricRequestMetricList setMetricName(String metricName) {
            this.metricName = metricName;
            return this;
        }
        public String getMetricName() {
            return this.metricName;
        }

        public PutCustomMetricRequestMetricList setPeriod(String period) {
            this.period = period;
            return this;
        }
        public String getPeriod() {
            return this.period;
        }

        public PutCustomMetricRequestMetricList setTime(String time) {
            this.time = time;
            return this;
        }
        public String getTime() {
            return this.time;
        }

        public PutCustomMetricRequestMetricList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public PutCustomMetricRequestMetricList setValues(String values) {
            this.values = values;
            return this;
        }
        public String getValues() {
            return this.values;
        }

    }

}
