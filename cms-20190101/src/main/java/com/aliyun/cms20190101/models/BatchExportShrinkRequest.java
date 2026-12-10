// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class BatchExportShrinkRequest extends TeaModel {
    /**
     * <p>When you call this operation in a loop to export data, you must specify the <code>Cursor</code> value. You can obtain the <code>Cursor</code> value by using one of the following methods:</p>
     * <ul>
     * <li><p>If you call this operation for the first time, you must first call the Cursor operation to obtain the <code>Cursor</code> value. For more information, see <a href="https://help.aliyun.com/document_detail/2330730.html">Cursor</a>.</p>
     * </li>
     * <li><p>If you call this operation again, you can obtain the <code>Cursor</code> value from the response of the previous call.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJidWNrZXRzIjo0LCJjdXJzb3IiOiIxNjQxNDU0MzIwMDAwMWUxY2YxNWY0NTU0MTliZjllYTY4OWQ2ODI1OTU1Yzc1NmZjMDQ2OTMxMzczMzM2MzUzMTMxMzEzMzM0MzMzODM5MzEzMTMwMjQyYzY5MmQ3NTY2MzYzMjY3NmI2ZjM5MzU2YjY4MzAzMTYyNzg3MTcwNjkzMTM3MjQyYyIsImN1cnNvclZlcnNpb24iOiJxdWVyeSIsImVuZFRpbWUiOjE2NDE0NTQ3OTU4MjMsImV4cG9ydEVuZFRpbWUiOjE2NDE0NTQ3OTU4MjMsImV4cG9ydFN0YXJ0VGltZSI6MTY0MTQ1NDE5NTgyMywiZXhwcmVzc1JhbmdlIjpmYWxzZSwiaGFzTmV4dCI6dHJ1ZSwiaW5wdXRNZXRyaWMiOiJDUFVVdGlsaXphdGlvbiIsImlucHV0TmFtZXNwYWNlIjoiYWNzX2Vjc19kYXNoYm9hcmQiLCJsaW1pdCI6MTAwMCwibG9nVGltZU1vZGUiOnRydWUsIm1hdGNoZXJzIjp7ImNoYWluIjpbeyJsYWJlbCI6InVzZXJJZCIsIm9wZXJhdG9yIjoiRVFVQUxTIiwidmFsdWUiOiIxNzM2NTExMTM0Mzg5MTEwIn1dfSwibWV0cmljIjoiQ1BVVXRpbGl6YXRpb24iLCJtZXRyaWNUeXBlIjoiTUVUUklDIiwibmFtZXNwYWNlIjoiYWNzX2Vjc19kYXNoYm9hcmQiLCJuZXh0UGtBZGFwdGVyIjp7fSwib2Zmc2V0IjowLCJwYXJlbnRVaWQiOjEyNzA2NzY2Nzk1NDY3MDQsInN0YXJ0VGltZSI6MTY0MTQ1NDE5NTgyMywic3RlcCI6LTEsInRpbWVvdXQiOjEyMCwid2luZG93Ijo2****</p>
     */
    @NameInMap("Cursor")
    public String cursor;

    /**
     * <p>The maximum number of data records to return each time.</p>
     * <p>Valid values: 1 to 10,000.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("Length")
    public Integer length;

    /**
     * <p>The measurements used to customize the returned data. By default, all measurements are returned.</p>
     * <p>For example, the <code>cpu_idle</code> monitoring metric of the <code>acs_ecs_dashboard</code> Alibaba Cloud service has three measurement columns: <code>Average</code>, <code>Maximum</code>, and <code>Minimum</code>. If you only need to return the <code>Average</code> and <code>Maximum</code> columns, the Settings of this parameter should be the <code>[&quot;Average&quot;, &quot;Maximum&quot;]</code> array.</p>
     * <p>For more information about how to obtain the measurements of a monitoring metric for an Alibaba Cloud service, see the <code>statistics</code> column in <a href="https://help.aliyun.com/document_detail/163515.html">cloud service monitoring metrics</a>.</p>
     */
    @NameInMap("Measurements")
    public String measurementsShrink;

    /**
     * <p>The name of the metric for the Alibaba Cloud service.</p>
     * <p>For more information about how to obtain the metric name of an Alibaba Cloud service, see <a href="https://help.aliyun.com/document_detail/163515.html">cloud service monitoring metrics</a>.</p>
     * <blockquote>
     * <p>This parameter must be the same as the <code>Metric</code> request parameter in the Cursor operation.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cpu_idle</p>
     */
    @NameInMap("Metric")
    public String metric;

    /**
     * <p>The data namespace of the Alibaba Cloud service.</p>
     * <p>For more information about how to obtain the data namespace of an Alibaba Cloud service, see <a href="https://help.aliyun.com/document_detail/163515.html">cloud service monitoring metrics</a>.</p>
     * <blockquote>
     * <p>This parameter must be the same as the <code>Namespace</code> request parameter in the Cursor operation.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs_ecs_dashboard</p>
     */
    @NameInMap("Namespace")
    public String namespace;

    public static BatchExportShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchExportShrinkRequest self = new BatchExportShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchExportShrinkRequest setCursor(String cursor) {
        this.cursor = cursor;
        return this;
    }
    public String getCursor() {
        return this.cursor;
    }

    public BatchExportShrinkRequest setLength(Integer length) {
        this.length = length;
        return this;
    }
    public Integer getLength() {
        return this.length;
    }

    public BatchExportShrinkRequest setMeasurementsShrink(String measurementsShrink) {
        this.measurementsShrink = measurementsShrink;
        return this;
    }
    public String getMeasurementsShrink() {
        return this.measurementsShrink;
    }

    public BatchExportShrinkRequest setMetric(String metric) {
        this.metric = metric;
        return this;
    }
    public String getMetric() {
        return this.metric;
    }

    public BatchExportShrinkRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

}
