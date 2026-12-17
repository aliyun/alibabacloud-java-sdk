// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DescribeMetricDataForAlertPreviewResponseBody extends TeaModel {
    /**
     * <p>The list of metric data, where each element represents a time series.</p>
     */
    @NameInMap("metricList")
    public java.util.List<DescribeMetricDataForAlertPreviewResponseBodyMetricList> metricList;

    /**
     * <p>The response body of the preview action.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;seriesCount&quot;:0,&quot;series&quot;:[],&quot;totalSeriesCount&quot;:0,&quot;truncated&quot;:false,&quot;meta&quot;:{&quot;aggregateMode&quot;:&quot;none&quot;}}</p>
     */
    @NameInMap("previewResult")
    public Object previewResult;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0B9377D9-C56B-5C2E-A8A4-************</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of warnings returned by the preview query.</p>
     */
    @NameInMap("warnings")
    public java.util.List<String> warnings;

    public static DescribeMetricDataForAlertPreviewResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeMetricDataForAlertPreviewResponseBody self = new DescribeMetricDataForAlertPreviewResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeMetricDataForAlertPreviewResponseBody setMetricList(java.util.List<DescribeMetricDataForAlertPreviewResponseBodyMetricList> metricList) {
        this.metricList = metricList;
        return this;
    }
    public java.util.List<DescribeMetricDataForAlertPreviewResponseBodyMetricList> getMetricList() {
        return this.metricList;
    }

    public DescribeMetricDataForAlertPreviewResponseBody setPreviewResult(Object previewResult) {
        this.previewResult = previewResult;
        return this;
    }
    public Object getPreviewResult() {
        return this.previewResult;
    }

    public DescribeMetricDataForAlertPreviewResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeMetricDataForAlertPreviewResponseBody setWarnings(java.util.List<String> warnings) {
        this.warnings = warnings;
        return this;
    }
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    public static class DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints extends TeaModel {
        /**
         * <p>The timestamp of the data point in seconds, returned as a string.</p>
         * 
         * <strong>example:</strong>
         * <p>1790000007</p>
         */
        @NameInMap("t")
        public String t;

        /**
         * <p>The value in string format.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;0.8&quot;</p>
         */
        @NameInMap("v")
        public String v;

        public static DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints build(java.util.Map<String, ?> map) throws Exception {
            DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints self = new DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints();
            return TeaModel.build(map, self);
        }

        public DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints setT(String t) {
            this.t = t;
            return this;
        }
        public String getT() {
            return this.t;
        }

        public DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints setV(String v) {
            this.v = v;
            return this;
        }
        public String getV() {
            return this.v;
        }

    }

    public static class DescribeMetricDataForAlertPreviewResponseBodyMetricList extends TeaModel {
        /**
         * <p>The set of labels.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;gitUID&quot;:&quot;25f8bb79a3a90eb06a9ac7fad0c7d380&quot;,&quot;platform&quot;:&quot;github&quot;}</p>
         */
        @NameInMap("labels")
        public java.util.Map<String, ?> labels;

        /**
         * <p>The list of data points.</p>
         */
        @NameInMap("points")
        public java.util.List<DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints> points;

        public static DescribeMetricDataForAlertPreviewResponseBodyMetricList build(java.util.Map<String, ?> map) throws Exception {
            DescribeMetricDataForAlertPreviewResponseBodyMetricList self = new DescribeMetricDataForAlertPreviewResponseBodyMetricList();
            return TeaModel.build(map, self);
        }

        public DescribeMetricDataForAlertPreviewResponseBodyMetricList setLabels(java.util.Map<String, ?> labels) {
            this.labels = labels;
            return this;
        }
        public java.util.Map<String, ?> getLabels() {
            return this.labels;
        }

        public DescribeMetricDataForAlertPreviewResponseBodyMetricList setPoints(java.util.List<DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints> points) {
            this.points = points;
            return this;
        }
        public java.util.List<DescribeMetricDataForAlertPreviewResponseBodyMetricListPoints> getPoints() {
            return this.points;
        }

    }

}
