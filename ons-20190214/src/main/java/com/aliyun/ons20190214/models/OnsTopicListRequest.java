// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ons20190214.models;

import com.aliyun.tea.*;

public class OnsTopicListRequest extends TeaModel {
    /**
     * <p>The instance ID corresponding to the topic list to retrieve.</p>
     * 
     * <strong>example:</strong>
     * <p>MQ_INST_188077086902****_BXSuW61e</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The maximum number of entries to return on each page. Valid values: 1 to 1000. If you do not specify this parameter, all data is returned without pagination, which is compatible with legacy calls. If you specify this parameter, pagination is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The next token returned from the previous call. Do not specify this parameter for the first query. This parameter must be specified together with MaxResults. If you specify only this parameter, a parameter error is reported.</p>
     * 
     * <strong>example:</strong>
     * <p>FFmyTO70tTpLG6I3FmYAXG****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The list of tags bound to the topics. The list can contain a maximum of 20 elements.</p>
     */
    @NameInMap("Tag")
    public java.util.List<OnsTopicListRequestTag> tag;

    /**
     * <p>Specifies the topic to query. If this parameter is not specified, all topics are queried.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Topic")
    public String topic;

    public static OnsTopicListRequest build(java.util.Map<String, ?> map) throws Exception {
        OnsTopicListRequest self = new OnsTopicListRequest();
        return TeaModel.build(map, self);
    }

    public OnsTopicListRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public OnsTopicListRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public OnsTopicListRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public OnsTopicListRequest setTag(java.util.List<OnsTopicListRequestTag> tag) {
        this.tag = tag;
        return this;
    }
    public java.util.List<OnsTopicListRequestTag> getTag() {
        return this.tag;
    }

    public OnsTopicListRequest setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

    public static class OnsTopicListRequestTag extends TeaModel {
        /**
         * <p>The tag key of the topic. <strong>Key</strong> and <strong>Value</strong> must be both specified or both left empty. If both are specified, topics are filtered based on the tag. If neither is specified, all topics are queried.</p>
         * <ul>
         * <li>If this parameter is specified, the value cannot be an empty string.</li>
         * <li>The value can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>, or contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CartService</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value of the topic. <strong>Key</strong> and <strong>Value</strong> must be both specified or both left empty. If both are specified, topics are filtered based on the tag. If neither is specified, all topics are queried.</p>
         * <ul>
         * <li>If this parameter is specified, the value can be an empty string.</li>
         * <li>The value can be up to 128 characters in length, and cannot start with <code>aliyun</code> or <code>acs:</code>, or contain <code>http://</code> or <code>https://</code>.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ServiceA</p>
         */
        @NameInMap("Value")
        public String value;

        public static OnsTopicListRequestTag build(java.util.Map<String, ?> map) throws Exception {
            OnsTopicListRequestTag self = new OnsTopicListRequestTag();
            return TeaModel.build(map, self);
        }

        public OnsTopicListRequestTag setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public OnsTopicListRequestTag setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
