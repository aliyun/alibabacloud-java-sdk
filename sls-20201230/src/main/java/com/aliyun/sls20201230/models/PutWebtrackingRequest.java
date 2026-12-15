// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class PutWebtrackingRequest extends TeaModel {
    /**
     * <p>The list of log entries. Each element is a JSON object that represents a log entry.</p>
     * <blockquote>
     * <p><strong>Note</strong> The time of a log entry collected by Web Tracking is the time when the log entry reaches the server. You do not need to specify the <strong>time</strong> field in each log entry. If this field exists, it is overwritten by the server with the arrival time of the log entry.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     */
    @NameInMap("__logs__")
    public java.util.List<java.util.Map<String, String>> logs;

    /**
     * <p>The source of the log.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>source</p>
     */
    @NameInMap("__source__")
    public String source;

    /**
     * <p>The tags.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;tag1&quot;: &quot;value1&quot;,
     *     &quot;tag2&quot;: &quot;value2&quot;
     * }</p>
     */
    @NameInMap("__tags__")
    public java.util.Map<String, String> tags;

    /**
     * <p>The topic of the log.</p>
     * 
     * <strong>example:</strong>
     * <p>topic</p>
     */
    @NameInMap("__topic__")
    public String topic;

    public static PutWebtrackingRequest build(java.util.Map<String, ?> map) throws Exception {
        PutWebtrackingRequest self = new PutWebtrackingRequest();
        return TeaModel.build(map, self);
    }

    public PutWebtrackingRequest setLogs(java.util.List<java.util.Map<String, String>> logs) {
        this.logs = logs;
        return this;
    }
    public java.util.List<java.util.Map<String, String>> getLogs() {
        return this.logs;
    }

    public PutWebtrackingRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public PutWebtrackingRequest setTags(java.util.Map<String, String> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.Map<String, String> getTags() {
        return this.tags;
    }

    public PutWebtrackingRequest setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

}
