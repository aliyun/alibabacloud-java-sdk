// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starrocks20221019.models;

import com.aliyun.tea.*;

public class DescribeTimeTriggerScalingRulesRequest extends TeaModel {
    /**
     * <p>The ID of the compute group.</p>
     * 
     * <strong>example:</strong>
     * <p>ng-d332aa8bca48****</p>
     */
    @NameInMap("NodeGroupId")
    public String nodeGroupId;

    /**
     * <p>The ID of the cluster instance.</p>
     * 
     * <strong>example:</strong>
     * <p>c-1234567890abcdef</p>
     */
    @NameInMap("instanceId")
    public String instanceId;

    /**
     * <p>The JSON string of the TIME rule to preview. When previewing the rule, you must also specify the instanceId, NodeGroupId, and the schemaVersion that supports the rule.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;schemaVersion&quot;:4,&quot;scalingRuleName&quot;:&quot;preview-example&quot;,&quot;nodeNumber&quot;:1,&quot;schedule&quot;:{&quot;frequency&quot;:&quot;ONCE&quot;,&quot;timeZone&quot;:&quot;Asia/Shanghai&quot;,&quot;start&quot;:{&quot;date&quot;:&quot;2026-12-03&quot;,&quot;time&quot;:&quot;17:00&quot;},&quot;duration&quot;:{&quot;value&quot;:10,&quot;unit&quot;:&quot;MINUTE&quot;}}}</p>
     */
    @NameInMap("previewRule")
    public String previewRule;

    /**
     * <p>The protocol version of the scheduled scaling rule.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("schemaVersion")
    public Integer schemaVersion;

    public static DescribeTimeTriggerScalingRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeTimeTriggerScalingRulesRequest self = new DescribeTimeTriggerScalingRulesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeTimeTriggerScalingRulesRequest setNodeGroupId(String nodeGroupId) {
        this.nodeGroupId = nodeGroupId;
        return this;
    }
    public String getNodeGroupId() {
        return this.nodeGroupId;
    }

    public DescribeTimeTriggerScalingRulesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeTimeTriggerScalingRulesRequest setPreviewRule(String previewRule) {
        this.previewRule = previewRule;
        return this;
    }
    public String getPreviewRule() {
        return this.previewRule;
    }

    public DescribeTimeTriggerScalingRulesRequest setSchemaVersion(Integer schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public Integer getSchemaVersion() {
        return this.schemaVersion;
    }

}
