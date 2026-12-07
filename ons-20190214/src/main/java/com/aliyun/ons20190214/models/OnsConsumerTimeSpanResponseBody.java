// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsConsumerTimeSpanResponseBody extends TeaModel {
    /**
     * <p>The query result.</p>
     */
    @NameInMap("Data")
    public OnsConsumerTimeSpanResponseBodyData data;

    /**
     * <p>The request ID. This is a common parameter. The ID of each request is unique and can be used to troubleshoot and locate issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A07E3902-B92E-44A6-B6C5-6AA111111****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static OnsConsumerTimeSpanResponseBody build(java.util.Map<String, ?> map) throws Exception {
        OnsConsumerTimeSpanResponseBody self = new OnsConsumerTimeSpanResponseBody();
        return TeaModel.build(map, self);
    }

    public OnsConsumerTimeSpanResponseBody setData(OnsConsumerTimeSpanResponseBodyData data) {
        this.data = data;
        return this;
    }
    public OnsConsumerTimeSpanResponseBodyData getData() {
        return this.data;
    }

    public OnsConsumerTimeSpanResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class OnsConsumerTimeSpanResponseBodyData extends TeaModel {
        /**
         * <p>The latest time when the current consumer group consumed messages from the topic.</p>
         * 
         * <strong>example:</strong>
         * <p>1570761026400</p>
         */
        @NameInMap("ConsumeTimeStamp")
        public Long consumeTimeStamp;

        /**
         * <p>The instance ID corresponding to the consumer group ID to query.</p>
         * 
         * <strong>example:</strong>
         * <p>MQ_INST_111111111111_DOxxxxxx</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The production time of the latest message currently stored in the topic.</p>
         * 
         * <strong>example:</strong>
         * <p>1570761026804</p>
         */
        @NameInMap("MaxTimeStamp")
        public Long maxTimeStamp;

        /**
         * <p>The production time of the earliest message currently stored in the topic.</p>
         * 
         * <strong>example:</strong>
         * <p>1570701231122</p>
         */
        @NameInMap("MinTimeStamp")
        public Long minTimeStamp;

        /**
         * <p>The topic to query.</p>
         * 
         * <strong>example:</strong>
         * <p>test-mq_topic</p>
         */
        @NameInMap("Topic")
        public String topic;

        public static OnsConsumerTimeSpanResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            OnsConsumerTimeSpanResponseBodyData self = new OnsConsumerTimeSpanResponseBodyData();
            return TeaModel.build(map, self);
        }

        public OnsConsumerTimeSpanResponseBodyData setConsumeTimeStamp(Long consumeTimeStamp) {
            this.consumeTimeStamp = consumeTimeStamp;
            return this;
        }
        public Long getConsumeTimeStamp() {
            return this.consumeTimeStamp;
        }

        public OnsConsumerTimeSpanResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public OnsConsumerTimeSpanResponseBodyData setMaxTimeStamp(Long maxTimeStamp) {
            this.maxTimeStamp = maxTimeStamp;
            return this;
        }
        public Long getMaxTimeStamp() {
            return this.maxTimeStamp;
        }

        public OnsConsumerTimeSpanResponseBodyData setMinTimeStamp(Long minTimeStamp) {
            this.minTimeStamp = minTimeStamp;
            return this;
        }
        public Long getMinTimeStamp() {
            return this.minTimeStamp;
        }

        public OnsConsumerTimeSpanResponseBodyData setTopic(String topic) {
            this.topic = topic;
            return this;
        }
        public String getTopic() {
            return this.topic;
        }

    }

}
