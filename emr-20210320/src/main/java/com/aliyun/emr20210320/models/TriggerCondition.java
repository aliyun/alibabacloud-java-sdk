// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.emr20210320.models;

import com.aliyun.tea.*;

public class TriggerCondition extends TeaModel {
    /**
     * <p>The comparison operator. This parameter is required. Valid values:</p>
     * <ul>
     * <li>EQ: equal to.</li>
     * <li>NE: not equal to.</li>
     * <li>GT: greater than.</li>
     * <li>LT: less than.</li>
     * <li>GE: greater than or equal to.</li>
     * <li>LE: less than or equal to.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>LT</p>
     */
    @NameInMap("ComparisonOperator")
    public String comparisonOperator;

    /**
     * <p>The metric name. This parameter is required and cannot be an empty character string. You can view metric names in <a href="https://help.aliyun.com/document_detail/445658.html">Add elastic scaling rules</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>yarn_resourcemanager_queue_PendingVCores</p>
     */
    @NameInMap("MetricName")
    public String metricName;

    /**
     * <p>The statistic name. This parameter is required. Valid values:</p>
     * <ul>
     * <li>MAX: maximum value.</li>
     * <li>MIN: minimum value.</li>
     * <li>AVG: average value.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AVG</p>
     */
    @NameInMap("Statistics")
    public String statistics;

    /**
     * <p>The list of metric partition tags.</p>
     * <h3>For metrics with queue</h3>
     * <p>Default value:</p>
     * <p>Tag key: queue_name. Value: root.</p>
     * <p>When you use metrics with a queue, you can set the queue_name tag to specify the queue. Ensure that you enter the full queue hierarchy name.</p>
     * <p>Example</p>
     * <p>Metric name: yarn_resourcemanager_queue_AvailableVCoresPercentage</p>
     * <p>Tag:
     * <code>queue_name: root.default.a</code></p>
     * <h3>For metrics with partition</h3>
     * <p>Default value:
     * Tag key: none. Value: none.</p>
     * <blockquote>
     * <p>For metrics with a partition, you must set the partition_name tag and explicitly specify the partition name.</p>
     * </blockquote>
     * <p>Example</p>
     * <p>Metric name: yarn_cluster_availMemoryMBByPartition</p>
     * <p>Tag: <code>partition_name: DEFAULT_PARTITION</code></p>
     */
    @NameInMap("Tags")
    public java.util.List<Tag> tags;

    /**
     * <p>The trigger threshold. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12.5</p>
     */
    @NameInMap("Threshold")
    public Double threshold;

    public static TriggerCondition build(java.util.Map<String, ?> map) throws Exception {
        TriggerCondition self = new TriggerCondition();
        return TeaModel.build(map, self);
    }

    public TriggerCondition setComparisonOperator(String comparisonOperator) {
        this.comparisonOperator = comparisonOperator;
        return this;
    }
    public String getComparisonOperator() {
        return this.comparisonOperator;
    }

    public TriggerCondition setMetricName(String metricName) {
        this.metricName = metricName;
        return this;
    }
    public String getMetricName() {
        return this.metricName;
    }

    public TriggerCondition setStatistics(String statistics) {
        this.statistics = statistics;
        return this;
    }
    public String getStatistics() {
        return this.statistics;
    }

    public TriggerCondition setTags(java.util.List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public TriggerCondition setThreshold(Double threshold) {
        this.threshold = threshold;
        return this;
    }
    public Double getThreshold() {
        return this.threshold;
    }

}
