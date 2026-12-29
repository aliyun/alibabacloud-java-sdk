// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.thirdswaicall20251127.models;

import com.aliyun.tea.*;

public class ReadOutboundTaskCallListShrinkRequest extends TeaModel {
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
    public String displayStatusListShrink;

    /**
     * <strong>example:</strong>
     * <p>[&quot;WITHIN_15_SECONDS&quot;, &quot;FROM_1_TO_3_MINUTES&quot;]</p>
     */
    @NameInMap("DurationRangeList")
    public String durationRangeListShrink;

    /**
     * <strong>example:</strong>
     * <p>[&quot;有意向&quot;, &quot;高净值&quot;]</p>
     */
    @NameInMap("LabelTags")
    public String labelTagsShrink;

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
    public String structuredLabelTagsShrink;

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
    public String unconnectedReasonListShrink;

    /**
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("UserId")
    public String userId;

    public static ReadOutboundTaskCallListShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ReadOutboundTaskCallListShrinkRequest self = new ReadOutboundTaskCallListShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ReadOutboundTaskCallListShrinkRequest setCallEndTimeBegin(Long callEndTimeBegin) {
        this.callEndTimeBegin = callEndTimeBegin;
        return this;
    }
    public Long getCallEndTimeBegin() {
        return this.callEndTimeBegin;
    }

    public ReadOutboundTaskCallListShrinkRequest setCallEndTimeEnd(Long callEndTimeEnd) {
        this.callEndTimeEnd = callEndTimeEnd;
        return this;
    }
    public Long getCallEndTimeEnd() {
        return this.callEndTimeEnd;
    }

    public ReadOutboundTaskCallListShrinkRequest setCallId(String callId) {
        this.callId = callId;
        return this;
    }
    public String getCallId() {
        return this.callId;
    }

    public ReadOutboundTaskCallListShrinkRequest setCallStartTimeBegin(Long callStartTimeBegin) {
        this.callStartTimeBegin = callStartTimeBegin;
        return this;
    }
    public Long getCallStartTimeBegin() {
        return this.callStartTimeBegin;
    }

    public ReadOutboundTaskCallListShrinkRequest setCallStartTimeEnd(Long callStartTimeEnd) {
        this.callStartTimeEnd = callStartTimeEnd;
        return this;
    }
    public Long getCallStartTimeEnd() {
        return this.callStartTimeEnd;
    }

    public ReadOutboundTaskCallListShrinkRequest setCallerUacAccountId(String callerUacAccountId) {
        this.callerUacAccountId = callerUacAccountId;
        return this;
    }
    public String getCallerUacAccountId() {
        return this.callerUacAccountId;
    }

    public ReadOutboundTaskCallListShrinkRequest setCurrent(Integer current) {
        this.current = current;
        return this;
    }
    public Integer getCurrent() {
        return this.current;
    }

    public ReadOutboundTaskCallListShrinkRequest setCurrentWorkspaceCode(String currentWorkspaceCode) {
        this.currentWorkspaceCode = currentWorkspaceCode;
        return this;
    }
    public String getCurrentWorkspaceCode() {
        return this.currentWorkspaceCode;
    }

    public ReadOutboundTaskCallListShrinkRequest setCurrentWorkspaceId(String currentWorkspaceId) {
        this.currentWorkspaceId = currentWorkspaceId;
        return this;
    }
    public String getCurrentWorkspaceId() {
        return this.currentWorkspaceId;
    }

    public ReadOutboundTaskCallListShrinkRequest setCustomerNameOrPhone(String customerNameOrPhone) {
        this.customerNameOrPhone = customerNameOrPhone;
        return this;
    }
    public String getCustomerNameOrPhone() {
        return this.customerNameOrPhone;
    }

    public ReadOutboundTaskCallListShrinkRequest setDisplayStatusListShrink(String displayStatusListShrink) {
        this.displayStatusListShrink = displayStatusListShrink;
        return this;
    }
    public String getDisplayStatusListShrink() {
        return this.displayStatusListShrink;
    }

    public ReadOutboundTaskCallListShrinkRequest setDurationRangeListShrink(String durationRangeListShrink) {
        this.durationRangeListShrink = durationRangeListShrink;
        return this;
    }
    public String getDurationRangeListShrink() {
        return this.durationRangeListShrink;
    }

    public ReadOutboundTaskCallListShrinkRequest setLabelTagsShrink(String labelTagsShrink) {
        this.labelTagsShrink = labelTagsShrink;
        return this;
    }
    public String getLabelTagsShrink() {
        return this.labelTagsShrink;
    }

    public ReadOutboundTaskCallListShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ReadOutboundTaskCallListShrinkRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ReadOutboundTaskCallListShrinkRequest setSize(Integer size) {
        this.size = size;
        return this;
    }
    public Integer getSize() {
        return this.size;
    }

    public ReadOutboundTaskCallListShrinkRequest setStructuredLabelTagsShrink(String structuredLabelTagsShrink) {
        this.structuredLabelTagsShrink = structuredLabelTagsShrink;
        return this;
    }
    public String getStructuredLabelTagsShrink() {
        return this.structuredLabelTagsShrink;
    }

    public ReadOutboundTaskCallListShrinkRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public ReadOutboundTaskCallListShrinkRequest setUnconnectedReasonListShrink(String unconnectedReasonListShrink) {
        this.unconnectedReasonListShrink = unconnectedReasonListShrink;
        return this;
    }
    public String getUnconnectedReasonListShrink() {
        return this.unconnectedReasonListShrink;
    }

    public ReadOutboundTaskCallListShrinkRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}
