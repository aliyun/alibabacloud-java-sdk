// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class AsyncDraftValidateResult extends TeaModel {
    /**
     * <p>The detailed results of the deep check for the job draft.</p>
     */
    @NameInMap("draftValidationDetail")
    public DraftValidationDetail draftValidationDetail;

    /**
     * <p>The result message of the deep check for the job draft.</p>
     * 
     * <strong>example:</strong>
     * <p>Validation error: SQL validate failed</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>Indicates whether the deep check for the job draft was successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The status of the asynchronous check task.</p>
     * 
     * <strong>example:</strong>
     * <p>FINISHED</p>
     */
    @NameInMap("ticketStatus")
    public String ticketStatus;

    public static AsyncDraftValidateResult build(java.util.Map<String, ?> map) throws Exception {
        AsyncDraftValidateResult self = new AsyncDraftValidateResult();
        return TeaModel.build(map, self);
    }

    public AsyncDraftValidateResult setDraftValidationDetail(DraftValidationDetail draftValidationDetail) {
        this.draftValidationDetail = draftValidationDetail;
        return this;
    }
    public DraftValidationDetail getDraftValidationDetail() {
        return this.draftValidationDetail;
    }

    public AsyncDraftValidateResult setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public AsyncDraftValidateResult setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public AsyncDraftValidateResult setTicketStatus(String ticketStatus) {
        this.ticketStatus = ticketStatus;
        return this;
    }
    public String getTicketStatus() {
        return this.ticketStatus;
    }

}
