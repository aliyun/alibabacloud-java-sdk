// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.thirdswaicall20251127.models;

import com.aliyun.tea.*;

public class ReadOutboundTaskCallListRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("CallEndTimeBegin")
    public Long callEndTimeBegin;

    /**
     * <strong>example:</strong>
     * <p>1767225600000</p>
     */
    @NameInMap("CallEndTimeEnd")
    public Long callEndTimeEnd;

    /**
     * <strong>example:</strong>
     * <p>call_123456</p>
     */
    @NameInMap("CallId")
    public String callId;

    /**
     * <strong>example:</strong>
     * <p>1735689600000</p>
     */
    @NameInMap("CallStartTimeBegin")
    public Long callStartTimeBegin;

    /**
     * <strong>example:</strong>
     * <p>1767225600000</p>
     */
    @NameInMap("CallStartTimeEnd")
    public Long callStartTimeEnd;

    /**
     * <strong>example:</strong>
     * <p>abc123***</p>
     */
    @NameInMap("CallerUacAccountId")
    public String callerUacAccountId;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Current")
    public Integer current;

    /**
     * <strong>example:</strong>
     * <p>1ab92c</p>
     */
    @NameInMap("CurrentWorkspaceCode")
    public String currentWorkspaceCode;

    /**
     * <strong>example:</strong>
     * <p>abc123***</p>
     */
    @NameInMap("CurrentWorkspaceId")
    public String currentWorkspaceId;

    /**
     * <strong>example:</strong>
     * <p>张先生</p>
     */
    @NameInMap("CustomerNameOrPhone")
    public String customerNameOrPhone;

    /**
     * <strong>example:</strong>
     * <p>[&quot;1&quot;, &quot;2&quot;]</p>
     */
    @NameInMap("DisplayStatusList")
    public java.util.List<String> displayStatusList;

    /**
     * <strong>example:</strong>
     * <p>[&quot;WITHIN_15_SECONDS&quot;, &quot;FROM_1_TO_3_MINUTES&quot;]</p>
     */
    @NameInMap("DurationRangeList")
    public java.util.List<String> durationRangeList;

    /**
     * <strong>example:</strong>
     * <p>[&quot;有意向&quot;, &quot;高净值&quot;]</p>
     */
    @NameInMap("LabelTags")
    public java.util.List<String> labelTags;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <strong>example:</strong>
     * <p>51CC272E-D879-1B23-B98E-FCFB072D362B</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Size")
    public Integer size;

    @NameInMap("StructuredLabelTags")
    public java.util.List<ReadOutboundTaskCallListRequestStructuredLabelTags> structuredLabelTags;

    /**
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <strong>example:</strong>
     * <p>[&quot;INVALID_NUMBER&quot;,&quot;USER_REJECTED&quot;]</p>
     */
    @NameInMap("UnconnectedReasonList")
    public java.util.List<String> unconnectedReasonList;

    /**
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("UserId")
    public String userId;

    public static ReadOutboundTaskCallListRequest build(java.util.Map<String, ?> map) throws Exception {
        ReadOutboundTaskCallListRequest self = new ReadOutboundTaskCallListRequest();
        return TeaModel.build(map, self);
    }

    public ReadOutboundTaskCallListRequest setCallEndTimeBegin(Long callEndTimeBegin) {
        this.callEndTimeBegin = callEndTimeBegin;
        return this;
    }
    public Long getCallEndTimeBegin() {
        return this.callEndTimeBegin;
    }

    public ReadOutboundTaskCallListRequest setCallEndTimeEnd(Long callEndTimeEnd) {
        this.callEndTimeEnd = callEndTimeEnd;
        return this;
    }
    public Long getCallEndTimeEnd() {
        return this.callEndTimeEnd;
    }

    public ReadOutboundTaskCallListRequest setCallId(String callId) {
        this.callId = callId;
        return this;
    }
    public String getCallId() {
        return this.callId;
    }

    public ReadOutboundTaskCallListRequest setCallStartTimeBegin(Long callStartTimeBegin) {
        this.callStartTimeBegin = callStartTimeBegin;
        return this;
    }
    public Long getCallStartTimeBegin() {
        return this.callStartTimeBegin;
    }

    public ReadOutboundTaskCallListRequest setCallStartTimeEnd(Long callStartTimeEnd) {
        this.callStartTimeEnd = callStartTimeEnd;
        return this;
    }
    public Long getCallStartTimeEnd() {
        return this.callStartTimeEnd;
    }

    public ReadOutboundTaskCallListRequest setCallerUacAccountId(String callerUacAccountId) {
        this.callerUacAccountId = callerUacAccountId;
        return this;
    }
    public String getCallerUacAccountId() {
        return this.callerUacAccountId;
    }

    public ReadOutboundTaskCallListRequest setCurrent(Integer current) {
        this.current = current;
        return this;
    }
    public Integer getCurrent() {
        return this.current;
    }

    public ReadOutboundTaskCallListRequest setCurrentWorkspaceCode(String currentWorkspaceCode) {
        this.currentWorkspaceCode = currentWorkspaceCode;
        return this;
    }
    public String getCurrentWorkspaceCode() {
        return this.currentWorkspaceCode;
    }

    public ReadOutboundTaskCallListRequest setCurrentWorkspaceId(String currentWorkspaceId) {
        this.currentWorkspaceId = currentWorkspaceId;
        return this;
    }
    public String getCurrentWorkspaceId() {
        return this.currentWorkspaceId;
    }

    public ReadOutboundTaskCallListRequest setCustomerNameOrPhone(String customerNameOrPhone) {
        this.customerNameOrPhone = customerNameOrPhone;
        return this;
    }
    public String getCustomerNameOrPhone() {
        return this.customerNameOrPhone;
    }

    public ReadOutboundTaskCallListRequest setDisplayStatusList(java.util.List<String> displayStatusList) {
        this.displayStatusList = displayStatusList;
        return this;
    }
    public java.util.List<String> getDisplayStatusList() {
        return this.displayStatusList;
    }

    public ReadOutboundTaskCallListRequest setDurationRangeList(java.util.List<String> durationRangeList) {
        this.durationRangeList = durationRangeList;
        return this;
    }
    public java.util.List<String> getDurationRangeList() {
        return this.durationRangeList;
    }

    public ReadOutboundTaskCallListRequest setLabelTags(java.util.List<String> labelTags) {
        this.labelTags = labelTags;
        return this;
    }
    public java.util.List<String> getLabelTags() {
        return this.labelTags;
    }

    public ReadOutboundTaskCallListRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ReadOutboundTaskCallListRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ReadOutboundTaskCallListRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

    public ReadOutboundTaskCallListRequest setStructuredLabelTags(java.util.List<ReadOutboundTaskCallListRequestStructuredLabelTags> structuredLabelTags) {
        this.structuredLabelTags = structuredLabelTags;
        return this;
    }
    public java.util.List<ReadOutboundTaskCallListRequestStructuredLabelTags> getStructuredLabelTags() {
        return this.structuredLabelTags;
    }

    public ReadOutboundTaskCallListRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ReadOutboundTaskCallListRequest setUnconnectedReasonList(java.util.List<String> unconnectedReasonList) {
        this.unconnectedReasonList = unconnectedReasonList;
        return this;
    }
    public java.util.List<String> getUnconnectedReasonList() {
        return this.unconnectedReasonList;
    }

    public ReadOutboundTaskCallListRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public static class ReadOutboundTaskCallListRequestStructuredLabelTags extends TeaModel {
        /**
         * <strong>example:</strong>
         * <p>是否有意向</p>
         */
        @NameInMap("Key")
        public String key;

        @NameInMap("Value")
        public java.util.List<String> value;

        public static ReadOutboundTaskCallListRequestStructuredLabelTags build(java.util.Map<String, ?> map) throws Exception {
            ReadOutboundTaskCallListRequestStructuredLabelTags self = new ReadOutboundTaskCallListRequestStructuredLabelTags();
            return TeaModel.build(map, self);
        }

        public ReadOutboundTaskCallListRequestStructuredLabelTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ReadOutboundTaskCallListRequestStructuredLabelTags setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

}
